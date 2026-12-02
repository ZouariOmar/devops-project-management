// ==================================================================================
// .FILE
//   sonarqube-credentials.groovy
//
// .SYNOPSIS
//   Configure the SonarQube token and URL
//
// .DESCRIPTION
//   Creates or updates the `sonarqube-token` credential and the global
//   SONAR_HOST_URL variable, then deletes the secrets file. Skips if the file
//   is missing. Runs as `01-sonarqube-credentials.groovy`.
//
// .USAGE
//   Run by Jenkins at startup.
//
// .PARAMETER
//   N/A
//
// .INPUTS
//   /var/lib/jenkins/sonarqube.credentials (token, URL).
//
// .OUTPUTS
//   Jenkins credential and global environment variable.
//
// .NOTES
//   Version       : 1.0
//   Author        : @ZouariOmar (zouariomar20@gmail.com)
//   Created       : 2026-12-02
//   Changelog     : 140ff51
// ==================================================================================

import jenkins.model.Jenkins
import com.cloudbees.plugins.credentials.CredentialsScope
import com.cloudbees.plugins.credentials.SystemCredentialsProvider
import com.cloudbees.plugins.credentials.domains.Domain
import hudson.slaves.EnvironmentVariablesNodeProperty
import hudson.util.Secret
import org.jenkinsci.plugins.plaincredentials.impl.StringCredentialsImpl

def jenkins = Jenkins.get()

def secretsFile = new File("/var/lib/jenkins/sonarqube.credentials")

// Init scripts run on every start, but the file only exists on the first one
if (!secretsFile.isFile()) {
    println "[JENKINS] No SonarQube credentials file, skipping."
    return
}

def lines = secretsFile.readLines("UTF-8")

if (lines.size() < 2 || lines.take(2).any { !it }) {
    throw new IllegalStateException("Invalid SonarQube credentials file")
}

def (token, url) = lines

def credentialsId = 'sonarqube-token'

def credential = new StringCredentialsImpl(
    CredentialsScope.GLOBAL,
    credentialsId,
    'SonarQube analysis token',
    Secret.fromString(token)
)

def provider = SystemCredentialsProvider.getInstance()
def store = provider.getStore()
def existing = provider.getCredentials().find {
    it.hasProperty('id') && it.id == credentialsId
}

if (existing == null) {
    store.addCredentials(Domain.global(), credential)
} else {
    store.updateCredentials(Domain.global(), existing, credential)
}

def properties = jenkins.getGlobalNodeProperties()
def envProperty = properties.get(EnvironmentVariablesNodeProperty)

if (envProperty == null) {
    envProperty = new EnvironmentVariablesNodeProperty()
    properties.add(envProperty)
}

envProperty.getEnvVars().put('SONAR_HOST_URL', url)

jenkins.save()

if (!secretsFile.delete()) {
    println "[JENKINS] WARNING: Could not delete SonarQube credentials file."
}

println "[JENKINS] SonarQube credentials configured."

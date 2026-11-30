// =================================================================================
// .FILE
//   dockerhub-credentials.groovy
//
// .SYNOPSIS
//   Configure the Docker Hub credentials
//
// .DESCRIPTION
//   Creates or updates the `dockerhub-credentials` entry, then deletes the
//   secrets file. Skips if the file is missing.
//   Runs as `01-dockerhub-credentials.groovy`.
//
// .USAGE
//   Run by Jenkins at startup.
//
// .PARAMETER
//   N/A
//
// .INPUTS
//   /var/lib/jenkins/dockerhub.credentials (username, access token).
//
// .OUTPUTS
//   Jenkins credential.
//
// .NOTES
//   Version       : 1.0
//   Author        : @ZouariOmar (zouariomar20@gmail.com)
//   Created       : 2026-11-30
//   Changelog     : bf4a8de
// =================================================================================

import com.cloudbees.plugins.credentials.CredentialsScope
import com.cloudbees.plugins.credentials.SystemCredentialsProvider
import com.cloudbees.plugins.credentials.domains.Domain
import com.cloudbees.plugins.credentials.impl.UsernamePasswordCredentialsImpl

def secretsFile = new File("/var/lib/jenkins/dockerhub.credentials")

// Init scripts run on every start, but the file only exists on the first one
if (!secretsFile.isFile()) {
    println "[JENKINS] No Docker Hub credentials file, skipping."
    return
}

def lines = secretsFile.readLines("UTF-8")

if (lines.size() < 2 || lines.take(2).any { !it }) {
    throw new IllegalStateException("Invalid Docker Hub credentials file")
}

def (username, token) = lines

def credentialsId = 'dockerhub-credentials'

def credential = new UsernamePasswordCredentialsImpl(
    CredentialsScope.GLOBAL,
    credentialsId,
    'Docker Hub access token',
    username,
    token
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

if (!secretsFile.delete()) {
    println "[JENKINS] WARNING: Could not delete Docker Hub credentials file."
}

println "[JENKINS] Docker Hub credentials configured."

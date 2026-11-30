# ==================================================================================
# .FILE
#   Dockerfile
#
# .SYNOPSIS
#   Frontend image
#
# .DESCRIPTION
#   Serves the Angular build with nginx. Build it first: `npm run build`.
#
# .USAGE
#   docker build -t <image> project/frontend
#
# .PARAMETER
#   N/A
#
# .INPUTS
#   None.
#
# .OUTPUTS
#   None.
#
# .NOTES
#   Version       : 1.0
#   Author        : @ZouariOmar (zouariomar20@gmail.com)
#   Created       : 2026-11-30
#   Changelog     : bf4a8de
# ==================================================================================

FROM nginx:1.28-alpine

COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY dist/frontend/browser/ /usr/share/nginx/html/

EXPOSE 80

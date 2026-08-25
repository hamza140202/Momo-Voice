#!/bin/bash
# ============================================================
# Momo Voice — GitHub Setup Script
# ============================================================
# Usage: bash scripts/setup-github.sh <GITHUB_PAT>
# ============================================================

set -e

PAT="${1:?Usage: $0 <GITHUB_PAT>}"
USER="ansaribilal14"
REPO="Momo-Voice"
API="https://api.github.com"
AUTH="Authorization: token $PAT"

# 1. Create repo
echo "[1/3] Creating repository..."
HTTP=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$API/user/repos" \
  -H "$AUTH" -H "Content-Type: application/json" \
  -d '{"name":"Momo-Voice","description":"Fast, private, offline-first speech-to-text and local AI writing — Native Kotlin + Jetpack Compose + Whisper.cpp","private":false,"auto_init":false}')

if [ "$HTTP" = "201" ]; then echo "  Done"; elif echo "$HTTP" | grep -q "4"; then echo "  Repo may already exist, continuing..."; fi

# 2. Set secrets
echo "[2/3] Setting GitHub Secrets..."

for SECRET_NAME in TELEGRAM_BOT_TOKEN TELEGRAM_CHAT_ID; do
  VAL=""
  if [ "$SECRET_NAME" = "TELEGRAM_BOT_TOKEN" ]; then
    VAL="8980383022:AAG551IQm3CwkUQC6JbuVvKQehJPnRgzTxA"
  elif [ "$SECRET_NAME" = "TELEGRAM_CHAT_ID" ]; then
    VAL="1263089875"
  fi
  ENC=$(echo -n "$VAL" | base64 -w0)
  CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT \
    "$API/repos/$USER/$REPO/actions/secrets/$SECRET_NAME" \
    -H "$AUTH" -H "Content-Type: application/json" \
    -d "{\"encrypted_value\":\"$ENC\"}")
  if [ "$CODE" = "201" ] || [ "$CODE" = "204" ]; then
    echo "  Set $SECRET_NAME"
  else
    echo "  Failed $SECRET_NAME (HTTP $CODE)"
  fi
done

echo "  (Android signing secrets are not set — add them when ready)"

# 3. Push
echo "[3/3] Pushing code..."
cd "$(dirname "$0")/.."
git remote add origin "https://$PAT@github.com/$USER/$REPO.git" 2>/dev/null || \
  git remote set-url origin "https://$PAT@github.com/$USER/$REPO.git"
git push -u origin main

echo ""
echo "Done! Repo: https://github.com/$USER/$REPO"
echo ""
echo "IMPORTANT: After push, run these commands to remove the PAT from remote URL:"
echo "  cd $(pwd)"
echo "  git remote set-url origin https://github.com/$USER/$REPO.git"
echo ""
echo "Then revoke the PAT at github.com/settings/tokens"
echo ""
echo "Release: git tag v1.0.0 && git push --tags"
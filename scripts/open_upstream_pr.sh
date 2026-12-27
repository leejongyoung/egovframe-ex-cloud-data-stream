#!/usr/bin/env bash
# Select merged fork PRs; without --publish the command only previews the diff.
# scripts/open_upstream_pr.sh work main --pr NUMBER --issue NUMBER --title TITLE
set -euo pipefail
if [[ ${1:-} != work || ${2:-} != main ]]; then
  echo 'usage: scripts/open_upstream_pr.sh work main --pr NUMBER --issue NUMBER --title TITLE [--publish]' >&2
  exit 2
fi
revision=78762e52ac5e2978719599792e076b41e6429531
tmp=$(mktemp -d)
trap 'rm -rf -- "$tmp"' EXIT
for file in submission_policy.py submit_upstream.py; do
  gh api --hostname github.com -H 'Accept: application/vnd.github.raw+json' \
    "repos/leejongyoung/egovframe-docs/contents/scripts/$file?ref=$revision" > "$tmp/$file"
done
python3 -E -s "$tmp/submit_upstream.py" leejongyoung/egovframe-ex-cloud-data-stream eGovFramework/egovframe-ex-cloud-data-stream "$@"

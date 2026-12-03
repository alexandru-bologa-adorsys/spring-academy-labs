#!/usr/bin/env bash
# For course maintainers: copies the repo to a temp dir, applies every solution, and runs all tests.
# Expected: all tests pass. (On the untouched starter code, every TODO test must fail.)
set -euo pipefail
root="$(cd "$(dirname "$0")/.." && pwd)"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
(cd "$root" && tar --exclude=target --exclude=.git -cf - .) | (cd "$work" && tar -xf -)
cp -r "$work/solutions/." "$work/"
cd "$work"
mvn -B -q test "$@"
echo "All solutions pass."

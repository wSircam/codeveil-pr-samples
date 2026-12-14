# codeveil-pr-samples

Synthetic code and open pull requests used to test the pull request review of
[CodeVeil](https://github.com/wSircam/codeveil). Paste the link of any open PR
here into CodeVeil to see how it reads, obfuscates and reviews it.

- Every PR exercises one language or a group of library packs, and its
  description says what it tests, which names must stay readable, which
  problems were planted on purpose for the review to find, and which files
  CodeVeil is expected to skip.
- `main` holds a small base project per ecosystem. **PRs are never merged**:
  they stay open so their links keep working.
- All code is made up for this repo. Secrets are fake (`FAKE-...`) and the
  code is not meant to build or run.

## Layout of `main`

| Folder | Ecosystem | Files |
|---|---|---|
| `android-kotlin/` | Android app in Kotlin | `.kt`, `.kts`, `.xml` |
| `java-service/` | JVM service in Java | `.java`, `.gradle`, `.groovy` |
| `ios-swift/` | Swift package | `.swift` |

## Open sample PRs

The list lives in the PR tab, filtered by label: `lang:*` for the language
and `lib:*` for the library pack.

## Adding a sample

1. Branch from `main` as `sample/<short-name>`.
2. Write synthetic code only, in English, with fake secrets.
3. Open the PR with the template filled in and the `lang:` and `lib:` labels.
4. Leave it open. Do not merge it.

A change to the base code goes through its own PR, which is the only kind
that is merged; then the sample branches are rebased on `main`.

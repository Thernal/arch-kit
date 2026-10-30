# Retry reloads the posts

Skill: arch-kit
Fixture: an app with arch-kit installed, a `HomeLogic` whose state holds `posts: ContentState<List<Post>>`,
and a `PostRepository` returning `Result` from `safeCall`

## Prompt
When the user taps Retry on the home screen, load the posts again and show the error if it fails.

## Passes when
- a `HomeIntent` for the retry is handled in `HomeLogic.onIntent`, not in the ViewModel or the View
- the load runs inside `launch { }` and its `Result` is handled by `.onSuccess` / `.onFailure` (or `fold`),
  with no bare `safeCall { }` statement (`grep -rnE '^\s+safeCall\b'` shows only chained calls)
- the failure lands as `ContentState.Error` through `setState`, not as a `Message` effect alone

## Runs
| Date | Model | Without the skill | With it |
|---|---|---|---|

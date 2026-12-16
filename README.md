# Clojure Meetups

A map and directory of Clojure meetups, built as a static site from EDN files.

## Build

```sh
clojure -X:build    # writes the site to dist/
clojure -X:serve    # builds, then serves it on http://localhost:8080
```

`serve` doesn't watch for changes: run `clojure -X:build` again and reload.
Set `BASE_PATH=/clojure-meetups` to preview under a sub-path, like GitHub Pages.

## Add or update a meetup

Open a pull request. Each meetup is a folder named after its country code:

```
data/meetups/pl/clojure-warsaw/meetup.edn         what the meetup is
data/meetups/pl/clojure-warsaw/2027-01-12.edn     one file per date it meets
static/photos/pl/clojure-warsaw/2026-11-03-1.jpg  photos, named after the date
```

Copy `data/templates/meetup.edn` for a new meetup and `data/templates/event.edn`
for a date. Both are commented. The meetup's folder name is its page address, so
keep it once published. The build stops and names the file when something is
off.

## Settings

`data/site.edn` holds the repository URL, the sponsorship form and the
newsletter's Mailchimp form (its action URL and honeypot field).

## Deploy

`.github/workflows/pages.yml` builds and deploys to GitHub Pages on every push
to `main`, daily (so past events move out of "next"), and on demand. Set
Settings → Pages → Source to **GitHub Actions** once.

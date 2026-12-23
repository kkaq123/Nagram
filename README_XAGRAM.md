# XAgram

XAgram is a personal, unofficial build based on Nagram (GPLv3), customized for
the repository owner. It is not affiliated with or endorsed by Telegram or
the Nagram project. Original copyright and license notices remain intact.

## Build secrets

In this repository, open Settings -> Secrets and variables -> Actions and add:

- `TELEGRAM_APP_ID`: the owner's own Telegram API ID
- `TELEGRAM_APP_HASH`: the owner's own Telegram API hash

Never commit these values or paste them into chat. The XAgram workflow reads
them only as environment variables during the cloud build.

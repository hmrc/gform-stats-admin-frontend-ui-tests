# gform-stats-admin-frontend-ui-tests

gForm Stats UI journey tests.

## Pre-requisites

### Services

Start Mongo Docker container as follows:

```bash
docker run --rm -d -p 27017:27017 --name mongo percona/percona-server-mongodb:7.0
```

> **Note:** A service manager (`sm2`) profile `GFORM_STATS_ALL` does not yet exist. Start the required services individually:

| Service | Port | sm2 profile name |
|---------|------|-----------------|
| `gform-stats` | 8857 | `GFORM_STATS` |
| `gform-stats-admin-frontend` | 9610 | `GFORM_STATS_ADMIN_FRONTEND` |
| `auth` | 8500 | `AUTH` |
| `internal-auth` | 8470 | `INTERNAL_AUTH` |
| `stride-auth` | — | `STRIDE_AUTH` |
| `stride-auth-frontend` | 9041 | `STRIDE_AUTH_FRONTEND` |
| `stride-idp-stub` | 9043 | `STRIDE_IDP_STUB` |

### Stride role

The Stride tests enter the role **`gform-stats-user`** in the stride-idp-stub login form. This must match the value configured in `stride.roles.user` in `gform-stats-admin-frontend`'s `application.conf`.

## Tests

Run tests as follows:

* Argument `<browser>` must be `chrome`, `edge`, or `firefox`.
* Argument `<environment>` must be `local`, `qa` or `staging`.
* Argument `HEADLESS` must be `true` or `false`.

See scripts:
```bash
./run_local.sh
#or
./run_qa.sh
```

## Scalafmt

Check all project files are formatted as expected as follows:

```bash
sbt scalafmtCheckAll scalafmtCheck
```

Format `*.sbt` and `project/*.scala` files as follows:

```bash
sbt scalafmtSbt
```

Format all project files as follows:

```bash
sbt scalafmtAll
```

## License

This code is open source software licensed under the [Apache 2.0 License]("http://www.apache.org/licenses/LICENSE-2.0.html").

**This is the template README. Please update this with project specific content.**

# gform-stats-admin-frontend-ui-tests

gForm Stats UI journey tests.

## Pre-requisites

### Services

Start Mongo Docker container as follows:

```bash
docker run --rm -d -p 27017:27017 --name mongo percona/percona-server-mongodb:7.0
```

Start `GFORM_STATS_ALL` services as follows:

```bash
sm2 --start GFORM_STATS_ALL
```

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

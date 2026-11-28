# BridgeLabz Servlet Web App

## Build and deploy

Use JDK 17 or newer and [Apache Tomcat 10.1](https://tomcat.apache.org/tomcat-10.1-doc/). The app uses Jakarta Servlet 6.0 and JSP. Run these commands from `servlet-webapp`:

| Windows PowerShell | macOS/Linux |
| --- | --- |
| `.\mvnw.cmd verify` | `./mvnw verify` |

Copy `target/servlet-webapp.war` into Tomcat's `webapps` directory. Start Tomcat with `bin\catalina.bat run` on Windows or `bin/catalina.sh run` on macOS/Linux, from Tomcat's directory. Open <http://localhost:8080/servlet-webapp/>. Use the port configured in Tomcat if it differs from 8080.

| Path | Exercise |
| --- | --- |
| `/FirstServlet` | Render a greeting directly from a servlet |
| `/login.html` | Open the login form. It submits to `/LoginServlet` |
| `/register` | Create a user and return to the login screen |

The demo account is **Narayan** with password `BridgeLabz1!`. This password satisfies the final exercise's validation rules. Names must start with an uppercase letter and contain at least three characters. Passwords must contain at least eight characters, an uppercase letter, a digit, and exactly one punctuation mark or symbol. New accounts are kept in memory and reset when Tomcat restarts or redeploys the WAR.

## Run the Java HTTP server example

After building, run the standalone JDK server from the same directory:

```sh
java -cp target/classes com.bridgelabz.servlets.demo.SimpleHttpServer
```

The server listens on `127.0.0.1:9000`. You can pass a different port as the last argument. Use `curl.exe` on Windows PowerShell.

```sh
curl http://127.0.0.1:9000/
curl -H 'X-Demo: BridgeLabz' http://127.0.0.1:9000/echoHeader
curl 'http://127.0.0.1:9000/echoGet?name=Mark+Taylor'
curl --data-urlencode 'name=Mark Taylor' http://127.0.0.1:9000/echoPost
```

## Try the nginx example

With nginx installed and the Java demo running on port 9000, start nginx from the project directory. The Maven build creates the `target` directory used by the configuration.

```sh
nginx -e stderr -p "$PWD/" -c examples/nginx/nginx.conf
```

In Windows PowerShell, run `nginx.exe -e stderr -p ($PWD.Path.Replace('\', '/') + '/') -c examples/nginx/nginx.conf` instead.

Open <http://127.0.0.1:8081/> for the static page and <http://127.0.0.1:8081/http-demo/> for the proxied Java response. To stop the demo, repeat your startup command with `-s stop` appended.

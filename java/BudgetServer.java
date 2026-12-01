import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;

/** Tiny dependency-free server for the PennyPath static project. */
public class BudgetServer {
  private static Path root;
  public static void main(String[] args) throws Exception {
    root = Paths.get(args.length > 0 ? args[0] : ".").toAbsolutePath().normalize();
    HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
    server.createContext("/", BudgetServer::serveFile);
    server.setExecutor(null); server.start();
    System.out.println("PennyPath running at http://localhost:8080");
  }
  static void serveFile(HttpExchange x) throws IOException {
    String path = x.getRequestURI().getPath(); if (path.equals("/")) path = "/index.html";
    Path file = root.resolve(path.substring(1)).normalize();
    if (!file.startsWith(root) || !Files.isRegularFile(file)) { send(x, 404, "Not found", "text/plain"); return; }
    String type = path.endsWith(".css") ? "text/css" : path.endsWith(".js") ? "application/javascript" : "text/html";
    byte[] data = Files.readAllBytes(file); x.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
    x.sendResponseHeaders(200, data.length); try (OutputStream out = x.getResponseBody()) { out.write(data); }
  }
  static void send(HttpExchange x, int status, String body, String type) throws IOException { byte[] b=body.getBytes(); x.getResponseHeaders().set("Content-Type",type); x.sendResponseHeaders(status,b.length); try(OutputStream o=x.getResponseBody()){o.write(b);} }
}

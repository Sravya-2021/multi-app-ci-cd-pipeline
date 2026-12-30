const http = require("http");

const PORT = 3000;

const server = http.createServer((req, res) => {

    if (req.url === "/") {

        res.writeHead(200, {
            "Content-Type": "text/plain"
        });

        res.end("Hello World! Node.js application is running on AWS EC2!");

    } else if (req.url === "/welcome") {

        res.writeHead(200, {
            "Content-Type": "text/plain"
        });

        res.end("Welcome to the Node.js application!");

    } else {

        res.writeHead(404, {
            "Content-Type": "text/plain"
        });

        res.end("Page not found");

    }

});

server.listen(PORT, "0.0.0.0", () => {
    console.log(`Node.js application running on port ${PORT}`);
});

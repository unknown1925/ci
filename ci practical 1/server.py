from xmlrpc.server import SimpleXMLRPCServer
import math

# The function that will be executed remotely
def calculate_factorial(n):
    print(f"Received request from client to calculate factorial for: {n}")
    if n < 0:
        return "Error: Factorial of a negative number is undefined."
    return math.factorial(n)

# Set up the server on localhost, port 8000
server = SimpleXMLRPCServer(("localhost", 8000))
print("RPC Server is listening on port 8000...")

# Register the function so clients can call it
server.register_function(calculate_factorial, "calculate_factorial")

# Keep the server running
server.serve_forever()

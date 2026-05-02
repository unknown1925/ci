import xmlrpc.client

# Connect to the RPC server
proxy = xmlrpc.client.ServerProxy("http://localhost:8000/")

try:
    num = int(input("Enter an integer to calculate its factorial: "))
    
    # Call the remote procedure just like a local function
    result = proxy.calculate_factorial(num)
    
    print(f"The factorial of {num} is: {result}")
except Exception as e:
    print(f"Connection failed or error occurred: {e}")

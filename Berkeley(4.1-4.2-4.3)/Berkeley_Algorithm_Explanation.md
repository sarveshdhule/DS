```text id="u7bq2m"
========================================
4.2 BERKELEY CLOCK SYNCHRONIZATION
USING PYTHON SOCKET PROGRAMMING
========================================

PROBLEM STATEMENT
========================================

Implement clock synchronization using
Berkeley Algorithm with time daemon server
using two physical machines.

========================================
DOES THE CODE MATCH THE PROBLEM STATEMENT?
========================================

YES, the code matches the problem statement.

The code performs:

1. Time daemon server creation
2. Multiple client connections
3. Clock synchronization
4. Average time calculation
5. Time adjustment using Berkeley Algorithm
6. Distributed communication using sockets

========================================
SMALL NOTE
========================================

The program is usually tested on same machine
using localhost or same system.

But it also supports:

1. Two physical machines
2. Network communication
3. Distributed synchronization

So the problem statement is satisfied.

========================================
WHAT IS BERKELEY ALGORITHM?
========================================

Berkeley Algorithm is used for:

Clock Synchronization in distributed systems.

Goal:

Make all system clocks approximately equal.

========================================
IMPORTANT CONCEPT
========================================

In distributed systems:

Different machines may have:

1. Different clocks
2. Different timings
3. Clock drift

Berkeley Algorithm synchronizes all clocks.

========================================
MAIN IDEA
========================================

1. Server acts as Time Daemon
2. Clients send local times
3. Server calculates average time
4. Server sends adjustment values
5. Clients adjust clocks

========================================
ARCHITECTURE
========================================

Client 1 ----\
Client 2 ----- > Server (Time Daemon)
Client 3 ----/

========================================
WHAT IS TIME DAEMON?
========================================

Time Daemon means:

Central server responsible for:

1. Collecting clock times
2. Calculating average
3. Synchronizing all clocks

========================================
SERVER CODE EXPLANATION
========================================

----------------------------------------
STEP 1 : IMPORT LIBRARIES
----------------------------------------

import socket, time
from datetime import datetime

Used for:

1. Socket communication
2. Time operations
3. Date formatting

========================================
STEP 2 : HOST AND PORT
========================================

HOST, PORT = '', 9999

HOST = ''

Means:
Accept connections from any machine.

PORT = 9999

Communication port number.

========================================
STEP 3 : CREATE SOCKET
========================================

s = socket.socket()

Creates server socket.

========================================
STEP 4 : BIND SOCKET
========================================

s.bind((HOST, PORT))

Attaches socket to:

Port 9999

========================================
STEP 5 : LISTEN FOR CLIENTS
========================================

s.listen(10)

Server waits for client connections.

10 means:
Maximum pending connections.

========================================
STEP 6 : NUMBER OF CLIENTS
========================================

num = int(input("Enter number of clients: "))

User enters number of clients.

Example:

2

========================================
STEP 7 : ACCEPT CLIENTS
========================================

clients = [s.accept()[0] for _ in range(num)]

Server accepts all client connections.

Stores client sockets in list.

========================================
STEP 8 : INFINITE LOOP
========================================

while True:

Server continuously synchronizes clocks.

This acts as:

Time Daemon

========================================
STEP 9 : CREATE TIME LIST
========================================

times = []

Stores client times.

========================================
STEP 10 : RECEIVE CLIENT TIMES
========================================

for c in clients:
    times.append(float(c.recv(1024).decode()))

Each client sends local time.

Server stores all times.

========================================
STEP 11 : SERVER TIME
========================================

server_time = time.time()

Gets current server clock time.

========================================
STEP 12 : CALCULATE AVERAGE TIME
========================================

avg = (sum(times) + server_time) / (len(times) + 1)

This is Berkeley synchronization logic.

----------------------------------------
FORMULA
----------------------------------------

Average Time =
(All Client Times + Server Time)
/
(Total Clocks)

========================================
EXAMPLE
========================================

Client 1 = 100 sec
Client 2 = 110 sec
Server = 120 sec

Average:

(100 + 110 + 120) / 3

= 110 sec

========================================
STEP 13 : DISPLAY CLIENT TIMES
========================================

for i, t in enumerate(times):

Prints all client times.

========================================
STEP 14 : DISPLAY SERVER TIME
========================================

print("Server Time:", ...)

Displays server clock.

========================================
STEP 15 : DISPLAY AVERAGE TIME
========================================

print("Average Time:", ...)

Displays synchronized average time.

========================================
STEP 16 : SEND ADJUSTMENT VALUES
========================================

c.send(str(avg - times[i]).encode())

Server sends:

Difference between average and client time.

----------------------------------------
EXAMPLE
----------------------------------------

Average = 110

Client Time = 100

Adjustment:

110 - 100

= +10 sec

========================================
CLIENT CODE EXPLANATION
========================================

----------------------------------------
STEP 1 : IMPORT LIBRARIES
----------------------------------------

import socket, time, random
from datetime import datetime

Used for:

1. Socket communication
2. Time operations
3. Random clock drift simulation

========================================
STEP 2 : TAKE SERVER IP
========================================

HOST = input("Enter server IP: ")

User enters server machine IP.

Example:

192.168.1.10

========================================
STEP 3 : CREATE SOCKET
========================================

c = socket.socket()

Creates client socket.

========================================
STEP 4 : CONNECT TO SERVER
========================================

c.connect((HOST, PORT))

Client connects to server.

========================================
STEP 5 : INFINITE LOOP
========================================

while True:

Client continuously synchronizes clock.

========================================
STEP 6 : GENERATE LOCAL TIME
========================================

local = time.time() + random.uniform(-5, 5)

Creates simulated clock drift.

----------------------------------------
WHY RANDOM?
----------------------------------------

If all programs run on same machine:

All clocks become same.

So random difference simulates:

Different machine clocks.

========================================
STEP 7 : SEND LOCAL TIME
========================================

c.send(str(local).encode())

Client sends local clock time.

========================================
STEP 8 : RECEIVE ADJUSTMENT
========================================

diff = float(c.recv(1024).decode())

Receives adjustment value from server.

========================================
STEP 9 : ADJUST CLOCK
========================================

new = local + diff

Synchronizes client clock.

========================================
EXAMPLE
========================================

Local Time = 100

Adjustment = +10

New Time:

100 + 10

= 110

========================================
STEP 10 : DISPLAY LOCAL TIME
========================================

print("Local Time:", ...)

Displays original client time.

========================================
STEP 11 : DISPLAY ADJUSTED TIME
========================================

print("Adjusted Time:", ...)

Displays synchronized time.

========================================
STEP 12 : WAIT
========================================

time.sleep(5)

Program waits 5 seconds before next sync.

========================================
DRY RUN
========================================

CLIENT TIMES
----------------------------------------

Client 1 = 100
Client 2 = 110

Server = 120

========================================
AVERAGE CALCULATION
========================================

(100 + 110 + 120) / 3

= 110

========================================
ADJUSTMENTS
========================================

Client 1:

110 - 100

= +10

----------------------------------------

Client 2:

110 - 110

= 0

----------------------------------------

Server:

110 - 120

= -10

========================================
FINAL SYNCHRONIZED TIME
========================================

All clocks become approximately:

110

========================================
HOW THIS WORKS ON TWO MACHINES
========================================

Machine 1:
Runs Server

Machine 2:
Runs Client

Communication occurs using:

1. IP Address
2. Socket Programming
3. TCP Connection

========================================
IMPORTANT NOTES
========================================

1. Server must start before clients

----------------------------------------

2. Both systems must be on same network

----------------------------------------

3. Same port number must be used

Example:

9999

----------------------------------------

4. Firewall should allow connections

----------------------------------------

5. Berkeley Algorithm uses average time
for synchronization

========================================
```

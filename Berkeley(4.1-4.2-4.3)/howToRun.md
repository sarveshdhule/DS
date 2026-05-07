```text id="akq2mz"
========================================
BERKELEY ALGORITHM PROGRAM
RUNNING STEPS
========================================

========================================
PART 1 : RUNNING ON SAME MACHINE
========================================

----------------------------------------
STEP 1 : CREATE SERVER FILE
----------------------------------------

Create file:

server.py

Paste server code inside it.

----------------------------------------
STEP 2 : CREATE CLIENT FILE
----------------------------------------

Create file:

client.py

Paste client code inside it.

----------------------------------------
STEP 3 : OPEN TERMINAL IN FOLDER
----------------------------------------

Go to folder where files are saved.

Example:

cd ~/berkeley

----------------------------------------
STEP 4 : RUN SERVER
----------------------------------------

Run:

python3 server.py

OR

python server.py

----------------------------------------
SERVER OUTPUT
----------------------------------------

Enter number of clients:

Enter:

2

Example:

Enter number of clients: 2

Server now waits for clients.

----------------------------------------
STEP 5 : RUN CLIENT 1
----------------------------------------

Open NEW terminal.

Run:

python3 client.py

OR

python client.py

----------------------------------------
CLIENT INPUT
----------------------------------------

Enter server IP:

Type:

localhost

OR

127.0.0.1

----------------------------------------
STEP 6 : RUN CLIENT 2
----------------------------------------

Open another NEW terminal.

Run:

python3 client.py

OR

python client.py

Again enter:

localhost

----------------------------------------
EXPECTED OUTPUT
----------------------------------------

CLIENT OUTPUT:

Local Time: 18:30:10
Adjusted Time: 18:30:12

----------------------------------------

SERVER OUTPUT:

Client 1 Time: 18:30:10
Client 2 Time: 18:30:14

Server Time: 18:30:12

Average Time: 18:30:12

========================================
PART 2 : RUNNING ON TWO PHYSICAL MACHINES
========================================

========================================
REQUIREMENTS
========================================

1. Both machines connected to same network

2. Python installed on both systems

3. Firewall should allow connections

4. Same server.py and client.py files available

========================================
STEP 1 : CHECK SERVER IP ADDRESS
========================================

Run on SERVER machine:

Windows:

ipconfig

Linux:

hostname -I

----------------------------------------
EXAMPLE
----------------------------------------

192.168.1.10

========================================
STEP 2 : RUN SERVER ON MACHINE 1
========================================

Run:

python3 server.py

OR

python server.py

----------------------------------------
ENTER NUMBER OF CLIENTS
----------------------------------------

Example:

2

========================================
STEP 3 : RUN CLIENT ON MACHINE 2
========================================

Run:

python3 client.py

OR

python client.py

----------------------------------------
ENTER SERVER IP
----------------------------------------

Example:

192.168.1.10

========================================
WHAT HAPPENS INTERNALLY
========================================

1. Client connects to server
2. Client sends local time
3. Server collects all times
4. Server calculates average
5. Server sends adjustment value
6. Client adjusts clock

========================================
COMMON ERRORS
========================================

1. Connection Refused

Reason:
Server not running

----------------------------------------

2. Address already in use

Reason:
Port already occupied

Fix:
Change port number

----------------------------------------

3. Timed out

Reason:
Firewall or wrong IP

----------------------------------------

4. Module not found

Reason:
Python not installed

========================================
IMPORTANT NOTES
========================================

1. Run server before clients

2. Same port number must be used

Example:

9999

3. Same network required for physical machines

4. Random values simulate clock drift

5. Berkeley Algorithm uses average time
for synchronization

========================================
```

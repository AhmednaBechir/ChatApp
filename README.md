
To compile and run the project you need at least a java version 17


// to compile both client and server side files *
make compile-all



// you must launch the registery before launching the server
// launch the registery
make run-registry

// you must launch the server before launching any clients
//launch the server
make run-server

// in a different terminal 

// launch the client with an exemple name "Ahmedna"
make run-client NAME=Ahmedna

//if you launch the client without a name, it will be given the name "anonymous"
make run-client

// to run more then one client at a time you must run the client launch command in a new terminal each time


// to leave a chat you must type the message : "quit" or "exit" or "leave"



// * : there are targets to compile only the client or only the server depending on your needs
// to compile only client side files
make compile-client
// to compile only client side files
make compile-server
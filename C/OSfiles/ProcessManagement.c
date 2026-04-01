#include <stdio.h>
#include <sys/types.h>
#include <unistd.h>
int main() {
pid_t child_pid;
// Fork a child process
child_pid = fork();
if (child_pid == -1) {
// Fork failed
perror("fork");
return 1;
} else if (child_pid == 0) {
// Child process
printf("Child process: PID = %d\n", getpid());
printf("Child process: Parent PID = %d\n", getppid());
printf("Child process: Hello, I am the child!\n");
} else {
// Parent process
printf("Parent process: PID = %d\n", getpid());
printf("Parent process: Child PID = %d\n", child_pid);
printf("Parent process: Hello, I am the parent!\n");
}
// Code executed by both parent and child processes
printf("PID %d: Exiting...\n", getpid());
return 0;
}
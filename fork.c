#include <stdio.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>

int main() {
    pid_t child_pid;

    child_pid = fork();

    if (child_pid == -1) {
        perror("fork");
        return 1;  // Exit the program with an error code
    } else if (child_pid == 0) {
        printf("Child process: PID = %d, PPID = %d\n", getpid(), getppid());
    } else {
        printf("Parent process: PID = %d, Child PID = %d\n", getpid(), child_pid);
        // Wait for the child process to complete
        wait(NULL);
    }

    return 0;
}

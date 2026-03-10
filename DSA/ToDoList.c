#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct Node {
    int id;
    char description[100];
    int priority;
    int completed; // 0 for pending, 1 for complete
    struct Node* next;
} Node;

Node* head = NULL;
int current_id = 1;

// Function to create a new node (task)
Node* createNode(char* desc, int priority) {
    Node* new_node = (Node*)malloc(sizeof(Node));
    new_node->id = current_id++;
    strncpy(new_node->description, desc, 100);
    new_node->priority = priority;
    new_node->completed = 0;
    new_node->next = NULL;
    return new_node;
}

// Add node in priority order
void addTask(char* desc, int priority) {
    Node* new_node = createNode(desc, priority);

    if (head == NULL || head->priority > priority) {
        new_node->next = head;
        head = new_node;
    } else {
        Node* current = head;
        while (current->next != NULL && current->next->priority <= priority) {
            current = current->next;
        }
        new_node->next = current->next;
        current->next = new_node;
    }
    printf("Task added successfully! ID: %d\n", new_node->id);
}

// Mark task complete
void markComplete(int id) {
    Node* current = head;
    while (current != NULL) {
        if (current->id == id) {
            current->completed = 1;
            printf("Task ID %d marked as complete.\n", id);
            return;
        }
        current = current->next;
    }
    printf("Task ID %d not found.\n", id);
}

// Delete task
void deleteTask(int id) {
    Node* current = head;
    Node* prev = NULL;
    while (current != NULL) {
        if (current->id == id) {
            if (prev == NULL) {
                head = current->next;
            } else {
                prev->next = current->next;
            }
            free(current);
            printf("Task ID %d deleted successfully.\n", id);
            return;
        }
        prev = current;
        current = current->next;
    }
    printf("Task ID %d not found.\n", id);
}

// View pending tasks
void viewPending() {
    Node* current = head;
    printf("Pending Tasks:\n");
    int found = 0;
    while (current != NULL) {
        if (current->completed == 0) {
            printf("ID: %d, Description: %s, Priority: %d\n", current->id, current->description, current->priority);
            found = 1;
        }
        current = current->next;
    }
    if (!found) printf("No pending tasks.\n");
}

// View all tasks
void viewAll() {
    Node* current = head;
    printf("All Tasks:\n");
    if (!current) {
        printf("No tasks found.\n");
        return;
    }
    while (current != NULL) {
        printf("ID: %d, Description: %s, Priority: %d, Status: %s\n", current->id, current->description, current->priority, current->completed ? "Complete" : "Pending");
        current = current->next;
    }
}

// Main menu
void menu() {
    int choice;
    char desc[100];
    int priority, id;

    do {
        printf("\n--- Task Manager Menu ---\n");
        printf("1. Add Task\n");
        printf("2. Mark Task Complete\n");
        printf("3. Delete Task\n");
        printf("4. View Pending Tasks\n");
        printf("5. View All Tasks\n");
        printf("6. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &choice);
        getchar(); // consume newline

        switch(choice) {
            case 1:
                printf("Enter task description: ");
                fgets(desc, 100, stdin);
                desc[strcspn(desc, "\n")] = 0;  // remove newline
                printf("Enter priority (lower number = higher priority): ");
                scanf("%d", &priority);
                getchar();
                addTask(desc, priority);
                break;
            case 2:
                printf("Enter task ID to mark complete: ");
                scanf("%d", &id);
                getchar();
                markComplete(id);
                break;
            case 3:
                printf("Enter task ID to delete: ");
                scanf("%d", &id);
                getchar();
                deleteTask(id);
                break;
            case 4:
                viewPending();
                break;
            case 5:
                viewAll();
                break;
            case 6:
                printf("Exiting...\n");
                break;
            default:
                printf("Invalid choice. Try again.\n");
        }
    } while (choice != 6);
}

int main() {
    printf("Welcome to Task Manager!\n");
    menu();
    return 0;
}

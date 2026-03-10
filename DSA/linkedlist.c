#include <stdio.h>
#include <stdlib.h>
struct node
{
int data;
struct node *next;
};
struct node *head;
void createList()
{
struct node *new, *temp;
int choice;
do
{
new = (struct node *) malloc (sizeof(struct node));
printf("Enter value: ");
scanf("%d", &new->data);
new->next = NULL;
if (head == NULL)
{
head = temp = new;
}
else
{
temp->next = new;
temp = temp->next;
}
printf("You want to add one more node? (press 1): ");
scanf("%d", &choice);
}
while (choice == 1);
}
int main(){
    head = NULL;
    createList();
    return 0;
}
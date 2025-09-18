#include <stdio.h>
#include <string.h>

union Student {
    char name[50];
    long long mobile;
    int birthYear;
    float fees;
    int marks;
};

int main() {
    union Student student[100];
    char names[100][50]; // to store names separately
    int birthYear[100];
    float fees[100];
    int marks[100];
    int n;

    printf("Enter number of students: ");
    scanf("%d", &n);

    // Input details
    for (int i = 0; i < n; i++) {
        printf("\nEnter details for student %d\n", i + 1);

        printf("Name: ");
        scanf(" %[^\n]", student[i].name);
        strcpy(names[i], student[i].name); // store name separately

        printf("Mobile number: ");
        scanf("%lld", &student[i].mobile); // we don't need to store it separately

        printf("Year of birth: ");
        scanf("%d", &student[i].birthYear);
        birthYear[i] = student[i].birthYear;

        printf("Fees deposited: ");
        scanf("%f", &student[i].fees);
        fees[i] = student[i].fees;

        printf("Marks in Class 12: ");
        scanf("%d", &student[i].marks);
        marks[i] = student[i].marks;
    }

    // Display only required students
    printf("\nStudents who deposited fees < 5000 and born after 2005:\n");
    for (int i = 0; i < n; i++) {
        if (fees[i] < 5000 && birthYear[i] > 2005) {
            printf("Name: %s, Class 12 Marks: %d\n", names[i], marks[i]);
        }
    }

    return 0;
}
2
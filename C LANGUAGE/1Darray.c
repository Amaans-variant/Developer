#include <stdio.h>

int main() {
    int year;
    
    printf("Enter a year: ");
    scanf("%d", &year);
    
    // Check leap year using nested conditional operator
    (year % 4 == 0) ? // Here the reminder is considered.
        
        ((year % 100 == 0) ? 
            ((year % 400 == 0) ? 
                printf("%d is a leap year.\n", year) : 
                printf("%d is not a leap year.\n", year)
            ) : 
            printf("%d is a leap year.\n", year)
        ) : 
        printf("%d is not a leap year.\n", year);

    return 0;
}

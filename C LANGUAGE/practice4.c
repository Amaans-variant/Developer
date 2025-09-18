#include <stdio.h>
#include <stdlib.h>

int main() {
    int *arr, n, i, sum = 0;

    // Ask user how many numbers to input
    printf("Enter the number of elements: ");
    scanf("%d", &n);

    // Allocate memory using malloc
    arr = (int *)malloc(n * sizeof(int));

    // Check if memory allocation was successful
    if (arr == NULL) {
        printf("Memory allocation failed!\n");
        return 1;
    }

    // Input numbers from user
    printf("Enter %d numbers:\n", n);
    for (i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
        sum += arr[i];
    }

    // Print the sum
    printf("Sum of the numbers = %d\n", sum);

    // Free the allocated memory
    free(arr);

    return 0;
}


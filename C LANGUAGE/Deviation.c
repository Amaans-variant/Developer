/*#include<stdio.h>
int main(){
    float a[10]={12,13,15,17,20,12,18,18,13,19};
    float i,deviation,sum;
    for(i=0;i<=10;i++){
        sum +=a[i];
    }
    printf("%f is the average of 10 students",sum);

    for(i=0;i<=10;i++){
       
    }
}*/
#include <stdio.h>
#include <math.h>

int main() {
    int n, i;
    float data[100], mean = 0.0, sum = 0.0, deviation = 0.0;

    printf("Enter the number of elements: ");
    scanf("%d", &n);

    
    printf("Enter %d elements:\n", n);
    for (i = 0; i < n; i++) {
        scanf("%f", &data[i]);
        sum += data[i];
    }
    mean = sum / n;

    // Calculate deviation
    for (i = 0; i < n; i++) {
        deviation += pow(data[i] - mean, 2);
    }

    deviation = sqrt(deviation / n);

    printf("\nMean = %.2f", mean);
    printf("\nStandard Deviation = %.2f\n", deviation);

    return 0;
}
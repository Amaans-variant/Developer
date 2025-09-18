#include<stdio.h>
#define AREA(x) (3.14*x*x)
int main(){
    float r1,r2,a;
    printf("Enter the radius: ");
    scanf("%f",&r1);
    a=AREA(r1);
    printf("Area is %f",a);
    printf("Enter the 2nd radius: ");
    scanf("%f",&r2);
    a=AREA(r1);
    printf("Area is %f",a);
    
    return 0;
}
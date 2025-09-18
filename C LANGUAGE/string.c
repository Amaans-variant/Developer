#include<stdio.h>
int main(){
    char str[50];int i;
    printf("Enter the String:");
    scanf("%s",str);
   // gets(str);
   i = 0;
   while(str[i]!='\0'){
       i++;
    }
   //for(int i=0;i!='\0';i++)
        printf("The length of the String is: %d",i);
   
    return 0;
}
#include<stdio.h>
int main(){
    int a[10][10],b[10][10],c[10][10],r1,c1,r2,c2,i,j,k;
    printf("Enter the Dimension of the Matrix: ");
    scanf("%d%d",&r1,&c1);
    printf("Enter the Dimension of the Matrix: ");
    scanf("%d%d",&r2,&c2);
    printf("Enter the Elements of First Matrix:\n");
    for(i=0;i<r1;i++){
        for(j=0;j<c1;j++){
            scanf("%d",&a[i][j]);
        }
    }
    printf("Enter the Elements of Second Matrix: \n");
    for(i=0;i<r2;i++){
        for(j=0;j<c2;j++){
            scanf("%d",&b[i][j]);
        }
    }
    printf("The Elements of First Matrix is \n");
     for(i=0;i<r1;i++){
        for(j=0;j<c1;j++){
            printf("%d\t",a[i][j]);
        }
        printf("\n");
    }
    printf("Enter the Elements of Second Matrix is \n");
    for(i=0;i<r2;i++){
        for(j=0;j<c2;j++){
            printf("%d\t",b[i][j]);
        }
        printf("\n");
    }
    for(i=0;i<r1;i++){
        for(j=0;j<c2;j++){
            c[i][j]=0;
            for(k=0;k<c1;k++){
                c[i][j]=c[i][j]+a[i][k]*b[k][j];
            }
        }
    }
    printf("The Multiplied Matrix is \n");
    for(i=0;i<r1;i++){
        for(j=0;j<c2;j++){
            printf("%d\t",c[i][j]);
        }
        printf("\n");
    }



    return 0;
}
#include<stdio.h>
void main(){
    int mat1[10][10],mat2[10][10],mat3[10][10],m,n,i,j;
    printf("Enter the Dimension of the Matrix: ");
    scanf("%d%d",&m,&n);
    printf("Enter the Elements of 1st Matrix:");
    for(i=0;i<m;i++){
        for (j=0;j<n;j++){
            scanf("%d",&mat1[i][j]);
        }
    }
     printf("Enter the Elements of 2nd Matrix:");
    for(i=0;i<m;i++){
        for (j=0;j<n;j++){
            scanf("%d",&mat2[i][j]);
        }
    }
    for(i=0;i<m;i++){
        for(j=0;j<n;j++){
            mat3[i][j]=mat1[i][j]-mat2[i][j];
        }
    }
    printf("The Subtracted Matrix frome 1 to 2 is:\n");
    for(i=0;i<m;i++){
        for (j=0;j<n;j++){
            printf("\t%d",mat3[i][j]);
        }
        printf("\n");
    }
}
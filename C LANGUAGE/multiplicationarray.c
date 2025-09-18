#include<stdio.h>
void main(){
    int mat1[10][10],mat2[10][10],mat3[10][10],r1,r2,c1,c2,i,j,k;
    printf("Enter the Dimension of 1st Matrix: ");
    scanf("%d%d",&r1,&c1);
    printf("Enter the Dimension of 2nd Matrix: ");
    scanf("%d%d",&r2,&c2);
    printf("Enter the Elements of 1st Matrix:");
    for(i=0;i<r1;i++){
        for (j=0;j<c1;j++){
            scanf("%d",&mat1[i][j]);
        }
    }
     printf("Enter the Elements of 2nd Matrix:");
    for(i=0;i<r2;i++){
        for (j=0;j<c2;j++){
            scanf("%d",&mat2[i][j]);
        }
    }
    for(i=0;i<r1;i++){
        for(j=0;j<c2;j++){
            mat3[i][j]=0;
            for(k=0;k<c1;k++){
            mat3[i][j]=mat3[i][j] + mat1[i][k]*mat2[k][j];
            }
        }
    }
    printf("The Subtracted Matrix frome 1 to 2 is:\n");
    for(i=0;i<r1;i++){
        for (j=0;j<c2;j++){
            printf("\t%d",mat3[i][j]);
        }
        printf("\n");
    }
}
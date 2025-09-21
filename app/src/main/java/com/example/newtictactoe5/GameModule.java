package com.example.newtictactoe5;

import android.widget.Toast;

public class GameModule {
    //public static int xwin=0;
    //public static int owin=1;

    public int isWin(Cell [][] arr)
    {
        for (int i=0;i<2;i++)
        {
            for (int j=0;j<5;j++)
            {
                if(arr[i][j].getval() == 0 && arr[i+1][j].getval() ==0 && arr[i+2][j].getval() ==0
                        && arr[i+3][j].getval() ==0){
                    return 0;
            }
                if (arr[j][i].getval() == 0 && arr[j][i+1].getval()==0 && arr[j][i+2].getval()==0
                        && arr[j][i+3].getval()==0){
                    return 0;
                }
                if (arr[i][j].getval() == 1 && arr[i+1][j].getval() ==1 && arr[i+2][j].getval() ==1
                        && arr[i+3][j].getval() ==1)
                {
                    return 1;
                }
                if (arr[j][i].getval() == 1 && arr[j][i+1].getval()==1 && arr[j][i+2].getval()==1
                        && arr[j][i+3].getval()==1){
                    return 1;
                }
            }

        }
        if (arr[0][0].getval()==arr[1][1].getval()&&arr[0][0].getval()==arr[2][2].getval()&&arr[0][0].getval()==arr[3][3].getval()){
            if(arr[0][0].getval()==0) return 0;
            if (arr[0][0].getval()==1) return 1;
        }
        if (arr[1][1].getval()==arr[2][2].getval()&&arr[4][4].getval()==arr[2][2].getval()&&arr[2][2].getval()==arr[3][3].getval()){
            if(arr[1][1].getval()==0) return 0;
            if (arr[1][1].getval()==1) return 1;
        }
        if (arr[0][4].getval()==arr[3][1].getval()&&arr[0][4].getval()==arr[2][2].getval()&&arr[0][4].getval()==arr[1][3].getval()){
            if(arr[2][2].getval()==0) return 0;
            if (arr[2][2].getval()==1) return 1;
        }
        if (arr[4][0].getval()==arr[3][1].getval()&&arr[4][0].getval()==arr[2][2].getval()&&arr[4][0].getval()==arr[1][3].getval()){
            if(arr[2][2].getval()==0) return 0;
            if (arr[2][2].getval()==1) return 1;
        }
        if (arr[1][0].getval()==arr[2][1].getval()&&arr[2][1].getval()==arr[3][2].getval()&&arr[3][2].getval()==arr[4][3].getval()){
            if(arr[1][0].getval()==0) return 0;
            if (arr[1][0].getval()==1) return 1;
        }
        if (arr[1][4].getval()==arr[2][3].getval()&&arr[2][3].getval()==arr[3][2].getval()&&arr[3][2].getval()==arr[4][1].getval()){
            if(arr[1][4].getval()==0) return 0;
            if (arr[1][4].getval()==1) return 1;
        }
        if (arr[0][3].getval()==arr[1][2].getval()&&arr[1][2].getval()==arr[2][1].getval()&&arr[2][1].getval()==arr[3][0].getval()){
            if(arr[0][3].getval()==0) return 0;
            if (arr[0][3].getval()==1) return 1;
        }
        if (arr[0][1].getval()==arr[1][2].getval()&&arr[1][2].getval()==arr[2][3].getval()&&arr[2][3].getval()==arr[3][4].getval()){
            if(arr[0][1].getval()==0) return 0;
            if (arr[0][1].getval()==1) return 1;
        }

        // 0=x win
        // 1=o win
        // 2 = no win
        return 2;
    }

}

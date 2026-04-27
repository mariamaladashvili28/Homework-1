package org.example;

import java.util.concurrent.ForkJoinPool;

public class homework4 {
    public static void main(String[] args) {
        String სიტყვა = "პროგრამული უზრუნველყოფა";
        String ხმოვანი = "აეიოუ";
        int count = 0;

        for(int i = 0; i < სიტყვა.length(); i++){
            for(int j = 0; j < ხმოვანი.length(); j++){
                if(ხმოვანი.charAt(j) == სიტყვა.charAt(i)){
                    count++;
                }
            }
        }
        System.out.println("წინადადება შეიცავს"+" "+count +" " + "ხმოვანს");

    }
}


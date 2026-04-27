package org.example;

public class დავალება5 {
    public static void main(String[] args) {
        String სიტყვა = "ტესტირება";
        int i = 0;
        int count = 0;
        while(i < სიტყვა.length()){
            if (სიტყვა.charAt(i) == 'ა' || სიტყვა.charAt(i) == 'ე' || სიტყვა.charAt(i) == 'ი' || სიტყვა.charAt(i) == 'ო'|| სიტყვა.charAt(i) == 'უ' ) {
                count++;
            }
            i++;

        }
        count = სიტყვა.length() - count;
        System.out.println("სიტყვა შეიცავს " + count + " თანხმოვანს");

    }

}
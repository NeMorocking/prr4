/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_tsvetkovve.Task1;

/**
 *
 * @author Student
 */
public class Task1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   MyThread thread1 = new MyThread ("Поток 1");
   MyThread thread2 = new MyThread ("Поток 2");
   MyThread thread3 = new MyThread ("Поток 3");
   
   thread1. start ();
   thread2. start ();
   thread3. start ();
    }
    
}

class MyThread extends Thread {
    private String name;
    
     public MyThread(String name){
         this.name = name;
     }
     public void run() {
        for (int i = 0; i<5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

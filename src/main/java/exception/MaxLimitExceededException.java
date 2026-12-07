/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exception;

/**
 *
 * @author Huseyin
 */

public class MaxLimitExceededException extends RuntimeException{
    public MaxLimitExceededException(String message){ 
        super(message); 
    }
}

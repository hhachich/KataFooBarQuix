package fr.open.KataFooBarQuix.service;

import org.springframework.stereotype.Service;

@Service
public class TransformationServiceImpl implements TransformationService {
    /**
     * transforme un nombre (compris entre 0 et 100) en une chaîne de caractères
     * @param number
     * @return
     */
    @Override
    public String transform(int number) {
        if(number < 0 || number > 100){
            return "le nombre doit etre compris entre 0 et 100";
        }
        StringBuilder result = new StringBuilder();
        if(number % 3 == 0){
            result.append("FOO");
        }
        if(number % 5 == 0){
            result.append("BAR");
        }

        String numberStr = String.valueOf(number);
        char[] numberArray = numberStr.toCharArray();
        for(char digit : numberArray){
            if(digit == '3'){
                result.append("FOO");
            } else if(digit == '5'){
                result.append("BAR");
            } else if(digit == '7'){
                result.append("QUIX");
            }
        }
        if(result.length() > 0){
            return result.toString();
        }else {
            return numberStr;
        }
    }
}

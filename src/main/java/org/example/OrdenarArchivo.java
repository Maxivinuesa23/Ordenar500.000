package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.io.*;

public class OrdenarArchivo {
    int max = 500000;

    public void ordenar() throws IOException {
        FileReader myReader = new FileReader("numerosDesordenados.txt");
        BufferedReader br = new BufferedReader(myReader);

        ArrayList<Integer> numeros = new ArrayList<>();
        String linea;
            while ((linea = br.readLine()) != null){
            int valorDado = Integer.parseInt(linea);
            numeros.add(valorDado);
        }

            Collections.sort(numeros);

        FileWriter myWriter = new FileWriter("numerosOrdenados.txt");

            for (int k =0; k < max; k++){
            myWriter.write(numeros.get(k) + "\n");
        }

            myWriter.close();
}
}

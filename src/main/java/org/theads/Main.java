package org.theads;

public class Main {
    public static void main(String[] args) {

//        GeneratePDFiText generateiText = new GeneratePDFiText();
//        generateiText.generate();

//        GeneratePDFBox generateBox = new GeneratePDFBox();
//        generateBox.generate();

        GeneratePDFBoxWithTable generateBoxWithTable = new GeneratePDFBoxWithTable();
        generateBoxWithTable.generate();
    }
}
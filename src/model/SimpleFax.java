package model;

public class SimpleFax implements Fax {

    @Override
    public void faxDocument(String content) {
        System.out.println("FX: Enviando documento por fax:\n" + content);
    }
}

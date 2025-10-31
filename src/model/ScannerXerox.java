package model;

public class ScannerXerox implements Scanner, Xerox {

    @Override
    public void scanDocument(String content) {
        System.out.println("SC: Digitalizando documento:\n" + content);
    }

    @Override
    public void xeroxDocument(String content) {
        System.out.println("SC: Realizando cópia (xerox) do documento:\n" + content);
    }
}

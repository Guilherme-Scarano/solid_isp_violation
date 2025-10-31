package view;

import model.*;

public class Main {

    public static void main(String[] args) {
        String content = "Conteúdo para operação de I/O";
        
        //Object device = new SimpleFax();
        //Object device = new StandardPrinter();
        //Object device = new ScannerXerox();
          Object device = new MultiFunctionalPrinter();

        operate(device, content);
    }

    private static void operate(Object device, String content) {
        if (device instanceof Printer printer) {
            printer.printDocument(content);
        }
        if (device instanceof Scanner scanner) {
            scanner.scanDocument(content);
        }
        if (device instanceof Fax fax) {
            fax.faxDocument(content);
        }
        if (device instanceof Xerox xerox) {
            xerox.xeroxDocument(content);
        }
    }
}

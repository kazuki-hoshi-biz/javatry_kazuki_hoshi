package org.docksidestage.bizfw.basic.buyticket;

public class TicketCannotEnterException extends RuntimeException {
    public TicketCannotEnterException(String message) {
        super(message);
    }
}

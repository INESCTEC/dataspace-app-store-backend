package pt.inesctec.idsappstorebackend.utils;

import lombok.Data;

@Data
public class ResponseMessage {

    public static ResponseMessage ok() {
        return new ResponseMessage("OK");
    }

    public static ResponseMessage created() {
        return new ResponseMessage("Created");
    }

    public static ResponseMessage forbidden() {
        return new ResponseMessage("You do not have permission to perform this action.");
    }

    public static ResponseMessage notFound() {
        return new ResponseMessage("Not Found");
    }

    public static ResponseMessage internalServerError() {
        return new ResponseMessage("Internal server error");
    }

    public ResponseMessage(String message) {
        this.message = message;
    }

    private String message;
}

package org.example;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;


public class Handler implements RequestHandler<Request, Response> {

    @Override
    public Response handleRequest(Request request, Context context) {
        context.getLogger().log("Recibido: " + request.getName());

        String message = "Hola, " + request.getName() + "! Desde Lambda.";
        return new Response(message);
    }
}
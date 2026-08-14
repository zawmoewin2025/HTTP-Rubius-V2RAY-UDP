package com.netfreemexico.netfreemx;
import android.os.Handler;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.ResponseDelivery;
import com.android.volley.VolleyError;

public class CustomResponseDelivery implements ResponseDelivery {
    private final Handler mHandler;

    public CustomResponseDelivery(Handler handler) {
        mHandler = handler;
    }

    @Override
    public void postResponse(Request<?> request, Response<?> response) {
        mHandler.post(() -> {
            // Aquí puedes actualizar la respuesta en tu TextView
            String responseString = response.toString();
            
        });
    }

    // Implementa los otros métodos requeridos por la interfaz ResponseDelivery
    @Override
    public void postError(Request<?> request, VolleyError error) {
        // Implementa el manejo de errores
    }
    

    @Override
    public void postResponse(Request<?> request, Response<?> response, Runnable runnable) {
        // Implementa el manejo de respuestas con Runnable
    }
}
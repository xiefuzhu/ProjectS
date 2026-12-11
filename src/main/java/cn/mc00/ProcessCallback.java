package cn.mc00;

public interface ProcessCallback {
    void onSuccess(PixelFrame output,long costNanos);
    void onError(String processorName,Exception error);
}


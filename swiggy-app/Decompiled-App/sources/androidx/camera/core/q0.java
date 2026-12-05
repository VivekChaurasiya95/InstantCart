package androidx.camera.core;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public interface q0 {
    void onCaptureProcessProgressed(int i2);

    void onCaptureStarted();

    void onError(ImageCaptureException imageCaptureException);

    void onImageSaved(r0 r0Var);

    void onPostviewBitmapAvailable(Bitmap bitmap);
}

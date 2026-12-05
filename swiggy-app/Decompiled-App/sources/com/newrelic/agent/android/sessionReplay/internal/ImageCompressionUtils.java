package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Base64;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ImageCompressionUtils {
    private static final int DEFAULT_WEBP_QUALITY = 10;
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public static String bitmapToBase64(Bitmap bitmap, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        Bitmap bitmapCopy = (i3 < 26 || bitmap.getConfig() != Bitmap.Config.HARDWARE) ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    if (i3 >= 30) {
                        bitmapCopy.compress(Bitmap.CompressFormat.WEBP_LOSSY, i2, byteArrayOutputStream);
                    } else {
                        bitmapCopy.compress(Bitmap.CompressFormat.WEBP, i2, byteArrayOutputStream);
                    }
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    byteArrayOutputStream.close();
                    if (bitmapCopy != null && bitmapCopy != bitmap) {
                        bitmapCopy.recycle();
                    }
                    return strEncodeToString;
                } catch (Exception e2) {
                    log.error("Error converting bitmap to Base64: " + e2.getMessage());
                    byteArrayOutputStream.close();
                    if (bitmapCopy != null && bitmapCopy != bitmap) {
                        bitmapCopy.recycle();
                    }
                    return null;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            if (bitmapCopy != null && bitmapCopy != bitmap) {
                bitmapCopy.recycle();
            }
            return null;
        } catch (Throwable th3) {
            if (bitmapCopy != null && bitmapCopy != bitmap) {
                bitmapCopy.recycle();
            }
            throw th3;
        }
    }

    public static String toImageDataUrl(String str) {
        if (str != null) {
            return "data:image/webp;base64,".concat(str);
        }
        return null;
    }

    public static String bitmapToBase64(Bitmap bitmap) {
        return bitmapToBase64(bitmap, 10);
    }
}

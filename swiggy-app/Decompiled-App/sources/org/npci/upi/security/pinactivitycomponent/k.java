package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class k {
    public static byte[] a(String str, Context context) {
        try {
            return a(new ByteArrayOutputStream(), context.getAssets().open(CLConstants.ASSET_FILE_PATH + str)).toByteArray();
        } catch (FileNotFoundException e2) {
            kotlinx.io.a.n(e2);
            return null;
        } catch (IOException e3) {
            kotlinx.io.a.n(e3);
            return null;
        } catch (Exception e4) {
            kotlinx.io.a.n(e4);
            return null;
        }
    }

    private static ByteArrayOutputStream a(ByteArrayOutputStream byteArrayOutputStream, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                byteArrayOutputStream.close();
                inputStream.close();
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}

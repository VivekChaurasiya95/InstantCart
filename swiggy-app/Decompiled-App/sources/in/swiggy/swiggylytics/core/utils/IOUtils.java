package in.swiggy.swiggylytics.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class IOUtils {
    public static String a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("non_config_dump", 0);
        return sharedPreferences != null ? sharedPreferences.getString(str, str2) : str2;
    }

    public static String b(InputStream inputStream) {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (IOException e2) {
                    LogInstrumentation.e("IOUtils", e2.getMessage(), e2);
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (IOException e3) {
                    LogInstrumentation.e("IOUtils", e3.getMessage(), e3);
                }
                throw th;
            }
        } catch (Exception e4) {
            LogInstrumentation.e("IOUtils", e4.getMessage(), e4);
            try {
                byteArrayOutputStream.close();
                inputStream.close();
            } catch (IOException e5) {
                LogInstrumentation.e("IOUtils", e5.getMessage(), e5);
            }
            byteArray = null;
        }
        return new String(byteArray, "UTF-8");
    }
}

package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* JADX INFO: loaded from: classes8.dex */
public class JavaUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89221a;
    static Class b;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.JavaUtils");
            b = clsA;
        }
        f89221a = LogFactory.getLog(clsA.getName());
    }

    private JavaUtils() {
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        UnsyncByteArrayOutputStream unsyncByteArrayOutputStream = new UnsyncByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                return unsyncByteArrayOutputStream.a();
            }
            unsyncByteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}

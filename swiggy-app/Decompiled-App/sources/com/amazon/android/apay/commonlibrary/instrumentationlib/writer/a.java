package com.amazon.android.apay.commonlibrary.instrumentationlib.writer;

import android.content.Context;
import com.facebook.appevents.c;
import defpackage.w;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14674a;
    public final File b;

    public a(Context context) {
        context.getClass();
        File file = new File(context.getFilesDir().toString() + "/MetricEvent");
        this.f14674a = file;
        file.mkdir();
        File file2 = new File(context.getFilesDir().toString() + "/CrashEvent");
        this.b = file2;
        file2.mkdir();
    }

    public final ArrayList a(String str) {
        str.getClass();
        String[] list = ("MetricEvent".equals(str) ? this.f14674a : this.b).list();
        list.getClass();
        return x.T(list);
    }

    public final void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        new File("MetricEvent".equals(str2) ? this.f14674a : this.b, str).delete();
    }

    public final void c(String str, String str2, String str3) throws Exception {
        str3.getClass();
        File file = "MetricEvent".equals(str3) ? this.f14674a : this.b;
        if (!new File(file, str).renameTo(new File(file, str2))) {
            throw new Exception(w.n("Unable to rename file from ", str, " to ", str2));
        }
    }

    public final void d(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File("MetricEvent".equals(str3) ? this.f14674a : this.b, str), true);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    byte[] bytes = str2.getBytes(charset);
                    bytes.getClass();
                    bufferedOutputStream.write(bytes);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(bufferedOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    c.j(fileOutputStream, th3);
                    throw th4;
                }
            }
        } catch (IOException e2) {
            throw new Exception(w.n("Unable to write data to file with file name: ", str, " and data: ", str2), e2);
        }
    }

    public final String e(String str, String str2) throws Exception {
        str2.getClass();
        File file = "MetricEvent".equals(str2) ? this.f14674a : this.b;
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(file, str));
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                while (true) {
                    try {
                        int i2 = bufferedInputStream.read();
                        if (i2 == -1) {
                            bufferedInputStream.close();
                            fileInputStream.close();
                            return sb.toString();
                        }
                        sb.append((char) i2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.j(bufferedInputStream, th);
                            throw th2;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        c.j(fileInputStream, th);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (IOException e2) {
            throw new Exception("Error occured when trying to read file with file name: ".concat(str), e2);
        }
    }
}

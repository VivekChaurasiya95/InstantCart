package com.newrelic.agent.android.util;

import com.google.common.collect.d;
import com.google.gson.internal.c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public class Streams {
    public static final int DEFAULT_BUFFER_SIZE = 65536;

    private Streams() {
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, int i2, boolean z) throws IOException {
        try {
            byte[] bArr = new byte[i2];
            int i3 = 0;
            while (true) {
                int i4 = inputStream.read(bArr);
                if (-1 == i4) {
                    break;
                }
                outputStream.write(bArr, 0, i4);
                i3 += i4;
            }
            if (z) {
                inputStream.close();
                outputStream.close();
            }
            return i3;
        } catch (Throwable th) {
            if (z) {
                inputStream.close();
                outputStream.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$list$1(File file) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$list$2(File file) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$readAllLines$0(int i2) {
        return new String[i2];
    }

    public static Stream<String> lines(File file) throws IOException {
        return new BufferedReader(new FileReader(file)).lines();
    }

    public static Stream<File> list(File file, FileFilter fileFilter) throws IllegalArgumentException {
        if (file == null) {
            c.t("Invalid file argument: file is null");
            return null;
        }
        if (!file.exists()) {
            c.t("Invalid file argument: file does not exist");
            return null;
        }
        if (!file.isDirectory()) {
            c.t("Invalid file argument: file is not a directory");
            return null;
        }
        if (fileFilter == null) {
            fileFilter = new b(1);
        }
        return Arrays.stream(file.listFiles(fileFilter));
    }

    public static BufferedReader newBufferedFileReader(File file) throws IOException {
        return new BufferedReader(new FileReader(file));
    }

    public static BufferedWriter newBufferedFileWriter(File file) throws IOException {
        return new BufferedWriter(new FileWriter(file));
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x000f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:16), block:B:8:0x000f */
    public static byte[] readAllBytes(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArrSlurpBytes = slurpBytes(fileInputStream);
                    fileInputStream.close();
                    return bArrSlurpBytes;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    fileInputStream.close();
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream3 = fileInputStream2;
                fileInputStream3.close();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3.close();
            throw th;
        }
    }

    public static String[] readAllLines(File file) throws IOException {
        BufferedReader bufferedReaderNewBufferedFileReader = newBufferedFileReader(file);
        try {
            String[] strArr = (String[]) bufferedReaderNewBufferedFileReader.lines().map(new d(3)).toArray(new a(0));
            bufferedReaderNewBufferedFileReader.close();
            return strArr;
        } catch (Throwable th) {
            if (bufferedReaderNewBufferedFileReader != null) {
                try {
                    bufferedReaderNewBufferedFileReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static byte[] slurpBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            copy(inputStream, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String slurpString(InputStream inputStream, String str) throws IOException {
        try {
            byte[] bArrSlurpBytes = slurpBytes(inputStream);
            if (str == null || str.isEmpty()) {
                str = StandardCharsets.UTF_8.name();
            }
            return new String(bArrSlurpBytes, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        } finally {
            inputStream.close();
        }
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, boolean z) throws IOException {
        return copy(inputStream, outputStream, DEFAULT_BUFFER_SIZE, z);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, int i2) throws IOException {
        return copy(inputStream, outputStream, i2, false);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        return copy(inputStream, outputStream, DEFAULT_BUFFER_SIZE, false);
    }

    public static String slurpString(InputStream inputStream) throws IOException {
        return slurpString(inputStream, StandardCharsets.UTF_8.name());
    }

    public static String slurpString(File file, String str) throws IOException {
        return slurpString(new FileInputStream(file), str);
    }

    public static Stream<File> list(File file) throws IllegalArgumentException {
        return list(file, new b(0));
    }
}

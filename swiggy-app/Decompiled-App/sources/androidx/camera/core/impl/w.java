package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1635a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1636c;

    public w(long j2, Exception exc) {
        this.b = SystemClock.elapsedRealtime() - j2;
        if (exc instanceof CameraValidator$CameraIdListIncorrectException) {
            this.f1635a = 2;
            this.f1636c = exc;
            return;
        }
        if (!(exc instanceof InitializationException)) {
            this.f1635a = 0;
            this.f1636c = exc;
            return;
        }
        Throwable cause = exc.getCause();
        exc = cause != null ? cause : exc;
        this.f1636c = exc;
        if (exc instanceof CameraUnavailableException) {
            this.f1635a = 2;
        } else if (exc instanceof IllegalArgumentException) {
            this.f1635a = 1;
        } else {
            this.f1635a = 0;
        }
    }

    public static byte[] b(byte b, DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte b2 = dataInputStream.readByte();
            bArr[1] = b2;
            byteArrayOutputStream.write(b2);
        }
    }

    public ImmutableList a(byte[] bArr) throws ParserException {
        long j2;
        ArrayList arrayList = (ArrayList) this.f1636c;
        com.google.android.exoplayer2.util.c.e(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, com.google.android.exoplayer2.source.rtsp.w.f18815g);
        arrayList.add(str);
        int i2 = this.f1635a;
        if (i2 != 1) {
            if (i2 != 2) {
                kotlinx.io.a.z();
                return null;
            }
            try {
                Matcher matcher = com.google.android.exoplayer2.source.rtsp.x.f18822c.matcher(str);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    j2 = Long.parseLong(strGroup);
                } else {
                    j2 = -1;
                }
                if (j2 != -1) {
                    this.b = j2;
                }
                if (str.isEmpty()) {
                    if (this.b <= 0) {
                        ImmutableList immutableListJ = ImmutableList.j(arrayList);
                        arrayList.clear();
                        this.f1635a = 1;
                        this.b = 0L;
                        return immutableListJ;
                    }
                    this.f1635a = 3;
                }
            } catch (NumberFormatException e2) {
                throw ParserException.b(str, e2);
            }
        } else if (com.google.android.exoplayer2.source.rtsp.x.f18821a.matcher(str).matches() || com.google.android.exoplayer2.source.rtsp.x.b.matcher(str).matches()) {
            this.f1635a = 2;
        }
        return null;
    }
}

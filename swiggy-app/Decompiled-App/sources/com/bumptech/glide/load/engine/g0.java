package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15233a;
    public final Object b;

    public g0() {
        this.b = new Handler(Looper.getMainLooper(), new f0());
    }

    public void a() {
        this.f15233a = true;
    }

    public void b() {
        this.f15233a = false;
    }

    public void c() {
        this.f15233a = false;
    }

    public void d(byte b) {
        ((kotlinx.serialization.json.internal.t) this.b).g(String.valueOf(b));
    }

    public void e(char c2) {
        kotlinx.serialization.json.internal.t tVar = (kotlinx.serialization.json.internal.t) this.b;
        tVar.b(tVar.b, 1);
        char[] cArr = (char[]) tVar.f88683c;
        int i2 = tVar.b;
        tVar.b = i2 + 1;
        cArr[i2] = c2;
    }

    public void f(int i2) {
        ((kotlinx.serialization.json.internal.t) this.b).g(String.valueOf(i2));
    }

    public void g(long j2) {
        ((kotlinx.serialization.json.internal.t) this.b).g(String.valueOf(j2));
    }

    public void h(String str) {
        str.getClass();
        ((kotlinx.serialization.json.internal.t) this.b).g(str);
    }

    public void i(short s) {
        ((kotlinx.serialization.json.internal.t) this.b).g(String.valueOf(s));
    }

    public void j(String str) {
        byte b;
        str.getClass();
        kotlinx.serialization.json.internal.t tVar = (kotlinx.serialization.json.internal.t) this.b;
        tVar.b(tVar.b, str.length() + 2);
        char[] cArr = (char[]) tVar.f88683c;
        int i2 = tVar.b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c2 = cArr[i5];
            byte[] bArr = kotlinx.serialization.json.internal.a0.b;
            if (c2 < bArr.length && bArr[c2] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    tVar.b(i5, 2);
                    char cCharAt = str.charAt(i6);
                    byte[] bArr2 = kotlinx.serialization.json.internal.a0.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i7 = i5 + 1;
                        ((char[]) tVar.f88683c)[i5] = cCharAt;
                        i5 = i7;
                    } else if (b == 1) {
                        String str2 = kotlinx.serialization.json.internal.a0.f88644a[cCharAt];
                        str2.getClass();
                        tVar.b(i5, str2.length());
                        str2.getChars(0, str2.length(), (char[]) tVar.f88683c, i5);
                        int length3 = str2.length() + i5;
                        tVar.b = length3;
                        i5 = length3;
                    } else {
                        char[] cArr2 = (char[]) tVar.f88683c;
                        cArr2[i5] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr2[i5 + 1] = (char) b;
                        i5 += 2;
                        tVar.b = i5;
                    }
                }
                tVar.b(i5, 1);
                ((char[]) tVar.f88683c)[i5] = '\"';
                tVar.b = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        tVar.b = i4 + 1;
    }

    public synchronized void k(c0 c0Var, boolean z) {
        try {
            if (this.f15233a || z) {
                ((Handler) this.b).obtainMessage(1, c0Var).sendToTarget();
            } else {
                this.f15233a = true;
                c0Var.c();
                this.f15233a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public g0(kotlinx.serialization.json.internal.t tVar) {
        this.b = tVar;
        this.f15233a = true;
    }

    public void l() {
    }

    public void m() {
    }
}

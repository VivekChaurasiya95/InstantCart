package com.google.android.gms.common;

import com.google.android.gms.common.internal.c0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20821a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f20822c;

    public /* synthetic */ l(boolean z, String str, k kVar) {
        this.f20821a = z;
        this.b = str;
        this.f20822c = kVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        boolean z = this.f20821a;
        String str = this.b;
        k kVar = this.f20822c;
        String str2 = (z || !n.b(str, kVar, true, false).f20847a) ? "not allowed" : "debug cert rejected";
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i2++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        c0.i(messageDigest);
        byte[] bArrDigest = messageDigest.digest(kVar.f20820c);
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i3 = 0;
        for (byte b : bArrDigest) {
            char[] cArr2 = com.google.android.gms.common.util.d.b;
            cArr[i3] = cArr2[(b & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
            i3 += 2;
        }
        String str3 = new String(cArr);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(": pkg=");
        sb.append(str);
        sb.append(", sha256=");
        sb.append(str3);
        return com.airbnb.lottie.compose.a.q(sb, ", atk=", z, ", ver=12451000.false");
    }
}

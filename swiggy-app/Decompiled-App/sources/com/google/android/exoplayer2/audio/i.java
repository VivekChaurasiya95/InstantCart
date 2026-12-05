package com.google.android.exoplayer2.audio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f16984c = new i(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f16985d = new i(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f16986e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f16987a;
    public final int b;

    public i(int[] iArr, int i2) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f16987a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f16987a = new int[0];
        }
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Arrays.equals(this.f16987a, iVar.f16987a) && this.b == iVar.b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f16987a) * 31) + this.b;
    }

    public final String toString() {
        String string = Arrays.toString(this.f16987a);
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(67, string));
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(this.b);
        sb.append(", supportedEncodings=");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}

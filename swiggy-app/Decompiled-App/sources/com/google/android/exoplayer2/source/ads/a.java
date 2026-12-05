package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f18158h = new d(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18159a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri[] f18160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f18161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f18162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18164g;

    public a(long j2, int i2, int[] iArr, Uri[] uriArr, long[] jArr, long j3, boolean z) {
        c.e(iArr.length == uriArr.length);
        this.f18159a = j2;
        this.b = i2;
        this.f18161d = iArr;
        this.f18160c = uriArr;
        this.f18162e = jArr;
        this.f18163f = j3;
        this.f18164g = z;
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.f18161d;
            if (i4 >= iArr.length || this.f18164g || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f18159a == aVar.f18159a && this.b == aVar.b && Arrays.equals(this.f18160c, aVar.f18160c) && Arrays.equals(this.f18161d, aVar.f18161d) && Arrays.equals(this.f18162e, aVar.f18162e) && this.f18163f == aVar.f18163f && this.f18164g == aVar.f18164g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        long j2 = this.f18159a;
        int iHashCode = (Arrays.hashCode(this.f18162e) + ((Arrays.hashCode(this.f18161d) + ((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f18160c)) * 31)) * 31)) * 31;
        long j3 = this.f18163f;
        return ((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f18164g ? 1 : 0);
    }
}

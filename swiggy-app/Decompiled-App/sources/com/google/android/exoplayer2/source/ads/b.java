package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f18165f = new b(new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f18166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f18167h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18168a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a[] f18171e;

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, -9223372036854775807L);
        f18166g = new a(0L, 0, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf, 0L, false);
        f18167h = new d(5);
    }

    public b(a[] aVarArr, long j2, long j3, int i2) {
        this.b = j2;
        this.f18169c = j3;
        this.f18168a = aVarArr.length + i2;
        this.f18171e = aVarArr;
        this.f18170d = i2;
    }

    public final a a(int i2) {
        int i3 = this.f18170d;
        return i2 < i3 ? f18166g : this.f18171e[i2 - i3];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i2 = x.f19759a;
        return this.f18168a == bVar.f18168a && this.b == bVar.b && this.f18169c == bVar.f18169c && this.f18170d == bVar.f18170d && Arrays.equals(this.f18171e, bVar.f18171e);
    }

    public final int hashCode() {
        return (((((((this.f18168a * 961) + ((int) this.b)) * 31) + ((int) this.f18169c)) * 31) + this.f18170d) * 31) + Arrays.hashCode(this.f18171e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.b);
        sb.append(", adGroups=[");
        int i2 = 0;
        while (true) {
            a[] aVarArr = this.f18171e;
            if (i2 >= aVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(aVarArr[i2].f18159a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < aVarArr[i2].f18161d.length; i3++) {
                sb.append("ad(state=");
                int i4 = aVarArr[i2].f18161d[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(aVarArr[i2].f18162e[i3]);
                sb.append(')');
                if (i3 < aVarArr[i2].f18161d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < aVarArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}

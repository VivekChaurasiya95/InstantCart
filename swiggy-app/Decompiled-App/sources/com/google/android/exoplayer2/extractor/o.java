package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.util.Constants;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17474a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f17482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f17483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Metadata f17484l;

    public o(byte[] bArr, int i2) {
        x xVar = new x(bArr, bArr.length);
        xVar.o(i2 * 8);
        this.f17474a = xVar.i(16);
        this.b = xVar.i(16);
        this.f17475c = xVar.i(24);
        this.f17476d = xVar.i(24);
        int i3 = xVar.i(20);
        this.f17477e = i3;
        this.f17478f = d(i3);
        this.f17479g = xVar.i(3) + 1;
        int i4 = xVar.i(5) + 1;
        this.f17480h = i4;
        this.f17481i = a(i4);
        int i5 = xVar.i(4);
        int i6 = xVar.i(32);
        int i7 = com.google.android.exoplayer2.util.x.f19759a;
        this.f17482j = ((((long) i5) & 4294967295L) << 32) | (((long) i6) & 4294967295L);
        this.f17483k = null;
        this.f17484l = null;
    }

    public static int a(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 != 20) {
            return i2 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j2 = this.f17482j;
        if (j2 == 0) {
            return -9223372036854775807L;
        }
        return (j2 * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.f17477e);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    public final o0 c(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i2 = this.f17476d;
        if (i2 <= 0) {
            i2 = -1;
        }
        Metadata metadata2 = this.f17484l;
        if (metadata2 != null) {
            if (metadata == null) {
                metadata = metadata2;
            } else {
                Metadata.Entry[] entryArr = metadata.f17953a;
                if (entryArr.length == 0) {
                    metadata = metadata2;
                } else {
                    Metadata.Entry[] entryArr2 = metadata2.f17953a;
                    int i3 = com.google.android.exoplayer2.util.x.f19759a;
                    Object[] objArrCopyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
                    System.arraycopy(entryArr, 0, objArrCopyOf, entryArr2.length, entryArr.length);
                    metadata = new Metadata((Metadata.Entry[]) objArrCopyOf);
                }
            }
        }
        n0 n0Var = new n0();
        n0Var.f18067k = "audio/flac";
        n0Var.f18068l = i2;
        n0Var.x = this.f17479g;
        n0Var.y = this.f17477e;
        n0Var.f18069m = Collections.singletonList(bArr);
        n0Var.f18065i = metadata;
        return new o0(n0Var);
    }

    public o(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, com.airbnb.lottie.network.f fVar, Metadata metadata) {
        this.f17474a = i2;
        this.b = i3;
        this.f17475c = i4;
        this.f17476d = i5;
        this.f17477e = i6;
        this.f17478f = d(i6);
        this.f17479g = i7;
        this.f17480h = i8;
        this.f17481i = a(i8);
        this.f17482j = j2;
        this.f17483k = fVar;
        this.f17484l = metadata;
    }
}

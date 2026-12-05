package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.k;
import com.google.android.gms.auth.api.signin.internal.h;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17314a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f17315c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f17316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17319g;

    public final long a(k kVar, int i2) {
        byte[] bArr = this.f17314a;
        kVar.readFully(bArr, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | ((long) (bArr[i3] & 255));
        }
        return j2;
    }
}

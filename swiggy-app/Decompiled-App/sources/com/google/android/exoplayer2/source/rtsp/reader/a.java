package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.source.rtsp.k;
import com.google.common.base.n;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f18789a;
    public final x b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f18795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18796i;

    public a(k kVar) {
        this.f18789a = kVar;
        this.f18790c = kVar.b;
        String str = (String) kVar.f18752d.get("mode");
        str.getClass();
        if (n.c(str, "AAC-hbr")) {
            this.f18791d = 13;
            this.f18792e = 3;
        } else {
            if (!n.c(str, "AAC-lbr")) {
                kotlinx.io.a.y("AAC mode not supported");
                throw null;
            }
            this.f18791d = 6;
            this.f18792e = 2;
        }
        this.f18793f = this.f18792e + this.f18791d;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void a(long j2, long j3) {
        this.f18794g = j2;
        this.f18796i = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void b(com.bumptech.glide.util.a aVar, long j2, int i2, boolean z) {
        this.f18795h.getClass();
        short sN = aVar.n();
        int i3 = sN / this.f18793f;
        long j3 = this.f18796i;
        long j4 = j2 - this.f18794g;
        long j5 = this.f18790c;
        long J = j3 + com.google.android.exoplayer2.util.x.J(j4, Constants.Network.MAX_PAYLOAD_SIZE, j5);
        x xVar = this.b;
        xVar.getClass();
        xVar.n(aVar.f15603c, aVar.f15602a);
        xVar.o(aVar.b * 8);
        int i4 = this.f18792e;
        int i5 = this.f18791d;
        if (i3 == 1) {
            int i6 = xVar.i(i5);
            xVar.r(i4);
            this.f18795h.c(aVar.a(), aVar);
            if (z) {
                this.f18795h.e(J, 1, i6, 0, null);
                return;
            }
            return;
        }
        aVar.B((sN + 7) / 8);
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = xVar.i(i5);
            xVar.r(i4);
            this.f18795h.c(i8, aVar);
            this.f18795h.e(J, 1, i8, 0, null);
            long j6 = j5;
            j5 = j6;
            J += com.google.android.exoplayer2.util.x.J(i3, Constants.Network.MAX_PAYLOAD_SIZE, j6);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void c(l lVar, int i2) {
        v vVarY = lVar.y(i2, 1);
        this.f18795h = vVarY;
        vVarY.b(this.f18789a.f18751c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void d(long j2) {
        this.f18794g = j2;
    }
}

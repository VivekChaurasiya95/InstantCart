package com.google.android.exoplayer2.extractor.rawcc;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f17527a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f17528c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17533h;
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17529d = 0;

    public a(o0 o0Var) {
        this.f17527a = o0Var;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17529d = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        com.bumptech.glide.util.a aVar = this.b;
        aVar.x(8);
        ((g) kVar).i(aVar.f15602a, 0, 8, false);
        return aVar.d() == 1380139777;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        lVar.v(new n(-9223372036854775807L));
        v vVarY = lVar.y(0, 3);
        this.f17528c = vVarY;
        vVarY.b(this.f17527a);
        lVar.x();
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws IOException {
        c.j(this.f17528c);
        while (true) {
            int i2 = this.f17529d;
            com.bumptech.glide.util.a aVar = this.b;
            if (i2 == 0) {
                aVar.x(8);
                if (!((g) kVar).m(aVar.f15602a, 0, 8, true)) {
                    return -1;
                }
                if (aVar.d() != 1380139777) {
                    kotlinx.io.a.B("Input not RawCC");
                    return 0;
                }
                this.f17530e = aVar.q();
                this.f17529d = 1;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        kotlinx.io.a.z();
                        return 0;
                    }
                    while (this.f17532g > 0) {
                        aVar.x(3);
                        ((g) kVar).m(aVar.f15602a, 0, 3, false);
                        this.f17528c.c(3, aVar);
                        this.f17533h += 3;
                        this.f17532g--;
                    }
                    int i3 = this.f17533h;
                    if (i3 > 0) {
                        this.f17528c.e(this.f17531f, 1, i3, 0, null);
                    }
                    this.f17529d = 1;
                    return 0;
                }
                int i4 = this.f17530e;
                if (i4 == 0) {
                    aVar.x(5);
                    if (!((g) kVar).m(aVar.f15602a, 0, 5, true)) {
                        this.f17529d = 0;
                        return -1;
                    }
                    this.f17531f = (aVar.r() * 1000) / 45;
                    this.f17532g = aVar.q();
                    this.f17533h = 0;
                    this.f17529d = 2;
                } else {
                    if (i4 != 1) {
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("Unsupported version number: ");
                        sb.append(i4);
                        throw ParserException.a(sb.toString(), null);
                    }
                    aVar.x(9);
                    if (!((g) kVar).m(aVar.f15602a, 0, 9, true)) {
                        this.f17529d = 0;
                        return -1;
                    }
                    this.f17531f = aVar.k();
                    this.f17532g = aVar.q();
                    this.f17533h = 0;
                    this.f17529d = 2;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}

package com.google.android.exoplayer2.text;

import androidx.camera.core.b0;
import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.google.android.exoplayer2.decoder.f implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f19004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f19007g;

    public /* synthetic */ c(g gVar, int i2) {
        this.f19006f = i2;
        this.f19007g = gVar;
    }

    @Override // com.google.android.exoplayer2.decoder.f
    public final void e() {
        switch (this.f19006f) {
            case 0:
                ArrayDeque arrayDeque = ((d) this.f19007g).b;
                com.google.android.exoplayer2.util.c.i(arrayDeque.size() < 2);
                com.google.android.exoplayer2.util.c.e(!arrayDeque.contains(this));
                this.b = 0;
                this.f19004d = null;
                arrayDeque.addFirst(this);
                return;
            case 1:
                e eVar = (e) this.f19007g;
                synchronized (eVar.b) {
                    this.b = 0;
                    this.f19004d = null;
                    com.google.android.exoplayer2.decoder.f[] fVarArr = eVar.f19099f;
                    int i2 = eVar.f19101h;
                    eVar.f19101h = i2 + 1;
                    fVarArr[i2] = this;
                    if (!eVar.f19096c.isEmpty() && eVar.f19101h > 0) {
                        eVar.b.notify();
                    }
                    break;
                }
                return;
            default:
                com.google.android.exoplayer2.text.cea.h hVar = (com.google.android.exoplayer2.text.cea.h) ((b0) this.f19007g).b;
                this.b = 0;
                this.f19004d = null;
                hVar.b.add(this);
                return;
        }
    }

    public final void f(long j2, f fVar, long j3) {
        this.f17161c = j2;
        this.f19004d = fVar;
        if (j3 != Long.MAX_VALUE) {
            j2 = j3;
        }
        this.f19005e = j2;
    }

    @Override // com.google.android.exoplayer2.text.f
    public final int g(long j2) {
        f fVar = this.f19004d;
        fVar.getClass();
        return fVar.g(j2 - this.f19005e);
    }

    @Override // com.google.android.exoplayer2.text.f
    public final List k(long j2) {
        f fVar = this.f19004d;
        fVar.getClass();
        return fVar.k(j2 - this.f19005e);
    }

    @Override // com.google.android.exoplayer2.text.f
    public final long o(int i2) {
        f fVar = this.f19004d;
        fVar.getClass();
        return fVar.o(i2) + this.f19005e;
    }

    @Override // com.google.android.exoplayer2.text.f
    public final int w() {
        f fVar = this.f19004d;
        fVar.getClass();
        return fVar.w();
    }

    public /* synthetic */ c() {
        this.f19006f = 2;
    }
}

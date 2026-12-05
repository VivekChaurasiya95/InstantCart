package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import com.google.android.exoplayer2.z0;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends e implements Handler.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f17956m;
    public final b0 n;
    public final Handler o;
    public final c p;
    public l q;
    public boolean r;
    public boolean s;
    public long t;
    public long u;
    public Metadata v;

    public d(b0 b0Var, Looper looper) {
        Handler handler;
        super(5);
        this.n = b0Var;
        if (looper == null) {
            handler = null;
        } else {
            int i2 = x.f19759a;
            handler = new Handler(looper, this);
        }
        this.o = handler;
        this.f17956m = b.f17954a;
        this.p = new c(1);
        this.u = -9223372036854775807L;
    }

    public final void A(Metadata metadata) {
        b0 b0Var = this.n;
        e0 e0Var = b0Var.f17084a;
        z0 z0Var = e0Var.k0;
        k kVar = e0Var.f17199l;
        y0 y0VarA = z0Var.a();
        int i2 = 0;
        while (true) {
            Metadata.Entry[] entryArr = metadata.f17953a;
            if (i2 >= entryArr.length) {
                break;
            }
            entryArr[i2].k0(y0VarA);
            i2++;
        }
        e0Var.k0 = new z0(y0VarA);
        z0 z0VarU0 = e0Var.u0();
        if (!z0VarU0.equals(e0Var.P)) {
            e0Var.P = z0VarU0;
            kVar.c(14, new androidx.camera.core.b0(b0Var, 19));
        }
        kVar.c(28, new androidx.camera.core.b0(metadata, 20));
        kVar.b();
    }

    @Override // com.google.android.exoplayer2.e
    public final String h() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            A((Metadata) message.obj);
            return true;
        }
        kotlinx.io.a.z();
        return false;
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean j() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e
    public final void l() {
        this.v = null;
        this.u = -9223372036854775807L;
        this.q = null;
    }

    @Override // com.google.android.exoplayer2.e
    public final void n(long j2, boolean z) {
        this.v = null;
        this.u = -9223372036854775807L;
        this.r = false;
        this.s = false;
    }

    @Override // com.google.android.exoplayer2.e
    public final void r(o0[] o0VarArr, long j2, long j3) {
        this.q = this.f17956m.a(o0VarArr[0]);
    }

    @Override // com.google.android.exoplayer2.e
    public final void t(long j2, long j3) {
        boolean z = true;
        while (z) {
            if (!this.r && this.v == null) {
                c cVar = this.p;
                cVar.e();
                j jVar = this.b;
                jVar.i();
                int iS = s(jVar, cVar, 0);
                if (iS == -4) {
                    if (cVar.c(4)) {
                        this.r = true;
                    } else {
                        cVar.f17955i = this.t;
                        cVar.i();
                        l lVar = this.q;
                        int i2 = x.f19759a;
                        Metadata metadataK = lVar.k(cVar);
                        if (metadataK != null) {
                            ArrayList arrayList = new ArrayList(metadataK.f17953a.length);
                            z(metadataK, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.v = new Metadata(arrayList);
                                this.u = cVar.f17158f;
                            }
                        }
                    }
                } else if (iS == -5) {
                    o0 o0Var = (o0) jVar.f69688c;
                    o0Var.getClass();
                    this.t = o0Var.p;
                }
            }
            Metadata metadata = this.v;
            if (metadata == null || this.u > j2) {
                z = false;
            } else {
                Handler handler = this.o;
                if (handler != null) {
                    handler.obtainMessage(0, metadata).sendToTarget();
                } else {
                    A(metadata);
                }
                this.v = null;
                this.u = -9223372036854775807L;
                z = true;
            }
            if (this.r && this.v == null) {
                this.s = true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final int x(o0 o0Var) {
        if (this.f17956m.b(o0Var)) {
            return e.e(o0Var.E == 0 ? 4 : 2, 0, 0);
        }
        return e.e(0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public final void z(Metadata metadata, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            Metadata.Entry[] entryArr = metadata.f17953a;
            if (i2 >= entryArr.length) {
                return;
            }
            o0 o0VarR = entryArr[i2].r();
            if (o0VarR != null) {
                b bVar = this.f17956m;
                if (bVar.b(o0VarR)) {
                    l lVarA = bVar.a(o0VarR);
                    byte[] bArrQ1 = entryArr[i2].q1();
                    bArrQ1.getClass();
                    c cVar = this.p;
                    cVar.e();
                    cVar.h(bArrQ1.length);
                    cVar.f17156d.put(bArrQ1);
                    cVar.i();
                    Metadata metadataK = lVarA.k(cVar);
                    if (metadataK != null) {
                        z(metadataK, arrayList);
                    }
                } else {
                    arrayList.add(entryArr[i2]);
                }
            } else {
                arrayList.add(entryArr[i2]);
            }
            i2++;
        }
    }
}

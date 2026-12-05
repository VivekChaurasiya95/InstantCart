package com.google.android.exoplayer2.text.cea;

import androidx.camera.core.b0;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements com.google.android.exoplayer2.text.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f19046a = new ArrayDeque();
    public final ArrayDeque b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f19047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f19048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19050f;

    public h() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.f19046a.add(new g(1));
        }
        this.b = new ArrayDeque();
        for (int i3 = 0; i3 < 2; i3++) {
            ArrayDeque arrayDeque = this.b;
            b0 b0Var = new b0(this, 27);
            com.google.android.exoplayer2.text.c cVar = new com.google.android.exoplayer2.text.c();
            cVar.f19007g = b0Var;
            arrayDeque.add(cVar);
        }
        this.f19047c = new PriorityQueue();
    }

    @Override // com.google.android.exoplayer2.text.g
    public final void a(long j2) {
        this.f19049e = j2;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final Object c() {
        com.google.android.exoplayer2.util.c.i(this.f19048d == null);
        ArrayDeque arrayDeque = this.f19046a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.f19048d = gVar;
        return gVar;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void d(com.google.android.exoplayer2.text.i iVar) {
        com.google.android.exoplayer2.util.c.e(iVar == this.f19048d);
        g gVar = (g) iVar;
        if (gVar.c(Integer.MIN_VALUE)) {
            gVar.e();
            this.f19046a.add(gVar);
        } else {
            long j2 = this.f19050f;
            this.f19050f = 1 + j2;
            gVar.f19045j = j2;
            this.f19047c.add(gVar);
        }
        this.f19048d = null;
    }

    public abstract i e();

    public abstract void f(g gVar);

    @Override // com.google.android.exoplayer2.decoder.c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f19050f = 0L;
        this.f19049e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.f19047c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f19046a;
            if (zIsEmpty) {
                break;
            }
            g gVar = (g) priorityQueue.poll();
            int i2 = x.f19759a;
            gVar.e();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.f19048d;
        if (gVar2 != null) {
            gVar2.e();
            arrayDeque.add(gVar2);
            this.f19048d = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public com.google.android.exoplayer2.text.c b() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue priorityQueue = this.f19047c;
            if (priorityQueue.isEmpty()) {
                return null;
            }
            g gVar = (g) priorityQueue.peek();
            int i2 = x.f19759a;
            if (gVar.f17158f > this.f19049e) {
                return null;
            }
            g gVar2 = (g) priorityQueue.poll();
            boolean zC = gVar2.c(4);
            ArrayDeque arrayDeque2 = this.f19046a;
            if (zC) {
                com.google.android.exoplayer2.text.c cVar = (com.google.android.exoplayer2.text.c) arrayDeque.pollFirst();
                cVar.a(4);
                gVar2.e();
                arrayDeque2.add(gVar2);
                return cVar;
            }
            f(gVar2);
            if (h()) {
                i iVarE = e();
                com.google.android.exoplayer2.text.c cVar2 = (com.google.android.exoplayer2.text.c) arrayDeque.pollFirst();
                cVar2.f(gVar2.f17158f, iVarE, Long.MAX_VALUE);
                gVar2.e();
                arrayDeque2.add(gVar2);
                return cVar2;
            }
            gVar2.e();
            arrayDeque2.add(gVar2);
        }
    }

    public abstract boolean h();

    @Override // com.google.android.exoplayer2.decoder.c
    public void release() {
    }
}

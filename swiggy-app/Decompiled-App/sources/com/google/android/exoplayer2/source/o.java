package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.c2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends h {
    public static final com.google.android.exoplayer2.x0 u;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f18642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f18643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f18644m;
    public final ArrayList n;
    public final IdentityHashMap o;
    public final HashMap p;
    public final HashSet q;
    public boolean r;
    public HashSet s;
    public j1 t;

    static {
        com.google.android.exoplayer2.q0 q0Var = new com.google.android.exoplayer2.q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        Uri uri = Uri.EMPTY;
        u = new com.google.android.exoplayer2.x0("", new com.google.android.exoplayer2.s0(q0Var), uri != null ? new com.google.android.exoplayer2.v0(uri, null, null, list, null, immutableListM, null) : null, new com.google.android.exoplayer2.u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), com.google.android.exoplayer2.z0.H);
    }

    public o(j0... j0VarArr) {
        h1 h1Var = new h1();
        for (j0 j0Var : j0VarArr) {
            j0Var.getClass();
        }
        this.t = h1Var.b.length > 0 ? h1Var.e() : h1Var;
        this.o = new IdentityHashMap();
        this.p = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.f18642k = arrayList;
        this.n = new ArrayList();
        this.s = new HashSet();
        this.f18643l = new HashSet();
        this.q = new HashSet();
        List listAsList = Arrays.asList(j0VarArr);
        synchronized (this) {
            A(arrayList.size(), listAsList);
        }
    }

    public final void A(int i2, List list) {
        Handler handler = this.f18644m;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((j0) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new m((j0) it2.next()));
        }
        this.f18642k.addAll(i2, arrayList);
        if (handler == null || list.isEmpty()) {
            return;
        }
        handler.obtainMessage(0, new n(i2, arrayList, null)).sendToTarget();
    }

    public final void B(int i2, int i3, int i4) {
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            m mVar = (m) arrayList.get(i2);
            mVar.f18634d += i3;
            mVar.f18635e += i4;
            i2++;
        }
    }

    public final void C() {
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (mVar.f18633c.isEmpty()) {
                g gVar = (g) this.f18415h.get(mVar);
                gVar.getClass();
                ((a) gVar.f18413a).h(gVar.b);
                it.remove();
            }
        }
    }

    public final synchronized void D(Set set) {
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((l) it.next()).getClass();
            throw null;
        }
        this.f18643l.removeAll(set);
    }

    public final void E(l lVar) {
        if (this.r) {
            return;
        }
        Handler handler = this.f18644m;
        handler.getClass();
        handler.obtainMessage(4).sendToTarget();
        this.r = true;
    }

    public final void F() {
        this.r = false;
        HashSet hashSet = this.s;
        this.s = new HashSet();
        p(new j(this.n, this.t));
        Handler handler = this.f18644m;
        handler.getClass();
        handler.obtainMessage(5, hashSet).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        return u;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        IdentityHashMap identityHashMap = this.o;
        m mVar = (m) identityHashMap.remove(e0Var);
        mVar.getClass();
        mVar.f18632a.b(e0Var);
        ArrayList arrayList = mVar.f18633c;
        arrayList.remove(((y) e0Var).f18955a);
        if (!identityHashMap.isEmpty()) {
            C();
        }
        if (mVar.f18636f && arrayList.isEmpty()) {
            this.q.remove(mVar);
            g gVar = (g) this.f18415h.remove(mVar);
            gVar.getClass();
            a aVar = (a) gVar.f18413a;
            aVar.q(gVar.b);
            androidx.appcompat.view.f fVar = gVar.f18414c;
            aVar.u(fVar);
            aVar.s(fVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        Pair pair = (Pair) h0Var.f18409a;
        Object obj = pair.first;
        h0 h0VarB = h0Var.b(pair.second);
        m mVar = (m) this.p.get(obj);
        if (mVar == null) {
            mVar = new m(new k());
            mVar.f18636f = true;
            y(mVar, mVar.f18632a);
        }
        this.q.add(mVar);
        g gVar = (g) this.f18415h.get(mVar);
        gVar.getClass();
        ((a) gVar.f18413a).k(gVar.b);
        mVar.f18633c.add(h0VarB);
        y yVarZ = mVar.f18632a.c(h0VarB, nVar, j2);
        this.o.put(yVarZ, mVar);
        C();
        return yVarZ;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final synchronized c2 f() {
        j1 j1VarG;
        try {
            int length = this.t.getLength();
            int size = this.f18642k.size();
            j1VarG = this.t;
            if (length != size) {
                j1VarG = j1VarG.e().g(0, this.f18642k.size());
            }
        } catch (Throwable th) {
            throw th;
        }
        return new j(this.f18642k, j1VarG);
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final void i() {
        super.i();
        this.q.clear();
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final void l() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public final synchronized void o(com.google.android.exoplayer2.upstream.q qVar) {
        try {
            this.f18417j = qVar;
            this.f18416i = com.google.android.exoplayer2.util.x.l(null);
            this.f18644m = new Handler(new i(this, 0));
            if (this.f18642k.isEmpty()) {
                F();
            } else {
                this.t = this.t.g(0, this.f18642k.size());
                z(0, this.f18642k);
                E(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final synchronized void r() {
        try {
            super.r();
            this.n.clear();
            this.q.clear();
            this.p.clear();
            this.t = this.t.e();
            Handler handler = this.f18644m;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f18644m = null;
            }
            this.r = false;
            this.s.clear();
            D(this.f18643l);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final h0 v(Object obj, h0 h0Var) {
        m mVar = (m) obj;
        for (int i2 = 0; i2 < mVar.f18633c.size(); i2++) {
            if (((h0) mVar.f18633c.get(i2)).f18411d == h0Var.f18411d) {
                return h0Var.b(Pair.create(mVar.b, h0Var.f18409a));
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.h
    public final int w(int i2, Object obj) {
        return i2 + ((m) obj).f18635e;
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void x(Object obj, a aVar, c2 c2Var) {
        m mVar = (m) obj;
        int i2 = mVar.f18634d + 1;
        ArrayList arrayList = this.n;
        if (i2 < arrayList.size()) {
            int iO = c2Var.o() - (((m) arrayList.get(mVar.f18634d + 1)).f18635e - mVar.f18635e);
            if (iO != 0) {
                B(mVar.f18634d + 1, 0, iO);
            }
        }
        E(null);
    }

    public final void z(int i2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            int i3 = i2 + 1;
            ArrayList arrayList2 = this.n;
            if (i2 > 0) {
                m mVar2 = (m) arrayList2.get(i2 - 1);
                int iO = mVar2.f18632a.o.b.o() + mVar2.f18635e;
                mVar.f18634d = i2;
                mVar.f18635e = iO;
                mVar.f18636f = false;
                mVar.f18633c.clear();
            } else {
                mVar.f18634d = i2;
                mVar.f18635e = 0;
                mVar.f18636f = false;
                mVar.f18633c.clear();
            }
            B(i2, 1, mVar.f18632a.o.b.o());
            arrayList2.add(i2, mVar);
            this.p.put(mVar.b, mVar);
            y(mVar, mVar.f18632a);
            if (this.b.isEmpty() || !this.o.isEmpty()) {
                g gVar = (g) this.f18415h.get(mVar);
                gVar.getClass();
                ((a) gVar.f18413a).h(gVar.b);
            } else {
                this.q.add(mVar);
            }
            i2 = i3;
        }
    }
}

package org.mobilenativefoundation.store.cache5;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h[] f90399a = {g.f90395c, g.f90396d, g.f90398f, g.f90397e};

    public static void a(m mVar, m mVar2) {
        mVar2.getClass();
        mVar2.l(mVar.n());
        m mVarA = mVar.a();
        mVarA.p(mVar2);
        mVar2.k(mVarA);
        m mVarG = mVar.g();
        mVar2.p(mVarG);
        mVarG.k(mVar2);
        k kVar = k.f90401a;
        mVar.p(kVar);
        mVar.k(kVar);
    }

    public static void c(m mVar, m mVar2) {
        mVar2.getClass();
        mVar2.o(mVar.j());
        m mVarH = mVar.h();
        mVarH.f(mVar2);
        mVar2.b(mVarH);
        m mVarC = mVar.c();
        mVar2.f(mVarC);
        mVarC.b(mVar2);
        k kVar = k.f90401a;
        mVar.f(kVar);
        mVar.b(kVar);
    }

    public m b(coil.network.b bVar, m mVar, m mVar2) {
        return d(mVar.getKey(), mVar.i(), mVar2);
    }

    public abstract m d(Object obj, int i2, m mVar);
}

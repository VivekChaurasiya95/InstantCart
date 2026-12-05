package org.mobilenativefoundation.store.cache5;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f90395c = new g(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f90396d = new g(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f90397e = new g(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f90398f = new g(3);
    public final /* synthetic */ int b;

    public /* synthetic */ g(int i2) {
        this.b = i2;
    }

    @Override // org.mobilenativefoundation.store.cache5.h
    public m b(coil.network.b bVar, m mVar, m mVar2) {
        switch (this.b) {
            case 1:
                m mVarD = d(mVar.getKey(), mVar.i(), mVar2);
                h.a(mVar, mVarD);
                return mVarD;
            case 2:
                m mVarD2 = d(mVar.getKey(), mVar.i(), mVar2);
                h.a(mVar, mVarD2);
                h.c(mVar, mVarD2);
                return mVarD2;
            case 3:
                m mVarD3 = d(mVar.getKey(), mVar.i(), mVar2);
                h.c(mVar, mVarD3);
                return mVarD3;
            default:
                return super.b(bVar, mVar, mVar2);
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.h
    public final m d(Object obj, int i2, m mVar) {
        int i3 = this.b;
        obj.getClass();
        switch (i3) {
            case 0:
                return new q(obj, i2, mVar);
            case 1:
                o oVar = new o(obj, i2, mVar, 0);
                kotlinx.atomicfu.b bVar = new kotlinx.atomicfu.b();
                bVar.f87603a = Long.MAX_VALUE;
                oVar.f90404f = bVar.f87603a;
                k kVar = k.f90401a;
                oVar.f90405g = kVar;
                oVar.f90406h = kVar;
                return oVar;
            case 2:
                p pVar = new p(obj, i2, mVar);
                kotlinx.atomicfu.b bVar2 = new kotlinx.atomicfu.b();
                bVar2.f87603a = Long.MAX_VALUE;
                pVar.f90407e = bVar2.f87603a;
                k kVar2 = k.f90401a;
                pVar.f90408f = kVar2;
                pVar.f90409g = kVar2;
                kotlinx.atomicfu.b bVar3 = new kotlinx.atomicfu.b();
                bVar3.f87603a = Long.MAX_VALUE;
                pVar.f90410h = bVar3.f87603a;
                pVar.f90411i = kVar2;
                pVar.f90412j = kVar2;
                return pVar;
            default:
                o oVar2 = new o(obj, i2, mVar, 1);
                kotlinx.atomicfu.b bVar4 = new kotlinx.atomicfu.b();
                bVar4.f87603a = Long.MAX_VALUE;
                oVar2.f90404f = bVar4.f87603a;
                k kVar3 = k.f90401a;
                oVar2.f90405g = kVar3;
                oVar2.f90406h = kVar3;
                return oVar2;
        }
    }
}

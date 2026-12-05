package org.mobilenativefoundation.store.cache5;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f90400a;

    public i(a aVar) {
        this.f90400a = new u(aVar);
    }

    public final Object a(Object obj) {
        obj.getClass();
        u uVar = this.f90400a;
        uVar.getClass();
        int iF = u.f(obj);
        coil.network.b bVar = uVar.f90421c[uVar.f90420a & (iF >>> uVar.b)];
        bVar.getClass();
        try {
            if (((kotlinx.atomicfu.a) bVar.f13310f).f87602a != 0) {
                long jLongValue = ((Number) ((u) bVar.f13308d).f90426h.invoke()).longValue();
                m mVarH = bVar.h(jLongValue, obj, iF);
                if (mVarH == null) {
                    return null;
                }
                s sVarD = mVarH.d();
                Object obj2 = sVarD != null ? sVarD.get() : null;
                if (obj2 != null) {
                    if (((u) bVar.f13308d).c()) {
                        mVarH.l(jLongValue);
                    }
                    ((l) bVar.f13312h).add(mVarH);
                    return obj2;
                }
            }
            return null;
        } finally {
            bVar.i();
        }
    }
}

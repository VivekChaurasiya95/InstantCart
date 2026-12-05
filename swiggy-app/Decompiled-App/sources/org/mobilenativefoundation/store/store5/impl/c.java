package org.mobilenativefoundation.store.store5.impl;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.z;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.q;
import org.mobilenativefoundation.store.cache5.RemovalCause;
import org.mobilenativefoundation.store.cache5.i;
import org.mobilenativefoundation.store.cache5.j;
import org.mobilenativefoundation.store.cache5.m;
import org.mobilenativefoundation.store.cache5.n;
import org.mobilenativefoundation.store.cache5.s;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements org.mobilenativefoundation.store.store5.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f90602c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f90603a;
    public final a b;

    static {
        co.touchlab.kermit.f fVar = co.touchlab.kermit.f.b;
        List listC = z.c(new co.touchlab.kermit.b(co.touchlab.kermit.c.f12958a));
        fVar.getClass();
        listC.getClass();
        co.touchlab.kermit.e eVar = fVar.f12961a;
        synchronized (eVar) {
            eVar.f12960a = listC;
        }
        synchronized (co.touchlab.kermit.d.f12959a) {
        }
    }

    public c(io.github.jamsesso.jsonlogic.evaluator.b bVar, in.swiggy.dls.componentkit.snackbar.helpers.c cVar, i iVar) {
        this.f90603a = iVar;
        this.b = new a(bVar, null, cVar);
    }

    public final Unit a() {
        i iVar = this.f90603a;
        if (iVar != null) {
            for (coil.network.b bVar : iVar.f90400a.f90421c) {
                if (bVar != null && ((kotlinx.atomicfu.a) bVar.f13310f).f87602a != 0) {
                    ((ReentrantLock) bVar.f13309e).lock();
                    try {
                        n nVar = (n) ((kotlinx.atomicfu.c) bVar.f13311g).f87604a;
                        int i2 = nVar.f90402a;
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (m mVarA = nVar.a(i3); mVarA != null; mVarA = mVarA.m()) {
                                s sVarD = mVarA.d();
                                sVarD.getClass();
                                if (sVarD.a()) {
                                    RemovalCause removalCause = RemovalCause.EXPLICIT;
                                    mVarA.getKey();
                                    mVarA.i();
                                    bVar.d(mVarA.d());
                                }
                            }
                        }
                        int i4 = nVar.f90402a;
                        for (int i5 = 0; i5 < i4; i5++) {
                            nVar.b(i5, null);
                        }
                        ((j) bVar.f13314j).clear();
                        ((j) bVar.f13315k).clear();
                        ((kotlinx.atomicfu.a) bVar.f13313i).f87602a = 0;
                        ((kotlinx.atomicfu.a) bVar.f13310f).f87602a = 0;
                        ((ReentrantLock) bVar.f13309e).unlock();
                    } catch (Throwable th) {
                        ((ReentrantLock) bVar.f13309e).unlock();
                        throw th;
                    }
                }
            }
        }
        return Unit.f87273a;
    }

    public final q b(org.mobilenativefoundation.store.store5.h hVar) {
        return new q(new f0(new RealStore$stream$1(null, hVar, this)), new RealStore$stream$2(null, hVar, this), 3);
    }
}

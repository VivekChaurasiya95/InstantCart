package org.mobilenativefoundation.store.store5.impl;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import org.mobilenativefoundation.store.cache5.RemovalCause;
import org.mobilenativefoundation.store.cache5.s;
import org.mobilenativefoundation.store.cache5.u;
import org.mobilenativefoundation.store.store5.i;
import org.mobilenativefoundation.store.store5.m;
import org.mobilenativefoundation.store.store5.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$stream$2", f = "RealStore.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Output", "Lorg/mobilenativefoundation/store/store5/m;", "it", "", "<anonymous>", "(Lorg/mobilenativefoundation/store/store5/m;)V"}, k = 3, mv = {2, 0, 0})
final class RealStore$stream$2 extends SuspendLambda implements Function2<m, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90571a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ org.mobilenativefoundation.store.store5.h f90572c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$stream$2(kotlin.coroutines.d dVar, org.mobilenativefoundation.store.store5.h hVar, c cVar) {
        super(2, dVar);
        this.b = cVar;
        this.f90572c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RealStore$stream$2 realStore$stream$2 = new RealStore$stream$2(dVar, this.f90572c, this.b);
        realStore$stream$2.f90571a = obj;
        return realStore$stream$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealStore$stream$2) create((m) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        m mVar = (m) this.f90571a;
        if (!Intrinsics.e(mVar.a(), n.f90623a)) {
            Object obj2 = mVar instanceof i ? ((i) mVar).f90518a : null;
            if (obj2 != null) {
                c cVar = this.b;
                org.mobilenativefoundation.store.store5.h hVar = this.f90572c;
                org.mobilenativefoundation.store.cache5.i iVar = cVar.f90603a;
                if (iVar != null) {
                    Object obj3 = hVar.f90517a;
                    obj3.getClass();
                    u uVar = iVar.f90400a;
                    uVar.getClass();
                    int iF = u.f(obj3);
                    coil.network.b bVar = uVar.f90421c[uVar.f90420a & (iF >>> uVar.b)];
                    bVar.getClass();
                    ((ReentrantLock) bVar.f13309e).lock();
                    try {
                        long jLongValue = ((Number) ((u) bVar.f13308d).f90426h.invoke()).longValue();
                        bVar.k(jLongValue);
                        if (((kotlinx.atomicfu.a) bVar.f13310f).f87602a + 1 > bVar.f13307c) {
                            bVar.f();
                        }
                        org.mobilenativefoundation.store.cache5.n nVar = (org.mobilenativefoundation.store.cache5.n) ((kotlinx.atomicfu.c) bVar.f13311g).f87604a;
                        int i3 = iF & (nVar.f90402a - 1);
                        org.mobilenativefoundation.store.cache5.m mVarA = nVar.a(i3);
                        while (true) {
                            if (mVarA == null) {
                                org.mobilenativefoundation.store.cache5.m mVarD = ((u) bVar.f13308d).f90427i.d(obj3, iF, mVarA);
                                bVar.l(mVarD, obj3, obj2, jLongValue);
                                nVar.b(i3, mVarD);
                                kotlinx.atomicfu.a aVar = (kotlinx.atomicfu.a) bVar.f13310f;
                                aVar.getClass();
                                kotlinx.atomicfu.a.b.getAndAdd(aVar, 1);
                                bVar.e(mVarD);
                                break;
                            }
                            Object key = mVarA.getKey();
                            if (mVarA.i() == iF && obj3.equals(key)) {
                                s sVarD = mVarA.d();
                                sVarD.getClass();
                                if (sVarD.get() != null) {
                                    RemovalCause removalCause = RemovalCause.EXPLICIT;
                                    bVar.d(sVarD);
                                    bVar.l(mVarA, obj3, obj2, jLongValue);
                                    bVar.e(mVarA);
                                    break;
                                }
                                if (sVarD.a()) {
                                    RemovalCause removalCause2 = RemovalCause.EXPLICIT;
                                    bVar.d(sVarD);
                                    bVar.l(mVarA, obj3, obj2, jLongValue);
                                    i2 = ((kotlinx.atomicfu.a) bVar.f13310f).f87602a;
                                } else {
                                    bVar.l(mVarA, obj3, obj2, jLongValue);
                                    i2 = ((kotlinx.atomicfu.a) bVar.f13310f).f87602a + 1;
                                }
                                ((kotlinx.atomicfu.a) bVar.f13310f).f87602a = i2;
                                bVar.e(mVarA);
                                break;
                            }
                            mVarA = mVarA.m();
                        }
                    } finally {
                        ((ReentrantLock) bVar.f13309e).unlock();
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}

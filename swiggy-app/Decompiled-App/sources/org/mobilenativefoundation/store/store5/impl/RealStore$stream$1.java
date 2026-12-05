package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.q;
import org.mobilenativefoundation.store.store5.CacheType;
import org.mobilenativefoundation.store.store5.i;
import org.mobilenativefoundation.store.store5.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$stream$1", f = "RealStore.kt", l = {85, 94, 101, 130}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Output", "Lkotlinx/coroutines/flow/h;", "Lorg/mobilenativefoundation/store/store5/m;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
final class RealStore$stream$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f90557a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f90558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ org.mobilenativefoundation.store.store5.h f90559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f90560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$stream$1(kotlin.coroutines.d dVar, org.mobilenativefoundation.store.store5.h hVar, c cVar) {
        super(2, dVar);
        this.f90559d = hVar;
        this.f90560e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RealStore$stream$1 realStore$stream$1 = new RealStore$stream$1(dVar, this.f90559d, this.f90560e);
        realStore$stream$1.f90558c = obj;
        return realStore$stream$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealStore$stream$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e A[PHI: r2 r6
  0x006e: PHI (r2v6 java.lang.Object) = (r2v2 java.lang.Object), (r2v12 java.lang.Object) binds: [B:23:0x0067, B:25:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r6v3 kotlinx.coroutines.flow.h) = (r6v1 kotlinx.coroutines.flow.h), (r6v6 kotlinx.coroutines.flow.h) binds: [B:23:0x0067, B:25:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        if (kotlinx.coroutines.flow.i.j(r2, r13, r12) == r1) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar;
        Object objA;
        boolean z;
        boolean z2;
        Object obj2;
        kotlinx.coroutines.flow.h hVar2;
        i iVar;
        Object obj3;
        n nVar = n.f90623a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        org.mobilenativefoundation.store.store5.h hVar3 = this.f90559d;
        c cVar = this.f90560e;
        boolean z3 = false;
        if (i2 == 0) {
            l.b(obj);
            hVar = (kotlinx.coroutines.flow.h) this.f90558c;
            CacheType cacheType = CacheType.MEMORY;
            cacheType.getClass();
            cacheType.getFlag();
            org.mobilenativefoundation.store.cache5.i iVar2 = cVar.f90603a;
            objA = iVar2 != null ? iVar2.a(hVar3.f90517a) : null;
            if (objA == null) {
                z2 = false;
            }
            if (objA != null) {
                objA = null;
            } else {
                objA = null;
            }
            if (objA != null) {
                iVar = new i(objA, nVar);
                this.f90558c = hVar;
                this.f90557a = objA;
                this.b = 2;
                if (hVar.emit(iVar, this) != coroutineSingletons) {
                    obj3 = objA;
                    hVar2 = hVar;
                    obj2 = obj3;
                    if (!hVar3.b) {
                        z3 = true;
                    }
                    a aVar = cVar.b;
                    Object obj4 = hVar3.f90517a;
                    aVar.getClass();
                    obj4.getClass();
                    f0 f0Var = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar, obj4, z3, null))), null, obj2, cVar, hVar3));
                    this.f90558c = null;
                    this.f90557a = null;
                    this.b = 4;
                }
            } else {
                kotlinx.coroutines.flow.h hVar4 = hVar;
                obj2 = objA;
                hVar2 = hVar4;
                if (!hVar3.b) {
                    z3 = true;
                }
                a aVar2 = cVar.b;
                Object obj5 = hVar3.f90517a;
                aVar2.getClass();
                obj5.getClass();
                f0 f0Var2 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar2, obj5, z3, null))), null, obj2, cVar, hVar3));
                this.f90558c = null;
                this.f90557a = null;
                this.b = 4;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            objA = this.f90557a;
            hVar = (kotlinx.coroutines.flow.h) this.f90558c;
            l.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                z = true;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (objA != null || z2) {
                objA = null;
            }
            if (objA != null) {
                iVar = new i(objA, nVar);
                this.f90558c = hVar;
                this.f90557a = objA;
                this.b = 2;
                if (hVar.emit(iVar, this) != coroutineSingletons) {
                    obj3 = objA;
                    hVar2 = hVar;
                    obj2 = obj3;
                    if (!hVar3.b) {
                        z3 = true;
                    }
                    a aVar3 = cVar.b;
                    Object obj6 = hVar3.f90517a;
                    aVar3.getClass();
                    obj6.getClass();
                    f0 f0Var3 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar3, obj6, z3, null))), null, obj2, cVar, hVar3));
                    this.f90558c = null;
                    this.f90557a = null;
                    this.b = 4;
                }
            } else {
                kotlinx.coroutines.flow.h hVar5 = hVar;
                obj2 = objA;
                hVar2 = hVar5;
                if (!hVar3.b) {
                    z3 = true;
                }
                a aVar4 = cVar.b;
                Object obj7 = hVar3.f90517a;
                aVar4.getClass();
                obj7.getClass();
                f0 f0Var4 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar4, obj7, z3, null))), null, obj2, cVar, hVar3));
                this.f90558c = null;
                this.f90557a = null;
                this.b = 4;
            }
            return coroutineSingletons;
        }
        if (i2 == 2) {
            obj3 = this.f90557a;
            hVar2 = (kotlinx.coroutines.flow.h) this.f90558c;
            l.b(obj);
            obj2 = obj3;
            if (!hVar3.b && obj2 != null) {
                z3 = true;
            }
            a aVar5 = cVar.b;
            Object obj8 = hVar3.f90517a;
            aVar5.getClass();
            obj8.getClass();
            f0 f0Var5 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar5, obj8, z3, null))), null, obj2, cVar, hVar3));
            this.f90558c = null;
            this.f90557a = null;
            this.b = 4;
        } else {
            if (i2 == 3) {
                l.b(obj);
                return Unit.f87273a;
            }
            if (i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        z = false;
        if (z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (objA != null) {
            objA = null;
        } else {
            objA = null;
        }
        if (objA != null) {
            iVar = new i(objA, nVar);
            this.f90558c = hVar;
            this.f90557a = objA;
            this.b = 2;
            if (hVar.emit(iVar, this) != coroutineSingletons) {
                obj3 = objA;
                hVar2 = hVar;
                obj2 = obj3;
                if (!hVar3.b) {
                    z3 = true;
                }
                a aVar6 = cVar.b;
                Object obj9 = hVar3.f90517a;
                aVar6.getClass();
                obj9.getClass();
                f0 f0Var6 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar6, obj9, z3, null))), null, obj2, cVar, hVar3));
                this.f90558c = null;
                this.f90557a = null;
                this.b = 4;
            }
        } else {
            kotlinx.coroutines.flow.h hVar6 = hVar;
            obj2 = objA;
            hVar2 = hVar6;
            if (!hVar3.b) {
                z3 = true;
            }
            a aVar7 = cVar.b;
            Object obj10 = hVar3.f90517a;
            aVar7.getClass();
            obj10.getClass();
            f0 f0Var7 = new f0(new RealStore$stream$1$invokeSuspend$$inlined$transform$2(new q(new RealStore$createNetworkFlow$1(null, z3, null), new f0(new FetcherController$getFetcher$1(aVar7, obj10, z3, null))), null, obj2, cVar, hVar3));
            this.f90558c = null;
            this.f90557a = null;
            this.b = 4;
        }
        return coroutineSingletons;
    }
}

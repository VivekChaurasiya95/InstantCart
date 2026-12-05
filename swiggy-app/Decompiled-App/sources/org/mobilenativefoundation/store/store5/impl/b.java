package org.mobilenativefoundation.store.store5.impl;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.t;
import org.mobilenativefoundation.store.store5.SourceOfTruth$ReadException;
import org.mobilenativefoundation.store.store5.i;
import org.mobilenativefoundation.store.store5.j;
import org.mobilenativefoundation.store.store5.k;
import org.mobilenativefoundation.store.store5.m;
import org.mobilenativefoundation.store.store5.o;
import org.mobilenativefoundation.store.store5.p;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f90596a;
    public final /* synthetic */ LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ org.mobilenativefoundation.store.store5.h f90597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f90598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f90599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f90600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f90601g;

    public b(kotlinx.coroutines.flow.h hVar, LinkedHashMap linkedHashMap, org.mobilenativefoundation.store.store5.h hVar2, boolean z, Ref$BooleanRef ref$BooleanRef, t tVar, c cVar, t tVar2) {
        this.b = linkedHashMap;
        this.f90597c = hVar2;
        this.f90598d = z;
        this.f90599e = ref$BooleanRef;
        this.f90600f = tVar;
        this.f90601g = tVar2;
        this.f90596a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011c A[PHI: r4 r10 r12 r13
  0x011c: PHI (r4v4 org.mobilenativefoundation.store.store5.p) = 
  (r4v2 org.mobilenativefoundation.store.store5.p)
  (r4v2 org.mobilenativefoundation.store.store5.p)
  (r4v6 org.mobilenativefoundation.store.store5.p)
 binds: [B:70:0x0110, B:71:0x0112, B:74:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r10v1 kotlinx.coroutines.flow.h) = (r10v0 kotlinx.coroutines.flow.h), (r10v0 kotlinx.coroutines.flow.h), (r10v3 kotlinx.coroutines.flow.h) binds: [B:70:0x0110, B:71:0x0112, B:74:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r12v11 'this' org.mobilenativefoundation.store.store5.impl.b) = 
  (r12v0 'this' org.mobilenativefoundation.store.store5.impl.b A[IMMUTABLE_TYPE, THIS])
  (r12v0 'this' org.mobilenativefoundation.store.store5.impl.b A[IMMUTABLE_TYPE, THIS])
  (r12v18 'this' org.mobilenativefoundation.store.store5.impl.b)
 binds: [B:70:0x0110, B:71:0x0112, B:74:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r13v10 org.mobilenativefoundation.store.store5.m) = 
  (r13v4 org.mobilenativefoundation.store.store5.m)
  (r13v4 org.mobilenativefoundation.store.store5.m)
  (r13v12 org.mobilenativefoundation.store.store5.m)
 binds: [B:70:0x0110, B:71:0x0112, B:74:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x013c  */
    /* JADX WARN: Code duplicated, block: B:84:0x013e A[PHI: r0 r5 r13
  0x013e: PHI (r0v7 org.mobilenativefoundation.store.store5.impl.b) = (r0v6 org.mobilenativefoundation.store.store5.impl.b), (r0v8 org.mobilenativefoundation.store.store5.impl.b) binds: [B:78:0x011e, B:83:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r5v3 int) = (r5v2 int), (r5v4 int) binds: [B:78:0x011e, B:83:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r13v13 org.mobilenativefoundation.store.store5.m) = (r13v11 org.mobilenativefoundation.store.store5.m), (r13v16 org.mobilenativefoundation.store.store5.m) binds: [B:78:0x011e, B:83:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x014c  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c8, code lost:
    
        if (r10.emit(r14, r1) == r2) goto L94;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        RealStore$diskNetworkCombined$$inlined$transform$1$1$1 realStore$diskNetworkCombined$$inlined$transform$1$1$1;
        kotlinx.coroutines.flow.h hVar;
        m mVar;
        b bVar;
        m mVar2;
        boolean zBooleanValue;
        b bVar2;
        i iVar;
        int i2;
        Object obj2 = this.f90597c.f90517a;
        if (dVar instanceof RealStore$diskNetworkCombined$$inlined$transform$1$1$1) {
            realStore$diskNetworkCombined$$inlined$transform$1$1$1 = (RealStore$diskNetworkCombined$$inlined$transform$1$1$1) dVar;
            int i3 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.b;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realStore$diskNetworkCombined$$inlined$transform$1$1$1.b = i3 - Integer.MIN_VALUE;
            } else {
                realStore$diskNetworkCombined$$inlined$transform$1$1$1 = new RealStore$diskNetworkCombined$$inlined$transform$1$1$1(this, dVar);
            }
        } else {
            realStore$diskNetworkCombined$$inlined$transform$1$1$1 = new RealStore$diskNetworkCombined$$inlined$transform$1$1$1(this, dVar);
        }
        Object obj3 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90551a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.b;
        p oVar = null;
        int i5 = 0;
        if (i4 == 0) {
            l.b(obj3);
            org.mobilenativefoundation.store.store5.impl.operators.c cVar = (org.mobilenativefoundation.store.store5.impl.operators.c) obj;
            boolean z = cVar instanceof org.mobilenativefoundation.store.store5.impl.operators.a;
            LinkedHashMap linkedHashMap = this.b;
            Ref$BooleanRef ref$BooleanRef = this.f90599e;
            hVar = this.f90596a;
            if (z) {
                Object obj4 = ((org.mobilenativefoundation.store.store5.impl.operators.a) cVar).f90617a;
                m mVar3 = (m) obj4;
                p pVarA = mVar3.a();
                pVarA.getClass();
                linkedHashMap.put(obj2, ((o) pVarA).f90624a);
                boolean z2 = obj4 instanceof j;
                if (z2 && this.f90598d) {
                    ref$BooleanRef.f87424a = true;
                } else if ((obj4 instanceof i) || (obj4 instanceof org.mobilenativefoundation.store.store5.l)) {
                    ref$BooleanRef.f87424a = false;
                }
                boolean z3 = obj4 instanceof i;
                if (z3 || (obj4 instanceof org.mobilenativefoundation.store.store5.l) || z2) {
                    this.f90600f.W(Unit.f87273a);
                }
                if (!z3) {
                    mVar3.getClass();
                    if (!(mVar3 instanceof j) && !(mVar3 instanceof k) && !(mVar3 instanceof org.mobilenativefoundation.store.store5.l)) {
                        if (mVar3 instanceof i) {
                            kotlinx.io.a.s("cannot swap type for StoreResponse.Data");
                            return null;
                        }
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    realStore$diskNetworkCombined$$inlined$transform$1$1$1.b = 1;
                }
            } else {
                if (!(cVar instanceof org.mobilenativefoundation.store.store5.impl.operators.b)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                mVar = (m) ((org.mobilenativefoundation.store.store5.impl.operators.b) cVar).f90618a;
                if (mVar instanceof i) {
                    if (!ref$BooleanRef.f87424a || (((i) mVar).b instanceof o)) {
                        i iVar2 = (i) mVar;
                        oVar = iVar2.b;
                        boolean z4 = oVar instanceof o;
                        if (z4) {
                            oVar = new o((String) linkedHashMap.get(obj2));
                        }
                        Object obj5 = iVar2.f90518a;
                        int i6 = c.f90602c;
                        if (obj5 != null || z4) {
                            i5 = 1;
                        } else {
                            if (obj5 != null) {
                                zBooleanValue = true;
                                if (zBooleanValue) {
                                    i5 = 1;
                                }
                            }
                            if (bVar2.f90597c.b) {
                                bVar2.f90601g.W(Unit.f87273a);
                            } else {
                                bVar2.f90601g.W(Unit.f87273a);
                            }
                        }
                        bVar2 = this;
                        if (i5 != 0) {
                            Object obj6 = ((i) mVar).f90518a;
                            oVar.getClass();
                            iVar = new i(obj6, oVar);
                            realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d = bVar2;
                            realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e = mVar;
                            realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90555f = i5;
                            realStore$diskNetworkCombined$$inlined$transform$1$1$1.b = 3;
                            if (hVar.emit(iVar, realStore$diskNetworkCombined$$inlined$transform$1$1$1) != coroutineSingletons) {
                                i2 = i5;
                                i5 = i2;
                                if (bVar2.f90597c.b) {
                                    bVar2.f90601g.W(Unit.f87273a);
                                } else {
                                    bVar2.f90601g.W(Unit.f87273a);
                                }
                            }
                            return coroutineSingletons;
                        }
                        if (bVar2.f90597c.b) {
                            bVar2.f90601g.W(Unit.f87273a);
                        } else {
                            bVar2.f90601g.W(Unit.f87273a);
                        }
                    }
                } else {
                    if (mVar instanceof j) {
                        realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d = this;
                        realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e = mVar;
                        realStore$diskNetworkCombined$$inlined$transform$1$1$1.b = 4;
                        if (hVar.emit(mVar, realStore$diskNetworkCombined$$inlined$transform$1$1$1) != coroutineSingletons) {
                            bVar = this;
                            mVar2 = mVar;
                            if (mVar2 instanceof j) {
                                bVar.f90601g.W(Unit.f87273a);
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (!(mVar instanceof k) && !(mVar instanceof org.mobilenativefoundation.store.store5.l)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                }
            }
        } else if (i4 != 1) {
            if (i4 == 2) {
                kotlinx.coroutines.flow.h hVar2 = (kotlinx.coroutines.flow.h) realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e;
                b bVar3 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d;
                l.b(obj3);
                zBooleanValue = ((Boolean) obj3).booleanValue();
                hVar = hVar2;
                this = bVar3;
                mVar = null;
                if (zBooleanValue) {
                    i5 = 1;
                }
                bVar2 = this;
                if (i5 != 0) {
                    Object obj7 = ((i) mVar).f90518a;
                    oVar.getClass();
                    iVar = new i(obj7, oVar);
                    realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d = bVar2;
                    realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e = mVar;
                    realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90555f = i5;
                    realStore$diskNetworkCombined$$inlined$transform$1$1$1.b = 3;
                    if (hVar.emit(iVar, realStore$diskNetworkCombined$$inlined$transform$1$1$1) != coroutineSingletons) {
                        i2 = i5;
                    }
                    return coroutineSingletons;
                }
                if (bVar2.f90597c.b || ((i) mVar).f90518a == null || i5 == 0) {
                    bVar2.f90601g.W(Unit.f87273a);
                }
            } else if (i4 == 3) {
                i2 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90555f;
                mVar = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e;
                bVar2 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d;
                l.b(obj3);
            } else {
                if (i4 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mVar2 = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90554e;
                bVar = realStore$diskNetworkCombined$$inlined$transform$1$1$1.f90553d;
                l.b(obj3);
                if ((mVar2 instanceof j) && (((j) mVar2).f90620a instanceof SourceOfTruth$ReadException)) {
                    bVar.f90601g.W(Unit.f87273a);
                }
            }
            i5 = i2;
            if (bVar2.f90597c.b) {
                bVar2.f90601g.W(Unit.f87273a);
            } else {
                bVar2.f90601g.W(Unit.f87273a);
            }
        } else {
            l.b(obj3);
        }
        return Unit.f87273a;
    }
}

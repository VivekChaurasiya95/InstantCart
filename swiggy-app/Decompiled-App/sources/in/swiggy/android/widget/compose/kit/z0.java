package in.swiggy.android.widget.compose.kit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 implements androidx.compose.foundation.gestures.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.d0 f70005a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70006c;

    public z0(androidx.compose.foundation.lazy.d0 d0Var, int i2, boolean z) {
        this.f70005a = d0Var;
        this.b = i2;
        this.f70006c = z;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:124:0x0207  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138 A[PHI: r2
  0x0138: PHI (r2v28 java.lang.Integer) = (r2v7 java.lang.Integer), (r2v22 java.lang.Integer) binds: [B:77:0x0136, B:117:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0231, code lost:
    
        if (r0 == r8) goto L137;
     */
    @Override // androidx.compose.foundation.gestures.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(androidx.compose.foundation.gestures.h1 h1Var, float f2, kotlin.coroutines.d dVar) {
        StartSnapFlingBehavior$performFling$1 startSnapFlingBehavior$performFling$1;
        Object next;
        Integer numValueOf;
        int iIntValue;
        Object next2;
        androidx.compose.foundation.lazy.v vVarL;
        Object next3;
        Object objB;
        int iIntValue2;
        androidx.compose.foundation.lazy.v vVar;
        int i2;
        androidx.compose.foundation.gestures.h1 h1Var2;
        int iIntValue3;
        androidx.compose.foundation.gestures.h1 h1Var3 = h1Var;
        float f3 = f2;
        if (dVar instanceof StartSnapFlingBehavior$performFling$1) {
            startSnapFlingBehavior$performFling$1 = (StartSnapFlingBehavior$performFling$1) dVar;
            int i3 = startSnapFlingBehavior$performFling$1.f69842f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                startSnapFlingBehavior$performFling$1.f69842f = i3 - Integer.MIN_VALUE;
            } else {
                startSnapFlingBehavior$performFling$1 = new StartSnapFlingBehavior$performFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            startSnapFlingBehavior$performFling$1 = new StartSnapFlingBehavior$performFling$1(this, (ContinuationImpl) dVar);
        }
        StartSnapFlingBehavior$performFling$1 startSnapFlingBehavior$performFling$2 = startSnapFlingBehavior$performFling$1;
        Object obj = startSnapFlingBehavior$performFling$2.f69840d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = startSnapFlingBehavior$performFling$2.f69842f;
        androidx.compose.foundation.lazy.d0 d0Var = this.f70005a;
        if (i4 != 0) {
            if (i4 == 1) {
                iIntValue = startSnapFlingBehavior$performFling$2.f69839c;
                float f4 = startSnapFlingBehavior$performFling$2.b;
                androidx.compose.foundation.gestures.h1 h1Var4 = startSnapFlingBehavior$performFling$2.f69838a;
                kotlin.l.b(obj);
                f3 = f4;
                h1Var3 = h1Var4;
            } else {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        kotlin.l.b(obj);
        androidx.compose.foundation.lazy.u uVarI = d0Var.i();
        int i5 = this.b;
        if (i5 > 1) {
            List list = uVarI.f4270k;
            int i6 = uVarI.f4271l;
            if (!list.isEmpty()) {
                boolean z = this.f70006c;
                if (!z && f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (vVar = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(list)) != null && vVar.f4273a == uVarI.n - 1 && (i2 = vVar.o) >= i6 && i2 + vVar.p <= uVarI.f4272m) {
                    return new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                int i7 = i6 + (-i6);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (((androidx.compose.foundation.lazy.v) obj3).o < i7) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i8 = ((androidx.compose.foundation.lazy.v) next).o;
                        do {
                            Object next4 = it.next();
                            int i9 = ((androidx.compose.foundation.lazy.v) next4).o;
                            if (i8 < i9) {
                                i8 = i9;
                                next = next4;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                androidx.compose.foundation.lazy.v vVarL2 = (androidx.compose.foundation.lazy.v) next;
                if (vVarL2 == null && (vVarL2 = in.swiggy.android.widget.clustercard.di.a.l(uVarI)) == null) {
                    numValueOf = null;
                } else {
                    int iIntValue4 = vVarL2.f4273a;
                    if (f3 > 0.5f) {
                        iIntValue4++;
                    } else if (f3 >= -0.5f) {
                        Integer numK = in.swiggy.android.widget.clustercard.di.a.K(uVarI);
                        if (numK != null) {
                            iIntValue4 = numK.intValue();
                        }
                    } else if (vVarL2.o >= i7) {
                        iIntValue4--;
                    }
                    numValueOf = z ? Integer.valueOf(iIntValue4) : Integer.valueOf(kotlin.ranges.r.d(iIntValue4, 0, i5 - 1));
                }
                if (numValueOf == null) {
                    return new Float(f3);
                }
                iIntValue = numValueOf.intValue();
                startSnapFlingBehavior$performFling$2.f69838a = h1Var3;
                startSnapFlingBehavior$performFling$2.b = f3;
                startSnapFlingBehavior$performFling$2.f69839c = iIntValue;
                startSnapFlingBehavior$performFling$2.f69842f = 1;
                Integer numJ = in.swiggy.android.widget.clustercard.di.a.j(d0Var.i(), iIntValue);
                if (numJ != null) {
                    iIntValue2 = numJ.intValue();
                    if (iIntValue2 == 0) {
                        objB = Unit.f87273a;
                    } else {
                        objB = androidx.compose.animation.core.r.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iIntValue2, f3, androidx.compose.animation.core.c.i(120, 0, androidx.compose.animation.core.a0.f2462a, 2), new androidx.compose.foundation.gestures.u0(new Ref$FloatRef(), h1Var3, 1), startSnapFlingBehavior$performFling$2);
                        if (objB != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objB = Unit.f87273a;
                        }
                    }
                } else {
                    androidx.compose.foundation.lazy.u uVarI2 = d0Var.i();
                    List list2 = uVarI2.f4270k;
                    int i10 = uVarI2.f4271l;
                    List list3 = list2;
                    Iterator it2 = list3.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((androidx.compose.foundation.lazy.v) next2).f4273a != iIntValue);
                    androidx.compose.foundation.lazy.v vVar2 = (androidx.compose.foundation.lazy.v) next2;
                    if (vVar2 != null) {
                        numJ = Integer.valueOf(vVar2.o - (i10 + (-i10)));
                    } else {
                        Integer numK2 = in.swiggy.android.widget.clustercard.di.a.K(uVarI2);
                        if (numK2 != null) {
                            int iIntValue5 = numK2.intValue();
                            Iterator it3 = list3.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it3.next();
                            } while (((androidx.compose.foundation.lazy.v) next3).f4273a != iIntValue5);
                            vVarL = (androidx.compose.foundation.lazy.v) next3;
                            if (vVarL == null) {
                                vVarL = in.swiggy.android.widget.clustercard.di.a.l(uVarI2);
                            }
                        } else {
                            vVarL = null;
                        }
                        if (vVarL == null && (vVarL = in.swiggy.android.widget.clustercard.di.a.l(uVarI2)) == null) {
                            numJ = null;
                        } else {
                            List list4 = !list2.isEmpty() ? list2 : null;
                            if (list4 != null) {
                                Iterator it4 = list4.iterator();
                                int i11 = 0;
                                while (it4.hasNext()) {
                                    i11 += ((androidx.compose.foundation.lazy.v) it4.next()).p;
                                }
                                numJ = Integer.valueOf(((iIntValue - vVarL.f4273a) * (i11 / list2.size())) + (vVarL.o - (i10 + (-i10))));
                            } else {
                                numJ = null;
                            }
                        }
                    }
                    if (numJ != null) {
                        iIntValue2 = numJ.intValue();
                        if (iIntValue2 == 0) {
                            objB = Unit.f87273a;
                        } else {
                            objB = androidx.compose.animation.core.r.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iIntValue2, f3, androidx.compose.animation.core.c.i(120, 0, androidx.compose.animation.core.a0.f2462a, 2), new androidx.compose.foundation.gestures.u0(new Ref$FloatRef(), h1Var3, 1), startSnapFlingBehavior$performFling$2);
                            if (objB != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                objB = Unit.f87273a;
                            }
                        }
                    } else {
                        objB = Unit.f87273a;
                    }
                }
                h1Var2 = objB != obj2 ? null : null;
                return obj2;
            }
        }
        return new Float(f3);
        startSnapFlingBehavior$performFling$2.f69838a = h1Var2;
        startSnapFlingBehavior$performFling$2.b = f3;
        startSnapFlingBehavior$performFling$2.f69839c = iIntValue;
        startSnapFlingBehavior$performFling$2.f69842f = 2;
        Integer numJ2 = in.swiggy.android.widget.clustercard.di.a.j(d0Var.i(), iIntValue);
        if (numJ2 != null && (iIntValue3 = numJ2.intValue()) != 0) {
            h1Var3.a(iIntValue3);
        }
        Object obj4 = Unit.f87273a;
    }
}

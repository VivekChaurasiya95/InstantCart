package coil3.compose;

import androidx.compose.foundation.p1;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements coil3.size.g, j0 {
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f13508c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.size.g
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        ConstraintsSizeResolver$size$1 constraintsSizeResolver$size$1;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        coil3.size.c aVar;
        if (dVar instanceof ConstraintsSizeResolver$size$1) {
            constraintsSizeResolver$size$1 = (ConstraintsSizeResolver$size$1) dVar;
            int i2 = constraintsSizeResolver$size$1.f13462d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintsSizeResolver$size$1.f13462d = i2 - Integer.MIN_VALUE;
            } else {
                constraintsSizeResolver$size$1 = new ConstraintsSizeResolver$size$1(this, (ContinuationImpl) dVar);
            }
        } else {
            constraintsSizeResolver$size$1 = new ConstraintsSizeResolver$size$1(this, (ContinuationImpl) dVar);
        }
        Object obj = constraintsSizeResolver$size$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = constraintsSizeResolver$size$1.f13462d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (androidx.compose.ui.unit.b.l(this.b)) {
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                try {
                    constraintsSizeResolver$size$1.f13460a = ref$ObjectRef2;
                    constraintsSizeResolver$size$1.f13462d = 1;
                    kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(constraintsSizeResolver$size$1));
                    mVar.t();
                    ref$ObjectRef2.f87429a = mVar;
                    this.f13508c.add(mVar);
                    if (mVar.s() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef = ref$ObjectRef2;
                    ArrayList arrayList = this.f13508c;
                    u.i(arrayList).remove(ref$ObjectRef.f87429a);
                } catch (Throwable th2) {
                    ref$ObjectRef = ref$ObjectRef2;
                    th = th2;
                    ArrayList arrayList2 = this.f13508c;
                    u.i(arrayList2).remove(ref$ObjectRef.f87429a);
                    throw th;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = constraintsSizeResolver$size$1.f13460a;
            try {
                kotlin.l.b(obj);
                ArrayList arrayList3 = this.f13508c;
                u.i(arrayList3).remove(ref$ObjectRef.f87429a);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.f13508c;
                u.i(arrayList4).remove(ref$ObjectRef.f87429a);
                throw th;
            }
        }
        long j2 = this.b;
        int i4 = androidx.compose.ui.unit.b.i(j2);
        coil3.size.c aVar2 = coil3.size.b.f13847a;
        if (i4 != Integer.MAX_VALUE) {
            in.swiggy.android.nux.loginlimit.h.a(i4);
            aVar = new coil3.size.a(i4);
        } else {
            aVar = aVar2;
        }
        int iH = androidx.compose.ui.unit.b.h(j2);
        if (iH != Integer.MAX_VALUE) {
            in.swiggy.android.nux.loginlimit.h.a(iH);
            aVar2 = new coil3.size.a(iH);
        }
        return new coil3.size.f(aVar, aVar2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        q(j2);
        t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new p1(t1VarR, 6));
    }

    public final void q(long j2) {
        this.b = j2;
        if (androidx.compose.ui.unit.b.l(j2)) {
            return;
        }
        ArrayList<kotlin.coroutines.d> arrayList = this.f13508c;
        if (arrayList.isEmpty()) {
            return;
        }
        this.f13508c = new ArrayList();
        for (kotlin.coroutines.d dVar : arrayList) {
            kotlin.k kVar = Result.b;
            dVar.resumeWith(Unit.f87273a);
        }
    }
}

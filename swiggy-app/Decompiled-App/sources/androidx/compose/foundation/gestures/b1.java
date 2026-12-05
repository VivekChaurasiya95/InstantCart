package androidx.compose.foundation.gestures;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f3344a;
    public boolean b;

    public b1(j1 j1Var, boolean z) {
        this.f3344a = j1Var;
        this.b = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        if (!this.b) {
            return 0L;
        }
        j1 j1Var = this.f3344a;
        if (j1Var.f3374a.a()) {
            return 0L;
        }
        return j1Var.h(j1Var.d(j1Var.f3374a.e(j1Var.d(j1Var.g(j3)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) throws Throwable {
        ScrollableNestedScrollConnection$onPostFling$1 scrollableNestedScrollConnection$onPostFling$1;
        long jE;
        if (dVar instanceof ScrollableNestedScrollConnection$onPostFling$1) {
            scrollableNestedScrollConnection$onPostFling$1 = (ScrollableNestedScrollConnection$onPostFling$1) dVar;
            int i2 = scrollableNestedScrollConnection$onPostFling$1.f3217d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollableNestedScrollConnection$onPostFling$1.f3217d = i2 - Integer.MIN_VALUE;
            } else {
                scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, (ContinuationImpl) dVar);
        }
        Object objA = scrollableNestedScrollConnection$onPostFling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = scrollableNestedScrollConnection$onPostFling$1.f3217d;
        if (i3 == 0) {
            kotlin.l.b(objA);
            jE = 0;
            if (this.b) {
                j1 j1Var = this.f3344a;
                if (!j1Var.f3381i) {
                    scrollableNestedScrollConnection$onPostFling$1.f3215a = j3;
                    scrollableNestedScrollConnection$onPostFling$1.f3217d = 1;
                    objA = j1Var.a(j3, scrollableNestedScrollConnection$onPostFling$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                jE = androidx.compose.ui.unit.q.e(j3, jE);
            }
            return androidx.compose.ui.unit.q.a(jE);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = scrollableNestedScrollConnection$onPostFling$1.f3215a;
        kotlin.l.b(objA);
        jE = ((androidx.compose.ui.unit.q) objA).i();
        jE = androidx.compose.ui.unit.q.e(j3, jE);
        return androidx.compose.ui.unit.q.a(jE);
    }
}

package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.unit.q;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f7489a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f7490c = new Function0<d0>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.b.f7491d;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f7491d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j2, long j3, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        long jI;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPostFling$1.f7479c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.f7479c = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
        }
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$2 = nestedScrollDispatcher$dispatchPostFling$1;
        Object objO = nestedScrollDispatcher$dispatchPostFling$2.f7478a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nestedScrollDispatcher$dispatchPostFling$2.f7479c;
        if (i3 == 0) {
            l.b(objO);
            e eVar = this.f7489a;
            jI = 0;
            if ((eVar != null ? eVar.b1() : null) == null) {
                e eVar2 = this.b;
                if (eVar2 != null) {
                    nestedScrollDispatcher$dispatchPostFling$2.f7479c = 1;
                    objO = eVar2.o(j2, j3, nestedScrollDispatcher$dispatchPostFling$2);
                }
            } else {
                e eVar3 = this.f7489a;
                e eVarB1 = eVar3 != null ? eVar3.b1() : null;
                if (eVarB1 != null) {
                    nestedScrollDispatcher$dispatchPostFling$2.f7479c = 2;
                    objO = eVarB1.o(j2, j3, nestedScrollDispatcher$dispatchPostFling$2);
                }
            }
        } else if (i3 == 1) {
            l.b(objO);
            jI = ((q) objO).i();
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objO);
            jI = ((q) objO).i();
        }
        return q.a(jI);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        long jI;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPreFling$1.f7481c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.f7481c = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
        }
        Object objZ0 = nestedScrollDispatcher$dispatchPreFling$1.f7480a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nestedScrollDispatcher$dispatchPreFling$1.f7481c;
        if (i3 == 0) {
            l.b(objZ0);
            e eVar = this.f7489a;
            e eVarB1 = eVar != null ? eVar.b1() : null;
            if (eVarB1 != null) {
                nestedScrollDispatcher$dispatchPreFling$1.f7481c = 1;
                objZ0 = eVarB1.z0(j2, nestedScrollDispatcher$dispatchPreFling$1);
                if (objZ0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                jI = 0;
            }
            return q.a(jI);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(objZ0);
        jI = ((q) objZ0).i();
        return q.a(jI);
    }

    public final d0 c() {
        d0 d0Var = (d0) this.f7490c.invoke();
        if (d0Var != null) {
            return d0Var;
        }
        defpackage.e.f("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}

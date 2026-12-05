package androidx.work.impl.constraints;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.g[] f12547a;

    public i(kotlinx.coroutines.flow.g[] gVarArr) {
        this.f12547a = gVarArr;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        final kotlinx.coroutines.flow.g[] gVarArr = this.f12547a;
        Object objA = kotlinx.coroutines.flow.internal.l.a(dVar, new Function0<c[]>() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new c[gVarArr.length];
            }
        }, new WorkConstraintsTracker$track$$inlined$combine$1$3(3, null), hVar, gVarArr);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }
}

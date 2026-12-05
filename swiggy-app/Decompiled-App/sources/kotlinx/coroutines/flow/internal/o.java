package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f88035a;

    public o(kotlin.jvm.functions.c cVar) {
        this.f88035a = cVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) throws Throwable {
        FlowCoroutineKt$scopedFlow$1$1 flowCoroutineKt$scopedFlow$1$1 = new FlowCoroutineKt$scopedFlow$1$1(this.f88035a, hVar, null);
        n nVar = new n(dVar, dVar.getContext());
        Object objK0 = in.swiggy.android.feature.logout.a.k0(nVar, true, nVar, flowCoroutineKt$scopedFlow$1$1);
        return objK0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK0 : Unit.f87273a;
    }
}

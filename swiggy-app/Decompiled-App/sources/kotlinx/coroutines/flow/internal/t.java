package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.p f88039a;

    public t(kotlinx.coroutines.channels.n nVar) {
        this.f88039a = nVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Object objN = this.f88039a.n(obj, dVar);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f87273a;
    }
}

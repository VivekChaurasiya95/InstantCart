package in.swiggy.android.tejas;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $$this$catch;

    public j(kotlinx.coroutines.flow.h hVar) {
        this.$$this$catch = hVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Object objEmit = this.$$this$catch.emit((f) obj, dVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }
}

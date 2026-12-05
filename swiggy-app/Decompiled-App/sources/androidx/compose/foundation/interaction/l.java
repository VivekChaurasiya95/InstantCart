package androidx.compose.foundation.interaction;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f3508a = kotlinx.coroutines.flow.k.b(0, 16, BufferOverflow.DROP_OLDEST, 1);

    public final Object a(k kVar, kotlin.coroutines.d dVar) {
        Object objEmit = this.f3508a.emit(kVar, dVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    public final boolean b(k kVar) {
        return this.f3508a.a(kVar);
    }
}

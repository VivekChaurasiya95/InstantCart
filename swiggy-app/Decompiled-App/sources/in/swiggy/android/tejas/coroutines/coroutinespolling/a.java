package in.swiggy.android.tejas.coroutines.coroutinespolling;

import in.swiggy.android.tejas.feature.chathead.f;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements h {
    final /* synthetic */ n $$this$channelFlow;

    public a(n nVar) {
        this.$$this$channelFlow = nVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        Object objN = ((m) this.$$this$channelFlow).f87766d.n((f) obj, dVar);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f87273a;
    }
}

package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class q implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.g[] f57854a;

    public q(kotlinx.coroutines.flow.g[] gVarArr) {
        this.f57854a = gVarArr;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        Object objA = kotlinx.coroutines.flow.internal.l.a(dVar, new p(), new HomeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3(3, null), hVar, this.f57854a);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }
}

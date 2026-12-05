package in.swiggy.android.instamart.utils;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f54195a;
    public final j0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54197d;

    public g() {
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f54195a = j0VarB;
        this.b = j0VarB;
        this.f54196c = true;
    }

    public final void a() {
        this.f54196c = false;
    }

    public final void b() {
        this.f54197d = false;
    }

    public final Object c(VideoPopupState videoPopupState, SuspendLambda suspendLambda) {
        this.f54196c = videoPopupState != VideoPopupState.HIDE;
        if (!this.f54197d) {
            return Unit.f87273a;
        }
        Object objEmit = this.f54195a.emit(videoPopupState, suspendLambda);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }
}

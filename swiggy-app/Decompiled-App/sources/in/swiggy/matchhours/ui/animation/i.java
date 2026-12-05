package in.swiggy.matchhours.ui.animation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements d, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f85201a;

    public i(Function0 function0) {
        this.f85201a = function0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d) && (obj instanceof kotlin.jvm.internal.j)) {
            return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return this.f85201a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // in.swiggy.matchhours.ui.animation.d
    public final /* synthetic */ void onComplete() {
        this.f85201a.invoke();
    }
}

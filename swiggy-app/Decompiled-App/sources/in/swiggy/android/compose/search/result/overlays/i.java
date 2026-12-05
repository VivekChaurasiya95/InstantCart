package in.swiggy.android.compose.search.result.overlays;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements androidx.compose.animation.core.w, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37057a;
    public final /* synthetic */ BaseInterpolator b;

    public /* synthetic */ i(BaseInterpolator baseInterpolator, int i2) {
        this.f37057a = i2;
        this.b = baseInterpolator;
    }

    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        int i2 = this.f37057a;
        BaseInterpolator baseInterpolator = this.b;
        switch (i2) {
            case 0:
                return ((DecelerateInterpolator) baseInterpolator).getInterpolation(f2);
            case 1:
                return ((DecelerateInterpolator) baseInterpolator).getInterpolation(f2);
            default:
                return ((AccelerateDecelerateInterpolator) baseInterpolator).getInterpolation(f2);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f37057a) {
            case 0:
                if ((obj instanceof androidx.compose.animation.core.w) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof androidx.compose.animation.core.w) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof androidx.compose.animation.core.w) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f37057a;
        BaseInterpolator baseInterpolator = this.b;
        switch (i2) {
            case 0:
                return new FunctionReferenceImpl(1, (DecelerateInterpolator) baseInterpolator, DecelerateInterpolator.class, "getInterpolation", "getInterpolation(F)F", 0);
            case 1:
                return new FunctionReferenceImpl(1, (DecelerateInterpolator) baseInterpolator, DecelerateInterpolator.class, "getInterpolation", "getInterpolation(F)F", 0);
            default:
                return new FunctionReferenceImpl(1, (AccelerateDecelerateInterpolator) baseInterpolator, AccelerateDecelerateInterpolator.class, "getInterpolation", "getInterpolation(F)F", 0);
        }
    }

    public final int hashCode() {
        switch (this.f37057a) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}

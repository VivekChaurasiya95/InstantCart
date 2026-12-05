package in.swiggy.android.compose.search.result.overlays;

import android.view.animation.AccelerateInterpolator;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements androidx.compose.animation.core.w, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37060a;
    public final /* synthetic */ AccelerateInterpolator b;

    public /* synthetic */ j(AccelerateInterpolator accelerateInterpolator, int i2) {
        this.f37060a = i2;
        this.b = accelerateInterpolator;
    }

    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        int i2 = this.f37060a;
        AccelerateInterpolator accelerateInterpolator = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return accelerateInterpolator.getInterpolation(f2);
    }

    public final boolean equals(Object obj) {
        switch (this.f37060a) {
            case 0:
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
        switch (this.f37060a) {
            case 0:
                break;
        }
        return new FunctionReferenceImpl(1, this.b, AccelerateInterpolator.class, "getInterpolation", "getInterpolation(F)F", 0);
    }

    public final int hashCode() {
        switch (this.f37060a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}

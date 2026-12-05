package in.swiggy.android.mvvm.home;

import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FeedbackOrder f57874a;
    public final int b;

    public y(FeedbackOrder feedbackOrder, int i2) {
        this.f57874a = feedbackOrder;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f57874a, yVar.f57874a) && this.b == yVar.b;
    }

    public final int hashCode() {
        FeedbackOrder feedbackOrder = this.f57874a;
        return Integer.hashCode(this.b) + ((feedbackOrder == null ? 0 : feedbackOrder.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchNewFeedbackScreen(mFeedbackOrder=" + this.f57874a + ", rating=" + this.b + ")";
    }
}

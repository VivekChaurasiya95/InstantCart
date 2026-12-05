package in.swiggy.android.mvvm.home;

import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FeedbackLaunchItem f57606a;
    public final int b;

    public s(FeedbackLaunchItem feedbackLaunchItem, int i2) {
        this.f57606a = feedbackLaunchItem;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f57606a, sVar.f57606a) && this.b == sVar.b;
    }

    public final int hashCode() {
        FeedbackLaunchItem feedbackLaunchItem = this.f57606a;
        return Integer.hashCode(this.b) + ((feedbackLaunchItem == null ? 0 : feedbackLaunchItem.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchDashFeedback(feedbackLaunchItem=" + this.f57606a + ", rating=" + this.b + ")";
    }
}

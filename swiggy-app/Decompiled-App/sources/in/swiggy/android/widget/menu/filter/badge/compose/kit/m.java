package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f75275a;

    public m(Function1 function1) {
        this.f75275a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f75275a.equals(((m) obj).f75275a);
    }

    public final int hashCode() {
        return this.f75275a.hashCode();
    }

    public final String toString() {
        return "ClaimLaunchAttempt(onResult=" + this.f75275a + ")";
    }
}

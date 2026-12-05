package in.swiggy.android.accounts.components.data.footer;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f29286a;

    public e(Function0 function0) {
        function0.getClass();
        this.f29286a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f29286a, ((e) obj).f29286a);
    }

    public final int hashCode() {
        return this.f29286a.hashCode();
    }

    public final String toString() {
        return "LogoutOptionsUIState(onLogoutOptionsClickedAction=" + this.f29286a + ")";
    }
}

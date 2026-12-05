package in.swiggy.android.accounts.components.data.footer;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f29285a;

    public d(Function0 function0) {
        function0.getClass();
        this.f29285a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f29285a, ((d) obj).f29285a);
    }

    public final int hashCode() {
        return this.f29285a.hashCode();
    }

    public final String toString() {
        return "LoadMoreOrdersUIState(onLoadMoreClickAction=" + this.f29285a + ")";
    }
}

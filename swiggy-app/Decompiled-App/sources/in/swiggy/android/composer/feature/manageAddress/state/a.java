package in.swiggy.android.composer.feature.manageAddress.state;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f37969a;

    public a(Function0 function0) {
        function0.getClass();
        this.f37969a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f37969a, ((a) obj).f37969a);
    }

    public final int hashCode() {
        return this.f37969a.hashCode();
    }

    public final String toString() {
        return "AddNewAddressButtonUiState(onAddAddressClickAction=" + this.f37969a + ")";
    }
}

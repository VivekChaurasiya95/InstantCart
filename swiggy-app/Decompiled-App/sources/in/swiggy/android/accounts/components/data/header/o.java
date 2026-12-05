package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f29367a;

    public o(Function0 function0) {
        function0.getClass();
        this.f29367a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f29367a, ((o) obj).f29367a);
    }

    public final int hashCode() {
        return this.f29367a.hashCode();
    }

    public final String toString() {
        return "SettingsDropDownUIState(onSettingsClickedAction=" + this.f29367a + ")";
    }
}

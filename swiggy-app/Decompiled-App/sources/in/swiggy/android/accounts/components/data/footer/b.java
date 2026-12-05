package in.swiggy.android.accounts.components.data.footer;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29280a;
    public final Function0 b;

    public b(String str, Function0 function0) {
        str.getClass();
        function0.getClass();
        this.f29280a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f29280a, bVar.f29280a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f29280a.hashCode() * 31);
    }

    public final String toString() {
        return "AppVersionUIState(text=" + this.f29280a + ", onAppVersionClickAction=" + this.b + ")";
    }
}

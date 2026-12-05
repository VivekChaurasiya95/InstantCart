package in.swiggy.android.composer.feature.manageAddress.state;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38002a;
    public final Function0 b;

    public h(String str, Function0 function0) {
        str.getClass();
        this.f38002a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f38002a, hVar.f38002a) && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f38002a.hashCode() * 31);
    }

    public final String toString() {
        return "SnackBarUiState(message=" + this.f38002a + ", onAction=" + this.b + ")";
    }
}

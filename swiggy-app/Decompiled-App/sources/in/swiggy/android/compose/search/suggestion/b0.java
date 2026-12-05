package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37562a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f37563c;

    public b0(String str, String str2, Function1 function1) {
        str.getClass();
        str2.getClass();
        this.f37562a = str;
        this.b = str2;
        this.f37563c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f37562a, b0Var.f37562a) && Intrinsics.e(this.b, b0Var.b) && this.f37563c.equals(b0Var.f37563c);
    }

    public final int hashCode() {
        return this.f37563c.hashCode() + defpackage.w.b(this.f37562a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.q(defpackage.w.w("SearchSuggestionMappingContext(query=", this.f37562a, ", trackingId=", this.b, ", onSuggestionSubmit="), this.f37563c, ")");
    }
}

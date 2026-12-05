package in.swiggy.android.compose.instamart.print.composable.common;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33540a;
    public final Function0 b;

    public c(String str, Function0 function0) {
        str.getClass();
        function0.getClass();
        this.f33540a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f33540a, cVar.f33540a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f33540a.hashCode() * 31);
    }

    public final String toString() {
        return "PrintErrorCta(label=" + this.f33540a + ", onClick=" + this.b + ")";
    }
}

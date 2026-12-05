package in.swiggy.dls.componentkit.snackbar.datamodels;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82051a;
    public final Function0 b;

    public a(String str, Function0 function0) {
        str.getClass();
        this.f82051a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82051a, aVar.f82051a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82051a.hashCode() * 31);
    }

    public final String toString() {
        return "CtaElement(text=" + this.f82051a + ", action=" + this.b + ")";
    }
}

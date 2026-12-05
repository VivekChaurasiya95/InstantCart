package in.swiggy.android.imCart.listeners;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.widget.rxcards.viewmodels.rig.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52375d;

    public c(String str, boolean z) {
        str.getClass();
        this.f52374c = str;
        this.f52375d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f52374c, cVar.f52374c) && this.f52375d == cVar.f52375d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f52375d) + (this.f52374c.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("Failure(message=", this.f52374c, ", refreshPage=", this.f52375d, ")");
    }

    public /* synthetic */ c(String str) {
        this(str, false);
    }
}

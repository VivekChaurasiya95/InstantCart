package in.swiggy.dls.componentkit.deals.datamodels;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80855a;
    public final TextColor b;

    public c(String str, TextColor textColor) {
        str.getClass();
        textColor.getClass();
        this.f80855a = str;
        this.b = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f80855a, cVar.f80855a) && this.b == cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f80855a.hashCode() * 31);
    }

    public final String toString() {
        return "DealStatusInfo(status=" + this.f80855a + ", textColor=" + this.b + ")";
    }
}

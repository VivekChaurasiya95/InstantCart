package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81781a;
    public final TextColor b;

    public k(String str, TextColor textColor) {
        str.getClass();
        textColor.getClass();
        this.f81781a = str;
        this.b = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f81781a, kVar.f81781a) && this.b == kVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81781a.hashCode() * 31);
    }

    public final String toString() {
        return "Text(text=" + this.f81781a + ", color=" + this.b + ")";
    }
}

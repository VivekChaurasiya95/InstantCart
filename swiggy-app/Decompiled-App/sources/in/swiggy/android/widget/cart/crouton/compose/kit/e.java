package in.swiggy.android.widget.cart.crouton.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69177a;

    public e(String str) {
        str.getClass();
        this.f69177a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f69177a, ((e) obj).f69177a);
    }

    public final int hashCode() {
        return this.f69177a.hashCode() * 961;
    }

    public final String toString() {
        return w.D("CartCroutonGenericToastState(text=", this.f69177a, ", ctaText=null, ctaLink=null)");
    }
}

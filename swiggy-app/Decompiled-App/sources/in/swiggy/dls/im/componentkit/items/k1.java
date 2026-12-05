package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83877a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CornerRadius f83880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.p f83881f;

    public k1(String str, TextColor textColor, String str2, String str3, CornerRadius cornerRadius, in.swiggy.android.widget.cart.crouton.compose.p pVar) {
        textColor.getClass();
        this.f83877a = str;
        this.b = textColor;
        this.f83878c = str2;
        this.f83879d = str3;
        this.f83880e = cornerRadius;
        this.f83881f = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            k1 k1Var = (k1) obj;
            return this.f83877a.equals(k1Var.f83877a) && this.b == k1Var.b && this.f83878c.equals(k1Var.f83878c) && Intrinsics.e(this.f83879d, k1Var.f83879d) && Intrinsics.e(this.f83880e, k1Var.f83880e) && this.f83881f == k1Var.f83881f;
        }
        return false;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(com.swiggy.assure.v1.x0.c(this.b, this.f83877a.hashCode() * 31, 31), 31, this.f83878c);
        String str = this.f83879d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        CornerRadius cornerRadius = this.f83880e;
        return this.f83881f.hashCode() + ((iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("ViewSimilar(label=", this.f83877a, ", textColor=", this.b, ", iconUrl=");
        androidx.compose.ui.unit.a.z(sbS, this.f83878c, ", backgroundColor=", this.f83879d, ", cornerRadius=");
        sbS.append(this.f83880e);
        sbS.append(", onClick=");
        sbS.append(this.f83881f);
        sbS.append(")");
        return sbS.toString();
    }
}

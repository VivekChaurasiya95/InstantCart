package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77848a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77849c;

    public y0(String str, TextColor textColor, String str2) {
        textColor.getClass();
        this.f77848a = str;
        this.b = textColor;
        this.f77849c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f77848a.equals(y0Var.f77848a) && this.b == y0Var.b && this.f77849c.equals(y0Var.f77849c);
    }

    public final int hashCode() {
        return this.f77849c.hashCode() + com.swiggy.assure.v1.x0.c(this.b, this.f77848a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(com.swiggy.gandalf.widgets.v2.h.s("RigRestaurantCardPreorderUiModel(text=", this.f77848a, ", textColor=", this.b, ", contentDescription="), this.f77849c, ")");
    }
}

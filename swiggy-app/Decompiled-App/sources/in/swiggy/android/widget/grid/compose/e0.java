package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71557a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f71559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f71560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f71561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f71562g;

    public e0(int i2, float f2, float f3, boolean z, boolean z2, TextColor textColor, h0 h0Var) {
        textColor.getClass();
        this.f71557a = i2;
        this.b = f2;
        this.f71558c = f3;
        this.f71559d = z;
        this.f71560e = z2;
        this.f71561f = textColor;
        this.f71562g = h0Var;
    }

    @Override // in.swiggy.android.widget.grid.compose.g0
    public final h0 a() {
        return this.f71562g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f71557a == e0Var.f71557a && Float.compare(this.b, e0Var.b) == 0 && Float.compare(this.f71558c, e0Var.f71558c) == 0 && this.f71559d == e0Var.f71559d && this.f71560e == e0Var.f71560e && this.f71561f == e0Var.f71561f && this.f71562g.equals(e0Var.f71562g);
    }

    public final int hashCode() {
        return this.f71562g.hashCode() + com.swiggy.assure.v1.x0.c(this.f71561f, defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.f71558c, androidx.appcompat.widget.a1.c(this.b, Integer.hashCode(this.f71557a) * 31, 31), 31), 31, this.f71559d), 31, this.f71560e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageNumber(pageCount=");
        sb.append(this.f71557a);
        sb.append(", widthDp=");
        sb.append(this.b);
        sb.append(", heightDp=");
        com.appsflyer.internal.k.z(sb, this.f71558c, ", animate=", this.f71559d, ", hasScrollStyling=");
        sb.append(this.f71560e);
        sb.append(", textColor=");
        sb.append(this.f71561f);
        sb.append(", padding=");
        sb.append(this.f71562g);
        sb.append(")");
        return sb.toString();
    }
}

package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8414a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f8416d;

    public b0(int i2, t tVar, int i3, s sVar) {
        this.f8414a = i2;
        this.b = tVar;
        this.f8415c = i3;
        this.f8416d = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f8414a == b0Var.f8414a && Intrinsics.e(this.b, b0Var.b) && this.f8415c == b0Var.f8415c && this.f8416d.equals(b0Var.f8416d);
    }

    public final int hashCode() {
        return this.f8416d.f8448a.hashCode() + androidx.camera.camera2.internal.l.b(0, androidx.camera.camera2.internal.l.b(this.f8415c, ((this.f8414a * 31) + this.b.f8460a) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ResourceFont(resId=");
        sb.append(this.f8414a);
        sb.append(", weight=");
        sb.append(this.b);
        sb.append(", style=");
        int i2 = this.f8415c;
        if (i2 == 0) {
            str = "Normal";
        } else {
            str = i2 == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", loadingStrategy=Blocking)");
        return sb.toString();
    }
}

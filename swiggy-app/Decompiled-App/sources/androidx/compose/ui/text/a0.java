package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.d f8306a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8307c;

    public a0(androidx.compose.ui.text.platform.d dVar, int i2, int i3) {
        this.f8306a = dVar;
        this.b = i2;
        this.f8307c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f8306a == a0Var.f8306a && this.b == a0Var.b && this.f8307c == a0Var.f8307c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8307c) + androidx.camera.camera2.internal.l.b(this.b, this.f8306a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f8306a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return defpackage.w.o(sb, this.f8307c, ')');
    }
}

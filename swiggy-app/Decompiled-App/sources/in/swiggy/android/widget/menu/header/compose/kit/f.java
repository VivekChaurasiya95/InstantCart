package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75516a;
    public final MenuHeaderChinTokenType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MenuHeaderTextDecoration f75519e;

    public f(String str, MenuHeaderChinTokenType menuHeaderChinTokenType, String str2, String str3, MenuHeaderTextDecoration menuHeaderTextDecoration) {
        str.getClass();
        menuHeaderChinTokenType.getClass();
        menuHeaderTextDecoration.getClass();
        this.f75516a = str;
        this.b = menuHeaderChinTokenType;
        this.f75517c = str2;
        this.f75518d = str3;
        this.f75519e = menuHeaderTextDecoration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f75516a, fVar.f75516a) && this.b == fVar.b && this.f75517c.equals(fVar.f75517c) && this.f75518d.equals(fVar.f75518d) && this.f75519e == fVar.f75519e;
    }

    public final int hashCode() {
        return this.f75519e.hashCode() + defpackage.w.b(defpackage.w.b((this.b.hashCode() + (this.f75516a.hashCode() * 31)) * 31, 31, this.f75517c), 31, this.f75518d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuHeaderChinTokenUiData(data=");
        sb.append(this.f75516a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", textColor=");
        androidx.compose.ui.unit.a.z(sb, this.f75517c, ", fontName=", this.f75518d, ", textDecoration=");
        sb.append(this.f75519e);
        sb.append(")");
        return sb.toString();
    }
}

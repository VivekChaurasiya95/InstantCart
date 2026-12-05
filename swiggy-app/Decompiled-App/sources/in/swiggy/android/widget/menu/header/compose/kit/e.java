package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75503a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuHeaderBadgeStyle f75504c;

    public e(String str, String str2, MenuHeaderBadgeStyle menuHeaderBadgeStyle) {
        menuHeaderBadgeStyle.getClass();
        this.f75503a = str;
        this.b = str2;
        this.f75504c = menuHeaderBadgeStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f75503a.equals(eVar.f75503a) && Intrinsics.e(this.b, eVar.b) && this.f75504c == eVar.f75504c;
    }

    public final int hashCode() {
        int iHashCode = this.f75503a.hashCode() * 31;
        String str = this.b;
        return this.f75504c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderBadgeUiData(imageId=", this.f75503a, ", description=", this.b, ", style=");
        sbW.append(this.f75504c);
        sbW.append(")");
        return sbW.toString();
    }
}

package in.swiggy.android.widget.list.paging;

import in.swiggy.android.commonsui.utils.ThemeCategories;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74657a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f74661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeCategories f74662g;

    public d0(String str, int i2, boolean z, ThemeCategories themeCategories, int i3) {
        boolean z2 = (i3 & 4) != 0;
        str = (i3 & 8) != 0 ? null : str;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        z = (i3 & 32) != 0 ? false : z;
        themeCategories = (i3 & 64) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories;
        themeCategories.getClass();
        this.f74657a = 3;
        this.b = 2;
        this.f74658c = z2;
        this.f74659d = str;
        this.f74660e = i2;
        this.f74661f = z;
        this.f74662g = themeCategories;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f74657a == d0Var.f74657a && this.b == d0Var.b && this.f74658c == d0Var.f74658c && Intrinsics.e(this.f74659d, d0Var.f74659d) && this.f74660e == d0Var.f74660e && this.f74661f == d0Var.f74661f && this.f74662g == d0Var.f74662g;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f74657a) * 31, 31), 31, this.f74658c);
        String str = this.f74659d;
        return this.f74662g.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f74660e, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f74661f);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("WidgetPagingConfig(prefetchDistance=", ", maxConsecutiveEmptyPages=", this.f74657a, this.b, ", autoLoadUntilViewportFilled=");
        androidx.compose.ui.unit.a.B(sbU, this.f74658c, ", terminalFooterImageUrl=", this.f74659d, ", terminalFooterImageRes=");
        com.swiggy.gandalf.widgets.v2.h.B(sbU, this.f74660e, ", isDarkTheme=", this.f74661f, ", themeCategories=");
        sbU.append(this.f74662g);
        sbU.append(")");
        return sbU.toString();
    }
}

package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    @NotNull
    private final String subtitle;

    @NotNull
    private final String subtitleColor;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;

    public r(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.title = str;
        this.subtitle = str2;
        this.titleColor = str3;
        this.subtitleColor = str4;
    }

    public final String a() {
        return this.subtitle;
    }

    public final String b() {
        return this.subtitleColor;
    }

    public final String c() {
        return this.title;
    }

    public final String d() {
        return this.titleColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.title, rVar.title) && Intrinsics.e(this.subtitle, rVar.subtitle) && Intrinsics.e(this.titleColor, rVar.titleColor) && Intrinsics.e(this.subtitleColor, rVar.subtitleColor);
    }

    public final int hashCode() {
        return this.subtitleColor.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.titleColor);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        return androidx.camera.camera2.internal.l.w(w.w("SuperSavingsBreakUpItem(title=", str, ", subtitle=", str2, ", titleColor="), this.titleColor, ", subtitleColor=", this.subtitleColor, ")");
    }
}

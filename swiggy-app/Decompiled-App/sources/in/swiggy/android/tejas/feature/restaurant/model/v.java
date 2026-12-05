package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String highlightedTextColor;

    @NotNull
    private final String iconImageId;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    public v(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.iconImageId = str;
        this.text = str2;
        this.textColor = str3;
        this.highlightedTextColor = str4;
        this.backgroundColor = str5;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final String b() {
        return this.highlightedTextColor;
    }

    public final String c() {
        return this.iconImageId;
    }

    public final String d() {
        return this.text;
    }

    public final String e() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.iconImageId, vVar.iconImageId) && Intrinsics.e(this.text, vVar.text) && Intrinsics.e(this.textColor, vVar.textColor) && Intrinsics.e(this.highlightedTextColor, vVar.highlightedTextColor) && Intrinsics.e(this.backgroundColor, vVar.backgroundColor);
    }

    public final int hashCode() {
        return this.backgroundColor.hashCode() + w.b(w.b(w.b(this.iconImageId.hashCode() * 31, 31, this.text), 31, this.textColor), 31, this.highlightedTextColor);
    }

    public final String toString() {
        String str = this.iconImageId;
        String str2 = this.text;
        String str3 = this.textColor;
        String str4 = this.highlightedTextColor;
        String str5 = this.backgroundColor;
        StringBuilder sbW = w.w("SwiggyOnePotentialSavingsWidget(iconImageId=", str, ", text=", str2, ", textColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", highlightedTextColor=", str4, ", backgroundColor=");
        return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
    }
}

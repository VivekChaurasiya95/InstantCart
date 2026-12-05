package in.swiggy.android.tejas.feature.search.suggestions.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String backgroundColor;
    private final String icon;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    @NotNull
    private final BadgeTypeV2 type;

    public a(BadgeTypeV2 badgeTypeV2, String str, String str2, String str3, String str4) {
        badgeTypeV2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.type = badgeTypeV2;
        this.text = str;
        this.backgroundColor = str2;
        this.textColor = str3;
        this.icon = str4;
    }

    public final String a() {
        return this.icon;
    }

    public final BadgeTypeV2 b() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.type == aVar.type && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && Intrinsics.e(this.textColor, aVar.textColor) && Intrinsics.e(this.icon, aVar.icon);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.type.hashCode() * 31, 31, this.text), 31, this.backgroundColor), 31, this.textColor);
        String str = this.icon;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        BadgeTypeV2 badgeTypeV2 = this.type;
        String str = this.text;
        String str2 = this.backgroundColor;
        String str3 = this.textColor;
        String str4 = this.icon;
        StringBuilder sb = new StringBuilder("BadgeV2(type=");
        sb.append(badgeTypeV2);
        sb.append(", text=");
        sb.append(str);
        sb.append(", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str2, ", textColor=", str3, ", icon=");
        return l.v(sb, str4, ")");
    }
}

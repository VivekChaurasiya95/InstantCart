package in.swiggy.android.tejas.feature.home.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends HomeConfig {
    private final int autoCloseTimeInSeconds;
    private final int gradientAngle;

    @NotNull
    private final List<String> gradientColors;

    @NotNull
    private final String iconId;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, String str2, String str3, int i2, List list, int i3) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.text = str;
        this.textColor = str2;
        this.iconId = str3;
        this.autoCloseTimeInSeconds = i2;
        this.gradientColors = list;
        this.gradientAngle = i3;
    }

    public final int b() {
        return this.autoCloseTimeInSeconds;
    }

    public final int c() {
        return this.gradientAngle;
    }

    public final List d() {
        return this.gradientColors;
    }

    public final String e() {
        return this.iconId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.text, oVar.text) && Intrinsics.e(this.textColor, oVar.textColor) && Intrinsics.e(this.iconId, oVar.iconId) && this.autoCloseTimeInSeconds == oVar.autoCloseTimeInSeconds && Intrinsics.e(this.gradientColors, oVar.gradientColors) && this.gradientAngle == oVar.gradientAngle;
    }

    public final String f() {
        return this.text;
    }

    public final String g() {
        return this.textColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.gradientAngle) + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.autoCloseTimeInSeconds, w.b(w.b(this.text.hashCode() * 31, 31, this.textColor), 31, this.iconId), 31), 31, this.gradientColors);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.iconId;
        int i2 = this.autoCloseTimeInSeconds;
        List<String> list = this.gradientColors;
        int i3 = this.gradientAngle;
        StringBuilder sbW = w.w("StressComm(text=", str, ", textColor=", str2, ", iconId=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", autoCloseTimeInSeconds=", i2, ", gradientColors=");
        sbW.append(list);
        sbW.append(", gradientAngle=");
        sbW.append(i3);
        sbW.append(")");
        return sbW.toString();
    }
}

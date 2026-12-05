package in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final float DEFAULT_ASPECT_RATIO = 0.0f;
    public static final int DEFAULT_CHILD_WIDGET_DIRECTION = 80;
    public static final boolean DEFAULT_SHOW_ROUNDED_CORNER_VALUE = false;

    @NotNull
    private final String accountIcon;
    private final float aspectRatio;
    private final String backgroundColor;

    @NotNull
    private final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b backgroundConfig;
    private final int childWidgetDirection;

    @NotNull
    private final String entityId;

    @NotNull
    private final String entityType;
    private final FrequencyCapping frequencyCapping;

    @NotNull
    private final String id;
    private final boolean showBottomRoundedCorners;

    @NotNull
    private final ThemeType statusBarTheme;
    private final BottomBarItemThemeConfig themeConfig;

    @NotNull
    private final List<String> widgetIds;

    @NotNull
    private final ThemeType widgetTheme;

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final ThemeType defaultTheme = ThemeType.THEME_TYPE_LIGHT;

    @NotNull
    private static final GradientDrawable.Orientation defaultLinearGradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;

    public b(String str, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar, String str2, boolean z, float f2, List list, int i2, ThemeType themeType, String str3, String str4, String str5, FrequencyCapping frequencyCapping, ThemeType themeType2, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        str.getClass();
        bVar.getClass();
        str2.getClass();
        list.getClass();
        themeType.getClass();
        str4.getClass();
        str5.getClass();
        themeType2.getClass();
        this.id = str;
        this.backgroundConfig = bVar;
        this.accountIcon = str2;
        this.showBottomRoundedCorners = z;
        this.aspectRatio = f2;
        this.widgetIds = list;
        this.childWidgetDirection = i2;
        this.widgetTheme = themeType;
        this.backgroundColor = str3;
        this.entityId = str4;
        this.entityType = str5;
        this.frequencyCapping = frequencyCapping;
        this.statusBarTheme = themeType2;
        this.themeConfig = bottomBarItemThemeConfig;
    }

    public final String c() {
        return this.accountIcon;
    }

    public final float d() {
        return this.aspectRatio;
    }

    public final String e() {
        return this.backgroundColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.backgroundConfig, bVar.backgroundConfig) && Intrinsics.e(this.accountIcon, bVar.accountIcon) && this.showBottomRoundedCorners == bVar.showBottomRoundedCorners && Float.compare(this.aspectRatio, bVar.aspectRatio) == 0 && Intrinsics.e(this.widgetIds, bVar.widgetIds) && this.childWidgetDirection == bVar.childWidgetDirection && this.widgetTheme == bVar.widgetTheme && Intrinsics.e(this.backgroundColor, bVar.backgroundColor) && Intrinsics.e(this.entityId, bVar.entityId) && Intrinsics.e(this.entityType, bVar.entityType) && Intrinsics.e(this.frequencyCapping, bVar.frequencyCapping) && this.statusBarTheme == bVar.statusBarTheme && Intrinsics.e(this.themeConfig, bVar.themeConfig);
    }

    public final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b f() {
        return this.backgroundConfig;
    }

    public final int g() {
        return this.childWidgetDirection;
    }

    public final String h() {
        return this.entityId;
    }

    public final int hashCode() {
        int iHashCode = (this.widgetTheme.hashCode() + l.b(this.childWidgetDirection, l.d(a1.c(this.aspectRatio, w.c(w.b((this.backgroundConfig.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.accountIcon), 31, this.showBottomRoundedCorners), 31), 31, this.widgetIds), 31)) * 31;
        String str = this.backgroundColor;
        int iB = w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.entityId), 31, this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode2 = (this.statusBarTheme.hashCode() + ((iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31)) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        return iHashCode2 + (bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.hashCode() : 0);
    }

    public final String i() {
        return this.entityType;
    }

    public final FrequencyCapping j() {
        return this.frequencyCapping;
    }

    public final String k() {
        return this.id;
    }

    public final boolean l() {
        return this.showBottomRoundedCorners;
    }

    public final ThemeType m() {
        return this.statusBarTheme;
    }

    public final BottomBarItemThemeConfig n() {
        return this.themeConfig;
    }

    public final List o() {
        return this.widgetIds;
    }

    public final ThemeType p() {
        return this.widgetTheme;
    }

    public final String toString() {
        String str = this.id;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = this.backgroundConfig;
        String str2 = this.accountIcon;
        boolean z = this.showBottomRoundedCorners;
        float f2 = this.aspectRatio;
        List<String> list = this.widgetIds;
        int i2 = this.childWidgetDirection;
        ThemeType themeType = this.widgetTheme;
        String str3 = this.backgroundColor;
        String str4 = this.entityId;
        String str5 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        ThemeType themeType2 = this.statusBarTheme;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        StringBuilder sb = new StringBuilder("BackgroundLayoutElement(id=");
        sb.append(str);
        sb.append(", backgroundConfig=");
        sb.append(bVar);
        sb.append(", accountIcon=");
        androidx.compose.ui.unit.a.A(sb, str2, ", showBottomRoundedCorners=", z, ", aspectRatio=");
        sb.append(f2);
        sb.append(", widgetIds=");
        sb.append(list);
        sb.append(", childWidgetDirection=");
        sb.append(i2);
        sb.append(", widgetTheme=");
        sb.append(themeType);
        sb.append(", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str3, ", entityId=", str4, ", entityType=");
        sb.append(str5);
        sb.append(", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", statusBarTheme=");
        sb.append(themeType2);
        sb.append(", themeConfig=");
        sb.append(bottomBarItemThemeConfig);
        sb.append(")");
        return sb.toString();
    }
}

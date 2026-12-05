package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import defpackage.w;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private final AutoscrollConfig autoScrollConfig;
    private final b progressBarConfig;
    private final c selectionIndicator;

    @NotNull
    private final String tabContainerBgColor;
    private final h tabItemImageSize;

    @NotNull
    private final TabType tabType;

    public i(TabType tabType, String str, AutoscrollConfig autoscrollConfig, b bVar, h hVar, c cVar) {
        tabType.getClass();
        this.tabType = tabType;
        this.tabContainerBgColor = str;
        this.autoScrollConfig = autoscrollConfig;
        this.progressBarConfig = bVar;
        this.tabItemImageSize = hVar;
        this.selectionIndicator = cVar;
    }

    public final b a() {
        return this.progressBarConfig;
    }

    public final c b() {
        return this.selectionIndicator;
    }

    public final String c() {
        return this.tabContainerBgColor;
    }

    public final h d() {
        return this.tabItemImageSize;
    }

    public final TabType e() {
        return this.tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.tabType == iVar.tabType && Intrinsics.e(this.tabContainerBgColor, iVar.tabContainerBgColor) && Intrinsics.e(this.autoScrollConfig, iVar.autoScrollConfig) && Intrinsics.e(this.progressBarConfig, iVar.progressBarConfig) && Intrinsics.e(this.tabItemImageSize, iVar.tabItemImageSize) && Intrinsics.e(this.selectionIndicator, iVar.selectionIndicator);
    }

    public final int hashCode() {
        int iB = w.b(this.tabType.hashCode() * 31, 31, this.tabContainerBgColor);
        AutoscrollConfig autoscrollConfig = this.autoScrollConfig;
        int iHashCode = (iB + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        b bVar = this.progressBarConfig;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        h hVar = this.tabItemImageSize;
        int iHashCode3 = (iHashCode2 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        c cVar = this.selectionIndicator;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "TabsStyle(tabType=" + this.tabType + ", tabContainerBgColor=" + this.tabContainerBgColor + ", autoScrollConfig=" + this.autoScrollConfig + ", progressBarConfig=" + this.progressBarConfig + ", tabItemImageSize=" + this.tabItemImageSize + ", selectionIndicator=" + this.selectionIndicator + ")";
    }
}

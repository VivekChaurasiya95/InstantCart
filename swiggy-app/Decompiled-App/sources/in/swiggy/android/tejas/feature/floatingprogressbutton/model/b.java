package in.swiggy.android.tejas.feature.floatingprogressbutton.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsData;
    private final String centerIcon;
    private final ContainerStyleV2 containerStyleV2;
    private final CTA cta;
    private final int diameter;
    private final a floatingButton;
    private final d iconBackgroundConfig;
    private final WidgetMargin margin;
    private final int maxProgress;
    private final int minProgress;
    private final float progressOnSelection;
    private final e strokeConfig;
    private final String text;
    private final float time;

    public b(int i2, int i3, float f2, String str, int i4, e eVar, d dVar, WidgetMargin widgetMargin, CTA cta, AnalyticsData analyticsData, String str2, float f3, a aVar, ContainerStyleV2 containerStyleV2) {
        this.minProgress = i2;
        this.maxProgress = i3;
        this.progressOnSelection = f2;
        this.centerIcon = str;
        this.diameter = i4;
        this.strokeConfig = eVar;
        this.iconBackgroundConfig = dVar;
        this.margin = widgetMargin;
        this.cta = cta;
        this.analyticsData = analyticsData;
        this.text = str2;
        this.time = f3;
        this.floatingButton = aVar;
        this.containerStyleV2 = containerStyleV2;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.centerIcon;
    }

    public final ContainerStyleV2 c() {
        return this.containerStyleV2;
    }

    public final int d() {
        return this.diameter;
    }

    public final a e() {
        return this.floatingButton;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.minProgress == bVar.minProgress && this.maxProgress == bVar.maxProgress && Float.compare(this.progressOnSelection, bVar.progressOnSelection) == 0 && Intrinsics.e(this.centerIcon, bVar.centerIcon) && this.diameter == bVar.diameter && Intrinsics.e(this.strokeConfig, bVar.strokeConfig) && Intrinsics.e(this.iconBackgroundConfig, bVar.iconBackgroundConfig) && Intrinsics.e(this.margin, bVar.margin) && Intrinsics.e(this.cta, bVar.cta) && Intrinsics.e(this.analyticsData, bVar.analyticsData) && Intrinsics.e(this.text, bVar.text) && Float.compare(this.time, bVar.time) == 0 && Intrinsics.e(this.floatingButton, bVar.floatingButton) && Intrinsics.e(this.containerStyleV2, bVar.containerStyleV2);
    }

    public final d f() {
        return this.iconBackgroundConfig;
    }

    public final WidgetMargin g() {
        return this.margin;
    }

    public final int h() {
        return this.maxProgress;
    }

    public final int hashCode() {
        int iC = a1.c(this.progressOnSelection, l.b(this.maxProgress, Integer.hashCode(this.minProgress) * 31, 31), 31);
        String str = this.centerIcon;
        int iB = l.b(this.diameter, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
        e eVar = this.strokeConfig;
        int iHashCode = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        d dVar = this.iconBackgroundConfig;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        WidgetMargin widgetMargin = this.margin;
        int iHashCode3 = (iHashCode2 + (widgetMargin == null ? 0 : widgetMargin.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str2 = this.text;
        int iC2 = a1.c(this.time, (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        a aVar = this.floatingButton;
        int iHashCode6 = (iC2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        return iHashCode6 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0);
    }

    public final int i() {
        return this.minProgress;
    }

    public final e j() {
        return this.strokeConfig;
    }

    public final String k() {
        return this.text;
    }

    public final float l() {
        return this.time;
    }

    public final String toString() {
        int i2 = this.minProgress;
        int i3 = this.maxProgress;
        float f2 = this.progressOnSelection;
        String str = this.centerIcon;
        int i4 = this.diameter;
        e eVar = this.strokeConfig;
        d dVar = this.iconBackgroundConfig;
        WidgetMargin widgetMargin = this.margin;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        String str2 = this.text;
        float f3 = this.time;
        a aVar = this.floatingButton;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        StringBuilder sbU = w.u("FloatingProgressButtonData(minProgress=", ", maxProgress=", i2, i3, ", progressOnSelection=");
        sbU.append(f2);
        sbU.append(", centerIcon=");
        sbU.append(str);
        sbU.append(", diameter=");
        sbU.append(i4);
        sbU.append(", strokeConfig=");
        sbU.append(eVar);
        sbU.append(", iconBackgroundConfig=");
        sbU.append(dVar);
        sbU.append(", margin=");
        sbU.append(widgetMargin);
        sbU.append(", cta=");
        sbU.append(cta);
        sbU.append(", analyticsData=");
        sbU.append(analyticsData);
        sbU.append(", text=");
        sbU.append(str2);
        sbU.append(", time=");
        sbU.append(f3);
        sbU.append(", floatingButton=");
        sbU.append(aVar);
        sbU.append(", containerStyleV2=");
        sbU.append(containerStyleV2);
        sbU.append(")");
        return sbU.toString();
    }
}

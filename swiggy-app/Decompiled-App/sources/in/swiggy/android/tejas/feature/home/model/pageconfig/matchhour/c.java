package in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends HomePopup {
    private final String anchorIcon;
    private final String backgroundColor;
    private final String dlsTextColor;

    @NotNull
    private final IplFloatyWidget.FloatyType floatyType;
    private final Long offerEndTimeStamp;
    private final d pollingConfig;

    @NotNull
    private final e popupConfig;
    private final String widgetId;

    public c(String str, String str2, String str3, String str4, e eVar, d dVar, Long l2, IplFloatyWidget.FloatyType floatyType) {
        floatyType.getClass();
        this.widgetId = str;
        this.anchorIcon = str2;
        this.backgroundColor = str3;
        this.dlsTextColor = str4;
        this.popupConfig = eVar;
        this.pollingConfig = dVar;
        this.offerEndTimeStamp = l2;
        this.floatyType = floatyType;
    }

    public final String b() {
        return this.anchorIcon;
    }

    public final String c() {
        return this.backgroundColor;
    }

    public final IplFloatyWidget.FloatyType d() {
        return this.floatyType;
    }

    public final Long e() {
        return this.offerEndTimeStamp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.widgetId, cVar.widgetId) && Intrinsics.e(this.anchorIcon, cVar.anchorIcon) && Intrinsics.e(this.backgroundColor, cVar.backgroundColor) && Intrinsics.e(this.dlsTextColor, cVar.dlsTextColor) && Intrinsics.e(this.popupConfig, cVar.popupConfig) && Intrinsics.e(this.pollingConfig, cVar.pollingConfig) && Intrinsics.e(this.offerEndTimeStamp, cVar.offerEndTimeStamp) && Intrinsics.e(this.floatyType, cVar.floatyType);
    }

    public final d f() {
        return this.pollingConfig;
    }

    public final e g() {
        return this.popupConfig;
    }

    public final int hashCode() {
        String str = this.widgetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.anchorIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dlsTextColor;
        int iHashCode4 = (this.popupConfig.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        d dVar = this.pollingConfig;
        int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Long l2 = this.offerEndTimeStamp;
        return this.floatyType.hashCode() + ((iHashCode5 + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.widgetId;
        String str2 = this.anchorIcon;
        String str3 = this.backgroundColor;
        String str4 = this.dlsTextColor;
        e eVar = this.popupConfig;
        d dVar = this.pollingConfig;
        Long l2 = this.offerEndTimeStamp;
        IplFloatyWidget.FloatyType floatyType = this.floatyType;
        StringBuilder sbW = w.w("IPLMenuFloatyWidget(widgetId=", str, ", anchorIcon=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", dlsTextColor=", str4, ", popupConfig=");
        sbW.append(eVar);
        sbW.append(", pollingConfig=");
        sbW.append(dVar);
        sbW.append(", offerEndTimeStamp=");
        sbW.append(l2);
        sbW.append(", floatyType=");
        sbW.append(floatyType);
        sbW.append(")");
        return sbW.toString();
    }
}

package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001a\u0010\u001e\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/menu/vegfilter/model/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/menu/vegfilter/model/d;", "tooltip", "Lin/swiggy/android/tejas/feature/menu/vegfilter/model/d;", "h", "()Lin/swiggy/android/tejas/feature/menu/vegfilter/model/d;", "displayImage", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "unselectedDisplayImage", "i", "", "isSelected", "Z", "j", "()Z", "filterId", "e", "Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterType;", "filterType", "Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterType;", "f", "()Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterType;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "disableCrossSellOnSelection", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("disable_cross_sell_on_selection")
    private final boolean disableCrossSellOnSelection;

    @SerializedName("display_image")
    private final String displayImage;

    @SerializedName("filter_id")
    private final String filterId;

    @SerializedName("filter_type")
    @NotNull
    private final MenuFilterType filterType;

    @SerializedName("isSelected")
    private final boolean isSelected;

    @SerializedName("display_text")
    private final String title;

    @SerializedName("tooltip")
    private final d tooltip;

    @SerializedName("unselected_display_image")
    private final String unselectedDisplayImage;

    public c(MenuFilterType menuFilterType, d dVar, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        menuFilterType.getClass();
        this.title = str;
        this.tooltip = dVar;
        this.displayImage = str2;
        this.unselectedDisplayImage = str3;
        this.isSelected = z;
        this.filterId = str4;
        this.filterType = menuFilterType;
        this.description = str5;
        this.disableCrossSellOnSelection = z2;
    }

    public static c a(c cVar, boolean z, String str, int i2) {
        String str2 = cVar.title;
        d dVar = cVar.tooltip;
        String str3 = cVar.displayImage;
        String str4 = cVar.unselectedDisplayImage;
        if ((i2 & 32) != 0) {
            str = cVar.filterId;
        }
        MenuFilterType menuFilterType = cVar.filterType;
        String str5 = cVar.description;
        boolean z2 = cVar.disableCrossSellOnSelection;
        cVar.getClass();
        menuFilterType.getClass();
        return new c(menuFilterType, dVar, str2, str3, str4, str, str5, z, z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDisableCrossSellOnSelection() {
        return this.disableCrossSellOnSelection;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDisplayImage() {
        return this.displayImage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFilterId() {
        return this.filterId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.tooltip, cVar.tooltip) && Intrinsics.e(this.displayImage, cVar.displayImage) && Intrinsics.e(this.unselectedDisplayImage, cVar.unselectedDisplayImage) && this.isSelected == cVar.isSelected && Intrinsics.e(this.filterId, cVar.filterId) && this.filterType == cVar.filterType && Intrinsics.e(this.description, cVar.description) && this.disableCrossSellOnSelection == cVar.disableCrossSellOnSelection;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final MenuFilterType getFilterType() {
        return this.filterType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final d getTooltip() {
        return this.tooltip;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        d dVar = this.tooltip;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str2 = this.displayImage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unselectedDisplayImage;
        int iC = w.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isSelected);
        String str4 = this.filterId;
        int iHashCode4 = (this.filterType.hashCode() + ((iC + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        String str5 = this.description;
        return Boolean.hashCode(this.disableCrossSellOnSelection) + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUnselectedDisplayImage() {
        return this.unselectedDisplayImage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final String toString() {
        String str = this.title;
        d dVar = this.tooltip;
        String str2 = this.displayImage;
        String str3 = this.unselectedDisplayImage;
        boolean z = this.isSelected;
        String str4 = this.filterId;
        MenuFilterType menuFilterType = this.filterType;
        String str5 = this.description;
        boolean z2 = this.disableCrossSellOnSelection;
        StringBuilder sb = new StringBuilder("MenuFilter(title=");
        sb.append(str);
        sb.append(", tooltip=");
        sb.append(dVar);
        sb.append(", displayImage=");
        androidx.compose.ui.unit.a.z(sb, str2, ", unselectedDisplayImage=", str3, ", isSelected=");
        androidx.compose.ui.unit.a.B(sb, z, ", filterId=", str4, ", filterType=");
        sb.append(menuFilterType);
        sb.append(", description=");
        sb.append(str5);
        sb.append(", disableCrossSellOnSelection=");
        return w.q(sb, z2, ")");
    }

    public c() {
        this(MenuFilterType.FILTER_TYPE_INVALID, null, null, null, null, null, null, false, false);
    }
}

package in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomePopup implements in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c {

    @NotNull
    private final CTAInfo action;
    private final float aspectRatio;

    @NotNull
    private final MediaCreative creative;

    @NotNull
    private final CrossButton crossButton;
    private final b engagement;

    @NotNull
    private final FrequencyCappingInfo frequencyCappingInfo;

    @NotNull
    private final String id;
    private String screenName;

    @NotNull
    private final String widgetId;

    public a(String str, b bVar, CrossButton crossButton, CTAInfo cTAInfo, MediaCreative mediaCreative, float f2, FrequencyCappingInfo frequencyCappingInfo, String str2) {
        str2.getClass();
        this.id = str;
        this.engagement = bVar;
        this.crossButton = crossButton;
        this.action = cTAInfo;
        this.creative = mediaCreative;
        this.aspectRatio = f2;
        this.frequencyCappingInfo = frequencyCappingInfo;
        this.widgetId = str2;
    }

    public final CTAInfo b() {
        return this.action;
    }

    public final float c() {
        return this.aspectRatio;
    }

    public final MediaCreative d() {
        return this.creative;
    }

    public final CrossButton e() {
        return this.crossButton;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.engagement, aVar.engagement) && Intrinsics.e(this.crossButton, aVar.crossButton) && Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.creative, aVar.creative) && Float.compare(this.aspectRatio, aVar.aspectRatio) == 0 && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo) && Intrinsics.e(this.widgetId, aVar.widgetId);
    }

    public final b f() {
        return this.engagement;
    }

    public final FrequencyCappingInfo g() {
        return this.frequencyCappingInfo;
    }

    public final String getId() {
        return this.id;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final String h() {
        return this.screenName;
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        b bVar = this.engagement;
        return this.widgetId.hashCode() + ((this.frequencyCappingInfo.hashCode() + a1.c(this.aspectRatio, (this.creative.hashCode() + ((this.action.hashCode() + ((this.crossButton.hashCode() + ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31)) * 31)) * 31, 31)) * 31);
    }

    public final void i(String str) {
        this.screenName = str;
    }

    public final String toString() {
        return "BottomMediaSheet(id=" + this.id + ", engagement=" + this.engagement + ", crossButton=" + this.crossButton + ", action=" + this.action + ", creative=" + this.creative + ", aspectRatio=" + this.aspectRatio + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ", widgetId=" + this.widgetId + ")";
    }
}

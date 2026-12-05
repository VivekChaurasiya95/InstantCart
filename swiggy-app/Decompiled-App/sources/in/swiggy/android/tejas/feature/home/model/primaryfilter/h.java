package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends HomeConfig {

    @NotNull
    private final String id;

    @NotNull
    private final VegModePopupInfo popupInfo;

    @NotNull
    private final String title;

    @NotNull
    private final String toggleOffDeeplink;

    @NotNull
    private final VegModeSelectType type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(String str, String str2, VegModeSelectType vegModeSelectType, VegModePopupInfo vegModePopupInfo, String str3) {
        super((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        str.getClass();
        str2.getClass();
        vegModeSelectType.getClass();
        str3.getClass();
        this.id = str;
        this.title = str2;
        this.type = vegModeSelectType;
        this.popupInfo = vegModePopupInfo;
        this.toggleOffDeeplink = str3;
    }

    public final VegModePopupInfo b() {
        return this.popupInfo;
    }

    public final String c() {
        return this.toggleOffDeeplink;
    }

    public final VegModeSelectType d() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.id, hVar.id) && Intrinsics.e(this.title, hVar.title) && this.type == hVar.type && Intrinsics.e(this.popupInfo, hVar.popupInfo) && Intrinsics.e(this.toggleOffDeeplink, hVar.toggleOffDeeplink);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        return this.toggleOffDeeplink.hashCode() + ((this.popupInfo.hashCode() + ((this.type.hashCode() + w.b(this.id.hashCode() * 31, 31, this.title)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        VegModeSelectType vegModeSelectType = this.type;
        VegModePopupInfo vegModePopupInfo = this.popupInfo;
        String str3 = this.toggleOffDeeplink;
        StringBuilder sbW = w.w("VegModeFilterItem(id=", str, ", title=", str2, ", type=");
        sbW.append(vegModeSelectType);
        sbW.append(", popupInfo=");
        sbW.append(vegModePopupInfo);
        sbW.append(", toggleOffDeeplink=");
        return l.v(sbW, str3, ")");
    }
}

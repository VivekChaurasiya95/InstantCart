package in.swiggy.android.tejas.commons.feature;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/e;", "", "", "id", "Ljava/lang/String;", "c", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "f", "Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "displayStyle", "Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "b", "()Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "selectedVariantId", "e", "Lin/swiggy/android/tejas/commons/feature/a;", "cta", "Lin/swiggy/android/tejas/commons/feature/a;", "a", "()Lin/swiggy/android/tejas/commons/feature/a;", "", "Lin/swiggy/android/tejas/commons/feature/g;", "options", "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("cta")
    private final a cta;

    @SerializedName("displayStyle")
    private final DisplayStyle displayStyle;

    @SerializedName("id")
    private final String id;

    @SerializedName("options")
    private final List<g> options;

    @SerializedName("selectedVariantId")
    private final String selectedVariantId;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public /* synthetic */ e(DisplayStyle displayStyle, String str, ArrayList arrayList, int i2) {
        this((i2 & 1) != 0 ? null : "Type", (i2 & 2) != 0 ? null : "Type", (i2 & 4) != 0 ? null : displayStyle, (i2 & 8) != 0 ? null : str, null, (i2 & 32) != 0 ? null : arrayList);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DisplayStyle getDisplayStyle() {
        return this.displayStyle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSelectedVariantId() {
        return this.selectedVariantId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.id, eVar.id) && Intrinsics.e(this.title, eVar.title) && this.displayStyle == eVar.displayStyle && Intrinsics.e(this.selectedVariantId, eVar.selectedVariantId) && Intrinsics.e(this.cta, eVar.cta) && Intrinsics.e(this.options, eVar.options);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DisplayStyle displayStyle = this.displayStyle;
        int iHashCode3 = (iHashCode2 + (displayStyle == null ? 0 : displayStyle.hashCode())) * 31;
        String str3 = this.selectedVariantId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        a aVar = this.cta;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<g> list = this.options;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        DisplayStyle displayStyle = this.displayStyle;
        String str3 = this.selectedVariantId;
        a aVar = this.cta;
        List<g> list = this.options;
        StringBuilder sbW = w.w("PresentationInfo(id=", str, ", title=", str2, ", displayStyle=");
        sbW.append(displayStyle);
        sbW.append(", selectedVariantId=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(aVar);
        sbW.append(", options=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public e(String str, String str2, DisplayStyle displayStyle, String str3, a aVar, List list) {
        this.id = str;
        this.title = str2;
        this.displayStyle = displayStyle;
        this.selectedVariantId = str3;
        this.cta = aVar;
        this.options = list;
    }
}

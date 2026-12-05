package in.swiggy.android.widget.quick.item.compose.factory;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/widget/quick/item/compose/factory/g;", "", "", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "subtitle", "c", "ctaText", "ctaDeeplink", "imageId", "widget-quick-item-compose-factory"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ctaText")
    @NotNull
    private final String ctaText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ctaDeeplink")
    @NotNull
    private final String ctaDeeplink;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.title, gVar.title) && Intrinsics.e(this.subtitle, gVar.subtitle) && Intrinsics.e(this.ctaText, gVar.ctaText) && Intrinsics.e(this.ctaDeeplink, gVar.ctaDeeplink) && Intrinsics.e(this.imageId, gVar.imageId);
    }

    public final boolean f() {
        return (StringsKt.T(this.title) || StringsKt.T(this.subtitle) || StringsKt.T(this.ctaText) || StringsKt.T(this.ctaDeeplink) || StringsKt.T(this.imageId)) ? false : true;
    }

    public final int hashCode() {
        return this.imageId.hashCode() + w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.ctaText), 31, this.ctaDeeplink);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.ctaText;
        String str4 = this.ctaDeeplink;
        String str5 = this.imageId;
        StringBuilder sbW = w.w("QuickItemEmptyStateConfig(title=", str, ", subtitle=", str2, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", ctaDeeplink=", str4, ", imageId=");
        return l.v(sbW, str5, ")");
    }
}

package in.swiggy.android.composer.feature.onboarding.compose.data;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u001a\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/composer/feature/onboarding/compose/data/a;", "", "", "a", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "b", "getSubtitle", "subtitle", "c", "getMobileTitle", "mobileTitle", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getMobilePlaceholder", "mobilePlaceholder", "e", "getCta", "cta", "f", "getSkipCTA", "skipCTA", "", "g", "Z", "isSkipVisible", "()Z", "composer"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mobileTitle")
    @NotNull
    private final String mobileTitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mobilePlaceholder")
    @NotNull
    private final String mobilePlaceholder;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta")
    @NotNull
    private final String cta;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("skipCTA")
    @NotNull
    private final String skipCTA;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isSkipVisible")
    private final boolean isSkipVisible;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.mobileTitle, aVar.mobileTitle) && Intrinsics.e(this.mobilePlaceholder, aVar.mobilePlaceholder) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.skipCTA, aVar.skipCTA) && this.isSkipVisible == aVar.isSkipVisible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSkipVisible) + w.b(w.b(w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.mobileTitle), 31, this.mobilePlaceholder), 31, this.cta), 31, this.skipCTA);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.mobileTitle;
        String str4 = this.mobilePlaceholder;
        String str5 = this.cta;
        String str6 = this.skipCTA;
        boolean z = this.isSkipVisible;
        StringBuilder sbW = w.w("LandingPageAndroid(title=", str, ", subtitle=", str2, ", mobileTitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", mobilePlaceholder=", str4, ", cta=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", skipCTA=", str6, ", isSkipVisible=");
        return w.q(sbW, z, ")");
    }
}

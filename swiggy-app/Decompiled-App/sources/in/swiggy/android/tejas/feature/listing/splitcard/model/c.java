package in.swiggy.android.tejas.feature.listing.splitcard.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/splitcard/model/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "imageId", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("cta")
    @NotNull
    private final CTA cta;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public c(String str, String str2, String str3, CTA cta) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.title = str;
        this.description = str2;
        this.cta = cta;
        this.imageId = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.cta, cVar.cta) && Intrinsics.e(this.imageId, cVar.imageId);
    }

    public final int hashCode() {
        return this.imageId.hashCode() + ((this.cta.hashCode() + w.b(this.title.hashCode() * 31, 31, this.description)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        CTA cta = this.cta;
        String str3 = this.imageId;
        StringBuilder sbW = w.w("SplitCardErrorData(title=", str, ", description=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(", imageId=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}

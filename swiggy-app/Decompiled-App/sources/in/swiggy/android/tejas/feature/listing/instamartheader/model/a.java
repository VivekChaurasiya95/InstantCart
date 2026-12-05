package in.swiggy.android.tejas.feature.listing.instamartheader.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/instamartheader/model/a;", "", "", "imageId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "Lin/swiggy/android/tejas/feature/listing/instamartheader/model/HeaderType;", "headerType", "Lin/swiggy/android/tejas/feature/listing/instamartheader/model/HeaderType;", "getHeaderType", "()Lin/swiggy/android/tejas/feature/listing/instamartheader/model/HeaderType;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("header_type")
    @NotNull
    private final HeaderType headerType;

    @SerializedName("image_id")
    @NotNull
    private final String imageId;

    public a(String str, String str2, HeaderType headerType, CTA cta) {
        str.getClass();
        str2.getClass();
        headerType.getClass();
        this.imageId = str;
        this.description = str2;
        this.headerType = headerType;
        this.cta = cta;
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.description, aVar.description) && this.headerType == aVar.headerType && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        int iHashCode = (this.headerType.hashCode() + w.b(this.imageId.hashCode() * 31, 31, this.description)) * 31;
        CTA cta = this.cta;
        return iHashCode + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.description;
        HeaderType headerType = this.headerType;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("InstamartHeader(imageId=", str, ", description=", str2, ", headerType=");
        sbW.append(headerType);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}

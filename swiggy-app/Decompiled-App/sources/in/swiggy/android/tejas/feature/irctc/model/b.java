package in.swiggy.android.tejas.feature.irctc.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/b;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "imageId", "getImageId", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public b(String str, String str2, CTA cta) {
        this.title = str;
        this.imageId = str2;
        this.cta = cta;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.imageId, bVar.imageId) && Intrinsics.e(this.cta, bVar.cta);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.imageId;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("IrctcHeaderCta(title=", str, ", imageId=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    public b() {
        this(null, null, null);
    }
}

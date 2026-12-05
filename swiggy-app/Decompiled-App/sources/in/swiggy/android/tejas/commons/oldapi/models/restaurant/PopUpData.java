package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/PopUpData;", "Ljava/io/Serializable;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "", "aspectRatio", "F", "getAspectRatio", "()F", "widthRatio", "getWidthRatio", "minimumHorizontalMargin", "getMinimumHorizontalMargin", "minimumVerticalMargin", "getMinimumVerticalMargin", "id", "getId", "type", "getType", "", "count", "I", "getCount", "()I", "bgColor", "getBgColor", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaData", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCtaData", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PopUpData implements Serializable {

    @SerializedName("aspectRatio")
    private final float aspectRatio;

    @SerializedName("bgColor")
    private final String bgColor;

    @SerializedName("maxCount")
    private final int count;

    @SerializedName("cta")
    private final CTA ctaData;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("imageUrl")
    private final String imageId;

    @SerializedName("horizontalMargin")
    private final float minimumHorizontalMargin;

    @SerializedName("verticalMargin")
    private final float minimumVerticalMargin;

    @SerializedName("type")
    private final String type;

    @SerializedName("widthRatio")
    private final float widthRatio;

    public PopUpData(String str, float f2, float f3, float f4, float f5, String str2, String str3, int i2, String str4, CTA cta) {
        str2.getClass();
        this.imageId = str;
        this.aspectRatio = f2;
        this.widthRatio = f3;
        this.minimumHorizontalMargin = f4;
        this.minimumVerticalMargin = f5;
        this.id = str2;
        this.type = str3;
        this.count = i2;
        this.bgColor = str4;
        this.ctaData = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopUpData)) {
            return false;
        }
        PopUpData popUpData = (PopUpData) obj;
        return Intrinsics.e(this.imageId, popUpData.imageId) && Float.compare(this.aspectRatio, popUpData.aspectRatio) == 0 && Float.compare(this.widthRatio, popUpData.widthRatio) == 0 && Float.compare(this.minimumHorizontalMargin, popUpData.minimumHorizontalMargin) == 0 && Float.compare(this.minimumVerticalMargin, popUpData.minimumVerticalMargin) == 0 && Intrinsics.e(this.id, popUpData.id) && Intrinsics.e(this.type, popUpData.type) && this.count == popUpData.count && Intrinsics.e(this.bgColor, popUpData.bgColor) && Intrinsics.e(this.ctaData, popUpData.ctaData);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iB = w.b(a1.c(this.minimumVerticalMargin, a1.c(this.minimumHorizontalMargin, a1.c(this.widthRatio, a1.c(this.aspectRatio, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31), 31, this.id);
        String str2 = this.type;
        int iB2 = androidx.camera.camera2.internal.l.b(this.count, (iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.bgColor;
        int iHashCode = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.ctaData;
        return iHashCode + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.imageId;
        float f2 = this.aspectRatio;
        float f3 = this.widthRatio;
        float f4 = this.minimumHorizontalMargin;
        float f5 = this.minimumVerticalMargin;
        String str2 = this.id;
        String str3 = this.type;
        int i2 = this.count;
        String str4 = this.bgColor;
        CTA cta = this.ctaData;
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("PopUpData(imageId=", str, ", aspectRatio=", f2, ", widthRatio=");
        com.google.android.gms.internal.ads.a.x(sbJ, f3, ", minimumHorizontalMargin=", f4, ", minimumVerticalMargin=");
        sbJ.append(f5);
        sbJ.append(", id=");
        sbJ.append(str2);
        sbJ.append(", type=");
        androidx.compose.ui.unit.a.y(sbJ, str3, ", count=", i2, ", bgColor=");
        sbJ.append(str4);
        sbJ.append(", ctaData=");
        sbJ.append(cta);
        sbJ.append(")");
        return sbJ.toString();
    }

    public PopUpData() {
        this(null, 1.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, "", null, 0, null, null);
    }
}

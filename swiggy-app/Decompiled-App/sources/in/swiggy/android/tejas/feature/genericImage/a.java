package in.swiggy.android.tejas.feature.genericImage;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00067"}, d2 = {"Lin/swiggy/android/tejas/feature/genericImage/a;", "", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "", "isVisible", "Z", "()Z", "", "aspectRatio", "F", "getAspectRatio", "()F", "widthRatio", "getWidthRatio", "minimumHorizontalMargin", "getMinimumHorizontalMargin", "minimumVerticalMargin", "getMinimumVerticalMargin", "id", "getId", "", "count", "I", "getCount", "()I", "bgColor", "getBgColor", "setBgColor", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "yPosition", "Ljava/lang/Integer;", "getYPosition", "()Ljava/lang/Integer;", "setYPosition", "(Ljava/lang/Integer;)V", "Lin/swiggy/android/tejas/feature/genericImage/GenericImageDialogInfoData;", "infoData", "Lin/swiggy/android/tejas/feature/genericImage/GenericImageDialogInfoData;", "getInfoData", "()Lin/swiggy/android/tejas/feature/genericImage/GenericImageDialogInfoData;", "setInfoData", "(Lin/swiggy/android/tejas/feature/genericImage/GenericImageDialogInfoData;)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {
    public static final int GENERIC_IMAGE_DIALOG_SHOWN_COUNT_DEFAULT = -1;

    @SerializedName("image_id")
    private final String imageId = null;

    @SerializedName("visible")
    private final boolean isVisible = false;

    @SerializedName("aspect_ratio")
    private final float aspectRatio = 1.0f;

    @SerializedName("width_ratio")
    private final float widthRatio = 1.0f;

    @SerializedName("minimum_horizontal_margin")
    private final float minimumHorizontalMargin = b.DEFAULT_ASPECT_RATIO;

    @SerializedName("minimum_vertical_margin")
    private final float minimumVerticalMargin = b.DEFAULT_ASPECT_RATIO;

    @SerializedName("id")
    @NotNull
    private final String id = "";

    @SerializedName("to_be_shown_count")
    private final int count = -1;

    @SerializedName("bgColor")
    private String bgColor = null;

    @SerializedName("cta")
    private CTA cta = null;

    @SerializedName("y_position")
    private Integer yPosition = 0;

    @SerializedName("infoData")
    private GenericImageDialogInfoData infoData = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.imageId, aVar.imageId) && this.isVisible == aVar.isVisible && Float.compare(this.aspectRatio, aVar.aspectRatio) == 0 && Float.compare(this.widthRatio, aVar.widthRatio) == 0 && Float.compare(this.minimumHorizontalMargin, aVar.minimumHorizontalMargin) == 0 && Float.compare(this.minimumVerticalMargin, aVar.minimumVerticalMargin) == 0 && Intrinsics.e(this.id, aVar.id) && this.count == aVar.count && Intrinsics.e(this.bgColor, aVar.bgColor) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.yPosition, aVar.yPosition) && Intrinsics.e(this.infoData, aVar.infoData);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iB = l.b(this.count, w.b(a1.c(this.minimumVerticalMargin, a1.c(this.minimumHorizontalMargin, a1.c(this.widthRatio, a1.c(this.aspectRatio, w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.isVisible), 31), 31), 31), 31), 31, this.id), 31);
        String str2 = this.bgColor;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        Integer num = this.yPosition;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        GenericImageDialogInfoData genericImageDialogInfoData = this.infoData;
        return iHashCode3 + (genericImageDialogInfoData != null ? genericImageDialogInfoData.hashCode() : 0);
    }

    public final String toString() {
        String str = this.imageId;
        boolean z = this.isVisible;
        float f2 = this.aspectRatio;
        float f3 = this.widthRatio;
        float f4 = this.minimumHorizontalMargin;
        float f5 = this.minimumVerticalMargin;
        String str2 = this.id;
        int i2 = this.count;
        String str3 = this.bgColor;
        CTA cta = this.cta;
        Integer num = this.yPosition;
        GenericImageDialogInfoData genericImageDialogInfoData = this.infoData;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("GenericImageDialogData(imageId=", str, ", isVisible=", z, ", aspectRatio=");
        com.google.android.gms.internal.ads.a.x(sbR, f2, ", widthRatio=", f3, ", minimumHorizontalMargin=");
        com.google.android.gms.internal.ads.a.x(sbR, f4, ", minimumVerticalMargin=", f5, ", id=");
        androidx.compose.ui.unit.a.y(sbR, str2, ", count=", i2, ", bgColor=");
        sbR.append(str3);
        sbR.append(", cta=");
        sbR.append(cta);
        sbR.append(", yPosition=");
        sbR.append(num);
        sbR.append(", infoData=");
        sbR.append(genericImageDialogInfoData);
        sbR.append(")");
        return sbR.toString();
    }
}

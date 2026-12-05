package in.swiggy.android.tejas.feature.listing.splitcard.model;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006R\u001a\u0010!\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u001a\u0010#\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001a\u0010&\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/splitcard/model/g;", "", "", "name", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "imageId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "apiEndPoint", "a", "o", "(Ljava/lang/String;)V", "filterEndPoint", "c", "setFilterEndPoint", "", "entityCount", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "setEntityCount", "(Ljava/lang/Integer;)V", "selectedBgColor", "g", "unselectedBgColor", "j", "selectedTextColor", "i", "unselectedTextColor", "m", "selectedBorderColor", "h", "unselectedBorderColor", "k", "unselectedImage", "l", "", "selected", "Z", "f", "()Z", "isFbtDisabled", "n", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("apiEndPoint")
    private String apiEndPoint;

    @SerializedName("entityCount")
    private Integer entityCount;

    @SerializedName("filterEndPoint")
    private String filterEndPoint;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("isFbtDisabled")
    private final boolean isFbtDisabled;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("selected")
    private final boolean selected;

    @SerializedName("selectedBgColor")
    @NotNull
    private final String selectedBgColor;

    @SerializedName("selectedBorderColor")
    @NotNull
    private final String selectedBorderColor;

    @SerializedName("selectedTextColor")
    @NotNull
    private final String selectedTextColor;

    @SerializedName("unselectedBgColor")
    @NotNull
    private final String unselectedBgColor;

    @SerializedName("unselectedBorderColor")
    @NotNull
    private final String unselectedBorderColor;

    @SerializedName("unselectedImage")
    @NotNull
    private final String unselectedImage;

    @SerializedName("unselectedTextColor")
    @NotNull
    private final String unselectedTextColor;

    public g(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.imageId = str2;
        this.apiEndPoint = str3;
        this.filterEndPoint = str4;
        this.entityCount = num;
        this.selectedBgColor = str5;
        this.unselectedBgColor = str6;
        this.selectedTextColor = str7;
        this.unselectedTextColor = str8;
        this.selectedBorderColor = str9;
        this.unselectedBorderColor = str10;
        this.unselectedImage = str11;
        this.selected = z;
        this.isFbtDisabled = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getApiEndPoint() {
        return this.apiEndPoint;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getEntityCount() {
        return this.entityCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFilterEndPoint() {
        return this.filterEndPoint;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.name, gVar.name) && Intrinsics.e(this.imageId, gVar.imageId) && Intrinsics.e(this.apiEndPoint, gVar.apiEndPoint) && Intrinsics.e(this.filterEndPoint, gVar.filterEndPoint) && Intrinsics.e(this.entityCount, gVar.entityCount) && Intrinsics.e(this.selectedBgColor, gVar.selectedBgColor) && Intrinsics.e(this.unselectedBgColor, gVar.unselectedBgColor) && Intrinsics.e(this.selectedTextColor, gVar.selectedTextColor) && Intrinsics.e(this.unselectedTextColor, gVar.unselectedTextColor) && Intrinsics.e(this.selectedBorderColor, gVar.selectedBorderColor) && Intrinsics.e(this.unselectedBorderColor, gVar.unselectedBorderColor) && Intrinsics.e(this.unselectedImage, gVar.unselectedImage) && this.selected == gVar.selected && this.isFbtDisabled == gVar.isFbtDisabled;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSelectedBgColor() {
        return this.selectedBgColor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSelectedBorderColor() {
        return this.selectedBorderColor;
    }

    public final int hashCode() {
        int iB = w.b(this.name.hashCode() * 31, 31, this.imageId);
        String str = this.apiEndPoint;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.filterEndPoint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.entityCount;
        return Boolean.hashCode(this.isFbtDisabled) + w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31, 31, this.selectedBgColor), 31, this.unselectedBgColor), 31, this.selectedTextColor), 31, this.unselectedTextColor), 31, this.selectedBorderColor), 31, this.unselectedBorderColor), 31, this.unselectedImage), 31, this.selected);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUnselectedBgColor() {
        return this.unselectedBgColor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUnselectedBorderColor() {
        return this.unselectedBorderColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUnselectedImage() {
        return this.unselectedImage;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsFbtDisabled() {
        return this.isFbtDisabled;
    }

    public final void o(String str) {
        this.apiEndPoint = str;
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.imageId;
        String str3 = this.apiEndPoint;
        String str4 = this.filterEndPoint;
        Integer num = this.entityCount;
        String str5 = this.selectedBgColor;
        String str6 = this.unselectedBgColor;
        String str7 = this.selectedTextColor;
        String str8 = this.unselectedTextColor;
        String str9 = this.selectedBorderColor;
        String str10 = this.unselectedBorderColor;
        String str11 = this.unselectedImage;
        boolean z = this.selected;
        boolean z2 = this.isFbtDisabled;
        StringBuilder sbW = w.w("SplitCardTabInfo(name=", str, ", imageId=", str2, ", apiEndPoint=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", filterEndPoint=", str4, ", entityCount=");
        a1.y(num, ", selectedBgColor=", str5, ", unselectedBgColor=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str6, ", selectedTextColor=", str7, ", unselectedTextColor=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", selectedBorderColor=", str9, ", unselectedBorderColor=");
        androidx.compose.ui.unit.a.z(sbW, str10, ", unselectedImage=", str11, ", selected=");
        return k.k(sbW, z, ", isFbtDisabled=", z2, ")");
    }
}

package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestAttributes;", "Ljava/io/Serializable;", "", "type", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "iconImg", "a", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestAttributeDescription;", "attributeDescription", "Ljava/util/List;", "getAttributeDescription", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestAttributes implements Serializable {

    @SerializedName("attribute_description")
    private List<RestAttributeDescription> attributeDescription;

    @SerializedName("icon_img")
    private String iconImg;

    @SerializedName("type")
    private String type;

    public RestAttributes(int i2) {
        this.type = null;
        this.iconImg = null;
        this.attributeDescription = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIconImg() {
        return this.iconImg;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final void c(ArrayList arrayList) {
        this.attributeDescription = arrayList;
    }

    public final void d(String str) {
        this.iconImg = str;
    }

    public final void e(String str) {
        this.type = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestAttributes)) {
            return false;
        }
        RestAttributes restAttributes = (RestAttributes) obj;
        return Intrinsics.e(this.type, restAttributes.type) && Intrinsics.e(this.iconImg, restAttributes.iconImg) && Intrinsics.e(this.attributeDescription, restAttributes.attributeDescription);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconImg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<RestAttributeDescription> list = this.attributeDescription;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.iconImg;
        return a1.m(w.w("RestAttributes(type=", str, ", iconImg=", str2, ", attributeDescription="), this.attributeDescription, ")");
    }

    public RestAttributes() {
        this(0);
    }
}

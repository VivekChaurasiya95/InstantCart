package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/s;", "", "", "font_type", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setFont_type", "(Ljava/lang/String;)V", "font_color", "a", "setFont_color", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class s {

    @SerializedName(alternate = {"fontType"}, value = "font_type")
    private String font_type = null;

    @SerializedName(alternate = {"fontColor"}, value = "font_color")
    private String font_color = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFont_color() {
        return this.font_color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFont_type() {
        return this.font_type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.font_type, sVar.font_type) && Intrinsics.e(this.font_color, sVar.font_color);
    }

    public final int hashCode() {
        String str = this.font_type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.font_color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RdSubMetaData(font_type=", this.font_type, ", font_color=", this.font_color, ")");
    }
}

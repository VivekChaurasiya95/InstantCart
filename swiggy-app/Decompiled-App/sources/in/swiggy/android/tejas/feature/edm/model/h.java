package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/h;", "", "", "id", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "type", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "name", "getName", "icon", "getIcon", "Lin/swiggy/android/tejas/feature/edm/model/g;", "ratingDisposition", "Lin/swiggy/android/tejas/feature/edm/model/g;", "getRatingDisposition", "()Lin/swiggy/android/tejas/feature/edm/model/g;", "Lin/swiggy/android/tejas/feature/edm/model/f;", "instamartInfo", "Lin/swiggy/android/tejas/feature/edm/model/f;", "c", "()Lin/swiggy/android/tejas/feature/edm/model/f;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("icon")
    @NotNull
    private final String icon;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("instamart_info")
    private final f instamartInfo;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("rating_disposition")
    private final g ratingDisposition;

    @SerializedName("type")
    @NotNull
    private final String type;

    public h(String str, String str2, String str3, String str4, g gVar, f fVar) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.id = str;
        this.type = str2;
        this.name = str3;
        this.icon = str4;
        this.ratingDisposition = gVar;
        this.instamartInfo = fVar;
    }

    public static h a(h hVar) {
        String str = hVar.id;
        String str2 = hVar.type;
        String str3 = hVar.name;
        String str4 = hVar.icon;
        g gVar = hVar.ratingDisposition;
        hVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new h(str, str2, str3, str4, gVar, null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final f getInstamartInfo() {
        return this.instamartInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.id, hVar.id) && Intrinsics.e(this.type, hVar.type) && Intrinsics.e(this.name, hVar.name) && Intrinsics.e(this.icon, hVar.icon) && Intrinsics.e(this.ratingDisposition, hVar.ratingDisposition) && Intrinsics.e(this.instamartInfo, hVar.instamartInfo);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.type), 31, this.name), 31, this.icon);
        g gVar = this.ratingDisposition;
        int iHashCode = (iB + (gVar == null ? 0 : gVar.hashCode())) * 31;
        f fVar = this.instamartInfo;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.type;
        String str3 = this.name;
        String str4 = this.icon;
        g gVar = this.ratingDisposition;
        f fVar = this.instamartInfo;
        StringBuilder sbW = w.w("RatingEntity(id=", str, ", type=", str2, ", name=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", icon=", str4, ", ratingDisposition=");
        sbW.append(gVar);
        sbW.append(", instamartInfo=");
        sbW.append(fVar);
        sbW.append(")");
        return sbW.toString();
    }
}

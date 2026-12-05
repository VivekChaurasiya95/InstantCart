package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,¨\u00061"}, d2 = {"Lin/swiggy/android/tejas/feature/user/a0;", "", "", "superLogo", "Ljava/lang/String;", "getSuperLogo", "()Ljava/lang/String;", "setSuperLogo", "(Ljava/lang/String;)V", "userStatus", "k", "setUserStatus", "superType", "g", "setSuperType", "superVersion", "h", "setSuperVersion", "tag", "i", "setTag", "superState", "e", "setSuperState", EntityTileTextContainer.TITLE, "j", "setTitle", "subTitle", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setSubTitle", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "header", "c", "setHeader", "", "ctas", "Ljava/util/List;", "b", "()Ljava/util/List;", "setCtas", "(Ljava/util/List;)V", "superStates", "f", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a0 {

    @SerializedName("logo")
    private String superLogo = null;

    @SerializedName("user_status")
    private String userStatus = null;

    @SerializedName("super_type")
    private String superType = null;

    @SerializedName("super_version")
    private String superVersion = null;

    @SerializedName("tag")
    @NotNull
    private String tag = "";

    @SerializedName("super_state")
    private String superState = null;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private String title = "";

    @SerializedName("sub_title")
    @NotNull
    private String subTitle = "";

    @SerializedName("cta")
    private CTA cta = null;

    @SerializedName("header")
    private String header = null;

    @SerializedName("ctas")
    private List<CTA> ctas = null;

    @SerializedName("super_states")
    private final List<String> superStates = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getCtas() {
        return this.ctas;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSuperState() {
        return this.superState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.superLogo, a0Var.superLogo) && Intrinsics.e(this.userStatus, a0Var.userStatus) && Intrinsics.e(this.superType, a0Var.superType) && Intrinsics.e(this.superVersion, a0Var.superVersion) && Intrinsics.e(this.tag, a0Var.tag) && Intrinsics.e(this.superState, a0Var.superState) && Intrinsics.e(this.title, a0Var.title) && Intrinsics.e(this.subTitle, a0Var.subTitle) && Intrinsics.e(this.cta, a0Var.cta) && Intrinsics.e(this.header, a0Var.header) && Intrinsics.e(this.ctas, a0Var.ctas) && Intrinsics.e(this.superStates, a0Var.superStates);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getSuperStates() {
        return this.superStates;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSuperType() {
        return this.superType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSuperVersion() {
        return this.superVersion;
    }

    public final int hashCode() {
        String str = this.superLogo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userStatus;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.superType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.superVersion;
        int iB = defpackage.w.b((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.tag);
        String str5 = this.superState;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.title), 31, this.subTitle);
        CTA cta = this.cta;
        int iHashCode4 = (iB2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str6 = this.header;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<CTA> list = this.ctas;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.superStates;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUserStatus() {
        return this.userStatus;
    }

    public final String toString() {
        String str = this.superLogo;
        String str2 = this.userStatus;
        String str3 = this.superType;
        String str4 = this.superVersion;
        String str5 = this.tag;
        String str6 = this.superState;
        String str7 = this.title;
        String str8 = this.subTitle;
        CTA cta = this.cta;
        String str9 = this.header;
        List<CTA> list = this.ctas;
        List<String> list2 = this.superStates;
        StringBuilder sbW = defpackage.w.w("UserSuperDataResponse(superLogo=", str, ", userStatus=", str2, ", superType=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", superVersion=", str4, ", tag=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", superState=", str6, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", subTitle=", str8, ", cta=");
        sbW.append(cta);
        sbW.append(", header=");
        sbW.append(str9);
        sbW.append(", ctas=");
        sbW.append(list);
        sbW.append(", superStates=");
        sbW.append(list2);
        sbW.append(")");
        return sbW.toString();
    }
}

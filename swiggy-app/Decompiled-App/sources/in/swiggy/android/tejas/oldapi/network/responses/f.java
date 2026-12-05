package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/f;", "", "", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "croutonId", "b", EntityTileTextContainer.TITLE, "h", "subtitle", "g", "icon", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/oldapi/network/responses/g;", "cta", "Lin/swiggy/android/tejas/oldapi/network/responses/g;", "c", "()Lin/swiggy/android/tejas/oldapi/network/responses/g;", "", HexAttribute.HEX_ATTR_THREAD_PRI, "I", "e", "()I", "refundId", "f", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("crouton_id")
    @NotNull
    private final String croutonId;

    @SerializedName("cta")
    @NotNull
    private final g cta;

    @SerializedName("icon")
    @NotNull
    private final String icon;

    @SerializedName(HexAttribute.HEX_ATTR_THREAD_PRI)
    private final int priority;

    @SerializedName("refund_id")
    @NotNull
    private final String refundId;

    @SerializedName("status")
    @NotNull
    private final String status;

    @SerializedName("sub_title")
    @NotNull
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public f(String str, String str2, String str3, g gVar, int i2, String str4, int i3) {
        str = (i3 & 1) != 0 ? "" : str;
        str2 = (i3 & 4) != 0 ? "" : str2;
        str3 = (i3 & 8) != 0 ? "" : str3;
        gVar = (i3 & 32) != 0 ? new g(0) : gVar;
        i2 = (i3 & 64) != 0 ? -1 : i2;
        str4 = (i3 & 128) != 0 ? "" : str4;
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.status = str;
        this.croutonId = "";
        this.title = str2;
        this.subtitle = str3;
        this.icon = "";
        this.cta = gVar;
        this.priority = i2;
        this.refundId = str4;
    }

    public final String a() {
        return defpackage.w.k("refund_id=", this.refundId);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCroutonId() {
        return this.croutonId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final g getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.status, fVar.status) && Intrinsics.e(this.croutonId, fVar.croutonId) && Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.subtitle, fVar.subtitle) && Intrinsics.e(this.icon, fVar.icon) && Intrinsics.e(this.cta, fVar.cta) && this.priority == fVar.priority && Intrinsics.e(this.refundId, fVar.refundId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getRefundId() {
        return this.refundId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        return this.refundId.hashCode() + androidx.camera.camera2.internal.l.b(this.priority, (this.cta.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.status.hashCode() * 31, 31, this.croutonId), 31, this.title), 31, this.subtitle), 31, this.icon)) * 31, 31);
    }

    public final String toString() {
        String str = this.status;
        String str2 = this.croutonId;
        String str3 = this.title;
        String str4 = this.subtitle;
        String str5 = this.icon;
        g gVar = this.cta;
        int i2 = this.priority;
        String str6 = this.refundId;
        StringBuilder sbW = defpackage.w.w("CroutonDetails(status=", str, ", croutonId=", str2, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subtitle=", str4, ", icon=");
        sbW.append(str5);
        sbW.append(", cta=");
        sbW.append(gVar);
        sbW.append(", priority=");
        return com.google.android.gms.internal.ads.a.h(sbW, i2, ", refundId=", str6, ")");
    }

    public f() {
        this(null, null, null, null, 0, null, 255);
    }
}

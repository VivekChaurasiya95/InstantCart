package in.swiggy.android.nudgeFramework.network.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\n\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/g;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", Constants.SessionReplay.OFFLINE_KEY_BODY, "b", "c", "img", PayUAnalyticsConstant.PA_CT_DATA_PARAM, EntityTileTextContainer.TITLE, "Lin/swiggy/android/nudgeFramework/network/models/NudgeCta;", "Lin/swiggy/android/nudgeFramework/network/models/NudgeCta;", "()Lin/swiggy/android/nudgeFramework/network/models/NudgeCta;", "ctaPrimary", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_BODY)
    private final String body;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("img")
    private final String img;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta_primary")
    private final NudgeCta ctaPrimary;

    public g(String str, String str2, String str3, NudgeCta nudgeCta) {
        this.body = str;
        this.img = str2;
        this.title = str3;
        this.ctaPrimary = nudgeCta;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NudgeCta getCtaPrimary() {
        return this.ctaPrimary;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.body, gVar.body) && Intrinsics.e(this.img, gVar.img) && Intrinsics.e(this.title, gVar.title) && Intrinsics.e(this.ctaPrimary, gVar.ctaPrimary);
    }

    public final int hashCode() {
        String str = this.body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.img;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        NudgeCta nudgeCta = this.ctaPrimary;
        return iHashCode3 + (nudgeCta != null ? nudgeCta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.body;
        String str2 = this.img;
        String str3 = this.title;
        NudgeCta nudgeCta = this.ctaPrimary;
        StringBuilder sbW = w.w("NudgeData(body=", str, ", img=", str2, ", title=");
        sbW.append(str3);
        sbW.append(", ctaPrimary=");
        sbW.append(nudgeCta);
        sbW.append(")");
        return sbW.toString();
    }
}

package in.swiggy.android.tejas.feature.relevance.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/f;", "", "Lin/swiggy/android/tejas/feature/relevance/model/j;", "requestCtx", "Lin/swiggy/android/tejas/feature/relevance/model/j;", "getRequestCtx", "()Lin/swiggy/android/tejas/feature/relevance/model/j;", "", "zoneId", "Ljava/lang/String;", "getZoneId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/relevance/model/i;", "itemsCtx", "Lin/swiggy/android/tejas/feature/relevance/model/i;", "getItemsCtx", "()Lin/swiggy/android/tejas/feature/relevance/model/i;", "nudgeOffersMeta", "getNudgeOffersMeta", "pageType", "getPageType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("items_ctx")
    @NotNull
    private final i itemsCtx;

    @SerializedName("nudge_offers_meta")
    @NotNull
    private final String nudgeOffersMeta;

    @SerializedName("page_type")
    @NotNull
    private final String pageType = "menu";

    @SerializedName("request_ctx")
    @NotNull
    private final j requestCtx;

    @SerializedName("zone_id")
    @NotNull
    private final String zoneId;

    public f(j jVar, String str, i iVar, String str2) {
        this.requestCtx = jVar;
        this.zoneId = str;
        this.itemsCtx = iVar;
        this.nudgeOffersMeta = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.requestCtx, fVar.requestCtx) && Intrinsics.e(this.zoneId, fVar.zoneId) && Intrinsics.e(this.itemsCtx, fVar.itemsCtx) && Intrinsics.e(this.nudgeOffersMeta, fVar.nudgeOffersMeta) && Intrinsics.e(this.pageType, fVar.pageType);
    }

    public final int hashCode() {
        return this.pageType.hashCode() + w.b((this.itemsCtx.hashCode() + w.b(this.requestCtx.hashCode() * 31, 31, this.zoneId)) * 31, 31, this.nudgeOffersMeta);
    }

    public final String toString() {
        j jVar = this.requestCtx;
        String str = this.zoneId;
        i iVar = this.itemsCtx;
        String str2 = this.nudgeOffersMeta;
        String str3 = this.pageType;
        StringBuilder sb = new StringBuilder("MenuProgressBarRequestBody(requestCtx=");
        sb.append(jVar);
        sb.append(", zoneId=");
        sb.append(str);
        sb.append(", itemsCtx=");
        sb.append(iVar);
        sb.append(", nudgeOffersMeta=");
        sb.append(str2);
        sb.append(", pageType=");
        return l.v(sb, str3, ")");
    }
}

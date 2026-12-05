package in.swiggy.android.tejas.rating;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/rating/b;", "", "", "Lin/swiggy/android/tejas/rating/c;", "modules", "Ljava/util/List;", "b", "()Ljava/util/List;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", "Lin/swiggy/android/tejas/rating/d;", "orderInfo", "Lin/swiggy/android/tejas/rating/d;", "c", "()Lin/swiggy/android/tejas/rating/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("modules")
    @NotNull
    private final List<c> modules;

    @SerializedName("orderInfo")
    private final d orderInfo;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public b(ArrayList arrayList, String str, String str2, d dVar) {
        str.getClass();
        str2.getClass();
        this.modules = arrayList;
        this.title = str;
        this.description = str2;
        this.orderInfo = dVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getModules() {
        return this.modules;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getOrderInfo() {
        return this.orderInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.modules, bVar.modules) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.orderInfo, bVar.orderInfo);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.modules.hashCode() * 31, 31, this.title), 31, this.description);
        d dVar = this.orderInfo;
        return iB + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        List<c> list = this.modules;
        String str = this.title;
        String str2 = this.description;
        d dVar = this.orderInfo;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("MetaInfoResponseData(modules=", ", title=", str, list, ", description=");
        sbK.append(str2);
        sbK.append(", orderInfo=");
        sbK.append(dVar);
        sbK.append(")");
        return sbK.toString();
    }
}

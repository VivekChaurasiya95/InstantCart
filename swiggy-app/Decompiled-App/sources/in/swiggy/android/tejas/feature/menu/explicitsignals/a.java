package in.swiggy.android.tejas.feature.menu.explicitsignals;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/explicitsignals/a;", "", "", "requestId", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "widgetId", "getWidgetId", "page", "getPage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("page")
    private final String page;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    @NotNull
    private final String requestId;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)
    @NotNull
    private final String widgetId;

    public a(String str, String str2, String str3) {
        str2.getClass();
        this.requestId = str;
        this.widgetId = str2;
        this.page = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.requestId, aVar.requestId) && Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.page, aVar.page);
    }

    public final int hashCode() {
        int iB = w.b(this.requestId.hashCode() * 31, 31, this.widgetId);
        String str = this.page;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.requestId;
        String str2 = this.widgetId;
        return l.v(w.w("AnalyticsMeta(requestId=", str, ", widgetId=", str2, ", page="), this.page, ")");
    }
}

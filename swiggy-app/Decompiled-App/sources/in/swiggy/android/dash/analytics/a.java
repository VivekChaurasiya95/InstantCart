package in.swiggy.android.dash.analytics;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40760a;
    public final OrderInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40761c;

    public a(String str, OrderInfo orderInfo, String str2) {
        this.f40760a = str;
        this.b = orderInfo;
        this.f40761c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f40760a, aVar.f40760a) && Intrinsics.e(this.b, aVar.b) && this.f40761c.equals(aVar.f40761c);
    }

    public final int hashCode() {
        String str = this.f40760a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OrderInfo orderInfo = this.b;
        return this.f40761c.hashCode() + ((iHashCode + (orderInfo != null ? orderInfo.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnalyticsInfo(orderId=");
        sb.append(this.f40760a);
        sb.append(", orderInfo=");
        sb.append(this.b);
        sb.append(", context=");
        return l.v(sb, this.f40761c, ")");
    }
}

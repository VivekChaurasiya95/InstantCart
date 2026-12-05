package in.swiggy.android.instamart_widgets_kit.multivariant;

import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import defpackage.w;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f55026a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f55027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f55028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f55030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EventType f55031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f55032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f55033i;

    public a(IMProductWithAnalytics iMProductWithAnalytics, boolean z, ArrayList arrayList, ObservableField observableField, in.swiggy.android.analytics.interfaces.a aVar, HashMap map, EventType eventType, String str, Map map2) {
        observableField.getClass();
        aVar.getClass();
        this.f55026a = iMProductWithAnalytics;
        this.b = z;
        this.f55027c = arrayList;
        this.f55028d = observableField;
        this.f55029e = aVar;
        this.f55030f = map;
        this.f55031g = eventType;
        this.f55032h = str;
        this.f55033i = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f55026a, aVar.f55026a) && this.b == aVar.b && Intrinsics.e(this.f55027c, aVar.f55027c) && Intrinsics.e(this.f55028d, aVar.f55028d) && Intrinsics.e(this.f55029e, aVar.f55029e) && Intrinsics.e(this.f55030f, aVar.f55030f) && this.f55031g == aVar.f55031g && Intrinsics.e(this.f55032h, aVar.f55032h) && Intrinsics.e(this.f55033i, aVar.f55033i);
    }

    public final int hashCode() {
        IMProductWithAnalytics iMProductWithAnalytics = this.f55026a;
        int iC = w.c((iMProductWithAnalytics == null ? 0 : iMProductWithAnalytics.hashCode()) * 31, 31, this.b);
        ArrayList arrayList = this.f55027c;
        int iHashCode = (this.f55029e.hashCode() + ((this.f55028d.hashCode() + ((iC + (arrayList == null ? 0 : arrayList.hashCode())) * 31)) * 31)) * 31;
        HashMap map = this.f55030f;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        EventType eventType = this.f55031g;
        int iHashCode3 = (iHashCode2 + (eventType == null ? 0 : eventType.hashCode())) * 31;
        String str = this.f55032h;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map map2 = this.f55033i;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiVariantEventData(product=");
        sb.append(this.f55026a);
        sb.append(", isFullScreen=");
        sb.append(this.b);
        sb.append(", parentData=");
        sb.append(this.f55027c);
        sb.append(", flashSaleHighlightingApplicable=");
        sb.append(this.f55028d);
        sb.append(", eventHandler=");
        sb.append(this.f55029e);
        sb.append(", parentWidgetData=");
        sb.append(this.f55030f);
        sb.append(", eventType=");
        sb.append(this.f55031g);
        sb.append(", variantStoreId=");
        sb.append(this.f55032h);
        sb.append(", extras=");
        return a1.n(sb, this.f55033i, ")");
    }
}

package in.swiggy.android.widget.faq.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.faq.model.b f71431a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f71432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f71433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f71435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f71436g;

    public i(in.swiggy.android.tejas.feature.listing.faq.model.b bVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar, HashMap map, b2 b2Var, Function0 function0) {
        bVar.getClass();
        str.getClass();
        aVar.getClass();
        b2Var.getClass();
        this.f71431a = bVar;
        this.b = aVar;
        this.f71432c = b2Var;
        this.f71433d = function0;
        String strC = bVar.c();
        strC = strC == null ? "" : strC;
        this.f71434e = strC;
        this.f71435f = t.p(Boolean.FALSE);
        JSONObject jSONObject = new JSONObject();
        this.f71436g = new AnalyticsData(str, null, a1.o(jSONObject, jSONObject, "question", strC.length() >= 85 ? strC.substring(0, 85) : strC), "impression-faq-widget-detail", "click-faq-widget-detail", Integer.valueOf(i2), null, map, 66, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f71436g;
    }
}

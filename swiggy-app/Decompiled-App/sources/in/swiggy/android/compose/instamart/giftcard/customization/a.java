package in.swiggy.android.compose.instamart.giftcard.customization;

import androidx.appcompat.widget.a1;
import in.swiggy.android.compose.screen.host.RecipientType;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33179a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f33180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f33183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f33184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f33185h;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f33179a = aVar;
        this.f33180c = new LinkedHashSet();
        this.f33183f = "";
        this.f33184g = "";
        this.f33185h = "";
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("itemId", this.f33183f);
        return a1.o(jSONObject, jSONObject, "storeId", this.f33184g);
    }

    public final void b(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar, boolean z) throws JSONException {
        String str = bVar.b;
        HashMap mapC = c(bVar, str);
        mapC.put("status", z ? "successful" : "rejected");
        String strA = a();
        in.swiggy.android.analytics.interfaces.a aVar = this.f33179a;
        aVar.d(aVar.s("store-egift-customization-instamart", "click-save-changes", str, 9999, strA, mapC));
    }

    public final HashMap c(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar, String str) {
        String str2;
        String str3;
        Pair pair = new Pair("bl", "IM");
        Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, this.f33185h);
        Pair pair3 = new Pair("themeId", str);
        Pair pair4 = new Pair("sent_to", bVar.f33347c == RecipientType.MYSELF ? "self" : "somebody");
        if (bVar.f33349e.length() > 0) {
            str2 = "filled";
            str3 = str2;
        } else {
            str2 = "not";
            str3 = "filled";
        }
        return p0.e(pair, pair2, pair3, pair4, new Pair("mobile_no", str2), new Pair("personal_msg", StringsKt.T(bVar.n) ? "not" : str3));
    }
}

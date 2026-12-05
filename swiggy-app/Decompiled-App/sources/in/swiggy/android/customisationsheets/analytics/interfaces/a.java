package in.swiggy.android.customisationsheets.analytics.interfaces;

import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.feature.homevideopopup.events.VideoEventsLogger$ScreenType;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f39206a;

    public a(in.swiggy.android.analytics.interfaces.a aVar, int i2) {
        switch (i2) {
            case 1:
                aVar.getClass();
                this.f39206a = aVar;
                break;
            case 2:
                aVar.getClass();
                this.f39206a = aVar;
                break;
            default:
                aVar.getClass();
                this.f39206a = aVar;
                break;
        }
    }

    public static /* synthetic */ c b(a aVar, String str, String str2, String str3, String str4, Map map, int i2) {
        if ((i2 & 16) != 0) {
            str4 = "-";
        }
        return aVar.a(str, str2, str3, 9999, str4, map);
    }

    public static String h(JSONArray jSONArray, String str, String str2) throws JSONException {
        if (!Intrinsics.e(str, "isp-explore-similar-carts-page")) {
            String string = JSONArrayInstrumentation.toString(jSONArray);
            string.getClass();
            return string;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
        jSONObject.put("customization", jSONArray);
        String string2 = JSONObjectInstrumentation.toString(jSONObject);
        string2.getClass();
        return string2;
    }

    public c a(String str, String str2, String str3, int i2, String str4, Map map) {
        androidx.compose.ui.unit.a.u(str, str3, str4);
        if (map == null || map.isEmpty()) {
            c cVarF = this.f39206a.f(i2, str, str2, str3, str4);
            cVarF.getClass();
            return cVarF;
        }
        c cVarS = this.f39206a.s(str, str2, str3, i2, str4, map);
        cVarS.getClass();
        return cVarS;
    }

    public void c(String str, boolean z, Map map, String str2) {
        String str3 = z ? "click-cta-ad" : "click-cta";
        if (str2 == null) {
            str2 = "-";
        }
        this.f39206a.d(b(this, "swiggy-story-page", str3, str, str2, map, 8));
    }

    public void d(int i2, String str, HashMap map) {
        this.f39206a.p(a("swiggy-story-page", "-", str, i2 + 1, CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, map));
    }

    public void e(String str, String str2, String str3, boolean z, Map map) {
        str2.getClass();
        String str4 = z ? "click-floating-card-ad" : "click-floating-card-expand";
        if (str3 == null) {
            str3 = "-";
        }
        this.f39206a.d(b(this, str2, str4, str, str3, map, 8));
    }

    public void f(String str, String str2, PopupPosition popupPosition, Map map, boolean z, String str3) {
        str2.getClass();
        popupPosition.getClass();
        String str4 = z ? "impression-floating-card-ad" : "impression-floating-card";
        if (str3 == null) {
            str3 = popupPosition == PopupPosition.FULL_SCREEN ? VideoEventsLogger$ScreenType.FULL_SCREEN.getScreenType() : VideoEventsLogger$ScreenType.NORMAL.getScreenType();
        }
        this.f39206a.a(b(this, str2, str4, str, str3, map, 8));
    }

    public void g(String str, VideoEndReason videoEndReason, long j2, Map map, String str2, boolean z, String str3) {
        videoEndReason.getClass();
        str2.getClass();
        if (!z) {
            str = str + "~" + videoEndReason;
        }
        c cVarA = a(str2, z ? "end-video-story-ad" : "end-video-story", str, (int) (j2 / 1000), (!z || str3 == null || str3.length() == 0) ? "-" : str3.toString(), map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f39206a;
        if (z) {
            aVar.a(cVarA);
        } else {
            aVar.p(cVarA);
        }
    }

    public void i(String str) {
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f39206a;
        aVar.d(aVar.f(9999, "delivery-instruction-screen", "delivery-instruction-retry-click", str, ""));
    }
}

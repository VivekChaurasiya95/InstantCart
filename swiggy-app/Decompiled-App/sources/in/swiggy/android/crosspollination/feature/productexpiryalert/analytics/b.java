package in.swiggy.android.crosspollination.feature.productexpiryalert.analytics;

import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements in.swiggy.android.commonsui.swipeslider.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f39164a;

    public b(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f39164a = aVar;
    }

    public static String c(ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderType) {
        int i2 = a.f39163a[reminderAnalyticsEventHandler$ReminderType.ordinal()];
        if (i2 == 1) {
            return "Reminder_widget_without_timer";
        }
        if (i2 == 2) {
            return "Reminder_widget_with_timer";
        }
        p.j();
        return null;
    }

    @Override // in.swiggy.android.commonsui.swipeslider.b
    public void a(String str) {
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f39164a;
        aVar.a(aVar.f(9999, "ipl-lp", "impression-ipl-lp-sticky-cta", "-", str));
    }

    @Override // in.swiggy.android.commonsui.swipeslider.b
    public void b(String str) {
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f39164a;
        aVar.d(aVar.f(9999, "ipl-lp", "click-ipl-lp-sticky-cta", "-", str));
    }

    public void d(String str, String str2, String str3) {
        c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "click_type", str), EntityTileTextContainer.TITLE, str2);
        if (str3 == null) {
            str3 = "";
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "flow_type", str3);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-referee-track-card", "-", strD2)) == null || (aVar = this.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public void e(String str) {
        String str2;
        c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "impression-faq-card", "", str2)) == null || (aVar = this.f39164a) == null) {
            return;
        }
        aVar.a(cVarF);
    }

    public void f(String str, String str2) {
        c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        String strB = in.swiggy.android.searchutils.c.b("{}", "faq", str);
        if (str2 == null) {
            str2 = "";
        }
        String strD = in.swiggy.android.searchutils.c.d(strB, "flow_type", str2);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-faq-card", "", strD)) == null || (aVar = this.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public void g(AnalyticsData analyticsData, String str, int i2, boolean z) {
        if (analyticsData == null) {
            return;
        }
        String impressionObjectName = z ? analyticsData.getImpressionObjectName() : analyticsData.getClickObjectName();
        if (impressionObjectName != null) {
            String str2 = !StringsKt.T(impressionObjectName) ? impressionObjectName : null;
            if (str2 != null) {
                in.swiggy.android.analytics.interfaces.a aVar = this.f39164a;
                String screenName = analyticsData.getScreenName();
                String str3 = StringsKt.T(screenName) ? null : screenName;
                String str4 = str3 == null ? str : str3;
                String value = analyticsData.getValue();
                if (value == null) {
                    value = "";
                }
                String str5 = value;
                Integer position = analyticsData.getPosition();
                if (position != null) {
                    i2 = position.intValue();
                }
                c cVarS = aVar.s(str4, str2, str5, i2, analyticsData.getContext(), analyticsData.getExtraData());
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f39164a;
                if (z) {
                    aVar2.a(cVarS);
                } else {
                    aVar2.d(cVarS);
                }
            }
        }
    }

    public /* synthetic */ b(in.swiggy.android.analytics.interfaces.a aVar, boolean z) {
        this.f39164a = aVar;
    }
}

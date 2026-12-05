package in.swiggy.android.dynamicwidget.common;

import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final a b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f47576c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47577a;

    public /* synthetic */ a(int i2) {
        this.f47577a = i2;
    }

    public final String a(DynamicCreativeConfig dynamicCreativeConfig) {
        AnalyticsData analytics;
        int i2 = this.f47577a;
        dynamicCreativeConfig.getClass();
        switch (i2) {
            case 0:
                DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig.getClass();
                m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
                a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
                String strM = h.m(a1Var != null ? a1Var.f25993d : null);
                if (strM == null) {
                    strM = "";
                }
                return (StringsKt.T(strM) && ((analytics = dynamicCreativeConfig.getAnalytics()) == null || (strM = analytics.getValue()) == null)) ? "" : strM;
            default:
                DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig2.getClass();
                m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
                a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                String strM2 = h.m(a1Var2 != null ? a1Var2.f25993d : null);
                return strM2 == null ? "" : strM2;
        }
    }
}

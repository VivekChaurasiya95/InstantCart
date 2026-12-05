package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67749a;
    public final /* synthetic */ o b;

    public /* synthetic */ n(o oVar, int i2) {
        this.f67749a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67749a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.track.v4.viewmodels.q qVar = oVar.f67756j;
                AnalyticsData analyticsData = oVar.f67753g;
                qVar.invoke();
                in.swiggy.android.track.v4.navigation.a aVar = oVar.f67752f;
                in.swiggy.android.track.v4.data.actionableinfo.model.a aVar2 = oVar.f67750d;
                CTA cta = aVar2.f66418d;
                String link = cta != null ? cta.getLink() : null;
                CTA cta2 = aVar2.f66418d;
                aVar.a(link, cta2 != null ? cta2.getCtaInfo() : null, analyticsData);
                in.swiggy.android.analytics.interfaces.a aVar3 = oVar.f67754h;
                String screenName = analyticsData.getScreenName();
                String clickObjectName = analyticsData.getClickObjectName();
                String value = analyticsData.getValue();
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() : 9999;
                String context = analyticsData.getContext();
                if (context == null) {
                    context = "-";
                }
                aVar3.d(aVar3.s(screenName, clickObjectName, value, iIntValue, context, analyticsData.getExtraData()));
                return Unit.f87273a;
            case 1:
                oVar.f67755i.getClass();
                ThemeType themeType = ThemeType.DEFAULT;
                ThemeType themeType2 = ThemeType.TOING;
                in.swiggy.android.mvvm.services.k kVar = oVar.f67751e;
                return Integer.valueOf(themeType == themeType2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
            case 2:
                return oVar.f67751e.f(in.swiggy.android.mxn.j.action_item_placeholder);
            default:
                oVar.f67755i.getClass();
                ThemeType themeType3 = ThemeType.DEFAULT;
                ThemeType themeType4 = ThemeType.TOING;
                in.swiggy.android.mvvm.services.k kVar2 = oVar.f67751e;
                return Integer.valueOf((int) (themeType3 == themeType4 ? kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_34dp) : kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_28dp)));
        }
    }
}

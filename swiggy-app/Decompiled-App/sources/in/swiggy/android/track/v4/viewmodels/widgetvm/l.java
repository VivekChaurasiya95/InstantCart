package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67738a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(m mVar, int i2) {
        this.f67738a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67738a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.f67745j.getClass();
                ThemeType themeType = ThemeType.DEFAULT;
                ThemeType themeType2 = ThemeType.TOING;
                in.swiggy.android.mvvm.services.k kVar = mVar.f67740e;
                return Integer.valueOf(themeType == themeType2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
            case 1:
                return mVar.f67740e.f(in.swiggy.android.mxn.j.action_item_placeholder);
            case 2:
                mVar.f67745j.getClass();
                ThemeType themeType3 = ThemeType.DEFAULT;
                ThemeType themeType4 = ThemeType.TOING;
                in.swiggy.android.mvvm.services.k kVar2 = mVar.f67740e;
                return Integer.valueOf((int) (themeType3 == themeType4 ? kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_34dp) : kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_28dp)));
            default:
                in.swiggy.android.track.v4.navigation.a aVar = mVar.f67741f;
                AnalyticsData analyticsData = mVar.f67743h;
                in.swiggy.android.track.v4.data.actionableinfo.model.a aVar2 = mVar.f67739d;
                CTA cta = aVar2.f66418d;
                String link = cta != null ? cta.getLink() : null;
                CTA cta2 = aVar2.f66418d;
                in.swiggy.android.track.v4.navigation.a.b(aVar, link, cta2 != null ? cta2.getCtaInfo() : null, 4);
                in.swiggy.android.analytics.interfaces.a aVar3 = mVar.f67744i;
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
        }
    }
}

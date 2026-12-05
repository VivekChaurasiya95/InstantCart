package in.swiggy.android.widget.dynamic.widget.compose.factory;

import com.swiggy.android.dw.renderer.view.utils.analytics.n;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f71183a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f71184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f71186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f71188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f71189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f71190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f71191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f71192k;

    public c(dagger.a aVar, dagger.a aVar2, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar4, in.swiggy.android.analytics.interfaces.a aVar5, k kVar, a aVar6, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar2) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar4.getClass();
        aVar5.getClass();
        kVar.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        this.f71183a = aVar;
        this.b = aVar2;
        this.f71184c = aVar3;
        this.f71185d = bVar;
        this.f71186e = aVar4;
        this.f71187f = aVar5;
        this.f71188g = kVar;
        this.f71189h = aVar6;
        this.f71190i = iFeatureFlags;
        this.f71191j = kVar2;
        this.f71192k = kotlinx.coroutines.flow.i.a(n.f25807a);
    }

    public final i a(DynamicWidgetConfig dynamicWidgetConfig, ThemeType themeType) {
        dynamicWidgetConfig.getClass();
        themeType.getClass();
        in.swiggy.android.dynamicwidget.common.theme.b bVarB = new in.swiggy.android.dynamicwidget.common.theme.d(this.f71191j, this.f71185d).b(themeType);
        Object obj = this.f71183a.get();
        obj.getClass();
        in.swiggy.android.dynamicwidget.common.d dVar = (in.swiggy.android.dynamicwidget.common.d) obj;
        Object obj2 = this.b.get();
        obj2.getClass();
        in.swiggy.android.dynamicwidget.common.b bVar = (in.swiggy.android.dynamicwidget.common.b) obj2;
        DwBadgeItemFactoryImpl$create$vm$1 dwBadgeItemFactoryImpl$create$vm$1 = new DwBadgeItemFactoryImpl$create$vm$1(1, this, c.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0);
        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
        if (strM == null) {
            strM = "";
        }
        return new i(dynamicWidgetConfig, dVar, bVar, this.f71186e, this.f71192k, this.f71187f, dwBadgeItemFactoryImpl$create$vm$1, this.f71184c, new DynamicWidgetAnalyticsData(1, 384, "", strM, "", "", null), this.f71185d, this.f71190i, null, null, this.f71189h, bVarB.f47581a, bVarB.b, 28672);
    }
}

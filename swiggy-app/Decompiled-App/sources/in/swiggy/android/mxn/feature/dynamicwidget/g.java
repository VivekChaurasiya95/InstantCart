package in.swiggy.android.mxn.feature.dynamicwidget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.android.dw.renderer.view.utils.analytics.n;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mvvm.l;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f58791a;
    public final in.swiggy.android.dynamicwidget.common.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.b f58792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.b f58793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f58794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f58795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f58796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f58798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.c f58799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f58800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IFeatureFlags f58801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f58802m;

    public g(in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar, in.swiggy.android.analytics.newrelic.b bVar3, h hVar, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar3, IFeatureFlags iFeatureFlags) {
        iVar.getClass();
        dVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar.getClass();
        bVar3.getClass();
        hVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.f58791a = iVar;
        this.b = dVar;
        this.f58792c = bVar;
        this.f58793d = bVar2;
        this.f58794e = aVar;
        this.f58795f = bVar3;
        this.f58796g = hVar;
        this.f58797h = aVar2;
        this.f58798i = kVar;
        this.f58799j = cVar;
        this.f58800k = aVar3;
        this.f58801l = iFeatureFlags;
        this.f58802m = kotlinx.coroutines.flow.i.a(n.f25807a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final f a(Context context, DynamicWidgetConfig dynamicWidgetConfig) {
        ThemeType themeType;
        SystemTheme systemTheme;
        context.getClass();
        dynamicWidgetConfig.getClass();
        r rVarA = new in.swiggy.android.dynamicwidget.common.theme.d(new l(context), this.f58795f).a(0, new l(context));
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        switch (in.swiggy.android.dynamicwidget.common.theme.c.f47582a[m.s0(context).ordinal()]) {
            case 1:
                themeType = ThemeType.LIGHT;
                break;
            case 2:
                themeType = ThemeType.DARK;
                break;
            case 3:
                themeType = ThemeType.POP;
                break;
            case 4:
                themeType = ThemeType.INSTAMART_LIGHT;
                break;
            case 5:
                themeType = ThemeType.INSTAMART_DARK;
                break;
            case 6:
                themeType = ThemeType.TOING;
                break;
            case 7:
                themeType = ThemeType.GIFTING_LIGHT;
                break;
            case 8:
                themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLUE;
                break;
            case 9:
                themeType = ThemeType.DO_DIGITAL_MENU_BRAND_GREEN;
                break;
            case 10:
                themeType = ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE;
                break;
            case 11:
                themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLACK;
                break;
            case 12:
                themeType = ThemeType.GOURMET_DARK;
                break;
            case 13:
                themeType = ThemeType.DINEOUT_LIGHT;
                break;
            case 14:
                themeType = ThemeType.DINEOUT_DARK;
                break;
            case 15:
                themeType = ThemeType.AIP;
                break;
            case 16:
                themeType = ThemeType.FoodGenAILight;
                break;
            default:
                p.j();
                return null;
        }
        switch (in.swiggy.android.dynamicwidget.common.theme.c.b[themeType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                systemTheme = SystemTheme.DARK;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                systemTheme = SystemTheme.LIGHT;
                break;
            default:
                p.j();
                return null;
        }
        return new f(new in.swiggy.android.dynamicwidget.common.theme.b(rVarA, systemTheme), new DynamicWidget(context, attributeSet, 2, objArr == true ? 1 : 0), dynamicWidgetConfig, this.f58791a, this.b, this.f58792c, this.f58793d, this.f58794e, this.f58795f, this.f58796g, this.f58797h, this.f58798i, this.f58799j, this.f58800k, this.f58801l, new DynamicWidgetBadgeProvider$get$1(1, this, g.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0), this.f58802m, new DynamicWidgetAnalyticsData(1, 384, "", "", "", "", null));
    }
}

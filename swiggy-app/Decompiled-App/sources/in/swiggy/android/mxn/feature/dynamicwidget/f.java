package in.swiggy.android.mxn.feature.dynamicwidget;

import com.swiggy.android.dw.renderer.view.DynamicWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.b f58779a;
    public final DynamicWidget b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DynamicWidgetConfig f58780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f58781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.d f58782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.b f58783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.b f58784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f58785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f58786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f58787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.c f58789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f58790m;
    public final IFeatureFlags n;
    public final Function1 o;
    public final p0 p;
    public final DynamicWidgetAnalyticsData q;
    public final Lazy r;

    public f(in.swiggy.android.dynamicwidget.common.theme.b bVar, DynamicWidget dynamicWidget, DynamicWidgetConfig dynamicWidgetConfig, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar3, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar, in.swiggy.android.analytics.newrelic.b bVar4, h hVar, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar3, IFeatureFlags iFeatureFlags, Function1 function1, q0 q0Var, DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData) {
        dynamicWidgetConfig.getClass();
        iVar.getClass();
        dVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        aVar.getClass();
        bVar4.getClass();
        hVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        q0Var.getClass();
        this.f58779a = bVar;
        this.b = dynamicWidget;
        this.f58780c = dynamicWidgetConfig;
        this.f58781d = iVar;
        this.f58782e = dVar;
        this.f58783f = bVar2;
        this.f58784g = bVar3;
        this.f58785h = aVar;
        this.f58786i = bVar4;
        this.f58787j = hVar;
        this.f58788k = aVar2;
        this.f58789l = cVar;
        this.f58790m = aVar3;
        this.n = iFeatureFlags;
        this.o = function1;
        this.p = q0Var;
        this.q = dynamicWidgetAnalyticsData;
        this.r = LazyKt.lazy(new d(this, 3));
    }

    public final i a() {
        return (i) this.r.getF87262a();
    }
}

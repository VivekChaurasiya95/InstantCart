package in.swiggy.android.mxn.feature.dynamicwidget;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.t;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.r;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.f7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a implements s {
    public final ObservableBoolean A;
    public final ObservableField B;
    public u1 C;
    public u1 D;
    public com.swiggy.android.dw.state.a E;
    public final Lazy F;
    public boolean G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f58806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DynamicWidgetConfig f58807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f58808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.d f58809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.b f58810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.b f58811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.c f58812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f58813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f58814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p0 f58815m;
    public final DynamicWidgetAnalyticsData n;
    public final in.swiggy.android.analytics.interfaces.a o;
    public final Function1 p;
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a q;
    public final in.swiggy.android.analytics.newrelic.b r;
    public final IFeatureFlags s;
    public final Function1 t;
    public final List u;
    public final List v;
    public final Function1 w;
    public final Function0 x;
    public final r y;
    public final SystemTheme z;

    public i(DynamicWidgetConfig dynamicWidgetConfig, io.ktor.client.plugins.api.c cVar, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar, h hVar, p0 p0Var, DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData, in.swiggy.android.analytics.interfaces.a aVar2, Function1 function1, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, in.swiggy.android.analytics.newrelic.b bVar3, IFeatureFlags iFeatureFlags, Function1 function2, List list, List list2, Function1 function3, Function0 function0, r rVar, SystemTheme systemTheme) {
        dynamicWidgetConfig.getClass();
        dVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        cVar2.getClass();
        aVar.getClass();
        hVar.getClass();
        p0Var.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar3.getClass();
        iFeatureFlags.getClass();
        list.getClass();
        list2.getClass();
        rVar.getClass();
        systemTheme.getClass();
        this.f58806d = in.swiggy.android.commons.utils.f.b();
        this.f58807e = dynamicWidgetConfig;
        this.f58808f = cVar;
        this.f58809g = dVar;
        this.f58810h = bVar;
        this.f58811i = bVar2;
        this.f58812j = cVar2;
        this.f58813k = aVar;
        this.f58814l = hVar;
        this.f58815m = p0Var;
        this.n = dynamicWidgetAnalyticsData;
        this.o = aVar2;
        this.p = function1;
        this.q = aVar3;
        this.r = bVar3;
        this.s = iFeatureFlags;
        this.t = function2;
        this.u = list;
        this.v = list2;
        this.w = function3;
        this.x = function0;
        this.y = rVar;
        this.z = systemTheme;
        this.A = new ObservableBoolean(true);
        this.B = new ObservableField();
        this.F = LazyKt.lazy(new p(13));
        this.G = true;
    }

    public static final void R3(i iVar, String str) throws JSONException {
        JSONObject jSONObjectP = k.p(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, str);
        in.swiggy.android.analytics.interfaces.a aVar = iVar.o;
        DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = iVar.n;
        iVar.o.d(aVar.s(dynamicWidgetAnalyticsData.f47568a, "click-video-card-item", dynamicWidgetAnalyticsData.f47575i, dynamicWidgetAnalyticsData.f47570d, JSONObjectInstrumentation.toString(jSONObjectP), iVar.V3(dynamicWidgetAnalyticsData.f47572f, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47573g)));
    }

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.f58806d.L1();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.f58806d.R0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S3(String str, ContinuationImpl continuationImpl) {
        DynamicWidgetViewModel$fetchJSONFromRepository$1 dynamicWidgetViewModel$fetchJSONFromRepository$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof DynamicWidgetViewModel$fetchJSONFromRepository$1) {
            dynamicWidgetViewModel$fetchJSONFromRepository$1 = (DynamicWidgetViewModel$fetchJSONFromRepository$1) continuationImpl;
            int i2 = dynamicWidgetViewModel$fetchJSONFromRepository$1.f58749d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dynamicWidgetViewModel$fetchJSONFromRepository$1.f58749d = i2 - Integer.MIN_VALUE;
            } else {
                dynamicWidgetViewModel$fetchJSONFromRepository$1 = new DynamicWidgetViewModel$fetchJSONFromRepository$1(this, continuationImpl);
            }
        } else {
            dynamicWidgetViewModel$fetchJSONFromRepository$1 = new DynamicWidgetViewModel$fetchJSONFromRepository$1(this, continuationImpl);
        }
        Object obj = dynamicWidgetViewModel$fetchJSONFromRepository$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dynamicWidgetViewModel$fetchJSONFromRepository$1.f58749d;
        try {
            if (i3 == 0) {
                l.b(obj);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                n nVar = new n(new t(new coil.compose.h(kotlinx.coroutines.flow.i.n(this.q.a(str), in.swiggy.android.commons.utils.f.b().R0()), 17), 5), new DynamicWidgetViewModel$fetchJSONFromRepository$4(ref$ObjectRef2, null), 1);
                DynamicWidgetViewModel$fetchJSONFromRepository$5 dynamicWidgetViewModel$fetchJSONFromRepository$5 = new DynamicWidgetViewModel$fetchJSONFromRepository$5(ref$ObjectRef2, null);
                dynamicWidgetViewModel$fetchJSONFromRepository$1.f58747a = ref$ObjectRef2;
                dynamicWidgetViewModel$fetchJSONFromRepository$1.f58749d = 1;
                if (kotlinx.coroutines.flow.i.h(nVar, dynamicWidgetViewModel$fetchJSONFromRepository$5, dynamicWidgetViewModel$fetchJSONFromRepository$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = dynamicWidgetViewModel$fetchJSONFromRepository$1.f58747a;
                l.b(obj);
            }
            Result result = (Result) ref$ObjectRef.f87429a;
            if (result != null) {
                return result.f87264a;
            }
            kotlin.k kVar = Result.b;
            return new Result.Failure(new IllegalStateException("No response received"));
        } catch (Exception e2) {
            kotlin.k kVar2 = Result.b;
            return new Result.Failure(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r6 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T3(String str, ContinuationImpl continuationImpl) throws Throwable {
        DynamicWidgetViewModel$fetchJSONWithCacheManager$1 dynamicWidgetViewModel$fetchJSONWithCacheManager$1;
        Object objA;
        Object objD;
        if (continuationImpl instanceof DynamicWidgetViewModel$fetchJSONWithCacheManager$1) {
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1 = (DynamicWidgetViewModel$fetchJSONWithCacheManager$1) continuationImpl;
            int i2 = dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58758d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58758d = i2 - Integer.MIN_VALUE;
            } else {
                dynamicWidgetViewModel$fetchJSONWithCacheManager$1 = new DynamicWidgetViewModel$fetchJSONWithCacheManager$1(this, continuationImpl);
            }
        } else {
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1 = new DynamicWidgetViewModel$fetchJSONWithCacheManager$1(this, continuationImpl);
        }
        Object obj = dynamicWidgetViewModel$fetchJSONWithCacheManager$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58758d;
        if (i3 == 0) {
            l.b(obj);
            com.swiggy.android.dw.renderer.view.utils.cache.a aVar = com.swiggy.android.dw.renderer.view.utils.cache.a.f25821a;
            DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1 dynamicWidgetViewModel$fetchJSONWithCacheManager$result$1 = new DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1(this, null);
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58756a = str;
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58758d = 1;
            objA = aVar.a(str, dynamicWidgetViewModel$fetchJSONWithCacheManager$result$1, dynamicWidgetViewModel$fetchJSONWithCacheManager$1);
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            str = dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58756a;
            l.b(obj);
            objA = ((Result) obj).f87264a;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        Throwable thA = Result.a(objA);
        if (thA == null) {
            String str2 = (String) objA;
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58756a = null;
            dynamicWidgetViewModel$fetchJSONWithCacheManager$1.f58758d = 2;
            if (str2 == null) {
                X3("EXCEPTION_RESPONSE", str, null);
                objD = Unit.f87273a;
            } else {
                objD = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.f.b().R0(), new DynamicWidgetViewModel$loadJSON$2(this, str2, null), dynamicWidgetViewModel$fetchJSONWithCacheManager$1);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            }
        } else {
            X3("EXCEPTION_NETWORK", str, thA);
        }
        return Unit.f87273a;
    }

    public final String U3() {
        return this.n.f47569c;
    }

    public final HashMap V3(String str, String str2, String str3) {
        Map map = this.n.f47574h;
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str2);
        if (str3 == null || StringsKt.T(str3)) {
            str3 = "null";
        }
        map2.put("order_id", str3);
        return map2;
    }

    public final com.swiggy.android.dw.renderer.view.h W3(Context context) {
        context.getClass();
        com.swiggy.android.dw.renderer.view.h hVar = new com.swiggy.android.dw.renderer.view.h(context, this.f58809g, this.f58810h, this.f58808f, this.p, this.f58811i, this.f58814l, this.f58815m, this.f58812j, this.f58813k);
        for (in.swiggy.android.widget.item.meals.b bVar : this.u) {
            bVar.getClass();
            String str = bVar.f74508g;
            if (StringsKt.T(str)) {
                com.google.gson.internal.c.t("SlotViewFactory.slotId cannot be blank.");
                return null;
            }
            hVar.f25702m.put(str, bVar);
        }
        for (in.swiggy.android.widget.item.meals.g gVar : this.v) {
            gVar.getClass();
            String str2 = gVar.f74546f;
            if (StringsKt.T(str2)) {
                com.google.gson.internal.c.t("ClickActionHandler.actionId cannot be blank.");
                return null;
            }
            hVar.n.put(str2, gVar);
        }
        in.swiggy.android.commons.utils.p.c(this.D);
        this.D = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DynamicWidgetViewModel$listenToDynamicWidgetEvents$1(hVar.f25701l, this, null), 3);
        return hVar;
    }

    public final void X3(String str, String str2, Throwable th) {
        str2.getClass();
        if (th != null) {
            w.l("DynamicWidgetViewModel", th);
        }
        this.r.a("dynamic_widget_errors", com.airbnb.lottie.compose.a.s("error_type", str, "template", str2));
        this.A.b();
    }

    public final void Y3() {
        g1 g1Var;
        j7 j7Var;
        String str;
        for (m1 m1Var : this.f58807e.getTemplatingConfig().values()) {
            boolean z = m1Var instanceof e0;
            DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = this.n;
            if (z) {
                e0 e0Var = (e0) m1Var;
                if (!StringsKt.T(e0Var.f26016d) && e0Var.f26021i == null) {
                    in.swiggy.android.analytics.newrelic.d.b(this.r, "dynamic_widget_lottie", e0Var.f26016d, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47568a, null, dynamicWidgetAnalyticsData.f47569c);
                }
            } else if ((m1Var instanceof g1) && (j7Var = (g1Var = (g1) m1Var).f26027d) != null && g1Var.f26028e == null) {
                if (j7Var instanceof f7) {
                    str = ((f7) j7Var).b;
                } else {
                    if (!(j7Var instanceof i7)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    str = ((i7) j7Var).b;
                }
                if (StringsKt.T(str)) {
                    str = null;
                }
                in.swiggy.android.analytics.newrelic.d.c(this.r, "dynamic_widget_video", str, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47568a, null, dynamicWidgetAnalyticsData.f47569c);
            }
        }
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.f58806d.Z2();
    }

    public final void Z3(long j2) {
        if (j2 > 0) {
            DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = this.n;
            this.o.a(this.o.s(dynamicWidgetAnalyticsData.f47568a, "impression-media-card-video-time", dynamicWidgetAnalyticsData.f47575i, dynamicWidgetAnalyticsData.f47570d, String.valueOf(j2), V3(dynamicWidgetAnalyticsData.f47572f, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47573g)));
        }
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.f58806d.getDefault();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.commons.utils.p.c(this.C);
        this.C = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DynamicWidgetViewModel$init$$inlined$ioScope$1(this, null), 2);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        com.swiggy.android.dw.state.a aVar = this.E;
        if (aVar != null) {
            aVar.a();
        }
        this.E = null;
        super.onCleared();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.f58806d.w2();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(DynamicWidgetConfig dynamicWidgetConfig, io.ktor.client.plugins.api.c cVar, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar, h hVar, p0 p0Var, DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData, in.swiggy.android.analytics.interfaces.a aVar2, Function1 function1, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, in.swiggy.android.analytics.newrelic.b bVar3, IFeatureFlags iFeatureFlags, Function1 function2, r rVar, SystemTheme systemTheme) {
        EmptyList emptyList = EmptyList.f87280a;
        this(dynamicWidgetConfig, cVar, dVar, bVar, bVar2, cVar2, aVar, hVar, p0Var, dynamicWidgetAnalyticsData, aVar2, function1, aVar3, bVar3, iFeatureFlags, function2, emptyList, emptyList, new q(22), new in.swiggy.android.cappingsdk.periodic.module.b(15), rVar, systemTheme);
    }
}

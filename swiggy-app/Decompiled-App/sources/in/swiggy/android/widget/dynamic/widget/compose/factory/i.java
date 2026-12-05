package in.swiggy.android.widget.dynamic.widget.compose.factory;

import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.t;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.f7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.widget.dish.compose.kit.q;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicWidgetConfig f71220a;
    public final in.swiggy.android.dynamicwidget.common.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.b f71221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f71222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f71223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f71224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f71225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DynamicWidgetAnalyticsData f71226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f71228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f71229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f71230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f71231m;
    public final r n;
    public final SystemTheme o;
    public final MutableLiveData p;
    public u1 q;
    public com.swiggy.android.dw.state.a r;
    public final Lazy s;
    public d0 t;

    public i(DynamicWidgetConfig dynamicWidgetConfig, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar, q0 q0Var, in.swiggy.android.analytics.interfaces.a aVar2, Function1 function1, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData, in.swiggy.android.analytics.newrelic.b bVar2, IFeatureFlags iFeatureFlags, List list, List list2, a aVar4, r rVar, SystemTheme systemTheme, int i2) {
        list = (i2 & 4096) != 0 ? EmptyList.f87280a : list;
        list2 = (i2 & 8192) != 0 ? EmptyList.f87280a : list2;
        dynamicWidgetConfig.getClass();
        dVar.getClass();
        bVar.getClass();
        aVar.getClass();
        q0Var.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        list.getClass();
        list2.getClass();
        rVar.getClass();
        systemTheme.getClass();
        this.f71220a = dynamicWidgetConfig;
        this.b = dVar;
        this.f71221c = bVar;
        this.f71222d = aVar;
        this.f71223e = q0Var;
        this.f71224f = function1;
        this.f71225g = aVar3;
        this.f71226h = dynamicWidgetAnalyticsData;
        this.f71227i = bVar2;
        this.f71228j = iFeatureFlags;
        this.f71229k = list;
        this.f71230l = list2;
        this.f71231m = aVar4;
        this.n = rVar;
        this.o = systemTheme;
        new MutableLiveData(Boolean.TRUE);
        this.p = new MutableLiveData();
        this.s = LazyKt.lazy(new q(4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        DynamicWidgetItemViewModel$fetchJSONFromRepository$1 dynamicWidgetItemViewModel$fetchJSONFromRepository$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof DynamicWidgetItemViewModel$fetchJSONFromRepository$1) {
            dynamicWidgetItemViewModel$fetchJSONFromRepository$1 = (DynamicWidgetItemViewModel$fetchJSONFromRepository$1) continuationImpl;
            int i2 = dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71162d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71162d = i2 - Integer.MIN_VALUE;
            } else {
                dynamicWidgetItemViewModel$fetchJSONFromRepository$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepository$1(this, continuationImpl);
            }
        } else {
            dynamicWidgetItemViewModel$fetchJSONFromRepository$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepository$1(this, continuationImpl);
        }
        Object obj = dynamicWidgetItemViewModel$fetchJSONFromRepository$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71162d;
        try {
            if (i3 == 0) {
                l.b(obj);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                kotlinx.coroutines.flow.g gVarA = this.f71225g.a(str);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                n nVar = new n(new t(new coil.compose.h(kotlinx.coroutines.flow.i.n(gVarA, kotlinx.coroutines.scheduling.d.f88225a), 23), 11), new DynamicWidgetItemViewModel$fetchJSONFromRepository$4(ref$ObjectRef2, null), 1);
                DynamicWidgetItemViewModel$fetchJSONFromRepository$5 dynamicWidgetItemViewModel$fetchJSONFromRepository$5 = new DynamicWidgetItemViewModel$fetchJSONFromRepository$5(ref$ObjectRef2, null);
                dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71160a = ref$ObjectRef2;
                dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71162d = 1;
                if (kotlinx.coroutines.flow.i.h(nVar, dynamicWidgetItemViewModel$fetchJSONFromRepository$5, dynamicWidgetItemViewModel$fetchJSONFromRepository$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = dynamicWidgetItemViewModel$fetchJSONFromRepository$1.f71160a;
                l.b(obj);
            }
            Result result = (Result) ref$ObjectRef.f87429a;
            if (result != null) {
                return result.f87264a;
            }
            k kVar = Result.b;
            return new Result.Failure(new IllegalStateException("No response received"));
        } catch (Exception e2) {
            k kVar2 = Result.b;
            return new Result.Failure(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r6 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, ContinuationImpl continuationImpl) throws Throwable {
        DynamicWidgetItemViewModel$fetchJSONWithCacheManager$1 dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1;
        Object objA;
        Object objD;
        if (continuationImpl instanceof DynamicWidgetItemViewModel$fetchJSONWithCacheManager$1) {
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1 = (DynamicWidgetItemViewModel$fetchJSONWithCacheManager$1) continuationImpl;
            int i2 = dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71171d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71171d = i2 - Integer.MIN_VALUE;
            } else {
                dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1 = new DynamicWidgetItemViewModel$fetchJSONWithCacheManager$1(this, continuationImpl);
            }
        } else {
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1 = new DynamicWidgetItemViewModel$fetchJSONWithCacheManager$1(this, continuationImpl);
        }
        Object obj = dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71171d;
        if (i3 == 0) {
            l.b(obj);
            com.swiggy.android.dw.renderer.view.utils.cache.a aVar = com.swiggy.android.dw.renderer.view.utils.cache.a.f25821a;
            DynamicWidgetItemViewModel$fetchJSONWithCacheManager$result$1 dynamicWidgetItemViewModel$fetchJSONWithCacheManager$result$1 = new DynamicWidgetItemViewModel$fetchJSONWithCacheManager$result$1(this, null);
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71169a = str;
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71171d = 1;
            objA = aVar.a(str, dynamicWidgetItemViewModel$fetchJSONWithCacheManager$result$1, dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1);
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            str = dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71169a;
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
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71169a = null;
            dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1.f71171d = 2;
            if (str2 == null) {
                d("EXCEPTION_RESPONSE", str, null);
                objD = Unit.f87273a;
            } else {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new DynamicWidgetItemViewModel$loadJSON$2(this, str2, null), dynamicWidgetItemViewModel$fetchJSONWithCacheManager$1);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            }
        } else {
            d("EXCEPTION_NETWORK", str, thA);
        }
        return Unit.f87273a;
    }

    public final com.swiggy.android.dw.renderer.compose.h c(in.swiggy.android.widget.dynamic.widget.compose.c cVar) {
        cVar.getClass();
        h hVar = new h(this);
        in.swiggy.android.dochatbot.databinding.b bVar = new in.swiggy.android.dochatbot.databinding.b(this, 22);
        com.swiggy.android.dw.renderer.compose.h hVar2 = new com.swiggy.android.dw.renderer.compose.h(hVar, new h(this), cVar, this.f71224f, this.f71231m, bVar, new coil.compose.h(this.f71223e, 24));
        for (in.swiggy.android.widget.meals.compose.factory.g gVar : this.f71229k) {
            gVar.getClass();
            String str = gVar.f74874f;
            if (StringsKt.T(str)) {
                com.google.gson.internal.c.t("SlotContentFactory.slotId cannot be blank.");
                return null;
            }
            hVar2.f25510h.put(str, gVar);
        }
        for (in.swiggy.android.widget.item.meals.g gVar2 : this.f71230l) {
            gVar2.getClass();
            String str2 = gVar2.f74546f;
            if (StringsKt.T(str2)) {
                com.google.gson.internal.c.t("ClickActionHandler.actionId cannot be blank.");
                return null;
            }
            hVar2.f25511i.put(str2, gVar2);
        }
        return hVar2;
    }

    public final void d(String str, String str2, Throwable th) {
        str2.getClass();
        if (th != null) {
            w.l("DynamicWidgetViewModel", th);
        }
        this.f71227i.a("dynamic_widget_errors", com.airbnb.lottie.compose.a.s("error_type", str, "template", str2));
    }

    public final void e(d0 d0Var) {
        d0Var.getClass();
        this.t = d0Var;
        p.c(this.q);
        d0 d0Var2 = this.t;
        u1 u1VarW = null;
        if (d0Var2 != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            u1VarW = kotlinx.coroutines.n.w(d0Var2, kotlinx.coroutines.scheduling.d.f88225a, null, new DynamicWidgetItemViewModel$init$1(this, null), 2);
        }
        this.q = u1VarW;
    }

    public final void f() {
        g1 g1Var;
        j7 j7Var;
        String str;
        for (m1 m1Var : this.f71220a.getTemplatingConfig().values()) {
            boolean z = m1Var instanceof e0;
            DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = this.f71226h;
            if (z) {
                e0 e0Var = (e0) m1Var;
                if (!StringsKt.T(e0Var.f26016d) && e0Var.f26021i == null) {
                    in.swiggy.android.analytics.newrelic.d.b(this.f71227i, "dynamic_widget_lottie", e0Var.f26016d, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47568a, null, dynamicWidgetAnalyticsData.f47569c);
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
                in.swiggy.android.analytics.newrelic.d.c(this.f71227i, "dynamic_widget_video", str, dynamicWidgetAnalyticsData.b, dynamicWidgetAnalyticsData.f47568a, null, dynamicWidgetAnalyticsData.f47569c);
            }
        }
    }
}

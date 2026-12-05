package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final j0 Companion = new j0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.floatingprogressbutton.model.c f46428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f46430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f46431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f46432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f46433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f46435k;

    /* JADX WARN: Type inference failed for: r7v1, types: [in.swiggy.android.dodigitalmenu.viewmodel.i0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [in.swiggy.android.dodigitalmenu.viewmodel.i0] */
    public k0(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.analytics.interfaces.a aVar) {
        in.swiggy.android.dochatbot.viewmodels.f fVar = new in.swiggy.android.dochatbot.viewmodels.f(15);
        cVar.getClass();
        cVar2.getClass();
        hVar.getClass();
        gVar.getClass();
        pVar.getClass();
        aVar.getClass();
        this.f46428d = cVar;
        this.f46429e = aVar;
        this.f46430f = fVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f46431g = mutableLiveData;
        try {
            final int i2 = 0;
            final int i3 = 1;
            mutableLiveData.postValue(com.facebook.appevents.codeless.i.K(cVar.a(), cVar2, BusinessLine.Dineout, new Function0(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.i0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    k0 k0Var = this.b;
                    switch (i4) {
                        case 0:
                            in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar3 = k0Var.f46428d;
                            try {
                                String strR3 = k0Var.R3();
                                in.swiggy.android.analytics.interfaces.a aVar2 = k0Var.f46429e;
                                AnalyticsData analyticsDataA = cVar3.a().a();
                                String screenName = analyticsDataA != null ? analyticsDataA.getScreenName() : null;
                                AnalyticsData analyticsDataA2 = cVar3.a().a();
                                k0Var.f46429e.d(aVar2.s(screenName, "click-timer-complete", "complete", 1, strR3, analyticsDataA2 != null ? analyticsDataA2.getExtraData() : null));
                                break;
                            } catch (Exception unused) {
                            }
                            break;
                        default:
                            in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar4 = k0Var.f46428d;
                            try {
                                String strR4 = k0Var.R3();
                                in.swiggy.android.analytics.interfaces.a aVar3 = k0Var.f46429e;
                                AnalyticsData analyticsDataA3 = cVar4.a().a();
                                String screenName2 = analyticsDataA3 != null ? analyticsDataA3.getScreenName() : null;
                                AnalyticsData analyticsDataA4 = cVar4.a().a();
                                k0Var.f46429e.d(aVar3.s(screenName2, "click-timer-cancel", "cancel", 1, strR4, analyticsDataA4 != null ? analyticsDataA4.getExtraData() : null));
                                break;
                            } catch (Exception unused2) {
                            }
                            k0Var.f46430f.invoke();
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.i0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    k0 k0Var = this.b;
                    switch (i4) {
                        case 0:
                            in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar3 = k0Var.f46428d;
                            try {
                                String strR3 = k0Var.R3();
                                in.swiggy.android.analytics.interfaces.a aVar2 = k0Var.f46429e;
                                AnalyticsData analyticsDataA = cVar3.a().a();
                                String screenName = analyticsDataA != null ? analyticsDataA.getScreenName() : null;
                                AnalyticsData analyticsDataA2 = cVar3.a().a();
                                k0Var.f46429e.d(aVar2.s(screenName, "click-timer-complete", "complete", 1, strR3, analyticsDataA2 != null ? analyticsDataA2.getExtraData() : null));
                                break;
                            } catch (Exception unused) {
                            }
                            break;
                        default:
                            in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar4 = k0Var.f46428d;
                            try {
                                String strR4 = k0Var.R3();
                                in.swiggy.android.analytics.interfaces.a aVar3 = k0Var.f46429e;
                                AnalyticsData analyticsDataA3 = cVar4.a().a();
                                String screenName2 = analyticsDataA3 != null ? analyticsDataA3.getScreenName() : null;
                                AnalyticsData analyticsDataA4 = cVar4.a().a();
                                k0Var.f46429e.d(aVar3.s(screenName2, "click-timer-cancel", "cancel", 1, strR4, analyticsDataA4 != null ? analyticsDataA4.getExtraData() : null));
                                break;
                            } catch (Exception unused2) {
                            }
                            k0Var.f46430f.invoke();
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
        } catch (Exception unused) {
            mutableLiveData.postValue(null);
        }
    }

    public final String R3() {
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.e(new Pair("pin", this.f46432h), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.f46434j), new Pair("table_id", this.f46433i), new Pair("user-name", this.f46435k)));
        strC.getClass();
        return strC;
    }
}

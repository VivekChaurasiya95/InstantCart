package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f49461a;
    public final /* synthetic */ in.swiggy.android.tejas.superV2.collection.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49462c;

    public /* synthetic */ y(z zVar, in.swiggy.android.tejas.superV2.collection.g gVar, int i2) {
        this.f49461a = zVar;
        this.b = gVar;
        this.f49462c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String planOfferHeaderText;
        String planOfferHeaderTextColor;
        String planOfferHeaderBgColor;
        z zVar = this.f49461a;
        in.swiggy.android.tejas.superV2.collection.g gVar = this.b;
        zVar.u = gVar;
        Function1 function1 = zVar.f49463a;
        in.swiggy.android.mvvm.services.k kVar = zVar.f49464c;
        ObservableField observableField = zVar.C;
        ObservableField observableField2 = zVar.f49474m;
        observableField2.f(gVar.getPriceCommSubtitle());
        Iterator<T> it = zVar.G.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                in.swiggy.android.tejas.superV2.collection.g gVar2 = zVar.u;
                String planOfferHeaderText2 = gVar2 != null ? gVar2.getPlanOfferHeaderText() : null;
                if (planOfferHeaderText2 == null || planOfferHeaderText2.length() == 0) {
                    observableField.f(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
                    ((LandingCollectionFragmentViewModel$init$4) function1).invoke(new in.swiggy.android.feature.landing.navigation.f());
                } else {
                    zVar.j("impression-half-card-header", "-");
                    observableField.f(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp)));
                    in.swiggy.android.tejas.superV2.collection.g gVar3 = zVar.u;
                    if (gVar3 == null || (planOfferHeaderText = gVar3.getPlanOfferHeaderText()) == null) {
                        planOfferHeaderText = "";
                    }
                    in.swiggy.android.tejas.superV2.collection.g gVar4 = zVar.u;
                    if (gVar4 == null || (planOfferHeaderTextColor = gVar4.getPlanOfferHeaderTextColor()) == null) {
                        planOfferHeaderTextColor = "";
                    }
                    in.swiggy.android.tejas.superV2.collection.g gVar5 = zVar.u;
                    if (gVar5 == null || (planOfferHeaderBgColor = gVar5.getPlanOfferHeaderBgColor()) == null) {
                        planOfferHeaderBgColor = "";
                    }
                    ((LandingCollectionFragmentViewModel$init$4) function1).invoke(new in.swiggy.android.feature.landing.navigation.f(planOfferHeaderText, planOfferHeaderTextColor, planOfferHeaderBgColor, true));
                }
                zVar.o = true;
                ObservableField observableField3 = zVar.v;
                in.swiggy.android.tejas.superV2.collection.g gVar6 = zVar.u;
                Pair pair = new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, gVar6 != null ? gVar6.getId() : null);
                in.swiggy.android.tejas.superV2.collection.g gVar7 = zVar.u;
                observableField3.f(kotlin.jvm.internal.m.t().c(p0.g(pair, new Pair("planPrice", gVar7 != null ? gVar7.getPriceCommSubtitle() : null), new Pair("ctaText", zVar.f49473l.b + " " + observableField2.b))));
                String str = (String) observableField3.b;
                if (str == null) {
                    str = "";
                }
                zVar.j("impression-join-one-expanded", str);
                if (!zVar.p) {
                    String str2 = (String) observableField3.b;
                    zVar.h("click-swiggy-one-plan-half-card-item", str2 != null ? str2 : "");
                }
                return Unit.f87273a;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
            if (i2 != this.f49462c) {
                aVar.getClass();
                ((n0) aVar).n.f(false);
            }
            i2 = i3;
        }
    }
}

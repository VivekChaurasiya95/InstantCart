package in.swiggy.android.launchApi.consumers;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.overlays.groupOrderCrouton.store.ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1;
import in.swiggy.android.overlays.groupOrderCrouton.store.d;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.launchApi.a {
    public in.swiggy.android.tejas.feature.launch.model.consumable.a A;
    public FeedbackOrder B;
    public d C;
    public final LinkedHashMap D;
    public k E;
    public final in.swiggy.android.tejas.feature.launch.b F;
    public final Lazy G;
    public final q H;
    public final kotlinx.coroutines.scheduling.d I;
    public final kotlinx.coroutines.android.d J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f55396a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f55397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f55398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f55399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f55400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f55401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f55402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Optional f55403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f55404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f55405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f55406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f55407m;
    public final d0 n;
    public final j0 o;
    public final d0 p;
    public final j0 q;
    public final d0 r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public FeedbackLaunchItem z;

    public b(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar6, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        sharedPreferences.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        this.f55396a = aVar;
        this.b = aVar2;
        this.f55397c = aVar3;
        this.f55398d = aVar4;
        this.f55399e = aVar5;
        this.f55400f = sharedPreferences;
        this.f55401g = aVar6;
        this.f55402h = iFeatureFlags;
        final int i2 = 1;
        this.f55404j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.launchApi.consumers.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        b bVar = this.b;
                        FeedbackViewmodel$imRatingCroutonUIData$2$1 feedbackViewmodel$imRatingCroutonUIData$2$1 = new FeedbackViewmodel$imRatingCroutonUIData$2$1(2, bVar, b.class, "onCloseImRatingClicked", "onCloseImRatingClicked(Ljava/lang/String;Z)V", 0);
                        Object obj = bVar.f55397c.get();
                        obj.getClass();
                        Object obj2 = bVar.f55398d.get();
                        obj2.getClass();
                        return new in.swiggy.android.overlays.imRatingCrouton.ui.a(feedbackViewmodel$imRatingCroutonUIData$2$1, (c) obj, (in.swiggy.android.analytics.interfaces.a) obj2);
                    default:
                        Optional optional = this.b.f55403i;
                        if (optional == null) {
                            Intrinsics.l("optionalFeedbackService");
                            throw null;
                        }
                        if (!optional.isPresent()) {
                            optional = null;
                        }
                        if (optional != null) {
                            return (in.swiggy.android.services.c) optional.get();
                        }
                        return null;
                }
            }
        });
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f55405k = mutableLiveData;
        this.f55406l = mutableLiveData;
        final int i3 = 0;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f55407m = j0VarB;
        this.n = i.c(j0VarB);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.o = j0VarB2;
        this.p = i.c(j0VarB2);
        j0 j0VarB3 = kotlinx.coroutines.flow.k.b(0, 1, null, 4);
        this.q = j0VarB3;
        this.r = i.c(j0VarB3);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.s = mutableLiveData2;
        this.t = mutableLiveData2;
        this.u = "";
        this.x = "SWIGGY_HOMEPAGE";
        this.y = "ux4-home-page";
        this.D = new LinkedHashMap();
        this.F = new in.swiggy.android.tejas.feature.launch.b();
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.launchApi.consumers.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        b bVar = this.b;
                        FeedbackViewmodel$imRatingCroutonUIData$2$1 feedbackViewmodel$imRatingCroutonUIData$2$1 = new FeedbackViewmodel$imRatingCroutonUIData$2$1(2, bVar, b.class, "onCloseImRatingClicked", "onCloseImRatingClicked(Ljava/lang/String;Z)V", 0);
                        Object obj = bVar.f55397c.get();
                        obj.getClass();
                        Object obj2 = bVar.f55398d.get();
                        obj2.getClass();
                        return new in.swiggy.android.overlays.imRatingCrouton.ui.a(feedbackViewmodel$imRatingCroutonUIData$2$1, (c) obj, (in.swiggy.android.analytics.interfaces.a) obj2);
                    default:
                        Optional optional = this.b.f55403i;
                        if (optional == null) {
                            Intrinsics.l("optionalFeedbackService");
                            throw null;
                        }
                        if (!optional.isPresent()) {
                            optional = null;
                        }
                        if (optional != null) {
                            return (in.swiggy.android.services.c) optional.get();
                        }
                        return null;
                }
            }
        });
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        this.H = n.a(g.c(w1VarD, dVar));
        this.I = dVar;
        this.J = m.f88127a;
    }

    public static void g(b bVar, boolean z, int i2) {
        boolean z2 = (i2 & 1) == 0;
        if ((i2 & 2) != 0) {
            z = false;
        }
        bVar.z = null;
        bVar.B = null;
        if (!z2) {
            bVar.A = null;
            bVar.D.clear();
            n.w(bVar.H, bVar.J, null, new FeedbackViewmodel$resetImRatingCroutonUIData$1(bVar, null), 2);
        }
        if (z) {
            bVar.u = "";
        }
    }

    public static void i(b bVar) {
        bVar.z = null;
        bVar.A = null;
        bVar.D.clear();
        n.w(bVar.H, bVar.J, null, new FeedbackViewmodel$resetImRatingCroutonUIData$1(bVar, null), 2);
    }

    @Override // in.swiggy.android.launchApi.a
    public final void a(in.swiggy.android.launchApi.aggregated.d dVar) {
        in.swiggy.android.tejas.feature.launch.model.network.e eVar;
        in.swiggy.android.tejas.feature.launch.model.network.e eVar2;
        in.swiggy.android.tejas.oldapi.network.responses.q qVar;
        g(this, false, 2);
        in.swiggy.android.tejas.commons.api.models.a foodLaunchData = dVar.getFoodLaunchData();
        if (foodLaunchData != null && (qVar = (in.swiggy.android.tejas.oldapi.network.responses.q) foodLaunchData.getData()) != null && qVar.a()) {
            this.B = qVar.mFeedbackData.b();
            return;
        }
        in.swiggy.android.tejas.commons.api.models.a dashLaunchData = dVar.getDashLaunchData();
        if (dashLaunchData != null && (eVar2 = (in.swiggy.android.tejas.feature.launch.model.network.e) dashLaunchData.getData()) != null) {
            this.F.getClass();
            FeedbackLaunchItem feedbackLaunchItemA = in.swiggy.android.tejas.feature.launch.b.a(eVar2);
            if (feedbackLaunchItemA != null) {
                this.z = feedbackLaunchItemA;
            }
        }
        if (dashLaunchData == null || (eVar = (in.swiggy.android.tejas.feature.launch.model.network.e) dashLaunchData.getData()) == null) {
            return;
        }
        List lastCompletedOrderV2 = eVar.getLastCompletedOrderV2();
        if (lastCompletedOrderV2.isEmpty() || this.A != null) {
            return;
        }
        if (!k.a.C((in.swiggy.android.tejas.feature.launch.model.consumable.a) lastCompletedOrderV2.get(0))) {
            f(((in.swiggy.android.tejas.feature.launch.model.consumable.a) lastCompletedOrderV2.get(0)).getOrderId(), ((in.swiggy.android.tejas.feature.launch.model.consumable.a) lastCompletedOrderV2.get(0)).getTitle(), "launch_api");
        } else {
            this.A = (in.swiggy.android.tejas.feature.launch.model.consumable.a) lastCompletedOrderV2.get(0);
            j();
        }
    }

    @Override // in.swiggy.android.launchApi.a
    public final void b() {
        g(this, false, 2);
    }

    public final in.swiggy.android.overlays.imRatingCrouton.ui.a c() {
        return (in.swiggy.android.overlays.imRatingCrouton.ui.a) this.G.getF87262a();
    }

    public final Object d(SuspendLambda suspendLambda) {
        kotlinx.coroutines.flow.g gVarN;
        d dVar = this.C;
        if (dVar != null) {
            in.swiggy.android.overlays.groupOrderCrouton.store.e eVar = (in.swiggy.android.overlays.groupOrderCrouton.store.e) dVar;
            gVarN = i.n(i.i(new f0(new ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1(((in.swiggy.android.overlays.impl.a) eVar.f61367a).f61425c, null, eVar))), this.I);
        } else {
            gVarN = null;
        }
        if (gVarN == null) {
            return Unit.f87273a;
        }
        Object objH = i.h(gVarN, new FeedbackViewmodel$initImRatingCrouton$2(this, null), suspendLambda);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f87273a;
    }

    public final void e(String str, String str2) {
        this.x = str;
        this.y = str2;
        in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC = c();
        aVarC.getClass();
        aVarC.f61390h = str2;
        Iterator it = aVarC.q.values().iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.overlays.imRatingCrouton.ui.b) it.next()).e(str2);
        }
    }

    public final void f(String str, String str2, String str3) {
        dagger.a aVar = this.f55399e;
        if (str == null) {
            str = "null";
        }
        try {
            Pair pair = new Pair("order_id", str);
            if (str2 == null) {
                str2 = "null";
            }
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("dash_feedback_v2_empty_items", p0.g(pair, new Pair(EntityTileTextContainer.TITLE, str2), new Pair("source", str3)));
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) aVar.get();
            String message = e2.getMessage();
            if (message == null) {
                message = "unknown_error";
            }
            bVar.h("dash_feedback_v2_logging_error", p0.g(new Pair("error", message), new Pair("source", str3)));
        }
    }

    public final void h(boolean z) {
        this.z = null;
        this.A = null;
        this.D.clear();
        n.w(this.H, this.J, null, new FeedbackViewmodel$resetImRatingCroutonUIData$1(this, null), 2);
        if (z) {
            this.u = "";
        }
    }

    public final void j() {
        n.w(this.H, this.J, null, new FeedbackViewmodel$updateImRatingCroutonUIData$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    public final void k() {
        String string;
        String str;
        FeedbackLaunchItem feedbackLaunchItem = this.z;
        String feedbackSubtitle = null;
        if ((feedbackLaunchItem != null ? feedbackLaunchItem.getFeedbackTitle() : null) != null) {
            FeedbackLaunchItem feedbackLaunchItem2 = this.z;
            if (feedbackLaunchItem2 != null) {
                string = feedbackLaunchItem2.getFeedbackTitle();
            } else {
                string = null;
            }
        } else {
            FeedbackOrder feedbackOrder = this.B;
            if (Intrinsics.e((feedbackOrder == null || (str = feedbackOrder.messageTitle) == null) ? null : Boolean.valueOf(com.google.android.play.core.appupdate.b.v0(str)), Boolean.TRUE)) {
                FeedbackOrder feedbackOrder2 = this.B;
                if (feedbackOrder2 != null) {
                    string = feedbackOrder2.messageTitle;
                } else {
                    string = null;
                }
            } else {
                string = ((in.swiggy.android.mvvm.services.k) this.f55396a.get()).getString(in.swiggy.android.commonapp.m.rate_your_meal_from);
            }
        }
        this.f55405k.setValue(string);
        FeedbackLaunchItem feedbackLaunchItem3 = this.z;
        if (feedbackLaunchItem3 == null || feedbackLaunchItem3.getFeedbackSubtitle() == null) {
            FeedbackOrder feedbackOrder3 = this.B;
            feedbackSubtitle = feedbackOrder3 != null ? feedbackOrder3.mRestaurantName : "";
        } else {
            FeedbackLaunchItem feedbackLaunchItem4 = this.z;
            if (feedbackLaunchItem4 != null) {
                feedbackSubtitle = feedbackLaunchItem4.getFeedbackSubtitle();
            }
        }
        this.s.setValue(feedbackSubtitle);
    }
}

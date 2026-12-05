package in.swiggy.android.searchpagecommons;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.y;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchcommons.SearchBarSource;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class o {
    public in.swiggy.android.mvvm.services.k A;
    public final ObservableBoolean A0;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b B;
    public final ObservableBoolean B0;
    public in.swiggy.android.searchcommons.f C;
    public final ObservableField C0;
    public in.swiggy.android.feature.search.screenname.a D;
    public final ObservableField D0;
    public in.swiggy.android.feature.search.modular.provider.a E;
    public boolean E0;
    public dagger.a F;
    public final ObservableField F0;
    public IFeatureFlags G;
    public final j G0;
    public in.swiggy.android.differentialapps.b H;
    public final j H0;
    public Function1 I;
    public final ObservableBoolean I0;
    public r1 J;
    public final ObservableField J0;
    public final ObservableField K;
    public boolean K0;
    public String L;
    public u1 L0;
    public final BusinessLine M;
    public final j M0;
    public final ArrayList N;
    public final j N0;
    public final boolean O;
    public final k O0;
    public final boolean P;
    public final Lazy Q;
    public final ObservableInt R;
    public boolean S;
    public final ObservableBoolean T;
    public final ObservableField U;
    public final ObservableField V;
    public final ObservableBoolean W;
    public final ObservableBoolean X;
    public final ObservableInt Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f63856a;
    public boolean a0;
    public final in.swiggy.android.searchcommons.interfaces.a b;
    public boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.disposables.a f63857c;
    public final ObservableFloat c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchEntryPoint f63858d;
    public final ObservableField d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchBarSource f63859e;
    public final ObservableField e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f63860f;
    public final ObservableField f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f63861g;
    public final boolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f63862h;
    public final boolean h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f63863i;
    public final boolean i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.searchlanding.g f63864j;
    public final Lazy j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.pageconfigs.d f63865k;
    public final ObservableField k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppType f63866l;
    public final ObservableField l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f63867m;
    public float m0;
    public final ObservableField n;
    public final ObservableBoolean n0;
    public final Function0 o;
    public final LambdaSubscriber o0;
    public final SearchStackBehaviour p;
    public String p0;
    public final boolean q;
    public final ObservableField q0;
    public final boolean r;
    public in.swiggy.android.feature.search.instamart.e r0;
    public boolean s;
    public in.swiggy.dls.componentkit.searchbar.hint.b s0;
    public boolean t;
    public final Lazy t0;
    public int u;
    public final Lazy u0;
    public int v;
    public final Lazy v0;
    public in.swiggy.android.analytics.interfaces.a w;
    public final Lazy w0;
    public SharedPreferences x;
    public final Lazy x0;
    public in.swiggy.android.apputils.bottombar.d y;
    public final n y0;
    public in.swiggy.android.searchpagecommons.equitablesearch.analytics.a z;
    public n z0;

    public o(in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.searchcommons.interfaces.a aVar, io.reactivex.disposables.a aVar2, SearchEntryPoint searchEntryPoint, SearchBarSource searchBarSource, Function1 function1, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, boolean z, in.swiggy.android.searchlanding.g gVar, SearchStackBehaviour searchStackBehaviour, in.swiggy.android.pageconfigs.d dVar, AppType appType, Function0 function0, ObservableField observableField, y yVar) {
        eVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        searchEntryPoint.getClass();
        searchBarSource.getClass();
        function1.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        searchStackBehaviour.getClass();
        dVar.getClass();
        appType.getClass();
        this.f63856a = eVar;
        this.b = aVar;
        this.f63857c = aVar2;
        this.f63858d = searchEntryPoint;
        this.f63859e = searchBarSource;
        this.f63860f = function1;
        this.f63861g = observableBoolean;
        this.f63862h = observableBoolean2;
        this.f63863i = z;
        this.f63864j = gVar;
        this.f63865k = dVar;
        this.f63866l = appType;
        this.f63867m = function0;
        this.n = observableField;
        this.o = yVar;
        this.p = searchStackBehaviour;
        this.q = com.bumptech.glide.d.h0(appType);
        this.r = com.bumptech.glide.d.g0(appType);
        this.I = new in.swiggy.android.referral.c(13);
        this.K = new ObservableField();
        String string = observableBoolean2.b ? UUID.randomUUID().toString() : "";
        string.getClass();
        this.L = string;
        int i2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
        int i3 = 5;
        int i4 = 2;
        int i5 = 3;
        int i6 = 1;
        this.M = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting : BusinessLine.Instamart : BusinessLine.Events : BusinessLine.Dineout;
        this.N = new ArrayList();
        SearchEntryPoint searchEntryPoint2 = SearchEntryPoint.INSTAMART;
        int i7 = 0;
        boolean z2 = searchEntryPoint == searchEntryPoint2;
        this.O = z2;
        this.P = z2 && z;
        this.Q = LazyKt.lazy(new j(this, 10));
        this.R = new ObservableInt(in.swiggy.android.commonapp_kit.c.textview_border);
        this.T = new ObservableBoolean(false);
        this.U = new ObservableField("");
        ObservableField observableField2 = new ObservableField("");
        this.V = observableField2;
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean();
        this.Y = new ObservableInt(270);
        this.Z = LazyKt.lazy(new j(this, 11));
        this.c0 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Boolean bool = Boolean.FALSE;
        this.d0 = new ObservableField(bool);
        this.e0 = new ObservableField(0);
        this.f0 = new ObservableField(bool);
        boolean z3 = searchEntryPoint == SearchEntryPoint.DINEOUT;
        this.g0 = z3;
        boolean z4 = searchEntryPoint == SearchEntryPoint.EVENTS;
        this.h0 = z4;
        this.i0 = searchEntryPoint == SearchEntryPoint.GIFTING;
        this.j0 = LazyKt.lazy(new in.swiggy.android.pnrscan_kit.l(24));
        this.k0 = new ObservableField(Integer.valueOf((z3 || z4) ? 6 : 3));
        this.l0 = new ObservableField("Search for dishes, restaurants & groceries");
        this.n0 = new ObservableBoolean(d());
        ObservableField observableField3 = new ObservableField("");
        this.q0 = observableField3;
        String str = searchEntryPoint == searchEntryPoint2 ? "Search" : "";
        CharSequence charSequence = (CharSequence) observableField2.b;
        boolean z5 = charSequence == null || charSequence.length() == 0;
        String str2 = (String) observableField3.b;
        this.s0 = new in.swiggy.dls.componentkit.searchbar.hint.b(false, new in.swiggy.dls.componentkit.searchbar.hint.a(z5, str2 == null ? "" : str2, str, null, false, null, 56), TextStyleV2.BODY1_NEUTRAL_REGULAR, null, z2 ? 0L : UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 0L, 233);
        this.t0 = LazyKt.lazy(new j(this, i7));
        this.u0 = LazyKt.lazy(new j(this, i6));
        this.v0 = LazyKt.lazy(new j(this, i4));
        this.w0 = LazyKt.lazy(new j(this, i5));
        int i8 = 4;
        this.x0 = LazyKt.lazy(new j(this, i8));
        n nVar = new n(this, i6);
        this.y0 = nVar;
        this.A0 = new ObservableBoolean(false);
        this.B0 = new ObservableBoolean(false);
        this.C0 = new ObservableField("");
        this.D0 = new ObservableField("");
        this.F0 = new ObservableField(ThemeType.DEFAULT);
        observableField2.z(nVar);
        LambdaSubscriber lambdaSubscriber = this.o0;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        in.swiggy.android.commonsui.extensions.b bVar = new in.swiggy.android.commonsui.extensions.b(observableField2, 0);
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        int i9 = io.reactivex.d.f86431a;
        io.reactivex.internal.functions.d.b(backpressureStrategy, "mode is null");
        io.reactivex.disposables.b bVarL = new c0(new io.reactivex.internal.operators.flowable.d(bVar, backpressureStrategy), new in.swiggy.android.payment.services.eligibility.a(new k(this, i4), 29), i4).e(300L).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new l(new k(this, i5), i7), new l(new in.swiggy.android.referral.c(12), i6));
        this.o0 = (LambdaSubscriber) bVarL;
        aVar2.b(bVarL);
        this.G0 = new j(this, i3);
        this.H0 = new j(this, 7);
        this.I0 = new ObservableBoolean(false);
        this.J0 = new ObservableField();
        this.M0 = new j(this, 8);
        this.N0 = new j(this, 9);
        this.O0 = new k(this, i8);
    }

    public final void A() {
        kotlinx.coroutines.n.w((d0) this.j0.getF87262a(), null, null, new SearchQueryViewModel$triggerStopBarShimmer$1(this, null), 3);
    }

    public final void B() {
        float fS;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = this.f63863i;
        boolean z2 = this.P;
        boolean z3 = this.q;
        ObservableInt observableInt = this.R;
        ObservableBoolean observableBoolean = this.T;
        in.swiggy.android.searchcommons.interfaces.a aVar = this.b;
        if (z && aVar.l()) {
            if (this.S) {
                return;
            }
            this.m0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (observableBoolean.b) {
                if (z2 && aVar.l()) {
                    i5 = in.swiggy.android.commonapp_kit.c.im_search_bar_bg;
                } else {
                    i5 = z3 ? c.textview_border_rounded_focussed_toing : c.textview_border_rounded_focussed;
                }
                observableInt.f(i5);
                return;
            }
            if (z2 && aVar.l()) {
                i4 = in.swiggy.android.commonapp_kit.c.im_search_bar_bg;
            } else {
                i4 = z3 ? c.textview_border_rounded_toing : c.textview_border_rounded;
            }
            observableInt.f(i4);
            return;
        }
        if (this.b0) {
            in.swiggy.android.feature.search.screenname.a aVar2 = this.D;
            if (aVar2 == null) {
                Intrinsics.l("searchStateProvider");
                throw null;
            }
            if (Intrinsics.e(aVar2.f50488a, in.swiggy.android.searchkit.i.b) || this.E0) {
                fS = 0.0f;
            } else {
                fS = m().s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_3dp : in.swiggy.android.commonsui.ui.g.dimen_10dp);
            }
            this.m0 = fS;
            ObservableFloat observableFloat = this.c0;
            if (observableFloat.b != fS || z3 || this.r) {
                if (!z2 || aVar.l()) {
                    final int i6 = 1;
                    final int i7 = 0;
                    if (observableBoolean.b) {
                        if (z2 && aVar.l()) {
                            i3 = in.swiggy.android.commonapp_kit.c.im_search_bar_bg;
                        } else {
                            i3 = z3 ? c.textview_border_rounded_focussed_toing : c.textview_border_rounded_focussed;
                        }
                        observableInt.f(i3);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(observableFloat.b, this.m0);
                        if (valueAnimatorOfFloat != null) {
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.searchpagecommons.i
                                public final /* synthetic */ o b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    int i8 = i7;
                                    o oVar = this.b;
                                    switch (i8) {
                                        case 0:
                                            valueAnimator.getClass();
                                            ObservableFloat observableFloat2 = oVar.c0;
                                            Object animatedValue = valueAnimator.getAnimatedValue();
                                            animatedValue.getClass();
                                            observableFloat2.f(((Float) animatedValue).floatValue());
                                            break;
                                        default:
                                            valueAnimator.getClass();
                                            ObservableFloat observableFloat3 = oVar.c0;
                                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                                            animatedValue2.getClass();
                                            observableFloat3.f(((Float) animatedValue2).floatValue());
                                            break;
                                    }
                                }
                            });
                            valueAnimatorOfFloat.setDuration(200L);
                            valueAnimatorOfFloat.start();
                            return;
                        }
                        return;
                    }
                    if (z2 && aVar.l()) {
                        i2 = in.swiggy.android.commonapp_kit.c.im_search_bar_bg;
                    } else {
                        i2 = z3 ? c.textview_border_rounded_toing : c.textview_border_rounded;
                    }
                    observableInt.f(i2);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(observableFloat.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    if (valueAnimatorOfFloat2 != null) {
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.searchpagecommons.i
                            public final /* synthetic */ o b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i8 = i6;
                                o oVar = this.b;
                                switch (i8) {
                                    case 0:
                                        valueAnimator.getClass();
                                        ObservableFloat observableFloat2 = oVar.c0;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        observableFloat2.f(((Float) animatedValue).floatValue());
                                        break;
                                    default:
                                        valueAnimator.getClass();
                                        ObservableFloat observableFloat3 = oVar.c0;
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        observableFloat3.f(((Float) animatedValue2).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat2.setDuration(200L);
                        valueAnimatorOfFloat2.start();
                    }
                }
            }
        }
    }

    public final void a(boolean z) {
        boolean z2 = z && !this.K0;
        if (!this.P) {
            this.I0.f(z2);
            return;
        }
        this.J0.f(Boolean.valueOf(z2));
        u1 u1Var = this.L0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.L0 = kotlinx.coroutines.n.w((d0) this.j0.getF87262a(), null, null, new SearchQueryViewModel$changeCrossButtonVisibility$1(this, z2, null), 3);
    }

    public final void b() {
        this.s = false;
        ObservableField observableField = this.V;
        String str = (String) observableField.b;
        if (str != null && str.length() != 0) {
            observableField.f("");
            A();
            y();
        }
        this.L = "";
    }

    public final void c() {
        ObservableBoolean observableBoolean = this.X;
        observableBoolean.f(false);
        observableBoolean.b();
        String strN = this.f63859e == SearchBarSource.SUGGESTER ? "contextual-search" : n();
        in.swiggy.android.analytics.interfaces.a aVarF = f();
        String str = (String) this.U.b;
        if (str == null) {
            str = "-";
        }
        String str2 = str;
        if (this.E == null) {
            Intrinsics.l("modularSearchDataProvider");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVarF.f(9999, strN, "click-voice-search-mic", str2, in.swiggy.android.searchutils.c.k(null, null));
        if (this.O) {
            cVarF.o = h();
        }
        f().d(cVarF);
        in.swiggy.android.searchcommons.interfaces.a aVar = this.b;
        in.swiggy.android.searchcommons.interfaces.a aVar2 = aVar != null ? aVar : null;
        if (aVar2 != null) {
            aVar2.n(strN, this.M, this.o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    public final boolean d() {
        boolean z;
        if (com.facebook.appevents.j.C(Boolean.valueOf(this.g0)) && com.facebook.appevents.j.C(Boolean.valueOf(this.h0)) && com.facebook.appevents.j.C(Boolean.valueOf(this.i0)) && com.facebook.appevents.j.C(Boolean.valueOf(this.q))) {
            SearchEntryPoint searchEntryPoint = SearchEntryPoint.AIP_SEARCH;
            if (this.f63858d == searchEntryPoint) {
                z = true;
            } else {
                ObservableField observableField = this.n;
                if ((observableField != null ? (SearchEntryPoint) observableField.e() : null) == searchEntryPoint) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (com.facebook.appevents.j.C(Boolean.valueOf(z))) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        if (this.H != null) {
            return;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a f() {
        in.swiggy.android.analytics.interfaces.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final IFeatureFlags g() {
        IFeatureFlags iFeatureFlags = this.G;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final LinkedHashMap h() {
        dagger.a aVar = this.F;
        if (aVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        Pair pair = new Pair("storeId", strF);
        Pair pair2 = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        Function0 function0 = this.o;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        aVar2.getClass();
        return p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
    }

    public final String i(String str) {
        str.getClass();
        for (in.swiggy.android.searchcommons.emoji.a aVar : this.N) {
            aVar.getClass();
            str.getClass();
            str = aVar.a(str, true);
        }
        return str;
    }

    public final j j() {
        return this.N0;
    }

    public final String k() {
        String staticPlaceholder;
        int[] iArr = m.f63854a;
        SearchEntryPoint searchEntryPoint = this.f63858d;
        String str = null;
        switch (iArr[searchEntryPoint.ordinal()]) {
            case 1:
                AppType appType = this.f63866l;
                appType.getClass();
                int[] iArr2 = g.f63840a;
                String str2 = iArr2[appType.ordinal()] == 1 ? "search_bar_placeholder_toing" : "search_bar_placeholder_food";
                String str3 = iArr2[appType.ordinal()] == 1 ? "Search, Order, Repeat" : "Search for dishes & restaurants";
                String value = g().getValue(str2);
                if (value != null) {
                    str3 = value;
                }
                if (searchEntryPoint != SearchEntryPoint.FOOD || !com.facebook.appevents.j.O(g().getValue("xp_food_ai_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                    return str3;
                }
                try {
                    in.swiggy.android.tejas.feature.listing.searchbar.model.b bVar = (in.swiggy.android.tejas.feature.listing.searchbar.model.b) in.swiggy.android.tejas.commons.utils.a.a().a(g().getValue("android_food_ai_search_pre_search_placeholder"), in.swiggy.android.tejas.feature.listing.searchbar.model.b.class);
                    if (bVar != null && (staticPlaceholder = bVar.getStaticPlaceholder()) != null && !StringsKt.T(staticPlaceholder)) {
                        str = staticPlaceholder;
                    }
                } catch (Exception e2) {
                    w.l("SearchQueryViewModel", e2);
                }
                return str == null ? str3 : str;
            case 2:
                String value2 = g().getValue("search_bar_placeholder_dineout");
                return value2 == null ? "Search 'Chinese' or 'Cafe'" : value2;
            case 3:
                String value3 = g().getValue("search_bar_placeholder_events");
                return value3 == null ? "Search here..." : value3;
            case 4:
                return "";
            case 5:
                String value4 = g().getValue("search_bar_placeholder_irctc");
                return value4 == null ? "Search for a dish or a restaurant" : value4;
            case 6:
                String value5 = g().getValue("android_gifting_pre_search_config");
                if (value5 == null) {
                    value5 = "{\"expandedSearchBarSuggestions\":{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Birthday gifts'\",\"'House warming gifts'\",\"'Wedding gifts'\",\"'Anniversary gifts'\",\"'Bouquet'\",\"'Farewell gifts'\"]},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"},\"searchBarPlaceholder\":\"Find the Perfect Gift, Every Time!\"}";
                }
                in.swiggy.android.searchpagecommons.gifting.i iVarR = androidx.transition.o.r(value5);
                if (iVarR != null) {
                    return iVarR.b;
                }
                return null;
            default:
                String value6 = g().getValue("search_bar_placeholder_home");
                return value6 == null ? "Search for dishes, restaurants & groceries" : value6;
        }
    }

    public final String l() {
        return (String) this.U.b;
    }

    public final in.swiggy.android.mvvm.services.k m() {
        in.swiggy.android.mvvm.services.k kVar = this.A;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final String n() {
        in.swiggy.android.searchcommons.f fVar = this.C;
        if (fVar != null) {
            return fVar.j();
        }
        Intrinsics.l("screenNameProvider");
        throw null;
    }

    public final String o() {
        if (StringsKt.T(this.L)) {
            this.L = androidx.compose.ui.unit.a.g();
        }
        return this.L;
    }

    public final void p() {
        ArrayList arrayList;
        HashMap map;
        this.n0.f(d());
        SharedPreferences sharedPreferences = this.x;
        String str = null;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.searchcommons.emoji.a aVar = new in.swiggy.android.searchcommons.emoji.a("explore", sharedPreferences, f(), this.b);
        if (aVar.f63494e) {
            this.N.add(aVar);
        }
        if (this.B == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        int i2 = 1;
        this.b0 = true;
        x();
        this.m0 = m().s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_3dp : in.swiggy.android.commonsui.ui.g.dimen_10dp);
        this.u = m().a(b.shadow_ambient_1);
        this.v = m().a(b.shadow_spot_1);
        B();
        int i3 = 0;
        n nVar = new n(this, i3);
        this.T.z(nVar);
        this.z0 = nVar;
        boolean z = this.f63862h.b;
        boolean z2 = this.O;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            in.swiggy.android.searchpagecommons.searchbar.f fVarP = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.p(g());
            in.swiggy.android.searchpagecommons.searchbar.c cVar = fVarP.f63875c;
            in.swiggy.android.searchpagecommons.searchbar.c cVar2 = fVarP.f63877e;
            in.swiggy.android.searchpagecommons.searchbar.c cVar3 = fVarP.f63876d;
            String str2 = cVar.f63870c;
            String str3 = cVar.f63871d;
            boolean z3 = cVar.f63872e;
            str2.getClass();
            str3.getClass();
            arrayList2.add(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b(str2, str3, androidx.appcompat.a.colorPrimary, TextColor.COLOR_PRIMARY, BusinessLineType.Food, Color.parseColor("#FFF0E9"), z3), fVarP.f63875c.f63869a));
            in.swiggy.android.apputils.bottombar.d dVar = this.y;
            if (dVar == null) {
                Intrinsics.l("dynamicBottomBarHelper");
                throw null;
            }
            if (dVar.g()) {
                String str4 = cVar3.f63870c;
                String str5 = cVar3.f63871d;
                boolean z4 = cVar3.f63872e;
                str4.getClass();
                str5.getClass();
                arrayList2.add(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b(str4, str5, in.swiggy.android.dls.f.colorPrimaryInstamart, TextColor.COLOR_PRIMARY_INSTAMART, BusinessLineType.Instamart, Color.parseColor("#F9F0F5"), z4), cVar3.f63869a));
            }
            in.swiggy.android.apputils.bottombar.d dVar2 = this.y;
            if (dVar2 == null) {
                Intrinsics.l("dynamicBottomBarHelper");
                throw null;
            }
            if (dVar2.f()) {
                String str6 = cVar2.f63870c;
                String str7 = cVar2.f63871d;
                boolean z5 = cVar2.f63872e;
                str6.getClass();
                str7.getClass();
                arrayList2.add(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b(str6, str7, in.swiggy.android.dls.f.colorRain, TextColor.COLOR_RAIN, BusinessLineType.Dineout, Color.parseColor("#F4F1FF"), z5), cVar2.f63869a));
            }
            SharedPreferences sharedPreferences2 = this.x;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            int i4 = sharedPreferences2.getInt("shimmer_shown_count", 0);
            boolean z6 = i4 < fVarP.f63878f;
            if (z6) {
                SharedPreferences sharedPreferences3 = this.x;
                if (sharedPreferences3 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                com.facebook.appevents.internal.e.P(sharedPreferences3, "shimmer_shown_count", Integer.valueOf(i4 + 1));
            }
            this.K.f(new in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c(arrayList2, fVarP.f63874a, fVarP.b, z6, this.f63860f, new k(this, i3), new k(this, i2), new j(this, 6)));
        } else if (this.f63858d != SearchEntryPoint.GIFTING) {
            String strN = this.f63859e == SearchBarSource.SUGGESTER ? "contextual-search" : n();
            in.swiggy.android.analytics.interfaces.a aVarF = f();
            if (this.E == null) {
                Intrinsics.l("modularSearchDataProvider");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVarF.f(9999, strN, "impression-voice-search-mic", "-", in.swiggy.android.searchutils.c.k(null, null));
            if (z2) {
                cVarF.o = h();
            }
            f().a(cVarF);
        }
        if (z2 && !this.t) {
            LinkedHashMap linkedHashMapH = h();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            Function0 function0 = this.o;
            if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null && (map = (HashMap) CollectionsKt.d0(arrayList)) != null && Intrinsics.e(map.get("searchType"), "contextual")) {
                for (String str8 : a0.j("l1NodeVal", "l2NodeVal", "collectionName", "collectionId", "searchType")) {
                    String str9 = (String) map.get(str8);
                    if (str9 != null) {
                        linkedHashMapH.put(str8, str9);
                    }
                }
            }
            f().a(f().v(9999, n(), "impression-search-bar", "-", linkedHashMapH));
            this.t = true;
        }
        String strK = k();
        if (strK != null && !StringsKt.T(strK)) {
            str = strK;
        }
        this.l0.f(str);
    }

    public final void q() {
        this.V.y3(this.y0);
        n nVar = this.z0;
        if (nVar != null) {
            this.T.y3(nVar);
        }
        this.z0 = null;
        kotlinx.coroutines.n.h((d0) this.j0.getF87262a(), null);
        this.f63857c.dispose();
    }

    public final void r() {
        this.X.f(false);
        this.T.f(false);
        String str = (String) this.V.b;
        if (str == null) {
            str = "";
        }
        t(str, true);
    }

    public final void s() {
        this.X.f(false);
        this.T.f(false);
        String str = (String) this.V.b;
        if (str == null) {
            str = "";
        }
        String strI = i(str);
        this.U.f(strI);
        if (strI.length() < (this.O ? ((Number) this.x0.getF87262a()).intValue() : ((Number) this.w0.getF87262a()).intValue()) || StringsKt.u0(strI).toString().length() <= 0) {
            return;
        }
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.AIP_SEARCH;
        if (this.f63858d != searchEntryPoint) {
            ObservableField observableField = this.n;
            if ((observableField != null ? (SearchEntryPoint) observableField.e() : null) != searchEntryPoint) {
                ((Function2) this.f63856a.f29600e).invoke(strI, this.L);
                return;
            }
        }
        if (strI.equals(this.p0)) {
            return;
        }
        t(str, true);
    }

    public final void t(String str, boolean z) {
        str.getClass();
        String strO = o();
        String strI = i(str);
        this.U.f(strI);
        if (this.X.b || z) {
            this.p0 = strI;
            ((Function2) this.f63856a.b).invoke(strI, strO);
        }
        r1 r1Var = this.J;
        if (!((r1Var != null ? r1Var.p() : null) instanceof o0) || str.length() != 0) {
            in.swiggy.android.searchcommons.interfaces.a aVar = this.b;
            in.swiggy.android.searchpagecommons.interfaces.a aVar2 = aVar instanceof in.swiggy.android.searchpagecommons.interfaces.a ? (in.swiggy.android.searchpagecommons.interfaces.a) aVar : null;
            if (aVar2 != null) {
                ((in.swiggy.android.fragmentservices.impl.l) aVar2).M();
            }
        } else if (this.p == SearchStackBehaviour.Default) {
            this.I.invoke(Boolean.TRUE);
        }
        int length = str.length();
        ObservableField observableField = this.D0;
        ObservableField observableField2 = this.C0;
        if (length == 0) {
            observableField2.f(String.format(m().getString(f.search_bar_content_desc), Arrays.copyOf(new Object[]{this.q0}, 1)));
            observableField.f(m().getString(in.swiggy.android.searchsuggestion.l.action_search));
        } else {
            observableField2.f(str);
            observableField.f(m().getString(f.action_edit));
        }
        B();
    }

    public final void u() {
        this.s = false;
        this.X.f(true);
        this.T.f(true);
    }

    public final void v(String str, BackSource backSource, boolean z) {
        backSource.getClass();
        String strN = z ? "store-menu-search-instamart" : n();
        SearchEntryPoint searchEntryPoint = this.f63858d;
        String strO = o6.o(searchEntryPoint.name());
        String str2 = this.L;
        String str3 = (String) this.U.b;
        if (str3 == null) {
            str3 = "";
        }
        com.moengage.pushbase.model.e eVar = new com.moengage.pushbase.model.e(str2, str3, strO, 2);
        String strQ = str.equals("click-back-button") ? in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.Q(backSource) : "-";
        in.swiggy.android.analytics.interfaces.a aVarF = f();
        if (this.E == null) {
            Intrinsics.l("modularSearchDataProvider");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVarF.f(9999, strN, str, strQ, in.swiggy.android.searchutils.c.k(null, eVar));
        if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
            Pair pair = new Pair("bl", "IM");
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            Function0 function0 = this.o;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            aVar.getClass();
            cVarF.o = p0.g(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
        }
        f().d(cVarF);
    }

    public final void w(boolean z) {
        this.K0 = z;
        if (!z) {
            CharSequence charSequence = (CharSequence) this.V.b;
            a(!(charSequence == null || charSequence.length() == 0));
            return;
        }
        u1 u1Var = this.L0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.L0 = null;
        if (this.P) {
            this.J0.f(Boolean.FALSE);
        }
        this.I0.f(false);
    }

    public final void x() {
        in.swiggy.dls.componentkit.searchbar.hint.b bVar = this.s0;
        e();
        this.s0 = in.swiggy.dls.componentkit.searchbar.hint.b.b(bVar, null, TextStyleV2.BODY1_NEUTRAL_REGULAR, 251);
        String strK = k();
        if (!Intrinsics.e(this.s0.b.b, strK == null ? "" : strK)) {
            in.swiggy.dls.componentkit.searchbar.hint.b bVar2 = this.s0;
            in.swiggy.dls.componentkit.searchbar.hint.a aVar = bVar2.b;
            String str = strK != null ? strK : "";
            aVar.getClass();
            aVar.b = str;
            this.s0 = bVar2;
            this.b.q(bVar2);
        }
        ObservableField observableField = this.q0;
        observableField.f(strK);
        observableField.b();
    }

    public final void y() {
        A();
        this.B0.f(false);
    }

    public final void z() {
        kotlinx.coroutines.n.w((d0) this.j0.getF87262a(), null, null, new SearchQueryViewModel$triggerSearchBarShimmer$1(this, null), 3);
    }
}

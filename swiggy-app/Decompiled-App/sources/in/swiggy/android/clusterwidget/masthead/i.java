package in.swiggy.android.clusterwidget.masthead;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.z;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.clusterwidget.datamodel.ClusterWidgetState;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.navigation.w;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public ThemeType A;
    public final MutableLiveData B;
    public BottomBarItemThemeConfig C;
    public final MutableLiveData D;
    public Integer E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public final ObservableInt K;
    public final ObservableInt L;
    public View M;
    public boolean N;
    public View O;
    public boolean P;
    public Boolean Q;
    public final com.facebook.shimmer.a R;
    public in.swiggy.android.dls.theme.ThemeType S;
    public final Lazy T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31255a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f31257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f31258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f31259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f31260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f31261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f31262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f31263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mndutils.theming.f f31264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f31265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function2 f31266m;
    public final Function0 n;
    public final Function2 o;
    public final Function0 p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final ObservableBoolean t;
    public boolean u;
    public String v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public final ObservableBoolean y;
    public boolean z;

    public i(in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.mvvm.services.k kVar, dagger.a aVar, Function0 function0, ObservableArrayList observableArrayList, Function1 function1, Integer num, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, Function0 function2, in.swiggy.android.mndutils.theming.f fVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, in.swiggy.android.food.pageviewmodels.e eVar, in.swiggy.android.food.pageviewmodels.b bVar3, in.swiggy.android.food.pageviewmodels.e eVar2, Function0 function3, int i2) {
        int iA;
        Integer num2 = (i2 & 128) != 0 ? null : num;
        in.swiggy.android.food.pageviewmodels.e eVar3 = (i2 & 8192) != 0 ? null : eVar;
        int i3 = 15;
        Function0 bVar4 = (i2 & 16384) != 0 ? new in.swiggy.android.cappingsdk.periodic.module.b(i3) : bVar3;
        in.swiggy.android.food.pageviewmodels.e eVar4 = (32768 & i2) == 0 ? eVar2 : null;
        Function0 bVar5 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? new in.swiggy.android.cappingsdk.periodic.module.b(i3) : function3;
        businessLine.getClass();
        kVar.getClass();
        aVar.getClass();
        observableArrayList.getClass();
        sharedPreferences.getClass();
        this.f31255a = cVar;
        this.b = businessLine;
        this.f31256c = kVar;
        this.f31257d = aVar;
        this.f31258e = function0;
        this.f31259f = observableArrayList;
        this.f31260g = function1;
        this.f31261h = sharedPreferences;
        this.f31262i = bVar;
        this.f31263j = function2;
        this.f31264k = fVar;
        this.f31265l = bVar2;
        this.f31266m = eVar3;
        this.n = bVar4;
        this.o = eVar4;
        this.p = bVar5;
        final int i4 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.clusterwidget.masthead.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        return (b) iVar.f31257d.get();
                    case 1:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                    case 2:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(iVar.f31261h.getString("android_enable_masthead_drop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        final int i5 = 1;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.clusterwidget.masthead.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                i iVar = this.b;
                switch (i6) {
                    case 0:
                        return (b) iVar.f31257d.get();
                    case 1:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                    case 2:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(iVar.f31261h.getString("android_enable_masthead_drop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        final int i6 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.clusterwidget.masthead.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                i iVar = this.b;
                switch (i7) {
                    case 0:
                        return (b) iVar.f31257d.get();
                    case 1:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                    case 2:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(iVar.f31261h.getString("android_enable_masthead_drop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        this.t = new ObservableBoolean(false);
        this.u = true;
        this.v = "";
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean(false);
        this.y = new ObservableBoolean(false);
        this.A = ThemeType.THEME_TYPE_LIGHT;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.B = mutableLiveData;
        this.D = mutableLiveData;
        this.F = true;
        this.G = true;
        if (num2 != null) {
            iA = num2.intValue();
        } else {
            iA = kVar.a(businessLine == BusinessLine.Dineout ? in.swiggy.android.dls.g.dineout_primary : in.swiggy.android.commonsui.ui.f.white);
        }
        this.J = iA;
        this.K = new ObservableInt(iA);
        this.L = new ObservableInt(iA);
        this.P = true;
        this.R = new com.facebook.shimmer.a(this, i5);
        this.S = in.swiggy.android.dls.theme.ThemeType.LIGHT;
        final int i7 = 3;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.clusterwidget.masthead.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                i iVar = this.b;
                switch (i8) {
                    case 0:
                        return (b) iVar.f31257d.get();
                    case 1:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                    case 2:
                        return Integer.valueOf(iVar.f31256c.m(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(iVar.f31261h.getString("android_enable_masthead_drop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
    }

    public final void A(View view) {
        if (this.M == null && ((in.swiggy.android.discovery.datamanager.c) this.f31265l).D()) {
            this.N = false;
            z(view);
        }
    }

    public final Boolean B() {
        d dVar = f().f31242k;
        boolean z = dVar != null && dVar.c();
        if (!((in.swiggy.android.discovery.datamanager.c) this.f31265l).D() || !z || !this.y.b) {
            return null;
        }
        if (this.b == BusinessLine.Dineout) {
            return Boolean.valueOf(!s.w(this.S));
        }
        return Boolean.valueOf(this.K.b == this.f31256c.a(in.swiggy.android.commonsui.ui.f.white));
    }

    public final void C() {
        View view;
        int iA;
        BottomBarBackgroundDetails selectedBackgroundDetails;
        if (this.y.b) {
            boolean z = this.F;
            ObservableInt observableInt = this.L;
            ObservableInt observableInt2 = this.K;
            if (z || p()) {
                boolean zD = ((in.swiggy.android.discovery.datamanager.c) this.f31265l).D();
                Function2 function2 = this.f31266m;
                in.swiggy.android.mvvm.services.k kVar = this.f31256c;
                if (zD && (view = this.M) != null && view.isAttachedToWindow()) {
                    boolean zQ = q();
                    d dVar = f().f31242k;
                    boolean z2 = zQ && (dVar != null && dVar.c()) && this.P;
                    if (z2) {
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.C;
                        String color = (bottomBarItemThemeConfig == null || (selectedBackgroundDetails = bottomBarItemThemeConfig.getSelectedBackgroundDetails()) == null) ? null : selectedBackgroundDetails.getColor();
                        if (color == null) {
                            color = "";
                        }
                        iA = kVar.o(this.J, color);
                    } else {
                        iA = this.J;
                    }
                    observableInt2.f(zQ ? iA : 16777215 & this.J);
                    if (!zQ) {
                        iA = kVar.a(in.swiggy.android.commonsui.ui.f.transparent);
                    }
                    observableInt.f(iA);
                    if (!zQ || z2) {
                        in.swiggy.android.mndutils.theming.f fVar = this.f31264k;
                        if (fVar != null) {
                            fVar.g(fVar.b(), false, true);
                        }
                    } else if (function2 != null) {
                        function2.invoke("", "");
                    }
                } else {
                    float fAbs = Math.abs(this.H - this.I) / (((Boolean) this.f31263j.invoke()).booleanValue() ? ((Number) this.s.getF87262a()).intValue() : ((Number) this.r.getF87262a()).intValue());
                    int i2 = this.J;
                    int i3 = (int) (255.0f * fAbs);
                    if (i3 <= 0) {
                        i3 = 0;
                    }
                    if (255 <= i3) {
                        i3 = 255;
                    }
                    observableInt2.f((i3 << 24) + (i2 & 16777215));
                    int iA2 = fAbs >= 1.0f ? this.J : kVar.a(in.swiggy.android.commonsui.ui.f.transparent);
                    if (iA2 == this.J && function2 != null) {
                        function2.invoke("", "");
                    }
                    observableInt.f(iA2);
                }
            } else {
                observableInt2.f(this.J);
                observableInt.f(this.J);
            }
            E(false);
            Boolean boolB = B();
            if (boolB == null) {
                this.Q = null;
            } else {
                if (Intrinsics.e(this.Q, boolB)) {
                    return;
                }
                this.Q = boolB;
                this.B.setValue(new l(new w2(boolB.booleanValue())));
            }
        }
    }

    public final void D(BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        if (this.t.b) {
            ThemeType themeType = this.A;
            this.G = themeType == ThemeType.THEME_TYPE_LIGHT;
            this.C = bottomBarItemThemeConfig;
            in.swiggy.android.mndutils.theming.f fVar = this.f31264k;
            if (fVar != null) {
                fVar.f57454c[3] = new in.swiggy.android.mndutils.theming.b(bottomBarItemThemeConfig, themeType);
                fVar.g(fVar.b(), false, true);
            }
        }
    }

    public final void E(boolean z) {
        if (this.z && this.y.b) {
            boolean z2 = ((in.swiggy.android.discovery.datamanager.c) this.f31265l).D();
            in.swiggy.android.mndutils.theming.f fVar = this.f31264k;
            if ((z2 && !q()) || (!z2 && p())) {
                ThemeType themeType = this.A;
                ThemeType themeType2 = ThemeType.THEME_TYPE_DARK;
                if (themeType == themeType2) {
                    if (Boolean.valueOf(this.G).equals(Boolean.TRUE) || z) {
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.C;
                        themeType2.getClass();
                        if (fVar != null) {
                            in.swiggy.android.dls.theme.ThemeType themeType3 = in.swiggy.android.dls.theme.ThemeType.DARK;
                            fVar.f57454c[3] = new in.swiggy.android.mndutils.theming.b(bottomBarItemThemeConfig, themeType2);
                            fVar.g(fVar.b(), false, true);
                        }
                        this.G = false;
                        return;
                    }
                    return;
                }
                return;
            }
            ThemeType themeType4 = this.A;
            ThemeType themeType5 = ThemeType.THEME_TYPE_DARK;
            if (themeType4 == themeType5) {
                if (com.facebook.appevents.j.C(Boolean.valueOf(this.G)) || z) {
                    ThemeType themeType6 = ThemeType.THEME_TYPE_LIGHT;
                    BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.C;
                    themeType6.getClass();
                    if (fVar != null) {
                        if (this.S != in.swiggy.android.dls.theme.ThemeType.DARK) {
                            themeType5 = themeType6;
                        }
                        fVar.f57454c[3] = new in.swiggy.android.mndutils.theming.b(bottomBarItemThemeConfig2, themeType5);
                        fVar.g(fVar.b(), false, true);
                    }
                    this.G = true;
                }
            }
        }
    }

    public final void F(int i2) {
        ObservableInt observableInt = this.K;
        if (observableInt.b == this.J) {
            observableInt.f(i2);
        }
        ObservableInt observableInt2 = this.L;
        if (observableInt2.b == this.J) {
            observableInt2.f(i2);
        }
        this.J = i2;
    }

    public final void G(boolean z) {
        this.B.setValue(new l(new in.swiggy.android.mndutils.navigation.v(z)));
    }

    public final void a(String str) {
        str.getClass();
        if (!this.u) {
            this.v = str;
            return;
        }
        this.v = "";
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f31259f) {
            if (obj instanceof in.swiggy.android.clusterwidget.k) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) CollectionsKt.firstOrNull(arrayList);
        if (kVar != null) {
            in.swiggy.android.clusterwidget.g gVar = kVar.A1;
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = kVar.f31194c;
            if (Intrinsics.e(kVar.x1, str)) {
                G(true);
                ClusterWidgetState clusterWidgetState = ClusterWidgetState.LOADED;
                clusterWidgetState.getClass();
                kVar.T = clusterWidgetState;
                kVar.f1();
                this.y.f(true);
                if (kVar.E) {
                    gVar.invoke();
                }
                if (bVar.a().g().isEmpty() && a0.j(CardListType.STORIES, CardListType.MASTHEAD).contains(kVar.x.i())) {
                    gVar.invoke();
                }
                this.f31260g.invoke(kVar.p1);
                this.C = bVar.a().q();
                D(bVar.a().q());
            }
        }
    }

    public final void b() {
        this.K.f(this.y.b ? this.f31256c.a(in.swiggy.android.commonsui.ui.f.transparent) : this.J);
    }

    public final void c() {
        ViewTreeObserver viewTreeObserver;
        View view = this.M;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.R);
        }
        this.M = null;
        this.N = false;
        this.O = null;
    }

    public final void d(boolean z) {
        this.t.f(false);
        this.w.f(false);
        this.y.f(false);
        this.A = ThemeType.THEME_TYPE_LIGHT;
        this.G = true;
        this.P = true;
        d dVar = f().f31242k;
        if (dVar != null) {
            dVar.f31246d = true;
        }
        c();
        this.f31260g.invoke("");
        in.swiggy.android.mndutils.theming.f fVar = this.f31264k;
        if (fVar != null) {
            fVar.f57454c[3] = null;
            fVar.g(fVar.b(), false, true);
        }
        this.C = null;
        if (z) {
            G(false);
        }
        this.z = false;
        n();
        this.K.f(this.J);
        this.L.f(this.J);
        Function0 function0 = this.f31258e;
        ((in.swiggy.android.clusterwidget.usecase.a) function0.invoke()).f31291a.f(0);
        ((in.swiggy.android.clusterwidget.usecase.a) function0.invoke()).b.f(64);
        ((in.swiggy.android.clusterwidget.usecase.a) function0.invoke()).f31292c.f(0);
        this.x.f(false);
    }

    public final ObservableInt e() {
        return this.K;
    }

    public final b f() {
        return (b) this.q.getF87262a();
    }

    public final int g() {
        Integer num = this.E;
        if (num != null) {
            return num.intValue();
        }
        int iA = f().a();
        this.E = Integer.valueOf(iA);
        return iA;
    }

    public final ObservableInt h() {
        return this.L;
    }

    public final void i() {
        if (this.y.b) {
            this.t.f(true);
            D(this.C);
            this.z = true;
            n();
            if (((Boolean) this.p.invoke()).booleanValue()) {
                x();
            } else {
                C();
            }
        }
    }

    public final void j() {
        if (this.y.b) {
            G(true);
            E(true);
            if (((Boolean) this.p.invoke()).booleanValue()) {
                x();
            }
        }
    }

    public final void k(int i2) {
        if (this.w.b) {
            this.H = -i2;
            C();
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    public final void l(RecyclerView recyclerView, int i2, Integer num, int i3) {
        View viewFindViewById;
        int iIntValue;
        if (this.w.b) {
            boolean zBooleanValue = ((Boolean) this.p.invoke()).booleanValue();
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f31265l;
            if (zBooleanValue) {
                View rootView = recyclerView.getRootView();
                rootView.getClass();
                z(rootView);
            } else if (this.M == null && !this.N && ((in.swiggy.android.discovery.datamanager.c) bVar).D()) {
                this.N = true;
                int identifier = recyclerView.getResources().getIdentifier("top_navigation_tab_bar_v2", "id", recyclerView.getContext().getPackageName());
                if (identifier != 0 && (viewFindViewById = recyclerView.getRootView().findViewById(identifier)) != null) {
                    this.M = viewFindViewById;
                    ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.addOnGlobalLayoutListener(this.R);
                    }
                    C();
                }
            }
            d1 layoutManager = recyclerView.getLayoutManager();
            Integer numValueOf = null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            ObservableBoolean observableBoolean = this.x;
            if (linearLayoutManager == null || this.f31259f.isEmpty()) {
                observableBoolean.f(false);
                return;
            }
            int iB1 = linearLayoutManager.b1();
            if (iB1 != -1) {
                View viewC = linearLayoutManager.C(0);
                if (viewC != null) {
                    int iK = d1.K(viewC) - Math.max(d1.P(viewC), linearLayoutManager.getPaddingTop());
                    if (iK < 0) {
                        iK = 0;
                    }
                    numValueOf = Integer.valueOf(iK);
                }
                if (num != null) {
                    iIntValue = num.intValue();
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                } else {
                    b bVarF = f();
                    d dVar = bVarF.f31242k;
                    int iQ = com.google.android.play.core.appupdate.b.Q(bVarF.c(), ((in.swiggy.android.commons.utils.contextservice.b) bVarF.f31233a).f31949a) + (dVar != null ? dVar.a() : 0);
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    iIntValue = i2 + iQ;
                }
                boolean z = numValueOf == null || numValueOf.intValue() >= iIntValue;
                if (iB1 != 0) {
                    z = false;
                } else if (i3 > 0) {
                    if (this.P && z) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (i3 < 0) {
                    if (this.P || z) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.P != z) {
                    this.P = z;
                    d dVar2 = f().f31242k;
                    if (dVar2 != null) {
                        dVar2.f31246d = z;
                    }
                    if (((in.swiggy.android.discovery.datamanager.c) bVar).D()) {
                        C();
                    }
                }
            }
            int iY0 = linearLayoutManager.Y0();
            if (iY0 == 0) {
                observableBoolean.f(false);
                return;
            }
            if (iY0 > 1) {
                observableBoolean.f(true);
            }
            View viewC2 = linearLayoutManager.C(0);
            if (viewC2 != null) {
                observableBoolean.f(viewC2.getBottom() < g());
            }
        }
    }

    public final void n() {
        in.swiggy.android.dls.theme.ThemeType themeType;
        Boolean boolB = B();
        MutableLiveData mutableLiveData = this.B;
        if (boolB != null) {
            boolean zBooleanValue = boolB.booleanValue();
            this.Q = boolB;
            mutableLiveData.setValue(new l(new w2(zBooleanValue)));
            return;
        }
        boolean z = (p() && this.w.b && this.y.b && this.A == ThemeType.THEME_TYPE_DARK) ? false : true;
        if (((Boolean) this.n.invoke()).booleanValue() || (themeType = this.S) == in.swiggy.android.dls.theme.ThemeType.DARK || (this.b == BusinessLine.Dineout && themeType == in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK)) {
            mutableLiveData.setValue(new l(new w2(false)));
        } else {
            mutableLiveData.setValue(new l(new w2(z)));
        }
    }

    public final void o() {
        int iG = g();
        int iG2 = g() + 64;
        Function2 function2 = this.o;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iG), Integer.valueOf(iG2));
        }
        Function0 function0 = this.f31258e;
        ((in.swiggy.android.clusterwidget.usecase.a) function0.invoke()).f31291a.f(g());
        ((in.swiggy.android.clusterwidget.usecase.a) function0.invoke()).b.f(g() + 64);
    }

    public final boolean p() {
        return this.H >= 0 && this.I == 0;
    }

    public final boolean q() {
        View view;
        if ((!((Boolean) this.p.invoke()).booleanValue() || !p()) && (view = this.M) != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i2 = iArr[1];
            View view2 = this.M;
            int height = i2 + (view2 != null ? view2.getHeight() : 0);
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f31255a).u().z();
            numZ.getClass();
            if (height <= numZ.intValue()) {
                return true;
            }
        }
        return false;
    }

    public final void r(View view, boolean z) {
        if (!((Boolean) this.p.invoke()).booleanValue()) {
            if (z) {
                return;
            }
            c();
        } else {
            if (!z) {
                c();
                return;
            }
            if (view != null) {
                this.O = view;
            }
            x();
        }
    }

    public final void t(in.swiggy.android.dls.theme.ThemeType themeType) {
        themeType.getClass();
        this.S = themeType;
    }

    public final void u(ArrayList arrayList, String str, GridLayout gridLayout, ItemStyle itemStyle, String str2) {
        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f31255a;
        dVar.f85378f = cVar;
        int iE = dVar.e();
        arrayList.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.f(cVar, dVar.d(), iE, str, this.b, p0.e(new Pair("id", str2)), 96), BucketKey$BucketKeyValue.MODERATE_LOW));
    }

    public final void v(ArrayList arrayList, String str, GridLayout gridLayout, ItemStyle itemStyle, String str2) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f31255a;
        dVar.f85378f = cVar;
        int iE = dVar.e();
        arrayList.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.f(cVar, dVar.d(), iE, str, this.b, p0.e(new Pair("id", str2)), 96), BucketKey$BucketKeyValue.MODERATE_LOW));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    public final void w(in.swiggy.android.tejas.feature.listing.l lVar, boolean z, boolean z2) {
        Object next;
        ThemeType themeTypeR;
        i iVar;
        String strT;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA2;
        ArrayList arrayList;
        i iVar2;
        GridLayout gridLayout;
        ArrayList arrayList2;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA3;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA4;
        i iVar3 = this;
        if (lVar.e() && !z && z2) {
            iVar3.d(true);
            Object objW = CollectionsKt.W(0, lVar.i());
            Object obj = null;
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = objW instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b ? (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) objW : null;
            boolean zO = bVar != null ? in.swiggy.android.widget.list.unserviceable.restaurant.di.b.O(bVar, bVar, iVar3.b, ((Boolean) iVar3.T.getF87262a()).booleanValue(), iVar3.f31262i, false) : false;
            ObservableBoolean observableBoolean = iVar3.w;
            if (zO) {
                iVar = iVar3;
            } else {
                List listJ = a0.j(CardListType.MASTHEAD, CardListType.STORIES);
                List listI = lVar.i();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listI) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                        arrayList3.add(obj2);
                    }
                }
                in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) CollectionsKt.firstOrNull(arrayList3);
                boolean zN = CollectionsKt.N(listJ, (bVar2 == null || (dVarA4 = bVar2.a()) == null) ? null : dVarA4.i());
                observableBoolean.f(zN);
                ArrayList arrayList4 = new ArrayList();
                if (zN) {
                    iVar3.E = Integer.valueOf(iVar3.f().a());
                    List listI2 = lVar.i();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : listI2) {
                        if (obj3 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                            arrayList5.add(obj3);
                        }
                    }
                    Iterator it = arrayList5.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!a0.j(CardListType.MASTHEAD, CardListType.STORIES).contains(((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) next).a().i()));
                    in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar3 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) next;
                    if (bVar3 == null || (dVarA3 = bVar3.a()) == null || (themeTypeR = dVarA3.r()) == null) {
                        themeTypeR = ThemeType.THEME_TYPE_LIGHT;
                    }
                    iVar3.A = themeTypeR;
                    List listI3 = lVar.i();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : listI3) {
                        if (obj4 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                            arrayList6.add(obj4);
                        }
                    }
                    for (Object obj5 : arrayList6) {
                        if (a0.j(CardListType.MASTHEAD, CardListType.STORIES).contains(((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) obj5).a().i())) {
                            obj = obj5;
                            break;
                        }
                    }
                    in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar4 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) obj;
                    if (bVar4 != null && (dVarA2 = bVar4.a()) != null) {
                        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE = dVarA2.e();
                        boolean z3 = bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c;
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar3.f31255a;
                        if (z3) {
                            float fC = dVarA2.c();
                            int iD = (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - dVarA2.u().getStart()) - dVarA2.u().getEnd();
                            in.swiggy.android.clusterwidget.datamodel.k kVar = fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new in.swiggy.android.clusterwidget.datamodel.k(iD, -2) : new in.swiggy.android.clusterwidget.datamodel.k(iD, (int) (iD * fC));
                            arrayList4.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.l(cVar, kVar.b, kVar.f31171a, ((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVarE).b(), iVar3.b, 48), BucketKey$BucketKeyValue.AGGRESSIVE));
                        } else if (bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) {
                            arrayList4.add(new in.swiggy.android.mndutils.datamodel.f(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) bVarE).b()));
                        }
                        for (ListingCardEntity listingCardEntity : dVarA2.g()) {
                            String str = "id";
                            if (listingCardEntity instanceof GridEntity) {
                                GridEntity gridEntity = (GridEntity) listingCardEntity;
                                GridLayout layout = gridEntity.getData().getLayout();
                                GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                                if (widgetItem instanceof GridImageSection) {
                                    GridImageSection gridImageSection = (GridImageSection) widgetItem;
                                    for (GridImageItem gridImageItem : gridImageSection.getInfo()) {
                                        iVar3.u(arrayList4, gridImageItem.getImageId(), layout, gridImageSection.getStyle(), gridImageItem.getId());
                                        iVar3 = this;
                                    }
                                } else if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
                                    in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem;
                                    for (RemoteLottieEntity remoteLottieEntity : aVar.getInfo()) {
                                        v(arrayList4, remoteLottieEntity.getData().getThumbnail(), layout, aVar.getItemStyle(), remoteLottieEntity.getData().getId());
                                    }
                                } else if (widgetItem instanceof GridMediaSection) {
                                    GridMediaSection gridMediaSection = (GridMediaSection) widgetItem;
                                    for (Object obj6 : gridMediaSection.getInfo()) {
                                        if (obj6 instanceof GridImageItem) {
                                            GridImageItem gridImageItem2 = (GridImageItem) obj6;
                                            u(arrayList4, gridImageItem2.getImageId(), layout, gridMediaSection.getStyle(), gridImageItem2.getId());
                                            gridLayout = layout;
                                            arrayList2 = arrayList4;
                                        } else if (obj6 instanceof RemoteLottieEntity) {
                                            RemoteLottieEntity remoteLottieEntity2 = (RemoteLottieEntity) obj6;
                                            v(arrayList4, remoteLottieEntity2.getData().getThumbnail(), layout, gridMediaSection.getStyle(), remoteLottieEntity2.getData().getId());
                                            gridLayout = layout;
                                            arrayList2 = arrayList4;
                                        } else {
                                            gridLayout = layout;
                                            arrayList2 = arrayList4;
                                            if (obj6 instanceof VideoCard) {
                                                VideoCard videoCard = (VideoCard) obj6;
                                                String thumbnail = videoCard.getThumbnail();
                                                ItemStyle style = gridMediaSection.getStyle();
                                                String id = videoCard.getId();
                                                if (!StringsKt.T(thumbnail)) {
                                                    in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                                                    dVar.f85378f = cVar;
                                                    arrayList2.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.f(cVar, dVar.d(), dVar.e(), thumbnail, this.b, p0.e(new Pair(str, id)), 96), BucketKey$BucketKeyValue.MODERATE_LOW));
                                                }
                                            }
                                        }
                                        str = str;
                                        arrayList4 = arrayList2;
                                        layout = gridLayout;
                                    }
                                }
                                arrayList = arrayList4;
                                iVar2 = this;
                            } else {
                                arrayList = arrayList4;
                                iVar2 = iVar3;
                                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                                    in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar2 = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity;
                                    Padding containerPadding = dVar2.a().f().getContainerStyle().getContainerPadding();
                                    for (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar : dVar2.a().e()) {
                                        Object objC = eVar.c();
                                        if (objC instanceof GridImageItem) {
                                            float fD = eVar.d();
                                            containerPadding.getClass();
                                            in.swiggy.android.commons.utils.j jVar = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                            int iD2 = (int) (((jVar.d() - containerPadding.getLeft()) - containerPadding.getRight()) * fD);
                                            int iD3 = (int) (((jVar.d() - containerPadding.getLeft()) - containerPadding.getRight()) * eVar.j());
                                            GridImageItem gridImageItem3 = (GridImageItem) objC;
                                            HashMap mapE = p0.e(new Pair("id", gridImageItem3.getId()), new Pair("widgetId", gridImageItem3.getEntityId()));
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry entry : mapE.entrySet()) {
                                                if (((String) entry.getValue()) != null) {
                                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                                }
                                            }
                                            arrayList.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.f(cVar, iD2, iD3, gridImageItem3.getImageId(), iVar2.b, linkedHashMap, 96), BucketKey$BucketKeyValue.MODERATE_LOW));
                                        } else if (objC instanceof RemoteLottieItem) {
                                            float fD2 = eVar.d();
                                            containerPadding.getClass();
                                            in.swiggy.android.commons.utils.j jVar2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                            int iD4 = (int) (((jVar2.d() - containerPadding.getLeft()) - containerPadding.getRight()) * fD2);
                                            int iD5 = (int) (((jVar2.d() - containerPadding.getLeft()) - containerPadding.getRight()) * eVar.j());
                                            RemoteLottieItem remoteLottieItem = (RemoteLottieItem) objC;
                                            HashMap mapE2 = p0.e(new Pair("id", remoteLottieItem.getId()));
                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                            for (Map.Entry entry2 : mapE2.entrySet()) {
                                                if (((String) entry2.getValue()) != null) {
                                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                                }
                                            }
                                            if (com.google.android.play.core.appupdate.b.v0(remoteLottieItem.getThumbnail())) {
                                                arrayList.add(new in.swiggy.android.mndutils.datamodel.e(in.swiggy.android.commons.utils.contextservice.c.f(cVar, iD4, iD5, remoteLottieItem.getThumbnail(), iVar2.b, linkedHashMap2, 96), BucketKey$BucketKeyValue.MODERATE_LOW));
                                            }
                                        }
                                    }
                                }
                            }
                            iVar3 = iVar2;
                            arrayList4 = arrayList;
                        }
                    }
                    ArrayList arrayList7 = arrayList4;
                    iVar = iVar3;
                    if (bVar4 == null || (dVarA = bVar4.a()) == null || (strT = dVarA.t()) == null) {
                        strT = "";
                    }
                    iVar.B.setValue(new l(new w(strT, arrayList7)));
                } else {
                    iVar = iVar3;
                }
            }
            iVar.o();
            ((in.swiggy.android.clusterwidget.usecase.a) iVar.f31258e.invoke()).f31292c.f(observableBoolean.b ? iVar.g() * (-1) : 0);
        }
    }

    public final void x() {
        if (((Boolean) this.p.invoke()).booleanValue() && this.y.b) {
            View view = this.O;
            if (view == null) {
                C();
                return;
            }
            A(view);
            if (view.isAttachedToWindow()) {
                z.a(view, new h(view, this, view, 0));
                view.post(new com.moengage.campaigns.core.internal.ulink.d(28, this, view));
            }
        }
    }

    public final void y() {
        this.A = ThemeType.THEME_TYPE_LIGHT;
        G(false);
        in.swiggy.android.mndutils.theming.f fVar = this.f31264k;
        if (fVar != null) {
            fVar.f57454c[3] = null;
            fVar.g(fVar.b(), false, true);
        }
        this.C = null;
    }

    public final void z(View view) {
        View viewFindViewById;
        if (((Boolean) this.p.invoke()).booleanValue()) {
            this.O = view;
            View view2 = this.M;
            if (view2 == null || !view2.isAttachedToWindow()) {
                this.M = null;
                this.N = false;
                if (((in.swiggy.android.discovery.datamanager.c) this.f31265l).D()) {
                    View rootView = view.getRootView();
                    int identifier = rootView.getResources().getIdentifier("top_navigation_tab_bar_v2", "id", rootView.getContext().getPackageName());
                    if (identifier == 0 || (viewFindViewById = rootView.findViewById(identifier)) == null) {
                        return;
                    }
                    this.M = viewFindViewById;
                    this.N = true;
                    C();
                }
            }
        }
    }
}

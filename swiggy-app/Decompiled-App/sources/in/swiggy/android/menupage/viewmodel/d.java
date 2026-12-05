package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends org.slf4j.helpers.g {
    public int A;
    public String B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableInt E;
    public final ObservableInt F;
    public final ObservableInt G;
    public final ObservableInt H;
    public final ObservableInt I;
    public final ObservableBoolean J;
    public final ObservableInt K;
    public final ObservableBoolean L;
    public final ObservableInt M;
    public final ObservableBoolean N;
    public final ObservableField O;
    public boolean P;
    public boolean Q;
    public String R;
    public final String S;
    public final Lazy T;
    public final a U;
    public final b V;
    public final b W;
    public final ObservableBoolean X;
    public final Lazy Y;
    public final Lazy Z;
    public final a a0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.k f56907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f56908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f56909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f56910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f56911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f56912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f56913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f56914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f56915m;
    public final ObservableBoolean n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ObservableInt s;
    public final ObservableArrayList t;
    public final ObservableInt u;
    public final HashMap v;
    public final HashMap w;
    public int x;
    public in.swiggy.android.menupage.widgetviewmodel.h y;
    public final ObservableBoolean z;

    /* JADX WARN: Type inference failed for: r1v31, types: [in.swiggy.android.menupage.viewmodel.a] */
    /* JADX WARN: Type inference failed for: r1v39, types: [in.swiggy.android.menupage.viewmodel.a] */
    public d(in.swiggy.android.mvvm.viewmodels.k kVar, ObservableArrayList observableArrayList, z zVar, i iVar) {
        kVar.getClass();
        this.f56907e = kVar;
        this.f56908f = observableArrayList;
        this.f56909g = zVar;
        this.f56910h = iVar;
        this.f56914l = new ObservableBoolean();
        final int i2 = 0;
        this.f56915m = new ObservableBoolean(false);
        this.n = new ObservableBoolean(false);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        this.s = new ObservableInt(-2);
        this.t = new ObservableArrayList();
        this.u = new ObservableInt(0);
        this.v = new HashMap();
        this.w = new HashMap();
        this.x = -1;
        this.z = new ObservableBoolean(false);
        this.A = -1;
        this.C = new ObservableField();
        this.D = new ObservableField();
        this.E = new ObservableInt();
        this.F = new ObservableInt();
        this.G = new ObservableInt();
        this.H = new ObservableInt();
        this.I = new ObservableInt();
        this.J = new ObservableBoolean(false);
        this.K = new ObservableInt();
        this.L = new ObservableBoolean(false);
        this.M = new ObservableInt(0);
        this.N = new ObservableBoolean(false);
        this.O = new ObservableField();
        this.R = "";
        this.S = "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_fab_lottie.lottie";
        this.T = LazyKt.lazy(new in.swiggy.android.lottieloader.b(16));
        this.U = new Function1(this) { // from class: in.swiggy.android.menupage.viewmodel.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        dVar.f56914l.f(((Boolean) obj).booleanValue());
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.menupage.widgetviewmodel.h hVar = (in.swiggy.android.menupage.widgetviewmodel.h) obj;
                        hVar.getClass();
                        int i4 = hVar.b;
                        if (i4 != -1 && i4 >= 0) {
                            dVar.y = hVar;
                            ObservableArrayList<in.swiggy.android.menupage.widgetviewmodel.h> observableArrayList2 = dVar.t;
                            ObservableArrayList observableArrayList3 = dVar.f56908f;
                            if (observableArrayList3.size() > i4 && (observableArrayList3.get(i4) instanceof in.swiggy.android.menu.category.h)) {
                                T t = observableArrayList3.get(i4);
                                t.getClass();
                                in.swiggy.android.menu.category.h hVar2 = (in.swiggy.android.menu.category.h) t;
                                if (!hVar2.H.b) {
                                    hVar2.c0.invoke();
                                }
                            }
                            d.u0(dVar, i4);
                            dVar.u.b();
                            dVar.W.invoke();
                            in.swiggy.android.discovery.b.x(dVar.X, true);
                            in.swiggy.android.menupage.widgetviewmodel.h hVar3 = dVar.y;
                            dVar.B = hVar3 != null ? hVar3.f57022e : null;
                            for (in.swiggy.android.menupage.widgetviewmodel.h hVar4 : observableArrayList2) {
                                hVar4.f57025h.f(hVar4 == hVar);
                                boolean z = hVar4.f57025h.b;
                                ObservableField observableField = hVar4.f57024g;
                                if (z) {
                                    observableField.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                                } else {
                                    observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                                }
                            }
                            dVar.x = i4;
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f56911i;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(observableArrayList2.indexOf(hVar) + 1, "menu", "click-menu-fab-item", hVar.f57019a, (String) dVar.Z.getF87262a());
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f56911i;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarF);
                        }
                        return Unit.f87273a;
                }
            }
        };
        this.V = new b(this, i2);
        final int i3 = 1;
        this.W = new b(this, i3);
        this.X = new ObservableBoolean(false);
        this.Y = LazyKt.lazy(new b(this, 2));
        this.Z = LazyKt.lazy(new b(this, 3));
        this.a0 = new Function1(this) { // from class: in.swiggy.android.menupage.viewmodel.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        dVar.f56914l.f(((Boolean) obj).booleanValue());
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.menupage.widgetviewmodel.h hVar = (in.swiggy.android.menupage.widgetviewmodel.h) obj;
                        hVar.getClass();
                        int i5 = hVar.b;
                        if (i5 != -1 && i5 >= 0) {
                            dVar.y = hVar;
                            ObservableArrayList<in.swiggy.android.menupage.widgetviewmodel.h> observableArrayList2 = dVar.t;
                            ObservableArrayList observableArrayList3 = dVar.f56908f;
                            if (observableArrayList3.size() > i5 && (observableArrayList3.get(i5) instanceof in.swiggy.android.menu.category.h)) {
                                T t = observableArrayList3.get(i5);
                                t.getClass();
                                in.swiggy.android.menu.category.h hVar2 = (in.swiggy.android.menu.category.h) t;
                                if (!hVar2.H.b) {
                                    hVar2.c0.invoke();
                                }
                            }
                            d.u0(dVar, i5);
                            dVar.u.b();
                            dVar.W.invoke();
                            in.swiggy.android.discovery.b.x(dVar.X, true);
                            in.swiggy.android.menupage.widgetviewmodel.h hVar3 = dVar.y;
                            dVar.B = hVar3 != null ? hVar3.f57022e : null;
                            for (in.swiggy.android.menupage.widgetviewmodel.h hVar4 : observableArrayList2) {
                                hVar4.f57025h.f(hVar4 == hVar);
                                boolean z = hVar4.f57025h.b;
                                ObservableField observableField = hVar4.f57024g;
                                if (z) {
                                    observableField.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                                } else {
                                    observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                                }
                            }
                            dVar.x = i5;
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f56911i;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(observableArrayList2.indexOf(hVar) + 1, "menu", "click-menu-fab-item", hVar.f57019a, (String) dVar.Z.getF87262a());
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f56911i;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarF);
                        }
                        return Unit.f87273a;
                }
            }
        };
    }

    public static void u0(d dVar, int i2) {
        dVar.u.f(i2);
        dVar.L.f(dVar.r.b);
    }

    @Override // org.slf4j.helpers.g
    public final void Y(int i2) {
        Function2 function2;
        if (i2 != 0 || this.x == -1) {
            if (i2 != 1 || this.A == -1) {
                return;
            }
            this.A = -1;
            this.B = null;
            return;
        }
        in.swiggy.android.menupage.widgetviewmodel.h hVar = this.y;
        if (hVar != null && (function2 = hVar.f57021d) != null) {
            function2.invoke(Boolean.TRUE, 120L);
        }
        this.y = null;
        this.A = this.x;
        this.x = -1;
    }

    public final void q0(List list) {
        String title;
        list.getClass();
        this.x = -1;
        this.A = -1;
        this.y = null;
        HashMap map = this.v;
        map.clear();
        HashMap map2 = this.w;
        map2.clear();
        ObservableArrayList observableArrayList = this.t;
        observableArrayList.clear();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            boolean z = aVar instanceof in.swiggy.android.menu.category.h;
            a aVar2 = this.a0;
            if (z) {
                in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) aVar;
                String strJ = hVar.f55689d.j();
                if (strJ != null) {
                    in.swiggy.android.menupage.widgetviewmodel.h hVar2 = new in.swiggy.android.menupage.widgetviewmodel.h(strJ, hVar.S3(), i2, aVar2, hVar.Z, hVar.u, false, 384);
                    map.put(Integer.valueOf(i2), hVar2);
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = hVar2.f57019a.toLowerCase(locale);
                    lowerCase.getClass();
                    map2.put(lowerCase, Integer.valueOf(i2));
                    observableArrayList.add(hVar2);
                }
            } else if (aVar instanceof in.swiggy.android.menu.category.j) {
                in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) aVar;
                String title2 = jVar.f55700d.e().getTitle();
                if (title2 != null) {
                    in.swiggy.android.menu.category.g gVar = jVar.o;
                    kotlin.reflect.k kVar = in.swiggy.android.menu.category.j.w[0];
                    gVar.getClass();
                    kVar.getClass();
                    in.swiggy.android.menupage.widgetviewmodel.h hVar3 = new in.swiggy.android.menupage.widgetviewmodel.h(title2, ((Number) ((Comparable) gVar.b)).intValue(), i2, aVar2, jVar.v, jVar.p, true ^ ((Boolean) this.Y.getF87262a()).booleanValue(), 256);
                    map.put(Integer.valueOf(i2), hVar3);
                    Locale locale2 = Locale.ROOT;
                    locale2.getClass();
                    String lowerCase2 = hVar3.f57019a.toLowerCase(locale2);
                    lowerCase2.getClass();
                    map2.put(lowerCase2, Integer.valueOf(i2));
                    observableArrayList.add(hVar3);
                }
            } else if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                GridEntity gridEntity = ((in.swiggy.android.mxn.grid.nativemxn.u) aVar).f59351a;
                if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
                    GridHeaderData header = gridEntity.getData().getHeader();
                    if (header == null || (title = header.getTitle()) == null) {
                        title = "";
                    }
                    if (title.length() != 0) {
                        in.swiggy.android.menupage.widgetviewmodel.h hVar4 = new in.swiggy.android.menupage.widgetviewmodel.h(title, gridEntity.getData().getWidgetItem().getItemsCount(), i2, aVar2, new in.swiggy.android.dosplitbill.presentation.ui.c(17), title, false, 256);
                        map.put(Integer.valueOf(i2), hVar4);
                        Locale locale3 = Locale.ROOT;
                        locale3.getClass();
                        String lowerCase3 = hVar4.f57019a.toLowerCase(locale3);
                        lowerCase3.getClass();
                        map2.put(lowerCase3, Integer.valueOf(i2));
                        observableArrayList.add(hVar4);
                    }
                }
            }
            i2 = i3;
        }
        this.z.f(observableArrayList.size() > 0);
        int size = observableArrayList.size();
        ObservableInt observableInt = this.s;
        if (size > 6) {
            observableInt.f(r0().n(in.swiggy.android.foodcommons.c.menu_fab_expanded_cardview_height_new));
        } else {
            observableInt.f(-2);
        }
    }

    public final in.swiggy.android.mvvm.services.k r0() {
        in.swiggy.android.mvvm.services.k kVar = this.f56913k;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final ObservableBoolean s0() {
        return this.L;
    }

    public final ObservableInt t0() {
        return this.u;
    }
}

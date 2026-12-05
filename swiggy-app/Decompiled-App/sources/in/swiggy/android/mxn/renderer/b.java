package in.swiggy.android.mxn.renderer;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.food.pageviewmodels.m;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.grid.basevm.d;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.widget.rxcards.kit.contracts.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class b implements in.swiggy.android.apputils.relevance.interfaces.b {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f60046a;
    public final ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f60047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f60048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f60049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f60050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f60051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f60052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f60053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f60054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f60055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mvvm.base.a f60056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f60057m;
    public in.swiggy.android.mxn.feature.landing.relevancemodel.a n;
    public ConsumerSingleObserver o;
    public in.swiggy.android.mvvm.base.a p;

    public b(ObservableArrayList observableArrayList, ObservableInt observableInt, l lVar, Function2 function2, c cVar, Function0 function0, m mVar, Function0 function1, Function0 function3, IFeatureFlags iFeatureFlags, int i2) {
        mVar = (i2 & 64) != 0 ? null : mVar;
        function1 = (i2 & 128) != 0 ? null : function1;
        function3 = (i2 & 256) != 0 ? null : function3;
        iFeatureFlags = (i2 & 512) != 0 ? null : iFeatureFlags;
        observableArrayList.getClass();
        observableInt.getClass();
        lVar.getClass();
        function2.getClass();
        cVar.getClass();
        this.f60046a = observableArrayList;
        this.b = observableInt;
        this.f60047c = lVar;
        this.f60048d = function2;
        this.f60049e = cVar;
        this.f60050f = function0;
        this.f60051g = mVar;
        this.f60052h = function1;
        this.f60053i = function3;
        this.f60054j = iFeatureFlags;
        this.f60055k = new HashMap();
        this.f60057m = LazyKt.lazy(new x(this, 24));
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void a(in.swiggy.android.mxn.feature.landing.b bVar, String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f60055k.remove(str);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void b(in.swiggy.android.mxn.feature.landing.b bVar, String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f60055k.put(str, bVar);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void c(WidgetType widgetType) {
        if ((widgetType == null ? -1 : a.f60045a[widgetType.ordinal()]) != 1) {
            p(this.f60056l, widgetType);
        } else {
            in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.n;
            p(aVar != null ? aVar.f59102a : null, widgetType);
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void d(RelevanceType relevanceType, WidgetType widgetType) {
        RelevanceType relevanceType2 = RelevanceType.DISH_CROSS_SELL;
        RelevanceType relevanceType3 = RelevanceType.HYBRID_RESTAURANTS_WIDGET;
        HashMap map = this.f60055k;
        if (relevanceType == relevanceType3 || relevanceType == relevanceType2) {
            int i2 = widgetType == null ? -1 : a.f60045a[widgetType.ordinal()];
            if (i2 == 1) {
                q();
            } else if (i2 != 2) {
                q();
                in.swiggy.android.mvvm.base.a aVar = this.f60056l;
                if (aVar != null) {
                    this.f60046a.remove(aVar);
                    this.f60056l = null;
                    this.p = null;
                }
            }
            in.swiggy.android.mxn.feature.landing.b bVar = (in.swiggy.android.mxn.feature.landing.b) map.get(null);
            if (bVar != null) {
                bVar.p();
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mxn.feature.landing.b) ((Map.Entry) it.next()).getValue()).p();
        }
        Function0 function0 = this.f60053i;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final boolean e(String str) {
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.n;
        return aVar != null && Intrinsics.e(aVar.b, str);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final boolean g(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar2 = this.n;
        if (aVar2 == null) {
            return false;
        }
        ObservableArrayList observableArrayList = this.f60046a;
        return (aVar2 != null ? observableArrayList.indexOf(aVar2.f59102a) : -1) == observableArrayList.indexOf(aVar) + 1;
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void h(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final int i(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return this.f60046a.indexOf(aVar);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void j(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2, RelevanceType relevanceType, WidgetType widgetType, String str) {
        String name;
        String name2;
        aVar.getClass();
        this.p = aVar;
        ObservableArrayList observableArrayList = this.f60046a;
        int iIndexOf = observableArrayList.indexOf(aVar);
        Function0 function0 = this.f60052h;
        if (function0 != null) {
            function0.invoke();
        }
        if (relevanceType == null) {
            relevanceType = RelevanceType.HYBRID_RESTAURANTS_WIDGET;
        }
        HashMap map = this.f60055k;
        if (iIndexOf != -1) {
            observableArrayList.add(iIndexOf + 1, aVar2);
            if ((widgetType != null ? a.f60045a[widgetType.ordinal()] : -1) == 1) {
                this.n = new in.swiggy.android.mxn.feature.landing.relevancemodel.a(aVar2, str);
            } else {
                this.f60056l = aVar2;
            }
            if (relevanceType == RelevanceType.CROSS_SELL) {
                this.b.f(iIndexOf);
            }
            if (getClass().isAnonymousClass()) {
                name2 = getClass().getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = getClass().getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            w.e(name2, "addRelevanceViewModel uniqueId : null rendered");
            in.swiggy.android.mxn.feature.landing.b bVar = (in.swiggy.android.mxn.feature.landing.b) map.get(null);
            if (bVar != null) {
                in.swiggy.android.apputils.relevance.interfaces.b.f(bVar, RelevanceType.HYBRID_RESTAURANTS_WIDGET, null, 5);
            }
        } else {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, "addRelevanceViewModel uniqueId : null not rendered");
        }
        Function0 function1 = this.f60053i;
        if (function1 != null) {
            function1.invoke();
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final in.swiggy.android.mvvm.base.a k(int i2, ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        return e.b(this.f60047c, i2, listingCardEntity, this.f60046a, null, BusinessLine.Food, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void l(int i2, int i3) {
        Function0 function0 = this.f60051g;
        if (function0 != null) {
            function0.invoke();
        }
        this.f60048d.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void m() {
        ConsumerSingleObserver consumerSingleObserver = this.o;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        this.o = null;
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void n(ConsumerSingleObserver consumerSingleObserver) {
        ConsumerSingleObserver consumerSingleObserver2 = this.o;
        if (consumerSingleObserver2 != null) {
            DisposableHelper.dispose(consumerSingleObserver2);
        }
        this.o = consumerSingleObserver;
    }

    public final void o(int i2) {
        String name;
        ConsumerSingleObserver consumerSingleObserver = this.o;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        this.o = null;
        int iIndexOf = -1;
        if (i2 != -1) {
            in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.n;
            if (aVar != null) {
                iIndexOf = this.f60046a.indexOf(aVar.f59102a);
            }
            if (iIndexOf > i2) {
                q();
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (getClass().isAnonymousClass()) {
                    name = getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.e(name, "clearAll");
                q();
                in.swiggy.android.mvvm.base.a aVar2 = this.f60056l;
                if (aVar2 != null) {
                    this.f60046a.remove(aVar2);
                    this.f60056l = null;
                    this.p = null;
                }
                in.swiggy.android.mxn.feature.landing.b bVar = (in.swiggy.android.mxn.feature.landing.b) this.f60055k.get(null);
                if (bVar != null) {
                    bVar.p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(in.swiggy.android.mvvm.base.a aVar, WidgetType widgetType) {
        Pair pair;
        if (aVar == null) {
            return;
        }
        ObservableArrayList observableArrayList = this.f60046a;
        int iIndexOf = observableArrayList.indexOf(aVar);
        if (aVar instanceof d) {
            Function0 function0 = this.f60051g;
            if (function0 != null) {
                function0.invoke();
            }
            in.swiggy.android.mvvm.base.a aVar2 = this.p;
            boolean zBooleanValue = ((Boolean) this.f60057m.getF87262a()).booleanValue();
            Function0 function1 = this.f60050f;
            c cVar = this.f60049e;
            if (zBooleanValue && widgetType == WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS && (aVar2 instanceof g)) {
                pair = new Pair(Integer.valueOf(observableArrayList.indexOf(aVar2)), Integer.valueOf(Math.abs(((Number) function1.invoke()).intValue()) + ((((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - (((Number) ((d) aVar).S.getF87262a()).intValue() + ((g) aVar2).y0())) / 2)));
            } else {
                Integer numValueOf = Integer.valueOf(iIndexOf);
                d dVar = (d) aVar;
                CardGrid cardGrid = dVar.G;
                GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
                GridDiscoveryCartSection gridDiscoveryCartSection = widgetItem instanceof GridDiscoveryCartSection ? (GridDiscoveryCartSection) widgetItem : null;
                if (gridDiscoveryCartSection != null) {
                    gridDiscoveryCartSection.getWidgetType();
                }
                pair = new Pair(numValueOf, Integer.valueOf(Math.abs(((Number) function1.invoke()).intValue()) + ((((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - ((Number) dVar.S.getF87262a()).intValue()) / 2)));
            }
            this.f60048d.invoke(Integer.valueOf(((Number) pair.f87263a).intValue()), Integer.valueOf(((Number) pair.b).intValue()));
        }
        boolean z = aVar instanceof o;
        if (z) {
            o oVar = z ? (o) aVar : null;
            if (oVar != null) {
                oVar.n();
                return;
            }
            return;
        }
        boolean z2 = aVar instanceof u;
        if (z2) {
            u uVar = z2 ? (u) aVar : null;
            if (uVar != null) {
                uVar.n();
            }
        }
    }

    public final void q() {
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.n;
        if (aVar != null) {
            this.f60046a.remove(aVar.f59102a);
            this.n = null;
        }
    }
}

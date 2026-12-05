package in.swiggy.android.imshoppinglist.viewmodels;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import in.swiggy.dls.im.componentkit.items.b0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b, in.swiggy.android.listingkit.interfaces.a, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53374a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f53375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f53376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f53377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c f53378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f53379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f53380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f53381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f53382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.span.d f53383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f53384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f53385m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final in.swiggy.android.listingkit.c p;
    public final Lazy q;
    public final in.swiggy.android.mxn.grid.helpers.f r;
    public final e s;

    /* JADX WARN: Type inference failed for: r1v8, types: [in.swiggy.android.imshoppinglist.viewmodels.e] */
    public f(String str, ArrayList arrayList, ItemWidgetType itemWidgetType, f0 f0Var, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c cVar, k kVar, in.swiggy.android.commonsui.lifecycle.a aVar2, boolean z, j jVar, in.swiggy.android.dls.span.d dVar) {
        itemWidgetType.getClass();
        aVar.getClass();
        jVar.getClass();
        this.f53374a = str;
        this.b = arrayList;
        this.f53375c = f0Var;
        this.f53376d = analyticsData;
        this.f53377e = aVar;
        this.f53378f = cVar;
        this.f53379g = kVar;
        this.f53380h = aVar2;
        this.f53381i = z;
        this.f53382j = jVar;
        this.f53383k = dVar;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f53384l = observableArrayList;
        final int i2 = 0;
        this.f53385m = new ObservableInt(0);
        this.n = new ObservableField();
        this.o = new ObservableBoolean(false);
        this.p = new in.swiggy.android.listingkit.c();
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.viewmodels.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        return new in.swiggy.android.listingkit.f(fVar.f53384l, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, fVar.f53380h, fVar.f53381i, 62);
                    default:
                        fVar.f53383k.invoke(w.D("swiggy://stores/instamart/search?query=", fVar.f53374a, "&$randomTrackingId=easy-cart&submitAction=VOICE_SEARCH"));
                        fVar.onClick();
                        return Unit.f87273a;
                }
            }
        });
        this.r = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        final int i3 = 1;
        this.s = new Function0(this) { // from class: in.swiggy.android.imshoppinglist.viewmodels.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.listingkit.f(fVar.f53384l, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, fVar.f53380h, fVar.f53381i, 62);
                    default:
                        fVar.f53383k.invoke(w.D("swiggy://stores/instamart/search?query=", fVar.f53374a, "&$randomTrackingId=easy-cart&submitAction=VOICE_SEARCH"));
                        fVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        LinkedHashMap linkedHashMap;
        cVar.getClass();
        Map<String, String> extraData = this.f53376d.getExtraData();
        if (extraData != null) {
            linkedHashMap = new LinkedHashMap(extraData);
            ArrayList arrayList = (ArrayList) this.f53378f.b;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        } else {
            linkedHashMap = null;
        }
        cVar.o = linkedHashMap;
        return cVar;
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        for (in.swiggy.android.mvvm.base.a aVar : this.f53384l) {
            if (aVar instanceof n) {
                ((n) aVar).f(z);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = in.swiggy.android.imshoppinglist.f.shopping_list_section_header;
        Object[] objArr = {this.f53374a};
        k kVar = this.f53379g;
        String strD = kVar.d(i2, objArr);
        strD.getClass();
        SpannableString spannableString = new SpannableString(strD);
        int iA = kVar.a(in.swiggy.dls.componentkit.d.text_high_emphasis_75_percent);
        spannableString.setSpan(new StyleSpan(1), 12, strD.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(iA), 12, strD.length(), 33);
        this.n.f(spannableString);
        ObservableInt observableInt = new ObservableInt();
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            arrayList2.add(this.f53375c.j(i3, observableInt, BusinessLine.Instamart, (IMProductWithAnalytics) obj, null));
            i3 = i4;
        }
        ObservableArrayList observableArrayList = this.f53384l;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList2);
        ObservableBoolean observableBoolean = this.o;
        observableBoolean.f(true);
        observableBoolean.b();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f53377e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f53376d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        super.n();
        for (in.swiggy.android.mvvm.base.a aVar : this.f53384l) {
            if (aVar instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                ((in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar).q();
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.f53384l) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }
}

package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.android.widget.instamart.item.grid.viewModel.n2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.topPicks.c f73713a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridLayout f73716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.d f73717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f73720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f73721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f73722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f73723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73724m;
    public final IFeatureFlags n;
    public final Lazy o;
    public final ArrayList p;
    public final Lazy q;
    public final Lazy r;

    public m(in.swiggy.android.tejas.im.topPicks.c cVar, Map map, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, String str, int i4, String str2, BusinessLine businessLine, in.swiggy.android.imCart.listeners.k kVar, Function0 function0, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar) {
        cVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        kVar2.getClass();
        aVar.getClass();
        this.f73713a = cVar;
        this.b = map;
        this.f73714c = i2;
        this.f73715d = i3;
        this.f73716e = gridLayout;
        this.f73717f = dVar;
        this.f73718g = str;
        this.f73719h = i4;
        this.f73720i = businessLine;
        this.f73721j = kVar;
        this.f73722k = function0;
        this.f73723l = kVar2;
        this.f73724m = aVar;
        this.n = aVar.b.f74126d;
        final int i5 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i6 = i5;
                boolean z = true;
                m mVar = this.b;
                switch (i6) {
                    case 0:
                        IFeatureFlags iFeatureFlags = mVar.n;
                        return Boolean.valueOf(((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) && ((iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false)));
                    case 1:
                        IFeatureFlags iFeatureFlags2 = mVar.f73724m.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = mVar.f73724m.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        this.p = new ArrayList();
        final int i6 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i7 = i6;
                boolean z = true;
                m mVar = this.b;
                switch (i7) {
                    case 0:
                        IFeatureFlags iFeatureFlags = mVar.n;
                        return Boolean.valueOf(((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) && ((iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false)));
                    case 1:
                        IFeatureFlags iFeatureFlags2 = mVar.f73724m.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = mVar.f73724m.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        final int i7 = 2;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i8 = i7;
                boolean z = true;
                m mVar = this.b;
                switch (i8) {
                    case 0:
                        IFeatureFlags iFeatureFlags = mVar.n;
                        return Boolean.valueOf(((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) && ((iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false)));
                    case 1:
                        IFeatureFlags iFeatureFlags2 = mVar.f73724m.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = mVar.f73724m.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
    }

    public final void a() {
        m mVar = this;
        ObservableInt observableInt = new ObservableInt();
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = mVar.f73724m.b;
        int i2 = 0;
        for (Object obj : mVar.f73713a.a()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.im.analytics.c cVar = (in.swiggy.android.tejas.im.analytics.c) obj;
            in.swiggy.android.tejas.im.topPicks.data.d dVarB = cVar.b();
            AnalyticsData analyticsDataA = cVar.a();
            TopPicksSectionViewModel$createChildViewModels$1$item$1 topPicksSectionViewModel$createChildViewModels$1$item$1 = new TopPicksSectionViewModel$createChildViewModels$1$item$1(1, mVar, m.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;)V", 0);
            TopPicksSectionViewModel$createChildViewModels$1$item$2 topPicksSectionViewModel$createChildViewModels$1$item$2 = new TopPicksSectionViewModel$createChildViewModels$1$item$2(4, this, m.class, "onItemClick", "onItemClick(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Ljava/util/ArrayList;Ljava/util/List;I)V", 0);
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.p;
            GridItemOrdering itemOrdering = this.f73716e.getItemOrdering();
            if (itemOrdering == null) {
                itemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = aVar;
            n2 n2Var = new n2(dVarB, analyticsDataA, this.b, topPicksSectionViewModel$createChildViewModels$1$item$1, topPicksSectionViewModel$createChildViewModels$1$item$2, this.f73721j, aVar2, this.f73718g, this.f73720i, new in.swiggy.android.widget.instamart.item.kit.b(this.f73714c, this.f73715d, i2, this.f73719h, itemOrdering), this.f73722k, aVar.u, this.f73723l, new TopPicksSectionViewModel$createChildViewModels$1$item$3(1, this, m.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), observableInt, ((Boolean) this.r.getF87262a()).booleanValue(), ((Boolean) this.q.getF87262a()).booleanValue(), aVar3);
            mVar = this;
            mVar.p.add(n2Var);
            aVar = aVar3;
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.f73715d == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}

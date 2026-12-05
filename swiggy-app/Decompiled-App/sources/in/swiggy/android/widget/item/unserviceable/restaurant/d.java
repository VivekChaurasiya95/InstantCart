package in.swiggy.android.widget.item.unserviceable.restaurant;

import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.restaurantcollection.model.RestaurantCollectionCtaItem;
import in.swiggy.android.widget.commons.e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a f74549a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f74551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f74552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f74553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.b f74554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f74555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f74557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.widget.item.label.d f74558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f74559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f74560m;
    public final ObservableField n;
    public final ObservableField o;
    public List p;
    public int q;
    public int r;
    public final ObservableFloat s;

    public d(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar, ThemeType themeType, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.b bVar, AnalyticsData analyticsData, int i2) {
        themeType.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        this.f74549a = aVar;
        this.b = themeType;
        this.f74550c = aVar2;
        this.f74551d = kVar;
        this.f74552e = cVar;
        this.f74553f = kVar2;
        this.f74554g = bVar;
        this.f74555h = analyticsData;
        this.f74556i = i2;
        this.f74559l = new ObservableField("");
        this.f74560m = new ObservableField("");
        this.n = new ObservableField("");
        this.o = new ObservableField("");
        this.p = EmptyList.f87280a;
        this.s = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int iQ = com.bumptech.glide.d.Q();
        k kVar = this.f74551d;
        kVar.f(iQ).getClass();
        in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar = this.f74549a;
        LabelEntity title = aVar.a().getTitle();
        if (title != null) {
            in.swiggy.android.widget.item.label.d dVar = new in.swiggy.android.widget.item.label.d(title, this.f74553f, this.f74552e, this.f74551d, this.b, this.f74550c, null, null, false);
            this.f74558k = dVar;
            dVar.init();
        }
        CTA cta = aVar.a().getCta();
        if (cta != null) {
            cta.getLink();
            this.f74559l.f(cta.getText());
        }
        this.q = kVar.a(e.shadow_ambient_2);
        this.r = kVar.a(e.shadow_spot_2);
        this.s.f(kVar.s(Build.VERSION.SDK_INT < 28 ? g.dimen_2dp : g.dimen_6dp));
        List images = aVar.a().getImages();
        this.p = images;
        int i2 = 0;
        for (Object obj : images) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String str = (String) obj;
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f74552e;
            if (i2 == 0) {
                this.f74560m.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, kVar.n(g.dimen_44dp), kVar.n(g.dimen_44dp), str, this.p.size() - 1 > i2));
            } else if (i2 == 1) {
                this.n.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, kVar.n(g.dimen_44dp), kVar.n(g.dimen_44dp), str, this.p.size() - 1 > i2));
            } else if (i2 == 2) {
                this.o.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, kVar.n(g.dimen_44dp), kVar.n(g.dimen_44dp), str, this.p.size() - 1 > i2));
            }
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f74550c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f74555h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.restaurantlistingpage.navigator.a aVar;
        super.onClick();
        in.swiggy.android.listingkit.handlers.b bVar = this.f74554g;
        if (bVar != null) {
            in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar2 = this.f74549a;
            RestaurantCollectionCtaItem restaurantCollectionCtaItemA = aVar2.a();
            Map map = this.f74557j;
            HashMap map2 = map != null ? new HashMap(map) : null;
            RequestContextMetadata contextMetadata = aVar2.getContextMetadata();
            SearchFragment searchFragment = (SearchFragment) bVar;
            restaurantCollectionCtaItemA.getClass();
            Optional optional = searchFragment.V1;
            if (optional == null) {
                Intrinsics.l("restaurantListingFragmentNavigator");
                throw null;
            }
            if (!optional.isPresent()) {
                optional = null;
            }
            if (optional == null || (aVar = (in.swiggy.android.restaurantlistingpage.navigator.a) optional.get()) == null) {
                return;
            }
            int i2 = h.search_frame;
            FragmentActivity activity = searchFragment.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                aVar.a(appCompatActivity, restaurantCollectionCtaItemA, map2, contextMetadata, this.f74556i, i2);
            }
        }
    }
}

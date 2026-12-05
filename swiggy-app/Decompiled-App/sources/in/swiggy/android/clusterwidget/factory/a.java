package in.swiggy.android.clusterwidget.factory;

import android.content.SharedPreferences;
import dagger.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f31177a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IFeatureFlags f31178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f31179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f31180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f31181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f31182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f31183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BusinessLine f31184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f31185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f31186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f31187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f31188m = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 13));

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b ? (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) listingCardEntity : null;
        if (bVar != null) {
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) listingCardEntity;
            BusinessLine businessLine2 = this.f31184i;
            if (businessLine2 == null) {
                Intrinsics.l("injectedBusinessLine");
                throw null;
            }
            boolean zBooleanValue = ((Boolean) this.f31188m.getF87262a()).booleanValue();
            in.swiggy.android.analytics.newrelic.b bVar3 = this.f31187l;
            if (bVar3 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            if (!in.swiggy.android.widget.list.unserviceable.restaurant.di.b.O(bVar2, bVar2, businessLine2, zBooleanValue, bVar3, true)) {
                boolean z = (map2 != null ? (WidgetVariant) map2.get(q.a(in.swiggy.android.clusterwidget.k.class)) : null) == WidgetVariant.VARIANT_BL_PATHWAYS;
                i iVar = this.b;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                j jVar = this.f31179d;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                c cVar = this.f31180e;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                dagger.a aVar = this.f31182g;
                if (aVar == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f31183h;
                if (aVar2 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                in.swiggy.android.listingkit.handlers.c cVar2 = this.f31186k;
                BusinessLine businessLine3 = this.f31184i;
                if (businessLine3 == null) {
                    Intrinsics.l("injectedBusinessLine");
                    throw null;
                }
                in.swiggy.android.analytics.newrelic.b bVar4 = this.f31187l;
                if (bVar4 == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                k kVar = this.f31181f;
                if (kVar == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                dagger.a aVar3 = this.f31185j;
                if (aVar3 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                IFeatureFlags iFeatureFlags = this.f31178c;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlag");
                    throw null;
                }
                in.swiggy.android.clusterwidget.k kVar2 = new in.swiggy.android.clusterwidget.k(iVar, jVar, bVar, cVar, aVar, aVar2, i2, str, cVar2, businessLine3, bVar4, kVar, sharedPreferences, iFeatureFlags, z);
                b bVar5 = this.f31177a;
                if (bVar5 != null) {
                    bVar5.injectMembers(kVar2);
                    return kVar2;
                }
                Intrinsics.l("clusterWidgetViewModelMembersInjector");
                throw null;
            }
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return in.swiggy.android.clusterwidget.q.item_cluster_widget_layout;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return in.swiggy.android.clusterwidget.k.class;
    }
}

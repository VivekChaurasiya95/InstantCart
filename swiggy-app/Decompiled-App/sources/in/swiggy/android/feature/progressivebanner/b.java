package in.swiggy.android.feature.progressivebanner;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.l;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49869a = 1;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f49870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f49871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f49872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f49873f;

    public b(k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.cappingsdk.b bVar) {
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f49870c = kVar;
        this.b = aVar;
        this.f49871d = cVar;
        this.f49872e = bVar;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final in.swiggy.android.listingkit.widgets.d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        int i3 = this.f49869a;
        Object obj = this.f49871d;
        str.getClass();
        switch (i3) {
            case 0:
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.c) {
                    return new in.swiggy.android.menupage.widgetviewmodel.c((in.swiggy.android.tejas.feature.home.model.progressivebanner.c) listingCardEntity, str, i2, this.f49870c, (in.swiggy.android.commons.utils.contextservice.c) obj, this.b, (in.swiggy.android.cappingsdk.b) this.f49872e, (in.swiggy.android.listingkit.handlers.c) this.f49873f);
                }
                return null;
            default:
                if (!(listingCardEntity instanceof StackedDiscoveryWidgetEntity)) {
                    return null;
                }
                StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = (StackedDiscoveryWidgetEntity) listingCardEntity;
                in.swiggy.android.analytics.interfaces.a aVar = this.b;
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                k kVar = this.f49870c;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                BusinessLine businessLine2 = BusinessLine.Instamart;
                p pVar = (p) this.f49872e;
                if (pVar == null) {
                    Intrinsics.l("clickNavigationService");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) this.f49873f;
                if (kVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                l lVar = new l(stackedDiscoveryWidgetEntity, str, i2, aVar, kVar, businessLine2, pVar, kVar2, function0, map, map2);
                ((dagger.b) obj).injectMembers(lVar);
                return lVar;
        }
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        switch (this.f49869a) {
            case 0:
                return t.widget_pb_feedback;
            default:
                return in.swiggy.android.widget.stackedDiscovery.c.layout_stacked_discovery_widget;
        }
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        switch (this.f49869a) {
            case 0:
                return in.swiggy.android.menupage.widgetviewmodel.c.class;
            default:
                return l.class;
        }
    }

    public b(dagger.b bVar) {
        bVar.getClass();
        this.f49871d = bVar;
    }
}

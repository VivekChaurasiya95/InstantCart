package in.swiggy.android.reels.factory;

import androidx.databinding.ObservableBoolean;
import dagger.b;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.feature.reels.d;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f62434a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f62435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.reels.usecase.b f62436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.analytics.b f62437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f62438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.usecase.a f62439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f62440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f62441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f62442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.reels.fragment.e f62443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f62444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f62445m;
    public final in.swiggy.android.listingkit.handlers.a n;
    public final io.reactivex.internal.disposables.a o;

    public a(b bVar, b bVar2, k kVar, in.swiggy.android.reels.usecase.b bVar3, in.swiggy.android.mxn.feature.reels.analytics.b bVar4, ObservableBoolean observableBoolean, in.swiggy.android.mxn.feature.reels.usecase.a aVar, c cVar, String str, boolean z, in.swiggy.android.reels.fragment.e eVar, dagger.a aVar2, dagger.a aVar3, in.swiggy.android.listingkit.handlers.a aVar4, io.reactivex.internal.disposables.a aVar5) {
        bVar.getClass();
        bVar2.getClass();
        kVar.getClass();
        bVar3.getClass();
        bVar4.getClass();
        observableBoolean.getClass();
        aVar.getClass();
        cVar.getClass();
        eVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar5.getClass();
        this.f62434a = bVar;
        this.b = bVar2;
        this.f62435c = kVar;
        this.f62436d = bVar3;
        this.f62437e = bVar4;
        this.f62438f = observableBoolean;
        this.f62439g = aVar;
        this.f62440h = cVar;
        this.f62441i = str;
        this.f62442j = z;
        this.f62443k = eVar;
        this.f62444l = aVar2;
        this.f62445m = aVar3;
        this.n = aVar4;
        this.o = aVar5;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x0.b(q.a(ReelListingEntity.class));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        if (!(listingCardEntity instanceof ReelListingEntity)) {
            return null;
        }
        WidgetVariant widgetVariant = map != null ? (WidgetVariant) map.get(q.a(ReelListingEntity.class)) : null;
        WidgetVariant widgetVariant2 = WidgetVariant.BUSINESS_LINE_REGULAR;
        String str = this.f62441i;
        in.swiggy.android.mxn.feature.reels.usecase.a aVar = this.f62439g;
        if (widgetVariant != widgetVariant2) {
            in.swiggy.android.reels.viewmodel.b bVar = new in.swiggy.android.reels.viewmodel.b((ReelListingEntity) listingCardEntity, i2, this.f62442j, aVar, str, this.f62435c, this.f62438f, this.f62436d, this.f62437e, this.f62440h, this.f62443k);
            this.f62434a.injectMembers(bVar);
            return bVar;
        }
        Object obj = this.f62445m.get();
        obj.getClass();
        d dVar = new d((ReelListingEntity) listingCardEntity, i2, aVar, str, this.f62435c, this.n, this.o, this.f62438f, this.f62437e, this.f62440h, (in.swiggy.android.mvvm.services.k) obj, (in.swiggy.android.cartkit.interfaces.a) this.f62444l.get());
        this.b.injectMembers(dVar);
        dVar.init();
        return dVar;
    }
}

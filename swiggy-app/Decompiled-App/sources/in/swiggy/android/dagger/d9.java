package in.swiggy.android.dagger;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.compose.screen.host.df;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b f39495a;
    public final /* synthetic */ in.swiggy.grouporder.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.relevance.b f39496c;

    public d9(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.grouporder.a aVar, in.swiggy.android.tejas.feature.relevance.b bVar2) {
        this.f39495a = bVar;
        this.b = aVar;
        this.f39496c = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(Relevance relevance, MenuToggleIdentifier menuToggleIdentifier, ContinuationImpl continuationImpl) {
        MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1 menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar;
        Double longitude;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2;
        Double latitude;
        in.swiggy.android.tejas.feature.listing.l lVar;
        List listI;
        in.swiggy.grouporder.a aVar = this.b;
        ObservableBoolean observableBoolean = aVar.b;
        if (continuationImpl instanceof MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1) {
            menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1 = (MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1) continuationImpl;
            int i2 = menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1.f39296c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1.f39296c = i2 - Integer.MIN_VALUE;
            } else {
                menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1(this, continuationImpl);
            }
        } else {
            menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1(this, continuationImpl);
        }
        Object objS = menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1.f39295a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1.f39296c;
        if (i3 == 0) {
            kotlin.l.b(objS);
            in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f39495a).f85010f.getValue()).f84864a;
            double dDoubleValue = (!observableBoolean.b || (eVar2 = aVar.f84375d) == null || (latitude = eVar2.getLatitude()) == null) ? eVar3.f85061a : latitude.doubleValue();
            double d2 = dDoubleValue;
            double dDoubleValue2 = (!observableBoolean.b || (eVar = aVar.f84375d) == null || (longitude = eVar.getLongitude()) == null) ? eVar3.b : longitude.doubleValue();
            double d3 = dDoubleValue2;
            menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1.f39296c = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(menuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1));
            mVar.t();
            io.reactivex.internal.operators.single.d dVarE = this.f39496c.c(relevance, d2, d3, new in.swiggy.android.tejas.feature.relevance.model.g(menuToggleIdentifier)).e(io.reactivex.schedulers.f.f86927c);
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new h9(0, new b9(mVar, 2)), new h9(0, new b9(mVar, 3)));
            dVarE.c(consumerSingleObserver);
            mVar.v(new a9(consumerSingleObserver, 1));
            objS = mVar.s();
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objS);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objS;
        in.swiggy.android.tejas.h hVar = fVar instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar : null;
        ListingCardEntity listingCardEntity = (hVar == null || (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) == null || (listI = lVar.i()) == null) ? null : (ListingCardEntity) CollectionsKt.firstOrNull(listI);
        in.swiggy.android.tejas.feature.home.model.progressivebanner.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.b ? (in.swiggy.android.tejas.feature.home.model.progressivebanner.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        Banner bannerA = bVar.a().a();
        String strC = bVar.a().c();
        if (strC == null) {
            strC = "";
        }
        return new df(bannerA, strC);
    }
}

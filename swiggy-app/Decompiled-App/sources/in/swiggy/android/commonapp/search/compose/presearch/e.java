package in.swiggy.android.commonapp.search.compose.presearch;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchlandingkit.db.a f31404a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f31405c;

    public e(in.swiggy.android.searchlandingkit.db.a aVar, dagger.a aVar2, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f31404a = aVar;
        this.b = aVar2;
        this.f31405c = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(ContinuationImpl continuationImpl) throws Throwable {
        RoomRecentSearchGateway$loadRecents$1 roomRecentSearchGateway$loadRecents$1;
        Object failure;
        boolean z;
        if (continuationImpl instanceof RoomRecentSearchGateway$loadRecents$1) {
            roomRecentSearchGateway$loadRecents$1 = (RoomRecentSearchGateway$loadRecents$1) continuationImpl;
            int i2 = roomRecentSearchGateway$loadRecents$1.f31391c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                roomRecentSearchGateway$loadRecents$1.f31391c = i2 - Integer.MIN_VALUE;
            } else {
                roomRecentSearchGateway$loadRecents$1 = new RoomRecentSearchGateway$loadRecents$1(this, continuationImpl);
            }
        } else {
            roomRecentSearchGateway$loadRecents$1 = new RoomRecentSearchGateway$loadRecents$1(this, continuationImpl);
        }
        Object objF = roomRecentSearchGateway$loadRecents$1.f31390a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = roomRecentSearchGateway$loadRecents$1.f31391c;
        if (i3 == 0) {
            l.b(objF);
            IFeatureFlags iFeatureFlags = this.f31405c;
            dagger.a aVar = this.b;
            try {
                k kVar = Result.b;
                if (!((in.swiggy.android.apputils.bottombar.d) aVar.get()).g() && !((in.swiggy.android.apputils.bottombar.d) aVar.get()).f()) {
                    z = false;
                } else if (Intrinsics.e(iFeatureFlags.getValue("search_variant"), "equitable_search") && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.p(iFeatureFlags).f63879g) {
                    z = true;
                } else {
                    z = false;
                }
                failure = Boolean.valueOf(z);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.TRUE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            if (((Boolean) failure).booleanValue()) {
                return EmptyList.f87280a;
            }
            String businessLineId = MarketPlaces.FOOD.getMarketplace().getBusinessLineId();
            roomRecentSearchGateway$loadRecents$1.f31391c = 1;
            in.swiggy.android.searchlandingkit.db.a aVar2 = this.f31404a;
            objF = androidx.room.util.a.f(aVar2.f63785a, roomRecentSearchGateway$loadRecents$1, new in.swiggy.android.header_widget.c(businessLineId, aVar2), true, false);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objF);
        }
        Iterable iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new in.swiggy.android.compose.search.presearch.b(((in.swiggy.android.searchlandingkit.db.d) it.next()).b));
        }
        return arrayList;
    }
}

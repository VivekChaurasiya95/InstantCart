package in.swiggy.android.track.v4.repository.local.crosssell;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.CardList;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.track.v4.repository.local.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderFragmentV4 f66996a;
    public final in.swiggy.android.instamart.api.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f66997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.a f66998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f66999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f67000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f67001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f67002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.e f67003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f67004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f67005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f67006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f67007m;
    public CardList n;

    public e(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.instamart.api.b bVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, d dVar, y yVar, k kVar) {
        trackOrderFragmentV4.getClass();
        cVar.getClass();
        yVar.getClass();
        kVar.getClass();
        this.f66996a = trackOrderFragmentV4;
        this.b = bVar;
        this.f66997c = cVar;
        this.f66998d = aVar;
        this.f66999e = dVar;
        this.f67000f = yVar;
        this.f67001g = kVar;
        this.f67002h = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 20));
        this.f67003i = o0.f88175a;
        this.f67004j = kotlinx.coroutines.scheduling.d.f88225a;
        this.f67005k = 2;
        this.f67007m = -1;
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((ListingCardEntity) it.next()) instanceof in.swiggy.android.tejas.feature.trackv4.b) {
                break;
            } else {
                i2++;
            }
        }
        this.f67007m = i2;
        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(i2, arrayList);
        Object data = listingCardEntity != null ? listingCardEntity.getData() : null;
        in.swiggy.android.tejas.feature.trackv4.a aVar = data instanceof in.swiggy.android.tejas.feature.trackv4.a ? (in.swiggy.android.tejas.feature.trackv4.a) data : null;
        if (aVar == null) {
            return;
        }
        u1 u1Var = this.f67006l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f67006l = n.w((d0) this.f67002h.getF87262a(), null, null, new InstamartCrossSellWidgetProvider$handleCrossSellApi$1(this, aVar, null), 3);
        arrayList.set(this.f67007m, new in.swiggy.android.tejas.feature.trackv4.d(null, "APPS_CrossSellWidget", 30));
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final int c() {
        return this.f67005k;
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void d(ArrayList arrayList, in.swiggy.android.track.v4.repository.local.a aVar) {
        aVar.getClass();
        CardList cardList = this.n;
        if (cardList == null) {
            return;
        }
        arrayList.add(new in.swiggy.android.tejas.feature.trackv4.d(AnyMessage.INSTANCE.pack(cardList), "APPS_CrossSellWidget", 30));
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void b(ArrayList arrayList) {
    }
}

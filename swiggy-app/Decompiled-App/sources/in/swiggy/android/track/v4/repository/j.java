package in.swiggy.android.track.v4.repository;

import androidx.work.impl.model.p;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.MapWidget;
import in.swiggy.android.tejas.commons.feature.home.model.ListingCard;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.track.v4.instrumentation.TrackM2Instrumentation$Source;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.track.v4.viewmodels.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackApis f66972a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f66973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f66974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f66975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f66976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f66977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f66978h;

    public j(TrackApis trackApis, a aVar, z zVar, c0 c0Var, in.swiggy.android.dls.titleBar.delegate.f fVar) {
        zVar.getClass();
        this.f66972a = trackApis;
        this.b = aVar;
        this.f66973c = zVar;
        this.f66974d = c0Var;
        this.f66975e = fVar;
        this.f66977g = new LinkedHashSet();
        this.f66978h = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    public static final l a(j jVar, in.swiggy.android.tejas.f fVar, String str) {
        g gVar;
        MapWidget mapWidget;
        jVar.f66976f = null;
        if (fVar instanceof in.swiggy.android.tejas.g) {
            return new l(kotlin.collections.z.c(new in.swiggy.android.track.v4.data.a(((in.swiggy.android.tejas.g) fVar).a(), true)), null, null, null, null, null, false, false, null, 4022);
        }
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            p.j();
            return null;
        }
        l lVar = (l) ((in.swiggy.android.tejas.h) fVar).c();
        Iterator it = lVar.i().iterator();
        do {
            if (!it.hasNext()) {
                gVar = null;
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d) {
                AnyMessage anyMessageA = ((in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity).a();
                if (anyMessageA == null || (mapWidget = (MapWidget) anyMessageA.unpackOrNull(MapWidget.ADAPTER)) == null) {
                    gVar = null;
                } else {
                    if (!mapWidget.getTrack_force_refresh()) {
                        mapWidget = null;
                    }
                    if (mapWidget != null) {
                        gVar = new g(mapWidget.getTrack_page_state(), null);
                    } else {
                        gVar = null;
                    }
                }
            } else if (listingCardEntity instanceof in.swiggy.android.track.v4.data.mapwidget.model.d) {
                in.swiggy.android.track.v4.data.mapwidget.model.c cVar = ((in.swiggy.android.track.v4.data.mapwidget.model.d) listingCardEntity).f66500a;
                if (!cVar.v) {
                    cVar = null;
                }
                if (cVar != null) {
                    gVar = new g(cVar.u, null);
                } else {
                    gVar = null;
                }
            } else {
                gVar = null;
            }
        } while (gVar == null);
        jVar.f66975e.l(TrackM2Instrumentation$Source.TRACK_LAYOUT, str, lVar, gVar != null, gVar != null ? gVar.f66970a : null);
        List listI = lVar.i();
        a aVar = jVar.b;
        listI.getClass();
        ArrayList<ListingCard> arrayList = new ArrayList(listI);
        Iterator it2 = ((List) aVar.f66961a).iterator();
        while (it2.hasNext()) {
            ((in.swiggy.android.track.v4.repository.local.b) it2.next()).a(arrayList);
        }
        jVar.f66976f = arrayList;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (ListingCard cVar2 : arrayList) {
            if ((cVar2 instanceof in.swiggy.android.tejas.feature.trackv4.d) && ((in.swiggy.android.tejas.feature.trackv4.d) cVar2).a() == null) {
                cVar2 = new in.swiggy.android.track.v4.data.c();
            }
            arrayList2.add(cVar2);
        }
        jVar.g(listI);
        return new l(arrayList2, lVar.g(), lVar.f(), lVar.c(), lVar.h(), lVar.j(), lVar.e(), lVar.l(), lVar.d(), 3584);
    }

    public final f0 b(String str, boolean z, TrackOrderType trackOrderType, k kVar, boolean z2, String str2, k kVar2, k kVar3) {
        str.getClass();
        return new f0(new TrackRepository$getWidgetUpdates$3(z, this, str, trackOrderType, kVar, z2, str2, kVar2, kVar3, null));
    }

    public final Object c(in.swiggy.android.tejas.f fVar, String str, kotlin.coroutines.d dVar) {
        f();
        return n.D(this.f66973c, new TrackRepository$loadWidgets$4(this, fVar, str, null), dVar);
    }

    public final Object d(String str, TrackOrderType trackOrderType, f fVar, String str2, kotlin.coroutines.d dVar) {
        f();
        return n.D(this.f66973c, new TrackRepository$loadWidgets$2(this, str, trackOrderType, fVar, str2, null), dVar);
    }

    public final ArrayList e(ArrayList arrayList, ArrayList arrayList2) {
        AnyMessage anyMessageA;
        ArrayList<ListingCard> arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d) {
                for (Object obj2 : arrayList2) {
                    ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj2;
                    if ((listingCardEntity2 instanceof in.swiggy.android.tejas.feature.trackv4.d) && Intrinsics.e(((in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity2).getWidgetId(), ((in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity).getWidgetId())) {
                        obj = obj2;
                        break;
                    }
                }
                ListingCardEntity listingCardEntity3 = (ListingCardEntity) obj;
                if (listingCardEntity3 != null) {
                    listingCardEntity = listingCardEntity3;
                }
                arrayList3.add(listingCardEntity);
            } else {
                arrayList3.add(listingCardEntity);
            }
        }
        this.f66976f = arrayList3;
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        for (ListingCard cVar : arrayList3) {
            if ((cVar instanceof in.swiggy.android.tejas.feature.trackv4.d) && ((anyMessageA = ((in.swiggy.android.tejas.feature.trackv4.d) cVar).a()) == null || anyMessageA.equals(new AnyMessage("", null, 2, null)))) {
                cVar = new in.swiggy.android.track.v4.data.c();
            }
            arrayList4.add(cVar);
        }
        return arrayList4;
    }

    public final void f() {
        this.f66978h = -1L;
        this.f66977g.clear();
    }

    public final void g(List list) {
        if (list.isEmpty()) {
            f();
            return;
        }
        if (list.get(0) instanceof in.swiggy.android.track.v4.data.a) {
            f();
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d) {
                in.swiggy.android.tejas.feature.trackv4.d dVar = (in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity;
                int iB = dVar.b();
                LinkedHashSet linkedHashSet = this.f66977g;
                if (iB > 0) {
                    if (!linkedHashSet.contains(dVar.getWidgetId())) {
                        linkedHashSet.add(dVar.getWidgetId());
                    }
                    this.f66978h = ((long) dVar.b()) * 1000;
                } else {
                    linkedHashSet.remove(dVar.getWidgetId());
                }
            }
        }
    }
}

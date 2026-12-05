package in.swiggy.android.feature.listing.mutator;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f49520a = new HashMap();

    public c(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            this.f49520a.put(bVar.b(), bVar);
        }
    }

    public final l a(l lVar) {
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (ListingCardEntity listingCardEntity : lVar.i()) {
            b bVar = (b) this.f49520a.get(q.a(listingCardEntity.getClass()));
            ListingCardEntity listingCardEntityA = bVar != null ? bVar.a(listingCardEntity) : null;
            if (listingCardEntityA != null) {
                listingCardEntity = listingCardEntityA;
            }
            arrayList.add(listingCardEntity);
        }
        return new l(arrayList, lVar.g(), lVar.f(), lVar.c(), lVar.h(), lVar.j(), lVar.e(), lVar.l(), lVar.d(), 3584);
    }
}

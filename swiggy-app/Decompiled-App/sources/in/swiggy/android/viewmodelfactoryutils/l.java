package in.swiggy.android.viewmodelfactoryutils;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.z0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f68439a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f68441d;

    public l(Set set, Map map, b bVar, String str) {
        set.getClass();
        map.getClass();
        str.getClass();
        this.f68439a = map;
        this.b = bVar;
        this.f68440c = str;
        this.f68441d = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            Iterator it2 = eVar.a().iterator();
            while (it2.hasNext()) {
                this.f68441d.put((kotlin.reflect.c) it2.next(), eVar);
            }
        }
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        Set setKeySet = this.f68441d.keySet();
        setKeySet.getClass();
        Set setKeySet2 = this.f68439a.keySet();
        ArrayList arrayList = new ArrayList(b0.q(setKeySet2, 10));
        Iterator it = setKeySet2.iterator();
        while (it.hasNext()) {
            arrayList.add(com.facebook.appevents.internal.e.w((Class) it.next()));
        }
        return z0.i(setKeySet, arrayList);
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        g gVar = (g) this.f68439a.get(listingCardEntity.getClass());
        String str = this.f68440c;
        b bVar = this.b;
        if (gVar != null) {
            in.swiggy.android.mvvm.base.a aVarA = gVar.a(i2, businessLine, listingCardEntity, map, map2, function0);
            if (aVarA != null) {
                bVar.a(listingCardEntity, aVarA, str);
                return aVarA;
            }
            if (!(listingCardEntity instanceof DinersoneRestaurantEntity) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a)) {
                bVar.c(listingCardEntity, gVar.getClass().getSimpleName(), str, "source_viewmodel_factory");
            }
            return null;
        }
        e eVar = (e) this.f68441d.get(q.a(listingCardEntity.getClass()));
        in.swiggy.android.mvvm.base.a aVarC = eVar != null ? eVar.c(i2, listingCardEntity, list, map, businessLine, function0, map2) : null;
        if (aVarC != null) {
            bVar.a(listingCardEntity, aVarC, str);
            return aVarC;
        }
        if (eVar != null && !(listingCardEntity instanceof DinersoneRestaurantEntity) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a)) {
            bVar.c(listingCardEntity, eVar.getClass().getSimpleName(), str, "source_viewmodel_factory");
        }
        return aVarC;
    }
}

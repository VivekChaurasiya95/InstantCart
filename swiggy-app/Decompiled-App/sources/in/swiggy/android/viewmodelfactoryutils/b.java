package in.swiggy.android.viewmodelfactoryutils;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.view.filtergroup.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f68367e = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f68368f = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68369a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.e f68370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f68371d;

    public b(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.commoninterfaces.e eVar) {
        bVar.getClass();
        aVar.getClass();
        eVar.getClass();
        this.f68369a = bVar;
        this.b = aVar;
        this.f68370c = eVar;
        this.f68371d = LazyKt.lazy(new s(this, 2));
    }

    public final void a(ListingCardEntity listingCardEntity, in.swiggy.android.mvvm.base.a aVar, String str) {
        listingCardEntity.getClass();
        str.getClass();
        if (((Boolean) this.f68371d.getF87262a()).booleanValue()) {
            String name = listingCardEntity.getClass().getName();
            String name2 = aVar.getClass().getName();
            String str2 = str + ',' + name + ',' + name2;
            Set set = f68367e;
            if (set.contains(str2)) {
                return;
            }
            set.add(str2);
            if (((in.swiggy.android.dependencyconfig.d) this.b).f()) {
                w.e("EntityInstrumenterImpl", "Creating new entity: ".concat(str2));
            }
            this.f68369a.a("viewmodel_entity_instrumentation", p0.g(new Pair("entity_name", name), new Pair("viewmodel_name", name2), new Pair("screen_name", str)));
        }
    }

    public final void b(in.swiggy.android.mvvm.base.a aVar, ArrayList arrayList, String str) {
        arrayList.getClass();
        str.getClass();
        if (((Boolean) this.f68371d.getF87262a()).booleanValue()) {
            String name = aVar.getClass().getName();
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.mvvm.base.a) it.next()).getClass().getName());
            }
            for (String str2 : CollectionsKt.I0(arrayList2)) {
                String str3 = name + ',' + str2 + ',' + str;
                Set set = f68368f;
                if (!set.contains(str3)) {
                    set.add(str3);
                    if (((in.swiggy.android.dependencyconfig.d) this.b).f()) {
                        w.e("EntityInstrumenterImpl", "Creating new child vm: ".concat(str3));
                    }
                    this.f68369a.a("viewmodel_child_viewmodel_instrumentation", p0.g(new Pair("viewmodel_name", name), new Pair("child_viewmodel_name", str2), new Pair("screen_name", str)));
                }
            }
        }
    }

    public final void c(ListingCardEntity listingCardEntity, String str, String str2, String str3) {
        listingCardEntity.getClass();
        str2.getClass();
        this.f68369a.a("viewmodel_null_from_factory", p0.g(new Pair("entity_name", listingCardEntity.getClass().getName()), new Pair("factory_name", str), new Pair("screen_name", str2), new Pair("source", str3)));
    }
}

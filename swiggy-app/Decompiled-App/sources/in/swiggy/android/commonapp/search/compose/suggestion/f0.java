package in.swiggy.android.commonapp.search.compose.suggestion;

import androidx.compose.runtime.snapshots.h0;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.s0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f31773a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f31774c;

    public f0(Set set, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        set.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f31773a = aVar;
        this.b = bVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            kotlin.jvm.internal.f fVarA = ((s) obj).a();
            Object arrayList = linkedHashMap.get(fVarA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fVarA, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f31774c = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    public final in.swiggy.android.compose.search.suggestion.a0 a(g0 g0Var, in.swiggy.android.compose.search.suggestion.b0 b0Var) {
        String id;
        Function0 function0;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        in.swiggy.android.tejas.feature.listing.l lVar = g0Var.f31777a;
        if (lVar == null) {
            com.google.gson.internal.c.t("Tejas autosuggest mapper received an unsupported response payload");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List listI = lVar.i();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                arrayList2.add(obj);
            }
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) CollectionsKt.d0(arrayList2);
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            id = null;
        } else {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TabEntity) next).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next;
            if (tabEntity == null || (data = tabEntity.getData()) == null) {
                id = null;
            } else {
                id = data.getId();
            }
        }
        if (id == null) {
            id = "";
        }
        String str = id;
        try {
            boolean z = false;
            int i2 = 0;
            boolean z2 = false;
            boolean z3 = false;
            for (Object obj2 : lVar.i()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                    z = true;
                } else {
                    int i4 = z ? i2 - 1 : i2;
                    int size = arrayList.size();
                    b(listingCardEntity, new q(b0Var.f37562a, b0Var.b, str, i2, i4, b0Var.f37563c), arrayList);
                    if (size == 0 && arrayList.size() == 1) {
                        z2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f;
                    }
                    if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.aisuggestions.model.c) && arrayList.size() > size) {
                        z3 = true;
                    }
                }
                i2 = i3;
            }
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((r) it2.next()).f31801a);
            }
            boolean z4 = !z2;
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String str2 = ((r) it3.next()).b;
                if (str2 != null) {
                    arrayList4.add(str2);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList4, "~", null, null, null, 62);
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Function0 function1 = ((r) it4.next()).f31802c;
                if (function1 != null) {
                    function0 = function1;
                    in.swiggy.android.compose.search.suggestion.a0 a0Var = new in.swiggy.android.compose.search.suggestion.a0(arrayList3, z4, strB0, str, function0, z3);
                    arrayList.clear();
                    return a0Var;
                }
            }
            function0 = null;
            in.swiggy.android.compose.search.suggestion.a0 a0Var2 = new in.swiggy.android.compose.search.suggestion.a0(arrayList3, z4, strB0, str, function0, z3);
            arrayList.clear();
            return a0Var2;
        } catch (Throwable th) {
            Iterator it5 = new s0(arrayList).iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((h0) it5).b;
                if (!listIterator.hasPrevious()) {
                    arrayList.clear();
                    throw th;
                }
                try {
                    ((r) listIterator.previous()).f31801a.w.invoke();
                } catch (Throwable th2) {
                    if (th2 != th) {
                        kotlin.e.a(th, th2);
                    }
                }
            }
        }
    }

    public final void b(ListingCardEntity listingCardEntity, q qVar, ArrayList arrayList) {
        List list = (List) this.f31774c.get(kotlin.jvm.internal.q.a(listingCardEntity.getClass()));
        if (list == null) {
            list = EmptyList.f87280a;
        }
        if (list.size() != 1) {
            c(listingCardEntity, qVar, list.isEmpty() ? "unsupported_entity" : "mapping_failed");
            return;
        }
        try {
            r rVarB = ((s) CollectionsKt.o0(list)).b(listingCardEntity, qVar);
            if (rVarB == null) {
                c(listingCardEntity, qVar, "mapping_failed");
                return;
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var = rVarB.f31801a;
            arrayList.add(rVarB);
            try {
                this.f31773a.b((c2) h0Var.f69889a.getValue());
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
                arrayList.remove(arrayList.size() - 1);
                try {
                    h0Var.w.invoke();
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception unused2) {
                }
                c(listingCardEntity, qVar, "mapping_failed");
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception unused3) {
            c(listingCardEntity, qVar, "mapping_failed");
        }
    }

    public final void c(ListingCardEntity listingCardEntity, q qVar, String str) {
        Pair pair = new Pair("screen_name", "search-pl-suggestion");
        Pair pair2 = new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str);
        String canonicalName = listingCardEntity.getClass().getCanonicalName();
        if (StringsKt.T(canonicalName == null ? "" : canonicalName)) {
            canonicalName = null;
        }
        if (canonicalName == null) {
            canonicalName = listingCardEntity.getClass().getName();
        }
        try {
            this.b.a("compose_search_suggestion_occurrence_dropped", p0.g(pair, pair2, new Pair("entity_type", canonicalName), new Pair("source_position", Integer.valueOf(qVar.f31798d)), new Pair("adapter_position", Integer.valueOf(qVar.f31799e))));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }
}

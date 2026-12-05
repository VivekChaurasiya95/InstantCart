package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f31722a;
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f31723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.filters.i0 f31724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f31725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f31726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ListingCardEntity f31727g;

    public /* synthetic */ y(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.accounts.components.ui.header.m mVar, Function2 function2, in.swiggy.android.compose.search.result.filters.i0 i0Var, boolean z, d0 d0Var, ListingCardEntity listingCardEntity) {
        this.f31722a = ref$BooleanRef;
        this.b = mVar;
        this.f31723c = function2;
        this.f31724d = i0Var;
        this.f31725e = z;
        this.f31726f = d0Var;
        this.f31727g = listingCardEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objInvoke;
        MultiLevelFacetType multiLevelFacetType;
        Facet facet;
        in.swiggy.android.compose.search.result.filters.g0 g0Var = (in.swiggy.android.compose.search.result.filters.g0) obj;
        g0Var.getClass();
        if (this.f31722a.f87424a && ((Boolean) this.b.invoke()).booleanValue()) {
            Function2 function2 = this.f31723c;
            in.swiggy.android.compose.search.result.filters.i0 i0Var = this.f31724d;
            function2.invoke(i0Var, g0Var);
            if (this.f31725e) {
                in.swiggy.android.smart_filters.f fVar = this.f31726f.f31492m;
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) this.f31727g;
                in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) i0Var.f36747i.f87960a.getValue();
                fVar.f64441a.clear();
                for (Map.Entry entry : h0Var.f36727c.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    HashMap map = fVar.f64441a;
                    List<in.swiggy.android.compose.search.result.filters.a0> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    for (in.swiggy.android.compose.search.result.filters.a0 a0Var : list2) {
                        kotlin.sequences.u uVarL = kotlin.sequences.s.l(kotlin.sequences.s.j(CollectionsKt.L(bVar.a().d()), new in.swiggy.android.analytics.thirdparty.moengage.a(20)), new in.swiggy.android.analytics.thirdparty.moengage.a(21));
                        Iterator it = uVarL.f87531a.iterator();
                        do {
                            if (!it.hasNext()) {
                                objInvoke = null;
                                break;
                            }
                            objInvoke = uVarL.b.invoke(it.next());
                            facet = (Facet) objInvoke;
                            if (Intrinsics.e(facet.getId(), a0Var.f36666a)) {
                                break;
                            }
                        } while (!Intrinsics.e(facet.getValue(), a0Var.b));
                        Facet facet2 = (Facet) objInvoke;
                        if (facet2 == null) {
                            String str2 = a0Var.f36666a;
                            String str3 = a0Var.b;
                            String str4 = a0Var.f36667c;
                            String str5 = a0Var.f36668d;
                            String str6 = a0Var.f36669e;
                            boolean z = a0Var.f36671g;
                            int i2 = a0.f31430a[a0Var.f36672h.ordinal()];
                            if (i2 == 1) {
                                multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_FIXED;
                            } else {
                                if (i2 != 2) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_QUICK;
                            }
                            facet2 = new Facet(str2, str3, str4, str5, str6, true, z, multiLevelFacetType, a0Var.f36673i, a0Var.f36674j, a0Var.f36675k);
                        }
                        arrayList.add(facet2);
                        bVar = bVar;
                    }
                    map.put(str, new ArrayList(arrayList));
                    bVar = bVar;
                }
            }
        }
        return Unit.f87273a;
    }
}

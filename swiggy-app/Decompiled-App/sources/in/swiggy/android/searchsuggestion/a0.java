package in.swiggy.android.searchsuggestion;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64160a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.logging.error.a f64161c;

    public /* synthetic */ a0(g0 g0Var, in.swiggy.android.logging.error.a aVar, int i2) {
        this.f64160a = i2;
        this.b = g0Var;
        this.f64161c = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f64160a;
        in.swiggy.android.logging.error.a aVar = this.f64161c;
        switch (i2) {
            case 0:
                g0 g0Var = this.b;
                g0Var.U = false;
                in.swiggy.android.commons.utils.w.i("SearchSuggestionsViewModel", "", (Throwable) obj);
                in.swiggy.android.searchcommons.s.Z3(g0Var, kotlin.collections.z.c(g0Var.u4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), aVar)), 0, 0, null, 62);
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), WidgetVariant.VARIANT_SEARCH);
                map.put(kotlin.jvm.internal.q.a(LabelEntity.class), WidgetVariant.VARIANT_V2);
                boolean z = fVar instanceof in.swiggy.android.tejas.h;
                g0 g0Var2 = this.b;
                if (z) {
                    int i3 = 0;
                    for (Object obj2 : ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i()) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                        dagger.a aVar2 = g0Var2.I;
                        if (aVar2 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj3 = aVar2.get();
                        obj3.getClass();
                        BusinessLine businessLine = BusinessLine.Food;
                        Object objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj3, i3, listingCardEntity, arrayList, map, businessLine, null, null, 96);
                        if (objB == null) {
                            dagger.a aVar3 = g0Var2.J;
                            if (aVar3 == null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            HashMap map2 = map;
                            objB = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).a(i3, businessLine, listingCardEntity, null, map2, new c0(g0Var2, 6));
                            map = map2;
                        }
                        if (objB != null) {
                            arrayList.add(objB);
                        }
                        i3 = i4;
                    }
                    if (arrayList.isEmpty()) {
                        g0Var2.p.f(true);
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    arrayList.add(g0Var2.u4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), aVar));
                }
                g0Var2.z4(arrayList, null);
                return new in.swiggy.android.searchkit.h(arrayList, null, null, null);
        }
    }
}

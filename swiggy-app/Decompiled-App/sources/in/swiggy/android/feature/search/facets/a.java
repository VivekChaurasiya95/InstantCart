package in.swiggy.android.feature.search.facets;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50284a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f50284a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.viewmodels.j jVar;
        int i2 = this.f50284a;
        int i3 = -1;
        i3 = -1;
        f fVar = this.b;
        int i4 = 0;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ObservableBoolean observableBoolean = fVar.x;
                ObservableBoolean observableBoolean2 = fVar.C;
                observableBoolean.f(fVar.U.size() > 0);
                if (zBooleanValue) {
                    observableBoolean2.f(true);
                    observableBoolean2.b();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.viewmodels.j jVar2 = (in.swiggy.android.viewmodels.j) obj;
                jVar2.getClass();
                Facet facet = jVar2.f68497j;
                Iterator<T> it = fVar.U.iterator();
                int i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                    } else if (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof p)) {
                        i5++;
                    }
                }
                if (i5 < 0) {
                    return Unit.f87273a;
                }
                in.swiggy.android.smart_filters.j jVar3 = fVar.o;
                if (jVar3 != null) {
                    jVar3.f64472i = jVar2;
                }
                fVar.e2.f(new Pair(Integer.valueOf(i5), facet.getTitle()));
                in.swiggy.android.smart_filters.localsearch.c cVar = fVar.w;
                if (cVar != null) {
                    for (in.swiggy.android.mvvm.base.a aVar : cVar.f64488g) {
                        in.swiggy.android.viewmodels.j jVar4 = aVar instanceof in.swiggy.android.viewmodels.j ? (in.swiggy.android.viewmodels.j) aVar : null;
                        if (Intrinsics.e(jVar4 != null ? jVar4.getId() : null, jVar2.getId())) {
                            i3 = i4;
                        } else {
                            i4++;
                        }
                    }
                }
                in.swiggy.android.smart_filters.g gVar = fVar.q;
                if (gVar != null) {
                    gVar.i(i3, facet.getTitle());
                }
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.smart_filters.localsearch.c cVar2 = fVar.w;
                if (cVar2 != null) {
                    cVar2.U3(str);
                }
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.dls.filterchip.inline.p) obj).getClass();
                ObservableArrayList observableArrayList = fVar.U;
                if (fVar.f2 >= 0 && !fVar.u.isEmpty()) {
                    Iterator<T> it2 = observableArrayList.iterator();
                    int i6 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i6 = -1;
                        } else if (!(((in.swiggy.android.mvvm.base.a) it2.next()) instanceof p)) {
                            i6++;
                        }
                    }
                    if (i6 >= 0) {
                        fVar.F = false;
                        in.swiggy.android.smart_filters.j jVar5 = fVar.o;
                        fVar.D = (jVar5 == null || (jVar = jVar5.f64472i) == null) ? null : jVar.getId();
                        int i7 = fVar.f2;
                        in.swiggy.android.smart_filters.j jVar6 = fVar.o;
                        in.swiggy.android.viewmodels.j jVar7 = jVar6 != null ? jVar6.f64472i : null;
                        observableArrayList.set(i7, jVar7 != null ? jVar7 : null);
                        fVar.f2 = -1;
                        com.bumptech.glide.f.n(500L, new d(fVar, 6));
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) obj;
                bVar.getClass();
                f fVar2 = this.b;
                ArrayList arrayList = fVar2.u;
                List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar.a().d();
                if (listD != null) {
                    for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar : listD) {
                        if (eVar.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                            int i8 = 0;
                            for (Object obj2 : eVar.e()) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    a0.p();
                                    throw null;
                                }
                                in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj2;
                                in.swiggy.android.viewmodels.j jVarM0 = fVar2.M0(eVar, dVar, arrayList.size() + i8 + 1, null, bVar.a().o(), new in.swiggy.android.feature.collection.compose.b(9, fVar2, eVar, dVar.a()));
                                if (arrayList != null && arrayList.isEmpty()) {
                                    arrayList.add(jVarM0);
                                }
                                Iterator it3 = arrayList.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        arrayList.add(jVarM0);
                                    }
                                    break;
                                } while (!((in.swiggy.android.viewmodels.j) it3.next()).getId().equals(jVarM0.getId()));
                                break;
                                i8 = i9;
                            }
                        }
                    }
                }
                in.swiggy.android.smart_filters.localsearch.c cVar3 = fVar2.w;
                if (cVar3 != null) {
                    arrayList.getClass();
                    in.swiggy.android.smart_filters.localsearch.b bVar2 = cVar3.f64485d;
                    if (bVar2 != null) {
                        ArrayList arrayList2 = bVar2.f64484e;
                        in.swiggy.localsearch.text.d dVar2 = bVar2.f64483d;
                        if (dVar2 != null) {
                            dVar2.b();
                        }
                        bVar2.f64483d = null;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                    }
                    cVar3.U3(cVar3.f64491j);
                }
                return Unit.f87273a;
        }
    }
}

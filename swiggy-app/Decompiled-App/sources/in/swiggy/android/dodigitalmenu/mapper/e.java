package in.swiggy.android.dodigitalmenu.mapper;

import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.CategoryType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dodigitalmenu.model.g;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.menu.category.h;
import in.swiggy.android.menu.category.k;
import in.swiggy.android.menu.category.m;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f45948a;
    public final in.swiggy.android.listingkit.widgets.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f45949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.menucommons.intefaces.c f45950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f45951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f45952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f45953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f45954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f45955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f45956j;

    public e(l lVar, in.swiggy.android.listingkit.widgets.c cVar, h1 h1Var, in.swiggy.android.menucommons.intefaces.c cVar2, BusinessLine businessLine, c cVar3, dagger.b bVar) {
        lVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        cVar2.getClass();
        businessLine.getClass();
        cVar3.getClass();
        bVar.getClass();
        this.f45948a = lVar;
        this.b = cVar;
        this.f45949c = h1Var;
        this.f45950d = cVar2;
        this.f45951e = businessLine;
        this.f45952f = cVar3;
        this.f45953g = bVar;
        this.f45955i = new ObservableField();
        this.f45956j = new ObservableField();
    }

    public static g a(List list, List list2, CategoryParentTypeMapperEntity categoryParentTypeMapperEntity) {
        Object next;
        in.swiggy.android.dodigitalmenu.model.f eVar;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar;
        String strD;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        ScrollAnchorData scrollAnchorDataB;
        List<ParentType> parentTypes = categoryParentTypeMapperEntity.getData().getParentTypes();
        ArrayList arrayList = new ArrayList(b0.q(parentTypes, 10));
        Iterator<T> it = parentTypes.iterator();
        while (it.hasNext()) {
            arrayList.add(((ParentType) it.next()).getId());
        }
        List list3 = list;
        int iA = o0.a(b0.q(list3, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it2 = list3.iterator();
        while (true) {
            String scrollAnchorId = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next2).c().e();
            if (aVarE != null && (scrollAnchorDataB = aVarE.b()) != null) {
                scrollAnchorId = scrollAnchorDataB.getScrollAnchorId();
            }
            if (scrollAnchorId == null) {
                scrollAnchorId = "";
            }
            linkedHashMap.put(scrollAnchorId, next2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) it3.next();
            in.swiggy.android.tejas.feature.menu.header.model.d dVarG = aVar2.b().g();
            if (dVarG == null || (cVarA = dVarG.a()) == null || (strD = cVarA.d()) == null || strD.length() <= 0) {
                strD = null;
            }
            Pair pair = strD != null ? new Pair(strD, aVar2) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        Map mapN = p0.n(arrayList2);
        List<ParentType> parentTypes2 = categoryParentTypeMapperEntity.getData().getParentTypes();
        int iA2 = o0.a(b0.q(parentTypes2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (ParentType parentType : parentTypes2) {
            List<CategoryItem> categories = parentType.getCategories();
            ArrayList arrayList3 = new ArrayList();
            for (CategoryItem categoryItem : categories) {
                if (categoryItem.getSubCategories().isEmpty() || (aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) mapN.get(categoryItem.getId())) == null) {
                    in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) linkedHashMap.get(categoryItem.getId());
                    if (dVar != null) {
                        eVar = new in.swiggy.android.dodigitalmenu.model.d(dVar);
                    } else {
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar3 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) mapN.get(categoryItem.getId());
                        eVar = aVar3 != null ? new in.swiggy.android.dodigitalmenu.model.e(aVar3) : null;
                    }
                } else {
                    eVar = new in.swiggy.android.dodigitalmenu.model.e(aVar);
                }
                if (eVar != null) {
                    arrayList3.add(eVar);
                }
            }
            String id = parentType.getId();
            Iterator it4 = arrayList3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                in.swiggy.android.dodigitalmenu.model.f fVar = (in.swiggy.android.dodigitalmenu.model.f) next;
                if ((fVar instanceof in.swiggy.android.dodigitalmenu.model.d) && Intrinsics.e(((in.swiggy.android.dodigitalmenu.model.d) fVar).f45975a.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE)) {
                    break;
                }
            }
            in.swiggy.android.dodigitalmenu.model.f fVar2 = (in.swiggy.android.dodigitalmenu.model.f) next;
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 = fVar2 != null ? ((in.swiggy.android.dodigitalmenu.model.d) fVar2).f45975a : null;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                in.swiggy.android.dodigitalmenu.model.f fVar3 = (in.swiggy.android.dodigitalmenu.model.f) obj;
                if (fVar3 instanceof in.swiggy.android.dodigitalmenu.model.d) {
                    if (!Intrinsics.e(((in.swiggy.android.dodigitalmenu.model.d) fVar3).f45975a.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE)) {
                    }
                } else if (!(fVar3 instanceof in.swiggy.android.dodigitalmenu.model.e)) {
                    p.j();
                    return null;
                }
                arrayList4.add(obj);
            }
            linkedHashMap2.put(id, new in.swiggy.android.dodigitalmenu.model.c(dVar2, arrayList4));
        }
        return new g(arrayList, linkedHashMap2);
    }

    public static void e(ArrayList arrayList, int i2, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, String str) {
        Iterator it = CollectionsKt.P(arrayList, i2).iterator();
        while (it.hasNext()) {
            String itemId = ((c0) it.next()).getItemId();
            linkedHashSet.add(itemId);
            linkedHashMap.putIfAbsent(itemId, str);
        }
    }

    public final in.swiggy.android.dodigitalmenu.model.b b(in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        map.put(q.a(FilterUiType.class), WidgetVariant.VARIANT_NEW_FILTERS);
        d(dVar, 0, arrayList, linkedHashMap, map);
        return new in.swiggy.android.dodigitalmenu.model.b(EmptyList.f87280a, arrayList, linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b A[PHI: r5
  0x009b: PHI (r5v13 in.swiggy.android.tejas.feature.menu.itemcategory.models.a) = 
  (r5v12 in.swiggy.android.tejas.feature.menu.itemcategory.models.a)
  (r5v18 in.swiggy.android.tejas.feature.menu.itemcategory.models.a)
 binds: [B:18:0x004a, B:31:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c(in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar, int i2, ArrayList arrayList, LinkedHashMap linkedHashMap, com.google.net.cronet.okhttptransport.b bVar, HashMap map) {
        String strD;
        String str;
        GridLayout layout;
        GridLayout layout2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        String strJ;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        this.f45949c.b(aVar);
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = aVar.b().g();
        in.swiggy.android.dish.dishviewmodels.f fVar = null;
        if (dVarG == null || (cVarA2 = dVarG.a()) == null || (strD = cVarA2.d()) == null || strD.length() <= 0) {
            strD = null;
        }
        if (strD != null) {
            linkedHashMap.put(strD, Integer.valueOf(arrayList.size()));
        }
        BusinessLine businessLine = BusinessLine.DigitalMenu;
        BusinessLine businessLine2 = this.f45951e;
        if (businessLine2 == businessLine) {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = aVar.b().e();
            if (aVarE != null) {
                fVar = new in.swiggy.android.dish.dishviewmodels.f(aVarE);
                this.f45953g.injectMembers(fVar);
            } else {
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = aVar.b().g();
                aVarE = (dVarG2 == null || (cVarA = dVarG2.a()) == null || (strJ = cVarA.j()) == null || strJ.length() == 0) ? null : new in.swiggy.android.tejas.feature.menu.itemcategory.models.a(null, null, cVarA.j(), null, new ScrollAnchorData(cVarA.d(), null, false, null, null, 30, null), cVarA.f(), null);
                if (aVarE != null) {
                    fVar = new in.swiggy.android.dish.dishviewmodels.f(aVarE);
                    this.f45953g.injectMembers(fVar);
                }
            }
        }
        if (fVar != null) {
            arrayList.add(fVar);
        }
        Object objB = in.swiggy.android.viewmodelfactoryutils.e.b(this.f45948a, i2, aVar, new ArrayList(), map, this.f45951e, null, null, 96);
        if (objB == null) {
            objB = in.swiggy.android.listingkit.widgets.c.b(this.b, i2, aVar, null, null, null, null, 60);
        }
        if (!(objB instanceof k)) {
            if (objB != null) {
                arrayList.add(objB);
                return;
            }
            return;
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : ((k) objB).a()) {
            boolean z = aVar2 instanceof h;
            in.swiggy.android.menucommons.intefaces.c cVar = this.f45950d;
            if (z) {
                BusinessLine businessLine3 = BusinessLine.DigitalMenu;
                if (businessLine2 != businessLine3) {
                    h hVar = (h) aVar2;
                    ArrayList arrayList2 = hVar.f55691f;
                    CategoryStyle categoryStyle = hVar.f55696k;
                    int columns = (categoryStyle == null || (layout = categoryStyle.getLayout()) == null) ? 1 : layout.getColumns();
                    if (categoryStyle != null && columns > 1) {
                        String str2 = this.f45954h;
                        str = str2 != null ? str2 : "";
                        in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a aVar3 = (in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) cVar;
                        aVar3.getClass();
                        businessLine3.getClass();
                        in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a.d(aVar3, hVar, str, businessLine3, 20);
                    }
                    arrayList.add(aVar2);
                    if (!arrayList2.isEmpty()) {
                        arrayList.addAll(arrayList2);
                    }
                }
            } else if (aVar2 instanceof m) {
                m mVar = (m) aVar2;
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = mVar.f55713e;
                ArrayList arrayList3 = mVar.f55714f;
                CategoryStyle categoryStyleC = eVar.b().c();
                int columns2 = (categoryStyleC == null || (layout2 = categoryStyleC.getLayout()) == null) ? 1 : layout2.getColumns();
                if (eVar.b().c() != null && columns2 > 1) {
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    m mVar2 = (m) aVar2;
                    String str3 = this.f45954h;
                    str = str3 != null ? str3 : "";
                    in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a aVar4 = (in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) cVar;
                    aVar4.getClass();
                    businessLine2.getClass();
                    aVar4.e(mVar2, str, businessLine2);
                    if (arrayList3.isEmpty()) {
                        arrayList3.addAll(arrayList4);
                    }
                }
                int size = arrayList.size();
                String strC = mVar.f55712d.c();
                if (strC != null && strC.length() != 0) {
                    if (strD != null && strD.length() != 0) {
                        ((LinkedHashMap) bVar.f23455a).put(strC, strD);
                    }
                    ((LinkedHashMap) bVar.b).put(strC, Integer.valueOf(size));
                }
                arrayList.add(aVar2);
                if (mVar.r.b && !arrayList3.isEmpty()) {
                    arrayList.addAll(arrayList3);
                }
            } else {
                arrayList.add(aVar2);
            }
        }
    }

    public final void d(in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar, int i2, ArrayList arrayList, LinkedHashMap linkedHashMap, HashMap map) {
        GridLayout layout;
        ScrollAnchorData scrollAnchorDataB;
        this.f45949c.b(dVar);
        Object objB = in.swiggy.android.viewmodelfactoryutils.e.b(this.f45948a, i2, dVar, new ArrayList(), map, this.f45951e, null, null, 96);
        if (objB == null) {
            objB = in.swiggy.android.listingkit.widgets.c.b(this.b, i2, dVar, null, null, null, null, 60);
        }
        if (objB != null) {
            if (!(objB instanceof k)) {
                arrayList.add(objB);
                return;
            }
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = dVar.c().e();
            String scrollAnchorId = (aVarE == null || (scrollAnchorDataB = aVarE.b()) == null) ? null : scrollAnchorDataB.getScrollAnchorId();
            if (scrollAnchorId != null) {
                linkedHashMap.put(scrollAnchorId, Integer.valueOf(arrayList.size()));
            }
            for (in.swiggy.android.mvvm.base.a aVar : ((k) objB).a()) {
                if (aVar instanceof h) {
                    h hVar = (h) aVar;
                    ArrayList arrayList2 = hVar.f55691f;
                    CategoryStyle categoryStyle = hVar.f55696k;
                    int columns = (categoryStyle == null || (layout = categoryStyle.getLayout()) == null) ? 1 : layout.getColumns();
                    if (categoryStyle != null && columns > 1) {
                        String str = this.f45954h;
                        if (str == null) {
                            str = "";
                        }
                        BusinessLine businessLine = BusinessLine.DigitalMenu;
                        in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a aVar2 = (in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) this.f45950d;
                        aVar2.getClass();
                        businessLine.getClass();
                        in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a.d(aVar2, hVar, str, businessLine, 20);
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList.addAll(arrayList2);
                    }
                } else {
                    arrayList.add(aVar);
                }
            }
        }
    }
}

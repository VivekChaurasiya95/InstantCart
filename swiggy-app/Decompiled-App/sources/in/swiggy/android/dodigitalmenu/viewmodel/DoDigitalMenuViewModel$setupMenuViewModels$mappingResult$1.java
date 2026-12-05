package in.swiggy.android.dodigitalmenu.viewmodel;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1", f = "DoDigitalMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/dodigitalmenu/mapper/d;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/dodigitalmenu/mapper/d;"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.dodigitalmenu.mapper.d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f46371a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f46372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CategoryParentTypeMapperEntity f46373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1(e0 e0Var, List list, List list2, CategoryParentTypeMapperEntity categoryParentTypeMapperEntity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46371a = e0Var;
        this.b = list;
        this.f46372c = list2;
        this.f46373d = categoryParentTypeMapperEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1(this.f46371a, this.b, this.f46372c, this.f46373d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.dodigitalmenu.mapper.e eVar;
        ArrayList arrayList;
        com.google.net.cronet.okhttptransport.b bVar;
        String str;
        in.swiggy.android.dodigitalmenu.mapper.e eVar2;
        com.google.net.cronet.okhttptransport.b bVar2;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        LinkedHashMap linkedHashMap2;
        MastheadV2Item mastheadV2ItemE;
        ArrayList mediaCardList;
        MastheadV2Item mastheadV2ItemE2;
        ArrayList mediaCardList2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        e0 e0Var = this.f46371a;
        List<in.swiggy.android.tejas.feature.menu.itemcategory.models.d> list = this.b;
        List<in.swiggy.android.tejas.feature.menu.nestedCategory.model.a> list2 = this.f46372c;
        for (in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar : list) {
            e0Var.c5(dVar.b());
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = dVar.c().e();
            e0Var.c5(aVarE != null ? aVarE.a() : null);
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE2 = dVar.c().e();
            if (aVarE2 != null && (mastheadV2ItemE2 = aVarE2.e()) != null && (mediaCardList2 = mastheadV2ItemE2.getMediaCardList()) != null) {
                Iterator it2 = mediaCardList2.iterator();
                while (it2.hasNext()) {
                    e0Var.c5(((in.swiggy.android.tejas.feature.menu.itemcategory.models.b) it2.next()).a());
                }
            }
            Iterator it3 = dVar.c().h().iterator();
            while (it3.hasNext()) {
                e0Var.c5(((ListingCardEntity) it3.next()).getAnalyticsData());
            }
        }
        for (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar : list2) {
            e0Var.c5(aVar.getAnalyticsData());
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE3 = aVar.b().e();
            e0Var.c5(aVarE3 != null ? aVarE3.a() : null);
            in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE4 = aVar.b().e();
            if (aVarE4 != null && (mastheadV2ItemE = aVarE4.e()) != null && (mediaCardList = mastheadV2ItemE.getMediaCardList()) != null) {
                Iterator it4 = mediaCardList.iterator();
                while (it4.hasNext()) {
                    e0Var.c5(((in.swiggy.android.tejas.feature.menu.itemcategory.models.b) it4.next()).a());
                }
            }
            in.swiggy.android.tejas.feature.menu.header.model.d dVarG = aVar.b().g();
            e0Var.c5(dVarG != null ? dVarG.getAnalyticsData() : null);
            for (ListingCardEntity listingCardEntity : aVar.b().h()) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar3 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity;
                    e0Var.c5(eVar3.getAnalyticsData());
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE = eVar3.b().e();
                    e0Var.c5(cVarE != null ? cVarE.getAnalyticsData() : null);
                    Iterator it5 = eVar3.b().f().iterator();
                    while (it5.hasNext()) {
                        e0Var.c5(((ListingCardEntity) it5.next()).getAnalyticsData());
                    }
                } else {
                    e0Var.c5(listingCardEntity.getAnalyticsData());
                }
            }
        }
        in.swiggy.android.dodigitalmenu.mapper.e eVar4 = this.f46371a.f46401k;
        List list3 = this.b;
        List list4 = this.f46372c;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.f46373d;
        eVar4.getClass();
        list3.getClass();
        list4.getClass();
        categoryParentTypeMapperEntity.getClass();
        in.swiggy.android.dodigitalmenu.model.g gVarA = in.swiggy.android.dodigitalmenu.mapper.e.a(list3, list4, categoryParentTypeMapperEntity);
        List<ParentType> parentTypes = categoryParentTypeMapperEntity.getData().getParentTypes();
        int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(parentTypes, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
        for (ParentType parentType : parentTypes) {
            String id = parentType.getId();
            String info = parentType.getParentName().getInfo();
            if (StringsKt.T(info)) {
                info = parentType.getId();
            }
            linkedHashMap3.put(id, info);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        HashMap map = new HashMap();
        map.put(kotlin.jvm.internal.q.a(FilterUiType.class), WidgetVariant.VARIANT_NEW_FILTERS);
        for (String str2 : gVarA.b) {
            in.swiggy.android.dodigitalmenu.model.c cVar = (in.swiggy.android.dodigitalmenu.model.c) gVarA.f45977a.get(str2);
            if (cVar != null) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                com.google.net.cronet.okhttptransport.b bVar3 = new com.google.net.cronet.okhttptransport.b(18);
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 = cVar.f45967a;
                if (dVar2 != null) {
                    eVar4.f45949c.b(dVar2);
                    com.google.net.cronet.okhttptransport.b bVar4 = bVar3;
                    Object objB = in.swiggy.android.viewmodelfactoryutils.e.b(eVar4.f45948a, 0, dVar2, new ArrayList(), map, eVar4.f45951e, null, null, 96);
                    if (objB == null) {
                        objB = in.swiggy.android.listingkit.widgets.c.b(eVar4.b, 0, dVar2, null, null, null, null, 60);
                    }
                    if (objB instanceof in.swiggy.android.menu.category.b) {
                        ((in.swiggy.android.menu.category.b) objB).init();
                        arrayList5.add(objB);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        ArrayList<in.swiggy.android.mvvm.base.a> arrayListB = ((in.swiggy.android.menu.category.b) it6.next()).b();
                        com.google.net.cronet.okhttptransport.b bVar5 = bVar4;
                        ArrayList arrayList8 = new ArrayList();
                        for (in.swiggy.android.mvvm.base.a aVar2 : arrayListB) {
                            in.swiggy.android.dodigitalmenu.mapper.e eVar5 = eVar4;
                            ArrayList arrayList9 = arrayList5;
                            String str3 = aVar2 instanceof in.swiggy.android.dish.dishviewmodels.d ? ((in.swiggy.android.dish.dishviewmodels.d) aVar2).L.getData().getMenuItem().mName : aVar2 instanceof in.swiggy.android.dish.dishviewmodels.c0 ? ((in.swiggy.android.dish.dishviewmodels.c0) aVar2).L.getData().getMenuItem().mName : null;
                            if (str3 != null) {
                                arrayList8.add(str3);
                            }
                            arrayList5 = arrayList9;
                            eVar4 = eVar5;
                        }
                        kotlin.collections.f0.u(arrayList8, arrayList7);
                        bVar4 = bVar5;
                    }
                    bVar = bVar4;
                    eVar = eVar4;
                    arrayList = arrayList5;
                    arrayList4.addAll(arrayList7);
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        ArrayList<in.swiggy.android.mvvm.base.a> arrayListB2 = ((in.swiggy.android.menu.category.b) it7.next()).b();
                        ArrayList arrayList11 = new ArrayList();
                        for (in.swiggy.android.mvvm.base.a aVar3 : arrayListB2) {
                            Iterator it8 = it7;
                            String str4 = aVar3 instanceof in.swiggy.android.dish.dishviewmodels.d ? ((in.swiggy.android.dish.dishviewmodels.d) aVar3).L.getData().getMenuItem().mId : aVar3 instanceof in.swiggy.android.dish.dishviewmodels.c0 ? ((in.swiggy.android.dish.dishviewmodels.c0) aVar3).L.getData().getMenuItem().mId : null;
                            if (str4 != null) {
                                arrayList11.add(str4);
                            }
                            it7 = it8;
                        }
                        kotlin.collections.f0.u(arrayList11, arrayList10);
                    }
                    linkedHashSet.addAll(arrayList10);
                } else {
                    eVar = eVar4;
                    arrayList = arrayList5;
                    bVar = bVar3;
                }
                Iterator it9 = cVar.b.iterator();
                int i2 = 0;
                while (it9.hasNext()) {
                    Object next = it9.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodigitalmenu.model.f fVar = (in.swiggy.android.dodigitalmenu.model.f) next;
                    if (fVar instanceof in.swiggy.android.dodigitalmenu.model.d) {
                        in.swiggy.android.dodigitalmenu.model.d dVar3 = (in.swiggy.android.dodigitalmenu.model.d) fVar;
                        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar4 = dVar3.f45975a;
                        ArrayList arrayList12 = arrayList6;
                        in.swiggy.android.dodigitalmenu.mapper.e eVar6 = eVar;
                        eVar6.d(dVar4, i2, arrayList12, linkedHashMap6, map);
                        in.swiggy.android.dodigitalmenu.mapper.e eVar7 = eVar6;
                        int size = arrayList3.size();
                        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(eVar7.f45948a, 0, dVar3.f45975a, new ArrayList(), null, eVar7.f45951e, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        if (aVarB instanceof in.swiggy.android.menu.category.k) {
                            Iterator it10 = ((in.swiggy.android.menu.category.k) aVarB).a().iterator();
                            while (it10.hasNext()) {
                                in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) it10.next();
                                if (aVar4 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                    arrayList3.add(aVar4);
                                } else if (aVar4 instanceof in.swiggy.android.menu.category.h) {
                                    for (in.swiggy.android.mvvm.base.a aVar5 : ((in.swiggy.android.menu.category.h) aVar4).f55691f) {
                                        Iterator it11 = it10;
                                        if (aVar5 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                            in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar5;
                                            c0Var.e2.f(false);
                                            c0Var.r4();
                                            arrayList3.add(aVar5);
                                        }
                                        it10 = it11;
                                        eVar7 = eVar7;
                                    }
                                }
                                it10 = it10;
                                eVar7 = eVar7;
                            }
                        }
                        in.swiggy.android.dodigitalmenu.mapper.e eVar8 = eVar7;
                        String str5 = (String) linkedHashMap3.get(str2);
                        if (str5 == null) {
                            str5 = str2;
                        }
                        in.swiggy.android.dodigitalmenu.mapper.e.e(arrayList3, size, linkedHashSet, linkedHashMap5, str5);
                        str = str2;
                        bVar2 = bVar;
                        eVar2 = eVar8;
                        arrayList2 = arrayList12;
                        linkedHashMap = linkedHashMap6;
                    } else {
                        ArrayList arrayList13 = arrayList6;
                        in.swiggy.android.dodigitalmenu.mapper.e eVar9 = eVar;
                        if (!(fVar instanceof in.swiggy.android.dodigitalmenu.model.e)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        in.swiggy.android.dodigitalmenu.model.e eVar10 = (in.swiggy.android.dodigitalmenu.model.e) fVar;
                        str = str2;
                        eVar2 = eVar9;
                        HashMap map2 = map;
                        com.google.net.cronet.okhttptransport.b bVar6 = bVar;
                        eVar2.c(eVar10.f45976a, i2, arrayList13, linkedHashMap6, bVar6, map2);
                        bVar2 = bVar6;
                        map = map2;
                        int size2 = arrayList3.size();
                        arrayList2 = arrayList13;
                        in.swiggy.android.mvvm.base.a aVarB2 = in.swiggy.android.viewmodelfactoryutils.e.b(eVar2.f45948a, 0, eVar10.f45976a, new ArrayList(), null, eVar2.f45951e, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        if (aVarB2 instanceof in.swiggy.android.menu.category.k) {
                            Iterator it12 = ((in.swiggy.android.menu.category.k) aVarB2).a().iterator();
                            while (it12.hasNext()) {
                                in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) it12.next();
                                if (aVar6 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                    arrayList3.add(aVar6);
                                } else {
                                    if (aVar6 instanceof in.swiggy.android.menu.category.m) {
                                        ArrayList arrayList14 = ((in.swiggy.android.menu.category.m) aVar6).f55714f;
                                        ArrayList arrayList15 = new ArrayList();
                                        for (Object obj2 : arrayList14) {
                                            Iterator it13 = it12;
                                            LinkedHashMap linkedHashMap7 = linkedHashMap6;
                                            if (obj2 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                                arrayList15.add(obj2);
                                            }
                                            it12 = it13;
                                            linkedHashMap6 = linkedHashMap7;
                                        }
                                        it = it12;
                                        linkedHashMap2 = linkedHashMap6;
                                        Iterator it14 = arrayList15.iterator();
                                        while (it14.hasNext()) {
                                            arrayList3.add((in.swiggy.android.dish.dishviewmodels.c0) it14.next());
                                        }
                                    }
                                    it12 = it;
                                    linkedHashMap6 = linkedHashMap2;
                                }
                                it = it12;
                                linkedHashMap2 = linkedHashMap6;
                                it12 = it;
                                linkedHashMap6 = linkedHashMap2;
                            }
                        }
                        linkedHashMap = linkedHashMap6;
                        String str6 = (String) linkedHashMap3.get(str);
                        if (str6 == null) {
                            str6 = str;
                        }
                        in.swiggy.android.dodigitalmenu.mapper.e.e(arrayList3, size2, linkedHashSet, linkedHashMap5, str6);
                    }
                    str2 = str;
                    i2 = i3;
                    arrayList6 = arrayList2;
                    it9 = it9;
                    linkedHashMap6 = linkedHashMap;
                    eVar = eVar2;
                    bVar = bVar2;
                }
                com.google.net.cronet.okhttptransport.b bVar7 = bVar;
                eVar4 = eVar;
                linkedHashMap4.put(str2, new in.swiggy.android.dodigitalmenu.model.b(arrayList, arrayList6, linkedHashMap6, (LinkedHashMap) bVar7.f23455a, (LinkedHashMap) bVar7.b));
            }
        }
        in.swiggy.android.dodigitalmenu.mapper.c cVar2 = eVar4.f45952f;
        List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList4));
        cVar2.getClass();
        listE0.getClass();
        cVar2.b = listE0;
        in.swiggy.android.dodigitalmenu.mapper.c cVar3 = eVar4.f45952f;
        cVar3.getClass();
        cVar3.f45944c = linkedHashSet;
        in.swiggy.android.dodigitalmenu.mapper.c cVar4 = eVar4.f45952f;
        cVar4.getClass();
        cVar4.f45945d = linkedHashMap5;
        in.swiggy.android.dodigitalmenu.mapper.c cVar5 = eVar4.f45952f;
        HashSet hashSet = new HashSet();
        ArrayList arrayList16 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (hashSet.add(((in.swiggy.android.dish.dishviewmodels.c0) obj3).getItemId())) {
                arrayList16.add(obj3);
            }
        }
        cVar5.getClass();
        cVar5.f45943a = arrayList16;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList17 = new ArrayList();
        for (Object obj4 : arrayList3) {
            if (hashSet2.add(((in.swiggy.android.dish.dishviewmodels.c0) obj4).getItemId())) {
                arrayList17.add(obj4);
            }
        }
        return new in.swiggy.android.dodigitalmenu.mapper.d(gVarA, linkedHashMap4, arrayList17);
    }
}

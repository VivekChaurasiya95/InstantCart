package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.im.configs.i;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$loadShoppingList$2", f = "ShoppingListV2FragmentViewModel.kt", l = {346}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/data/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/data/a;"}, k = 3, mv = {2, 2, 0})
final class ShoppingListV2FragmentViewModel$loadShoppingList$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53106a;
    public final /* synthetic */ ShoppingListV2FragmentViewModel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f53108d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2FragmentViewModel$loadShoppingList$2(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, String str, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = shoppingListV2FragmentViewModel;
        this.f53107c = str;
        this.f53108d = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListV2FragmentViewModel$loadShoppingList$2(this.b, this.f53107c, this.f53108d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2FragmentViewModel$loadShoppingList$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0147  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String title;
        in.swiggy.android.tejas.im.actionMenu.a aVar;
        i iVar;
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.b;
        Lazy lazy = shoppingListV2FragmentViewModel.B;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53106a;
        String str = this.f53107c;
        if (i2 == 0) {
            l.b(obj);
            dagger.a aVar2 = shoppingListV2FragmentViewModel.q;
            if (aVar2 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            String strF = ((k) obj2).f(StoreType.PRIMARY);
            dagger.a aVar3 = shoppingListV2FragmentViewModel.q;
            if (aVar3 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF2 = ((k) aVar3.get()).f(StoreType.SECONDARY);
            dagger.a aVar4 = shoppingListV2FragmentViewModel.q;
            if (aVar4 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strC = ((k) aVar4.get()).c();
            String str2 = strC == null ? "" : strC;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("user_list.id", str));
            String str3 = (String) lazy.getF87262a();
            if (str3 != null) {
            }
            dagger.a aVar5 = shoppingListV2FragmentViewModel.n;
            if (aVar5 == null) {
                Intrinsics.l("getShoppingListUseCase");
                throw null;
            }
            in.swiggy.android.instamart.usecase.b bVar = (in.swiggy.android.instamart.usecase.b) aVar5.get();
            dagger.a aVar6 = shoppingListV2FragmentViewModel.f53100h;
            if (aVar6 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar6.get())).f85010f.getValue()).f84864a.f85061a;
            dagger.a aVar7 = shoppingListV2FragmentViewModel.f53100h;
            if (aVar7 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.android.instamart.models.f fVar = new in.swiggy.android.instamart.models.f("user_list", d2, ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar7.get())).f85010f.getValue()).f84864a.b, null, strF, strF2, shoppingListV2FragmentViewModel.j(), linkedHashMapI, false, str2, 3400);
            this.f53106a = 1;
            objA = bVar.a(fVar, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objA = obj;
        }
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objA;
        if (fVar2 instanceof g) {
            g gVar = (g) fVar2;
            return new in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a(null, z.c(((in.swiggy.android.viewmodelfactoryutils.error.j) shoppingListV2FragmentViewModel.P.getF87262a()).d(gVar.a(), new in.swiggy.android.logging.error.a(shoppingListV2FragmentViewModel.j(), "mReferrer", null), gVar.c())), EmptyList.f87280a);
        }
        if (!(fVar2 instanceof h)) {
            p.j();
            return null;
        }
        h hVar = (h) fVar2;
        List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        if (listF != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listF) {
                if (obj3 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a) {
                    arrayList.add(obj3);
                }
            }
            in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar8 = (in.swiggy.android.tejas.feature.listing.splitcard.model.a) CollectionsKt.firstOrNull(arrayList);
            if (aVar8 == null) {
                title = null;
            } else {
                title = aVar8.getTitle();
            }
        } else {
            title = null;
        }
        List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : listI) {
            if (obj4 instanceof in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            List listA = ((in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) it.next()).a().a();
            ArrayList arrayList4 = new ArrayList(b0.q(listA, 10));
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((in.swiggy.android.tejas.feature.listing.searchbarhint.model.a) it2.next()).a());
            }
            f0.u(arrayList4, arrayList3);
        }
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        if (((y) shoppingListV2FragmentViewModel.R3().get()).G() == null) {
            List listF2 = lVar.f();
            if (listF2 != null) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : listF2) {
                    if (obj5 instanceof i) {
                        arrayList5.add(obj5);
                    }
                }
                iVar = (i) CollectionsKt.firstOrNull(arrayList5);
            } else {
                iVar = null;
            }
            dagger.a aVar9 = shoppingListV2FragmentViewModel.f53105m;
            if (aVar9 == null) {
                Intrinsics.l("instamartPageUseCase");
                throw null;
            }
            in.swiggy.android.imCart.utils.b bVar2 = (in.swiggy.android.imCart.utils.b) aVar9.get();
            dagger.a aVar10 = shoppingListV2FragmentViewModel.f53100h;
            if (aVar10 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            bVar2.b(iVar, (j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar10.get())).f85010f.getValue(), shoppingListV2FragmentViewModel.j());
            dagger.a aVar11 = shoppingListV2FragmentViewModel.f53105m;
            if (aVar11 == null) {
                Intrinsics.l("instamartPageUseCase");
                throw null;
            }
            ((in.swiggy.android.imCart.utils.b) aVar11.get()).c(iVar != null ? iVar.j() : null);
        }
        in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        ObservableField observableField = shoppingListV2FragmentViewModel.K;
        List listF3 = lVar2.f();
        if (listF3 != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj6 : listF3) {
                if (obj6 instanceof in.swiggy.android.tejas.im.actionMenu.a) {
                    arrayList6.add(obj6);
                }
            }
            aVar = (in.swiggy.android.tejas.im.actionMenu.a) CollectionsKt.firstOrNull(arrayList6);
        } else {
            aVar = null;
        }
        if (aVar != null && aVar.b().size() == 1) {
            HashMap mapE = p0.e(new Pair("listId", String.valueOf(shoppingListV2FragmentViewModel.C)), new Pair("bl", "IM"));
            String str4 = (String) lazy.getF87262a();
            String str5 = Intrinsics.e(str4, "ENTITY_LIST_TYPE_DS_POWERED") ? "dsp_powered" : Intrinsics.e(str4, "ENTITY_LIST_TYPE_PAST_ORDER") ? "previous_order" : null;
            if (str5 != null) {
            }
            ((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).a(((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).s(shoppingListV2FragmentViewModel.j(), "impression-save-list-cta", "-", 9999, "-", mapE));
            observableField.f(CollectionsKt.firstOrNull(aVar.b()));
        } else {
            observableField.f(null);
        }
        HashMap mapE2 = p0.e(new Pair("listId", str), new Pair("listName", title != null ? title : ""));
        ArrayList arrayList7 = this.f53108d;
        if (arrayList7 == null) {
            arrayList7 = new ArrayList();
        }
        arrayList7.add(mapE2);
        List listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList8 = new ArrayList();
        int i3 = 0;
        for (Object obj7 : listI2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj7;
            dagger.a aVar12 = shoppingListV2FragmentViewModel.o;
            if (aVar12 == null) {
                Intrinsics.l("factory");
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.imshoppinglist.shoppingListV2.factories.c) aVar12.get()).c(i3, listingCardEntity, EmptyList.f87280a, null, BusinessLine.Instamart, new c(arrayList7, 13), null);
            if (aVarC != null) {
                arrayList8.add(aVarC);
            }
            i3 = i4;
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        for (in.swiggy.android.mvvm.base.a aVar13 : arrayList8) {
            if (aVar13 instanceof in.swiggy.android.mxn.instamart.shoppingList.listing.f) {
                IMProductWithAnalytics iMProductWithAnalytics = ((in.swiggy.android.mxn.instamart.shoppingList.listing.f) aVar13).b;
                boolean zIsAvailableAtStore = iMProductWithAnalytics.isAvailableAtStore();
                InstamartProduct item = iMProductWithAnalytics.getItem();
                if (item.getInStock() && item.isAvailable() && zIsAvailableAtStore) {
                    arrayList9.add(aVar13);
                } else {
                    arrayList10.add(aVar13);
                }
            } else {
                arrayList9.add(aVar13);
            }
        }
        if (!arrayList10.isEmpty()) {
            dagger.a aVar14 = shoppingListV2FragmentViewModel.f53097e;
            if (aVar14 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            arrayList9.add(new in.swiggy.android.mxn.instamart.shoppingList.listing.g(((in.swiggy.android.mvvm.services.k) aVar14.get()).d(in.swiggy.android.imshoppinglist.f.shopping_list_unavailable_label, Integer.valueOf(arrayList10.size()))));
            arrayList9.addAll(arrayList10);
        }
        return new in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a(title, arrayList9, arrayList3);
    }
}

package in.swiggy.android.discovery.reorder;

import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.reorder.ReorderSearchRepository$getSearchResults$2", f = "ReorderSearchRepository.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/tejas/feature/discovery/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class ReorderSearchRepository$getSearchResults$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.tejas.feature.discovery.c>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f42316a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderSearchRepository$getSearchResults$2(p pVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42316a = pVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReorderSearchRepository$getSearchResults$2(this.f42316a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReorderSearchRepository$getSearchResults$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        ?? arrayList;
        List menuItems;
        List<MenuItem> menuItems2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        p pVar = this.f42316a;
        in.swiggy.localsearch.text.d dVar = pVar.f42349d;
        ArrayList<in.swiggy.android.tejas.feature.discovery.c> arrayList2 = pVar.f42350e;
        if (dVar == null) {
            List list = (List) pVar.f42348c.getF87262a();
            pVar.f42349d = new in.swiggy.localsearch.text.d(new in.swiggy.dls.dodigitalmenu.databinding.f((Collection) list), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(list));
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            for (in.swiggy.android.tejas.feature.discovery.c cVar : arrayList2) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it = cVar.a().getMenuItems().iterator();
                while (it.hasNext()) {
                    arrayList4.add(new b((MenuItem) it.next(), cVar));
                }
                MenuItemsWithSectionTitle menuItemsWithSectionTitle = cVar.a().getMenuItemsWithSectionTitle();
                if (menuItemsWithSectionTitle != null && (menuItems2 = menuItemsWithSectionTitle.getMenuItems()) != null) {
                    Iterator it2 = menuItems2.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(new b((MenuItem) it2.next(), cVar));
                    }
                }
                arrayList3.add(arrayList4);
            }
            ArrayList arrayListR = b0.r(arrayList3);
            in.swiggy.localsearch.text.d dVar2 = pVar.f42349d;
            if (dVar2 != null) {
                dVar2.a(arrayListR);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            str = this.b;
            if (!zHasNext) {
                break;
            }
            in.swiggy.android.tejas.feature.discovery.c cVar2 = (in.swiggy.android.tejas.feature.discovery.c) it3.next();
            ArrayList arrayListG0 = CollectionsKt.G0(cVar2.a().getMenuItems());
            MenuItemsWithSectionTitle menuItemsWithSectionTitle2 = cVar2.a().getMenuItemsWithSectionTitle();
            arrayListG0.addAll((menuItemsWithSectionTitle2 == null || (menuItems = menuItemsWithSectionTitle2.getMenuItems()) == null) ? EmptyList.f87280a : menuItems);
            String str2 = cVar2.a().getRestaurant().mName;
            str2.getClass();
            if (StringsKt.K(x.t(str2, " ", "", false), x.t(str, " ", "", false), true)) {
                linkedHashSet.add(cVar2);
            }
        }
        in.swiggy.localsearch.text.d dVar3 = pVar.f42349d;
        if (dVar3 != null) {
            ArrayList arrayListC = dVar3.c(str, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(11));
            arrayList = new ArrayList(b0.q(arrayListC, 10));
            Iterator it4 = arrayListC.iterator();
            while (it4.hasNext()) {
                arrayList.add(((b) it4.next()).b);
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        linkedHashSet.addAll((Collection) arrayList);
        return CollectionsKt.E0(linkedHashSet);
    }
}

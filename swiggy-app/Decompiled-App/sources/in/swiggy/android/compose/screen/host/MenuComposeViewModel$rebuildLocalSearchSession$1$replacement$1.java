package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/localsearch/text/d;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/localsearch/text/d;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.localsearch.text.d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f34388a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1(pb pbVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34388a = pbVar;
        this.b = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1(this.f34388a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Collection collection;
        Object objB2;
        ha haVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        pb pbVar = this.f34388a;
        String strC = pbVar.E.c(in.swiggy.dls.common_component_kit.f.menu_synonyms);
        Object objB3 = null;
        if (strC != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                cVarU.getClass();
                objB = cVarU.b(strC, new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1$invokeSuspend$$inlined$toClass$1().getType());
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("Extension", th);
                objB = null;
            }
            collection = (List) objB;
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
        } else {
            collection = EmptyList.f87280a;
        }
        String value = pbVar.f35378j.getValue("menu_client_search_config");
        if (value != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU2 = kotlin.jvm.internal.m.u();
                cVarU2.getClass();
                objB2 = cVarU2.b(value, new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1$invokeSuspend$$inlined$toClass$2().getType());
            } catch (Throwable th2) {
                in.swiggy.android.commons.utils.w.l("Extension", th2);
                objB2 = null;
            }
            haVar = (ha) objB2;
            if (haVar == null) {
                try {
                    in.swiggy.android.commons.utils.gson.c cVarU3 = kotlin.jvm.internal.m.u();
                    cVarU3.getClass();
                    objB3 = cVarU3.b("{\"searchTypeWeights\":{\"exact\":1.0,\"prefix\":0.25,\"fuzzy\":0.1},\"isBestSellerFlagWeight\":{\"true\":1.25,\"false\":1.0},\"rankingGroupsDividers\":[0.25,0.75]}", new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1$invokeSuspend$$inlined$toClass$3().getType());
                } catch (Throwable th3) {
                    in.swiggy.android.commons.utils.w.l("Extension", th3);
                }
                haVar = (ha) objB3;
                if (haVar == null) {
                    haVar = new ha();
                }
            }
        } else {
            in.swiggy.android.commons.utils.gson.c cVarU4 = kotlin.jvm.internal.m.u();
            cVarU4.getClass();
            objB3 = cVarU4.b("{\"searchTypeWeights\":{\"exact\":1.0,\"prefix\":0.25,\"fuzzy\":0.1},\"isBestSellerFlagWeight\":{\"true\":1.25,\"false\":1.0},\"rankingGroupsDividers\":[0.25,0.75]}", new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1$invokeSuspend$$inlined$toClass$3().getType());
            haVar = (ha) objB3;
            if (haVar == null) {
                haVar = new ha();
            }
        }
        Collection collection2 = collection;
        in.swiggy.localsearch.text.d dVar = new in.swiggy.localsearch.text.d(new in.swiggy.dls.dodigitalmenu.databinding.f(collection2), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(collection2, haVar.f35013a));
        dVar.a(this.b);
        return dVar;
    }
}

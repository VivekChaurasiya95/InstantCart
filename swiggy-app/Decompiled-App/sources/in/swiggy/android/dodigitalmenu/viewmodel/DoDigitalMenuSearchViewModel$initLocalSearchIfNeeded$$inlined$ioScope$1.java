package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1", f = "DoDigitalMenuSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46316a;
    public final /* synthetic */ r b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(kotlin.coroutines.d dVar, r rVar) {
        super(2, dVar);
        this.b = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 doDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 = new DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(dVar, this.b);
        doDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1.f46316a = obj;
        return doDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Collection collection;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.mvvm.services.k kVar = this.b.f46481g;
        Object objB2 = null;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String strC = kVar.c(in.swiggy.dls.common_component_kit.f.menu_synonyms);
        IFeatureFlags iFeatureFlags = this.b.f46483i;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("menu_client_search_config");
        if (value == null) {
            value = "{\"searchTypeWeights\":{\"exact\":1.0,\"prefix\":0.25,\"fuzzy\":0.1},\"isBestSellerFlagWeight\":{\"true\":1.25,\"false\":1.0},\"rankingGroupsDividers\":[0.25,0.75]}";
        }
        if (strC != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                cVarU.getClass();
                objB = cVarU.b(strC, new DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$lambda$0$$inlined$toClass$1().getType());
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
        try {
            in.swiggy.android.commons.utils.gson.c cVarU2 = kotlin.jvm.internal.m.u();
            cVarU2.getClass();
            objB2 = cVarU2.b(value, new DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$lambda$0$$inlined$toClass$2().getType());
        } catch (Throwable th2) {
            in.swiggy.android.commons.utils.w.l("Extension", th2);
        }
        in.swiggy.android.dish.model.c cVar = (in.swiggy.android.dish.model.c) objB2;
        if (cVar == null) {
            cVar = new in.swiggy.android.dish.model.c(0);
        }
        Collection collection2 = collection;
        this.b.z = new in.swiggy.localsearch.text.d(new in.swiggy.dls.dodigitalmenu.databinding.f(collection2), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(collection2, cVar.getRankingGroupsDividers()));
        List list = this.b.f46479e.f45943a;
        in.swiggy.localsearch.text.d dVar = this.b.z;
        if (dVar != null) {
            dVar.a(list);
        }
        return Unit.f87273a;
    }
}

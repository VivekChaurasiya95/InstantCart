package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$localSearchSlots$results$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$localSearchSlots$results$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<? extends MenuItemV2Entity>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f34366a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f34367c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$localSearchSlots$results$1(pb pbVar, String str, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34366a = pbVar;
        this.b = str;
        this.f34367c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$localSearchSlots$results$1(this.f34366a, this.b, this.f34367c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$localSearchSlots$results$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.localsearch.text.d dVar = this.f34366a.c3;
        Iterable iterableC = dVar != null ? dVar.c(this.b, new androidx.compose.foundation.k(this.f34367c, 2)) : null;
        if (iterableC == null) {
            iterableC = EmptyList.f87280a;
        }
        Iterable iterable = iterableC;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (((MenuItemV2Entity) obj2).getData().getMenuItem().mIsInStock) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : iterable) {
            if (!((MenuItemV2Entity) obj3).getData().getMenuItem().mIsInStock) {
                arrayList2.add(obj3);
            }
        }
        return CollectionsKt.j0(arrayList2, arrayList);
    }
}

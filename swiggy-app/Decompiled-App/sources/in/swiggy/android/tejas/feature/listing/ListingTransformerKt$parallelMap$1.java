package in.swiggy.android.tejas.feature.listing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.listing.ListingTransformerKt$parallelMap$1", f = "ListingTransformer.kt", l = {163}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "R", "Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class ListingTransformerKt$parallelMap$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<Object>>, Object> {
    final /* synthetic */ List<List<Object>> $chunks;
    final /* synthetic */ Function1<Object, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListingTransformerKt$parallelMap$1(List list, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.$chunks = list;
        this.$transform = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ListingTransformerKt$parallelMap$1 listingTransformerKt$parallelMap$1 = new ListingTransformerKt$parallelMap$1(this.$chunks, this.$transform, dVar);
        listingTransformerKt$parallelMap$1.L$0 = obj;
        return listingTransformerKt$parallelMap$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ListingTransformerKt$parallelMap$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List<List<Object>> list = this.$chunks;
            Function1<Object, Object> function1 = this.$transform;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.n.e(d0Var, o0.f88175a, null, new ListingTransformerKt$parallelMap$1$1$1((List) it.next(), function1, null), 2));
            }
            this.L$0 = null;
            this.label = 1;
            obj = kotlinx.coroutines.f.b(arrayList, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return b0.r((Iterable) obj);
    }
}

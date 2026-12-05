package in.swiggy.android.apputils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.apputils.UtilsKt$parallelMap$1", f = "Utils.kt", l = {141}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "R", "Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class UtilsKt$parallelMap$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30258a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f30259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dash.timeline.list.viewModel.t f30260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$parallelMap$1(ArrayList arrayList, in.swiggy.android.dash.timeline.list.viewModel.t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f30259c = arrayList;
        this.f30260d = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        UtilsKt$parallelMap$1 utilsKt$parallelMap$1 = new UtilsKt$parallelMap$1(this.f30259c, this.f30260d, dVar);
        utilsKt$parallelMap$1.b = obj;
        return utilsKt$parallelMap$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UtilsKt$parallelMap$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30258a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ArrayList arrayList = this.f30259c;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(kotlinx.coroutines.n.e(d0Var, o0.f88175a, null, new UtilsKt$parallelMap$1$1$1((List) it.next(), this.f30260d, null), 2));
            }
            this.b = null;
            this.f30258a = 1;
            obj = kotlinx.coroutines.f.b(arrayList2, this);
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
        return kotlin.collections.b0.r((Iterable) obj);
    }
}

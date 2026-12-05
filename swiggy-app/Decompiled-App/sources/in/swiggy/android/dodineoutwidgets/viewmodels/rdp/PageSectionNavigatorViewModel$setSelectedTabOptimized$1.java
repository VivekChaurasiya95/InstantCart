package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.rdp.PageSectionNavigatorViewModel$setSelectedTabOptimized$1", f = "PageSectionNavigatorViewModel.kt", l = {352}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PageSectionNavigatorViewModel$setSelectedTabOptimized$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46850a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f46851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageSectionNavigatorViewModel$setSelectedTabOptimized$1(a aVar, boolean z, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f46851c = z;
        this.f46852d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PageSectionNavigatorViewModel$setSelectedTabOptimized$1(this.b, this.f46851c, this.f46852d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PageSectionNavigatorViewModel$setSelectedTabOptimized$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVar = this.b;
        ArrayList arrayList = aVar.w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46850a;
        Object obj2 = null;
        if (i2 == 0) {
            l.b(obj);
            this.f46850a = 1;
            if (n.l(0L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (arrayList.isEmpty()) {
            return Unit.f87273a;
        }
        Pair pair = (Pair) CollectionsKt.U(arrayList);
        Pair pair2 = (Pair) CollectionsKt.c0(arrayList);
        boolean z = this.f46851c;
        int i3 = this.f46852d;
        if (z) {
            for (Object obj3 : arrayList) {
                if (((Number) ((Pair) obj3).f87263a).intValue() >= i3) {
                    obj2 = obj3;
                    break;
                }
            }
            Pair pair3 = (Pair) obj2;
            if (pair3 != null) {
                pair2 = pair3;
            }
        } else {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                Object objPrevious = listIterator.previous();
                if (((Number) ((Pair) objPrevious).f87263a).intValue() <= i3) {
                    obj2 = objPrevious;
                    break;
                }
            }
            Pair pair4 = (Pair) obj2;
            if (pair4 != null) {
                pair = pair4;
            }
            int iIntValue = ((Number) pair.f87263a).intValue();
            Pair pair5 = aVar.D;
            pair2 = iIntValue > (pair5 != null ? ((Number) pair5.f87263a).intValue() : 0) ? aVar.D : pair;
        }
        aVar.D = pair2;
        if (pair2 != null) {
            aVar.Q0((String) pair2.b);
        }
        return Unit.f87273a;
    }
}

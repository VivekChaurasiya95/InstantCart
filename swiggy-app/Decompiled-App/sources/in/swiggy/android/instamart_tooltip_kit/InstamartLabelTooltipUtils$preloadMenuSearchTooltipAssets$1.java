package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1", f = "InstamartLabelTooltipUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f54283a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f54284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f54285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f54286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f54287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1(List list, Context context, List list2, androidx.concurrent.futures.q qVar, SharedPreferences sharedPreferences, AtomicInteger atomicInteger, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54283a = list;
        this.b = context;
        this.f54284c = list2;
        this.f54285d = qVar;
        this.f54286e = sharedPreferences;
        this.f54287f = atomicInteger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1(this.f54283a, this.b, this.f54284c, this.f54285d, this.f54286e, this.f54287f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List<String> list = this.f54283a;
        for (String str : list) {
            com.bumptech.glide.c.d(this.b).t(str).K(new q(this.f54284c, this.f54285d, str, this.f54286e, this.f54287f, list)).Z();
        }
        return Unit.f87273a;
    }
}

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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1", f = "InstamartLabelTooltipUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f54288a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f54289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f54290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f54291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f54292f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1(List list, Context context, List list2, androidx.concurrent.futures.q qVar, SharedPreferences sharedPreferences, AtomicInteger atomicInteger, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54288a = list;
        this.b = context;
        this.f54289c = list2;
        this.f54290d = qVar;
        this.f54291e = sharedPreferences;
        this.f54292f = atomicInteger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1(this.f54288a, this.b, this.f54289c, this.f54290d, this.f54291e, this.f54292f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List<String> list = this.f54288a;
        for (String str : list) {
            com.bumptech.glide.c.d(this.b).t(str).K(new r(this.f54289c, this.f54290d, str, this.f54291e, this.f54292f, list)).Z();
        }
        return Unit.f87273a;
    }
}

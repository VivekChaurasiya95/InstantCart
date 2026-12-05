package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1", f = "InstamartLabelTooltipUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f54295a;
    public final /* synthetic */ SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f54296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.utils.dls.a f54297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f54298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f54299f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1(in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, boolean z, in.swiggy.android.commonsui.utils.dls.a aVar, Context context, androidx.concurrent.futures.q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54295a = kVar;
        this.b = sharedPreferences;
        this.f54296c = z;
        this.f54297d = aVar;
        this.f54298e = context;
        this.f54299f = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1(this.f54295a, this.b, this.f54296c, this.f54297d, this.f54298e, this.f54299f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        t1 t1Var = new t1(this.f54295a, this.b, this.f54296c, "", this.f54297d);
        List listJ = kotlin.collections.a0.j(t1Var.a(), t1Var.b());
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            com.bumptech.glide.c.d(this.f54298e).t((String) it.next()).K(new t(this.f54299f, ref$IntRef, listJ)).Z();
        }
        return Unit.f87273a;
    }
}

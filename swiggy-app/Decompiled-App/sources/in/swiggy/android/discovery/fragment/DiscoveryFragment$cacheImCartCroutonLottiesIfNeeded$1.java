package in.swiggy.android.discovery.fragment;

import android.content.Context;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1", f = "DiscoveryFragment.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f41862a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1(File file, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41862a = file;
        this.b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1(this.f41862a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            List<String> list = in.swiggy.dls.im.componentkit.croutons.cart.q.f83577j;
            File file = this.f41862a;
            Context context = this.b;
            for (String str : list) {
                file.getClass();
                if (!in.swiggy.android.widget.list.label.di.a.r(file, str)) {
                    com.airbnb.lottie.n.k(context, str);
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DiscoveryFragment", e2);
        }
        return Unit.f87273a;
    }
}

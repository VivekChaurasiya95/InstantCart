package in.swiggy.android.instamartcommons.imReels.player;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.a0;
import com.google.android.exoplayer2.upstream.cache.f;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.util.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.player.ImReelsPlayerImpl$prefetchPosition$1", f = "ImReelsPlayerImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImReelsPlayerImpl$prefetchPosition$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f55187a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f55188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsPlayerImpl$prefetchPosition$1(r rVar, String str, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f55187a = rVar;
        this.b = str;
        this.f55188c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImReelsPlayerImpl$prefetchPosition$1(this.f55187a, this.b, this.f55188c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImReelsPlayerImpl$prefetchPosition$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            r rVar = this.f55187a;
            a0 a0Var = (a0) rVar.f19748d;
            new f(rVar.e(a0Var != null ? a0Var.createDataSource() : null, rVar.f19746a), new m(Uri.parse(str))).a();
        } catch (Exception unused) {
            this.f55188c.p.remove(str);
        }
        return Unit.f87273a;
    }
}

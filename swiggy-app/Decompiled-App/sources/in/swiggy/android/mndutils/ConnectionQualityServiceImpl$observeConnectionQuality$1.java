package in.swiggy.android.mndutils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mndutils.ConnectionQualityServiceImpl$observeConnectionQuality$1", f = "ConnectionQualityServiceImpl.kt", l = {32}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Lcom/facebook/network/connectionclass/ConnectionQuality;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class ConnectionQualityServiceImpl$observeConnectionQuality$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57082a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f57083c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectionQualityServiceImpl$observeConnectionQuality$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57083c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ConnectionQualityServiceImpl$observeConnectionQuality$1 connectionQualityServiceImpl$observeConnectionQuality$1 = new ConnectionQualityServiceImpl$observeConnectionQuality$1(this.f57083c, dVar);
        connectionQualityServiceImpl$observeConnectionQuality$1.b = obj;
        return connectionQualityServiceImpl$observeConnectionQuality$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectionQualityServiceImpl$observeConnectionQuality$1) create((kotlinx.coroutines.channels.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.channels.n nVar = (kotlinx.coroutines.channels.n) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57082a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            b bVar = this.f57083c;
            a aVar = new a(nVar, bVar);
            com.facebook.network.connectionclass.c cVar = com.facebook.network.connectionclass.b.f16362a;
            cVar.f16366e.add(aVar);
            kotlinx.coroutines.channels.m mVar = (kotlinx.coroutines.channels.m) nVar;
            mVar.g(bVar.a());
            in.swiggy.android.instamart_widgets.pdp.infocard.d dVar = new in.swiggy.android.instamart_widgets.pdp.infocard.d(aVar, 21);
            this.b = null;
            this.f57082a = 1;
            if (kotlinx.coroutines.channels.l.b(mVar, dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}

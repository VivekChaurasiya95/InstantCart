package coil3.network;

import coil3.decode.DataSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.NetworkFetcher$doFetch$2", f = "NetworkFetcher.kt", l = {141}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/network/m;", "response", "Lcoil3/fetch/k;", "<anonymous>", "(Lcoil3/network/m;)Lcoil3/fetch/k;"}, k = 3, mv = {2, 2, 0})
final class NetworkFetcher$doFetch$2 extends SuspendLambda implements Function2<m, kotlin.coroutines.d<? super coil3.fetch.k>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13700a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f13701c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$doFetch$2(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f13701c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        NetworkFetcher$doFetch$2 networkFetcher$doFetch$2 = new NetworkFetcher$doFetch$2(this.f13701c, dVar);
        networkFetcher$doFetch$2.b = obj;
        return networkFetcher$doFetch$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkFetcher$doFetch$2) create((m) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m mVar = (m) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13700a;
        j jVar = this.f13701c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            coil3.network.ktor3.internal.c cVar = mVar.f13763e;
            if (cVar == null) {
                defpackage.e.f("body == null");
                return null;
            }
            this.b = mVar;
            this.f13700a = 1;
            obj = j.c(jVar, cVar, this);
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
        return new coil3.fetch.k((coil3.decode.n) obj, j.f(jVar.f13731a, mVar.f13762d.a()), DataSource.NETWORK);
    }
}

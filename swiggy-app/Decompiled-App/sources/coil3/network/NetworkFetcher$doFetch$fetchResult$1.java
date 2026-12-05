package coil3.network;

import coil3.decode.DataSource;
import coil3.decode.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.NetworkFetcher$doFetch$fetchResult$1", f = "NetworkFetcher.kt", l = {110, 124}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/network/m;", "networkResponse", "Lcoil3/fetch/k;", "<anonymous>", "(Lcoil3/network/m;)Lcoil3/fetch/k;"}, k = 3, mv = {2, 2, 0})
final class NetworkFetcher$doFetch$fetchResult$1 extends SuspendLambda implements Function2<m, kotlin.coroutines.d<? super coil3.fetch.k>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f13702a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f13705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f13707g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$doFetch$fetchResult$1(Ref$ObjectRef ref$ObjectRef, j jVar, Ref$ObjectRef ref$ObjectRef2, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f13704d = ref$ObjectRef;
        this.f13705e = jVar;
        this.f13706f = ref$ObjectRef2;
        this.f13707g = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        NetworkFetcher$doFetch$fetchResult$1 networkFetcher$doFetch$fetchResult$1 = new NetworkFetcher$doFetch$fetchResult$1(this.f13704d, this.f13705e, this.f13706f, this.f13707g, dVar);
        networkFetcher$doFetch$fetchResult$1.f13703c = obj;
        return networkFetcher$doFetch$fetchResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkFetcher$doFetch$fetchResult$1) create((m) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
    
        if (r10 == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        k kVar;
        m mVar = (m) this.f13703c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        String strA = null;
        Ref$ObjectRef ref$ObjectRef2 = this.f13706f;
        Ref$ObjectRef ref$ObjectRef3 = this.f13704d;
        j jVar = this.f13705e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            coil3.disk.g gVar = (coil3.disk.g) ref$ObjectRef3.f87429a;
            m mVar2 = (m) ref$ObjectRef2.f87429a;
            this.f13703c = mVar;
            this.f13702a = ref$ObjectRef3;
            this.b = 1;
            obj = j.d(jVar, gVar, mVar2, mVar, this);
            if (obj != coroutineSingletons) {
                ref$ObjectRef = ref$ObjectRef3;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            ref$ObjectRef = this.f13702a;
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        okio.f fVar = (okio.f) obj;
        if (fVar.b > 0) {
            return new coil3.fetch.k(new p(fVar, jVar.e(), null), j.f(jVar.f13731a, mVar.f13762d.a()), DataSource.NETWORK);
        }
        return null;
        ref$ObjectRef.f87429a = obj;
        jVar.getClass();
        j.h(mVar);
        Object obj2 = ref$ObjectRef3.f87429a;
        if (obj2 != null) {
            ref$ObjectRef2.f87429a = jVar.j((coil3.disk.g) obj2);
            Object obj3 = ref$ObjectRef3.f87429a;
            obj3.getClass();
            coil3.decode.m mVarI = jVar.i((coil3.disk.g) obj3);
            String str = jVar.f13731a;
            m mVar3 = (m) ref$ObjectRef2.f87429a;
            if (mVar3 != null && (kVar = mVar3.f13762d) != null) {
                strA = kVar.a();
            }
            return new coil3.fetch.k(mVarI, j.f(str, strA), DataSource.NETWORK);
        }
        coil3.network.ktor3.internal.c cVar = mVar.f13763e;
        if (cVar == null) {
            defpackage.e.f("body == null");
            return null;
        }
        this.f13703c = mVar;
        this.f13702a = null;
        this.b = 2;
        obj = coil3.network.internal.c.a(cVar, this);
    }
}

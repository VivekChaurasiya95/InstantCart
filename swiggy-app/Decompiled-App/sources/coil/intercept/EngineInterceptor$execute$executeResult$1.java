package coil.intercept;

import coil.request.k;
import coil.request.n;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {127}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/intercept/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/intercept/a;"}, k = 3, mv = {1, 6, 0})
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<d0, d<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13236a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f13239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ coil.c f13242h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(b bVar, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, k kVar, Object obj, Ref$ObjectRef ref$ObjectRef3, coil.c cVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f13237c = ref$ObjectRef;
        this.f13238d = ref$ObjectRef2;
        this.f13239e = kVar;
        this.f13240f = obj;
        this.f13241g = ref$ObjectRef3;
        this.f13242h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EngineInterceptor$execute$executeResult$1(this.b, this.f13237c, this.f13238d, this.f13239e, this.f13240f, this.f13241g, this.f13242h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$execute$executeResult$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13236a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        coil.fetch.l lVar = (coil.fetch.l) this.f13237c.f87429a;
        coil.b bVar = (coil.b) this.f13238d.f87429a;
        n nVar = (n) this.f13241g.f87429a;
        this.f13236a = 1;
        Object objA = b.a(this.b, lVar, bVar, this.f13239e, this.f13240f, nVar, this.f13242h, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}

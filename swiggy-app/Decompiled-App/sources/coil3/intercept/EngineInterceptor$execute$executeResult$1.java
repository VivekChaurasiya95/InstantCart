package coil3.intercept;

import coil3.fetch.k;
import coil3.request.f;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil3/intercept/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil3/intercept/a;"}, k = 3, mv = {2, 2, 0})
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13627a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f13630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ coil3.f f13633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(b bVar, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, f fVar, Object obj, Ref$ObjectRef ref$ObjectRef3, coil3.f fVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f13628c = ref$ObjectRef;
        this.f13629d = ref$ObjectRef2;
        this.f13630e = fVar;
        this.f13631f = obj;
        this.f13632g = ref$ObjectRef3;
        this.f13633h = fVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EngineInterceptor$execute$executeResult$1(this.b, this.f13628c, this.f13629d, this.f13630e, this.f13631f, this.f13632g, this.f13633h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$execute$executeResult$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13627a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        k kVar = (k) this.f13628c.f87429a;
        coil3.d dVar = (coil3.d) this.f13629d.f87429a;
        coil3.request.l lVar = (coil3.request.l) this.f13632g.f87429a;
        this.f13627a = 1;
        Object objA = b.a(this.b, kVar, dVar, this.f13630e, this.f13631f, lVar, this.f13633h, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}

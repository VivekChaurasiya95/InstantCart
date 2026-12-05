package in.swiggy.android.nux.feature.address;

import com.appsflyer.attribution.RequestError;
import defpackage.e;
import in.swiggy.android.tejas.feature.address.model.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.feature.address.LoginAddressSyncKt$syncAddress$addressJob$1", f = "LoginAddressSync.kt", l = {39}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginAddressSyncKt$syncAddress$addressJob$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60565a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.sync.c f60566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f60567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f60568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f60569f;

    /* JADX INFO: renamed from: in.swiggy.android.nux.feature.address.LoginAddressSyncKt$syncAddress$addressJob$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.nux.feature.address.LoginAddressSyncKt$syncAddress$addressJob$1$1", f = "LoginAddressSync.kt", l = {71, RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/feature/address/model/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlinx.coroutines.sync.a f60570a;
        public Ref$BooleanRef b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Function0 f60571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Function1 f60572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f60573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f60574f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f60575g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.sync.c f60576h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f60577i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Function0 f60578j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Function1 f60579k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(kotlinx.coroutines.sync.c cVar, Ref$BooleanRef ref$BooleanRef, Function0 function0, Function1 function1, d dVar) {
            super(2, dVar);
            this.f60576h = cVar;
            this.f60577i = ref$BooleanRef;
            this.f60578j = function0;
            this.f60579k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60576h, this.f60577i, this.f60578j, this.f60579k, dVar);
            anonymousClass1.f60575g = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.sync.a aVar;
            Function0 function0;
            Ref$BooleanRef ref$BooleanRef;
            int i2;
            Function1 function1;
            Throwable th;
            kotlinx.coroutines.sync.a aVar2;
            f fVar = (f) this.f60575g;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.f60574f;
            try {
                if (i3 == 0) {
                    l.b(obj);
                    this.f60575g = fVar;
                    aVar = this.f60576h;
                    this.f60570a = aVar;
                    Ref$BooleanRef ref$BooleanRef2 = this.f60577i;
                    this.b = ref$BooleanRef2;
                    function0 = this.f60578j;
                    this.f60571c = function0;
                    Function1 function2 = this.f60579k;
                    this.f60572d = function2;
                    this.f60573e = 0;
                    this.f60574f = 1;
                    if (aVar.a(this) != coroutineSingletons) {
                        ref$BooleanRef = ref$BooleanRef2;
                        i2 = 0;
                        function1 = function2;
                    }
                    return coroutineSingletons;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aVar2 = this.f60570a;
                    try {
                        l.b(obj);
                        aVar2.e(null);
                        return Unit.f87273a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.e(null);
                        throw th;
                    }
                }
                int i4 = this.f60573e;
                Function1 function3 = this.f60572d;
                function0 = this.f60571c;
                Ref$BooleanRef ref$BooleanRef3 = this.b;
                kotlinx.coroutines.sync.a aVar3 = this.f60570a;
                l.b(obj);
                function1 = function3;
                ref$BooleanRef = ref$BooleanRef3;
                i2 = i4;
                aVar = aVar3;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = m.f88127a;
                LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1 loginAddressSyncKt$syncAddress$addressJob$1$1$1$1 = new LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1(ref$BooleanRef, function0, function1, fVar, null);
                this.f60575g = null;
                this.f60570a = aVar;
                this.b = null;
                this.f60571c = null;
                this.f60572d = null;
                this.f60573e = i2;
                this.f60574f = 2;
                if (n.D(dVar, loginAddressSyncKt$syncAddress$addressJob$1$1$1$1, this) != coroutineSingletons) {
                    aVar2 = aVar;
                    aVar2.e(null);
                    return Unit.f87273a;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                kotlinx.coroutines.sync.a aVar4 = aVar;
                th = th3;
                aVar2 = aVar4;
                aVar2.e(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginAddressSyncKt$syncAddress$addressJob$1(g gVar, kotlinx.coroutines.sync.c cVar, Ref$BooleanRef ref$BooleanRef, Function0 function0, Function1 function1, d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f60566c = cVar;
        this.f60567d = ref$BooleanRef;
        this.f60568e = function0;
        this.f60569f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LoginAddressSyncKt$syncAddress$addressJob$1(this.b, this.f60566c, this.f60567d, this.f60568e, this.f60569f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginAddressSyncKt$syncAddress$addressJob$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60565a;
        if (i2 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60566c, this.f60567d, this.f60568e, this.f60569f, null);
            this.f60565a = 1;
            if (i.h(this.b, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

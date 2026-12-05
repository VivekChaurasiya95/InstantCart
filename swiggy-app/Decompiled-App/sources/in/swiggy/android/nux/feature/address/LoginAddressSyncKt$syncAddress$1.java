package in.swiggy.android.nux.feature.address;

import com.payu.threedsui.constants.UIConstant;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.feature.address.LoginAddressSyncKt$syncAddress$1", f = "LoginAddressSync.kt", l = {52, 71, 54}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginAddressSyncKt$syncAddress$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f60556a;
    public Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f60557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.sync.c f60560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f60561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f60562h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginAddressSyncKt$syncAddress$1(kotlinx.coroutines.sync.c cVar, Ref$BooleanRef ref$BooleanRef, Function0 function0, d dVar) {
        super(2, dVar);
        this.f60560f = cVar;
        this.f60561g = ref$BooleanRef;
        this.f60562h = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LoginAddressSyncKt$syncAddress$1(this.f60560f, this.f60561g, this.f60562h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginAddressSyncKt$syncAddress$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.sync.a aVar;
        Ref$BooleanRef ref$BooleanRef;
        Function0 function0;
        int i2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.android.d dVar;
        LoginAddressSyncKt$syncAddress$1$1$1 loginAddressSyncKt$syncAddress$1$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f60559e;
        if (i3 == 0) {
            l.b(obj);
            this.f60559e = 1;
            if (n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = this.f60556a;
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
            i2 = this.f60558d;
            function0 = this.f60557c;
            ref$BooleanRef = this.b;
            kotlinx.coroutines.sync.a aVar3 = this.f60556a;
            l.b(obj);
            aVar = aVar3;
            try {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                dVar = m.f88127a;
                loginAddressSyncKt$syncAddress$1$1$1 = new LoginAddressSyncKt$syncAddress$1$1$1(ref$BooleanRef, function0, null);
                this.f60556a = aVar;
                this.b = null;
                this.f60557c = null;
                this.f60558d = i2;
                this.f60559e = 3;
                if (n.D(dVar, loginAddressSyncKt$syncAddress$1$1$1, this) != coroutineSingletons) {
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
        l.b(obj);
        aVar = this.f60560f;
        this.f60556a = aVar;
        ref$BooleanRef = this.f60561g;
        this.b = ref$BooleanRef;
        Function0 function1 = this.f60562h;
        this.f60557c = function1;
        this.f60558d = 0;
        this.f60559e = 2;
        if (aVar.a(this) != coroutineSingletons) {
            function0 = function1;
            i2 = 0;
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            dVar = m.f88127a;
            loginAddressSyncKt$syncAddress$1$1$1 = new LoginAddressSyncKt$syncAddress$1$1$1(ref$BooleanRef, function0, null);
            this.f60556a = aVar;
            this.b = null;
            this.f60557c = null;
            this.f60558d = i2;
            this.f60559e = 3;
            if (n.D(dVar, loginAddressSyncKt$syncAddress$1$1$1, this) != coroutineSingletons) {
                aVar2 = aVar;
                aVar2.e(null);
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}

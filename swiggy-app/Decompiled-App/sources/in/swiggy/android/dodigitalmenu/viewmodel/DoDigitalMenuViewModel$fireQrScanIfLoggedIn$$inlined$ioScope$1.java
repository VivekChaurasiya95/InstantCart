package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1", f = "DoDigitalMenuViewModel.kt", l = {156, 163}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46328a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f46329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f46330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f46331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46332f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1(e0 e0Var, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46329c = e0Var;
        this.f46330d = str;
        this.f46331e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1 doDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1 = new DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1(this.f46329c, this.f46330d, this.f46331e, dVar);
        doDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1.b = obj;
        return doDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r10.collect(r8, r9) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f46328a;
        int i4 = 0;
        e0 e0Var = this.f46329c;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = this.f46332f;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        this.b = null;
        this.f46332f = 0;
        this.f46328a = 1;
        obj = e0.V3(e0Var, this);
        if (obj != coroutineSingletons) {
            i2 = 0;
        }
        return coroutineSingletons;
        if (((Boolean) obj).booleanValue()) {
            e0Var.b2 = true;
            in.swiggy.android.dodigitalmenu.usecase.j jVar = e0Var.f46395e;
            String str = this.f46330d;
            String str2 = this.f46331e;
            kotlinx.coroutines.flow.n nVarA = jVar.a(str, str2);
            c0 c0Var = new c0(e0Var, str, str2, i4);
            this.b = null;
            this.f46332f = i2;
            this.f46328a = 2;
        }
        return Unit.f87273a;
    }
}

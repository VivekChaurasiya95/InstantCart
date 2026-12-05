package in.swiggy.android.compose.screen.host;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$scheduleSearch$1", f = "MenuComposeViewModel.kt", l = {2724, 2738, 2751, 2758}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$scheduleSearch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34392a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f34393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f34394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuSearchInputSource f34396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$scheduleSearch$1(boolean z, long j2, pb pbVar, String str, MenuSearchInputSource menuSearchInputSource, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f34393c = j2;
        this.f34394d = pbVar;
        this.f34395e = str;
        this.f34396f = menuSearchInputSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$scheduleSearch$1(this.b, this.f34393c, this.f34394d, this.f34395e, this.f34396f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$scheduleSearch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d2, code lost:
    
        if (in.swiggy.android.compose.screen.host.pb.K3(r2, r12, r0, r21) == r4) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fc, code lost:
    
        if (in.swiggy.android.compose.screen.host.pb.J3(r2, r12, r21) == r4) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        pb pbVar = this.f34394d;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34392a;
        long j2 = this.f34393c;
        String str = this.f34395e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (this.b) {
                    this.f34392a = 1;
                    if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else if (i2 == 2) {
                kotlin.l.b(obj);
                objD = obj;
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objD;
                if (j2 == pbVar.d3 && str.equals(StringsKt.u0(((vf) q0Var.getValue()).b).toString())) {
                    this.f34392a = 3;
                }
            } else {
                if (i2 != 3 && i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            if (j2 != pbVar.d3 || !str.equals(StringsKt.u0(((vf) q0Var.getValue()).b).toString())) {
                return Unit.f87273a;
            }
            pbVar.S3();
            pbVar.Z2 = str;
            vf vfVarA = vf.a((vf) q0Var.getValue(), false, null, null, false, false, nf.f35315a, 31);
            q0Var.getClass();
            q0Var.l(null, vfVarA);
            MenuSearchInputSource menuSearchInputSource = pbVar.r3;
            MenuSearchInputSource menuSearchInputSource2 = this.f34396f;
            if (menuSearchInputSource == menuSearchInputSource2) {
                pbVar.r3 = MenuSearchInputSource.Typed;
            }
            kotlinx.coroutines.z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
            MenuComposeViewModel$scheduleSearch$1$response$1 menuComposeViewModel$scheduleSearch$1$response$1 = new MenuComposeViewModel$scheduleSearch$1$response$1(pbVar, str, menuSearchInputSource2, null);
            this.f34392a = 2;
            objD = kotlinx.coroutines.n.D(zVarR0, menuComposeViewModel$scheduleSearch$1$response$1, this);
            if (objD != coroutineSingletons) {
                in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objD;
                if (j2 == pbVar.d3) {
                    this.f34392a = 3;
                }
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("MenuComposeSearch", e3);
            if (j2 == pbVar.d3 && str.equals(StringsKt.u0(((vf) q0Var.getValue()).b).toString())) {
                this.f34392a = 4;
            }
        }
    }
}

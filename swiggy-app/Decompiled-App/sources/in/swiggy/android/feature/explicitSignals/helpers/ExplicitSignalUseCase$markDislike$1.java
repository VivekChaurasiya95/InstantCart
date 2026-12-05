package in.swiggy.android.feature.explicitSignals.helpers;

import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.widget.restaurant.commons.services.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.explicitSignals.helpers.ExplicitSignalUseCase$markDislike$1", f = "ExplicitSignalUseCase.kt", l = {471, 483}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ExplicitSignalUseCase$markDislike$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48656a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f48657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f48658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.explicitsignals.d f48659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f48660f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplicitSignalUseCase$markDislike$1(Function0 function0, d dVar, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar2, Function0 function1, kotlin.coroutines.d dVar3) {
        super(2, dVar3);
        this.f48657c = function0;
        this.f48658d = dVar;
        this.f48659e = dVar2;
        this.f48660f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ExplicitSignalUseCase$markDislike$1 explicitSignalUseCase$markDislike$1 = new ExplicitSignalUseCase$markDislike$1(this.f48657c, this.f48658d, this.f48659e, this.f48660f, dVar);
        explicitSignalUseCase$markDislike$1.b = obj;
        return explicitSignalUseCase$markDislike$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExplicitSignalUseCase$markDislike$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r11.emit(r0, r10) == r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        if (r11.emit(r0, r10) == r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        d dVar = this.f48658d;
        i iVar = dVar.b;
        f fVar = (f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48656a;
        if (i2 == 0) {
            l.b(obj);
            boolean z = fVar instanceof h;
            in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar2 = this.f48659e;
            if (z) {
                this.f48657c.invoke();
                j0 j0Var = iVar.f77251k;
                h hVar = new h(6, (Integer) null, new in.swiggy.android.apputils.models.d(dVar2.getEntityId(), 2, false, dVar2.getMarkDislike()));
                this.b = null;
                this.f48656a = 1;
            } else if (fVar instanceof g) {
                this.f48660f.invoke();
                g gVar = (g) fVar;
                if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d) {
                    ((in.swiggy.android.repositories.saveablecontexts.f) dVar.f48674l).o0("");
                }
                j0 j0Var2 = iVar.f77251k;
                g gVarA = f.a.a(f.Companion, gVar.a(), new in.swiggy.android.apputils.models.d(dVar2.getEntityId(), 2, false, true ^ dVar2.getMarkDislike()), null, 26);
                this.b = null;
                this.f48656a = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

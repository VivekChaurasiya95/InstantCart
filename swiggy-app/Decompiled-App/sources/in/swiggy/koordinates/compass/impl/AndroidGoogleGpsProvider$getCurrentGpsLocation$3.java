package in.swiggy.koordinates.compass.impl;

import androidx.work.impl.model.p;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import defpackage.e;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.g;
import in.swiggy.koordinates.compass.core.dataModels.h;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$3", f = "AndroidGoogleGpsProvider.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AndroidGoogleGpsProvider$getCurrentGpsLocation$3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84983a;
    public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f84984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f84985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f84986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f84987f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGoogleGpsProvider$getCurrentGpsLocation$3(in.swiggy.koordinates.compass.core.dataModels.b bVar, h1 h1Var, b bVar2, a aVar, h1 h1Var2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f84984c = h1Var;
        this.f84985d = bVar2;
        this.f84986e = aVar;
        this.f84987f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AndroidGoogleGpsProvider$getCurrentGpsLocation$3(this.b, this.f84984c, this.f84985d, this.f84986e, this.f84987f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidGoogleGpsProvider$getCurrentGpsLocation$3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (kotlinx.serialization.json.s.b(r9, r8) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.koordinates.compass.core.dataModels.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84983a;
        b bVar = this.f84985d;
        if (i2 == 0) {
            l.b(obj);
            long j2 = this.b.f84855a;
            this.f84983a = 1;
            if (n.l(j2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        i iVar = bVar.b;
        boolean z = iVar instanceof f;
        if (!z) {
            if (iVar instanceof in.swiggy.koordinates.compass.core.dataModels.c) {
                aVar = null;
            } else if (iVar instanceof in.swiggy.koordinates.compass.core.dataModels.d) {
                aVar = ((in.swiggy.koordinates.compass.core.dataModels.d) iVar).f84859a;
            } else if (Intrinsics.e(iVar, in.swiggy.koordinates.compass.core.dataModels.e.f84860a)) {
                aVar = null;
            } else if (z) {
                aVar = ((f) iVar).f84861a;
            } else if (iVar instanceof g) {
                aVar = ((g) iVar).f84862a;
            } else {
                if (!(iVar instanceof h)) {
                    p.j();
                    return null;
                }
                aVar = null;
            }
            bVar.b = new h(aVar);
        }
        this.f84987f.e(null);
        return Unit.f87273a;
        this.f84984c.x(new GpsFetchTimeoutException());
        Task taskRemoveLocationUpdates = bVar.f85002a.removeLocationUpdates(this.f84986e);
        taskRemoveLocationUpdates.getClass();
        this.f84983a = 2;
    }
}

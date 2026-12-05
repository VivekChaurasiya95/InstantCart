package in.swiggy.android.compose.instamart.print;

import androidx.work.impl.model.p;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.compose.navigation.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.InstamartPrintNavEntry$Content$2$1", f = "InstamartPrintNavEntry.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintNavEntry$Content$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33482a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f33483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f33484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintNavEntry$Content$2$1(y yVar, b bVar, e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f33483c = bVar;
        this.f33484d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintNavEntry$Content$2$1(this.b, this.f33483c, this.f33484d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintNavEntry$Content$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33482a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.u;
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(4, this.f33483c, this.f33484d);
            this.f33482a = 1;
            if (d0Var.f87958a.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}

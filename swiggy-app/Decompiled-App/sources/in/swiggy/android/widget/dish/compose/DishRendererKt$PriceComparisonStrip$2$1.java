package in.swiggy.android.widget.dish.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import in.swiggy.android.widget.dish.compose.kit.a0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dish.compose.DishRendererKt$PriceComparisonStrip$2$1", f = "DishRenderer.kt", l = {1334}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DishRendererKt$PriceComparisonStrip$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70730a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f70731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f70732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f70733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DishRendererKt$PriceComparisonStrip$2$1(a0 a0Var, List list, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70731c = a0Var;
        this.f70732d = list;
        this.f70733e = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DishRendererKt$PriceComparisonStrip$2$1(this.f70731c, this.f70732d, this.f70733e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DishRendererKt$PriceComparisonStrip$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0039 -> B:19:0x003c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j2;
        int i2;
        a0 a0Var;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.b;
        List list = this.f70732d;
        if (i4 == 0) {
            kotlin.l.b(obj);
            j2 = 400;
            i2 = 0;
            a0Var = this.f70731c;
            if (a0Var.A || list.size() <= 1 || ((i3 = a0Var.B) != 0 && i2 >= i3)) {
                return Unit.f87273a;
            }
            this.f70730a = i2;
            this.b = 1;
            if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f70730a;
            kotlin.l.b(obj);
        }
        androidx.compose.runtime.x xVar = t.f71041a;
        s2 s2Var = (s2) this.f70733e;
        s2Var.j((s2Var.i() + 1) % list.size());
        if (s2Var.i() == 1) {
            i2++;
        }
        j2 = 3500;
        a0Var = this.f70731c;
        if (a0Var.A) {
        }
        return Unit.f87273a;
    }
}

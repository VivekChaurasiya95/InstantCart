package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1", f = "OpenItemV4Card.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.q f72395a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f72396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f72397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f72398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f72399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f72400g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1(in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar, int i2, int i3, h1 h1Var, h1 h1Var2, g1 g1Var, g1 g1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f72395a = qVar;
        this.b = i2;
        this.f72396c = i3;
        this.f72397d = h1Var;
        this.f72398e = h1Var2;
        this.f72399f = g1Var;
        this.f72400g = g1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1(this.f72395a, this.b, this.f72396c, this.f72397d, this.f72398e, this.f72399f, this.f72400g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        float f2 = y.f72822c;
        h1 h1Var = this.f72397d;
        Boolean bool = (Boolean) h1Var.getValue();
        boolean z = false;
        h1 h1Var2 = this.f72398e;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar = this.f72395a;
        boolean z2 = bool == null && qVar.b != ((Boolean) h1Var2.getValue()).booleanValue();
        if (bool != null && !Boolean.valueOf(qVar.b).equals(bool)) {
            z = true;
        }
        if (z2 || z) {
            h1Var.setValue(null);
            ((s2) this.f72399f).j(qVar.b ? this.b : this.f72396c);
            s2 s2Var = (s2) this.f72400g;
            s2Var.j(s2Var.i() + 1);
        }
        h1Var2.setValue(Boolean.valueOf(qVar.b));
        return Unit.f87273a;
    }
}

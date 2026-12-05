package in.swiggy.android.widget.menu.reorder.compose.factory;

import androidx.compose.foundation.l0;
import androidx.work.impl.model.p;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.reorder.compose.factory.MenuReorderComposeWidgetFactory$toItemSlotList$2", f = "MenuReorderComposeWidgetFactory.kt", l = {379}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuReorderComposeWidgetFactory$toItemSlotList$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75745a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f75746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f75747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f75748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f75749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuReorderComposeWidgetFactory$toItemSlotList$2(c0 c0Var, q0 q0Var, String str, List list, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = c0Var;
        this.f75746c = q0Var;
        this.f75747d = str;
        this.f75748e = list;
        this.f75749f = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuReorderComposeWidgetFactory$toItemSlotList$2(this.b, this.f75746c, this.f75747d, this.f75748e, this.f75749f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuReorderComposeWidgetFactory$toItemSlotList$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75745a;
        if (i2 == 0) {
            l.b(obj);
            l0 l0Var = new l0(this.f75746c, this.f75747d, this.f75748e, this.f75749f, 4);
            this.f75745a = 1;
            if (((q0) this.b).collect(l0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}

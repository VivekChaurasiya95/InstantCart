package in.swiggy.android.widget.menu.reorder.compose.factory;

import defpackage.e;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.reorder.compose.factory.MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1", f = "MenuReorderComposeWidgetFactory.kt", l = {355}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75741a;
    public final /* synthetic */ h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f75742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f75743d;

    /* JADX INFO: renamed from: in.swiggy.android.widget.menu.reorder.compose.factory.MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.reorder.compose.factory.MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1$1", f = "MenuReorderComposeWidgetFactory.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/widget/compose/kit/c2;", "item", "", "isExpanded", "<anonymous>", "(Lin/swiggy/android/widget/compose/kit/c2;Z)Lin/swiggy/android/widget/compose/kit/c2;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ c2 f75744a;
        public /* synthetic */ boolean b;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f75744a = (c2) obj;
            anonymousClass1.b = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c2 c2Var = this.f75744a;
            boolean z = this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            return z ? c2Var : new in.swiggy.android.widget.menu.reorder.compose.d0(c2Var.k());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1(h0 h0Var, c0 c0Var, q0 q0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h0Var;
        this.f75742c = c0Var;
        this.f75743d = q0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1(this.b, this.f75742c, this.f75743d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75741a;
        if (i2 == 0) {
            l.b(obj);
            z zVar = new z((g) this.b.f69889a, (g) this.f75742c, (kotlin.jvm.functions.c) new AnonymousClass1(3, null));
            in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(this.f75743d, 28);
            this.f75741a = 1;
            if (zVar.collect(dVar, this) == coroutineSingletons) {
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

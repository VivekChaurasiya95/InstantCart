package in.swiggy.android.foodcartcommons.bindingadapters;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import in.swiggy.android.feature.landing.viewmodel.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1", f = "FoodCartBindingAdapters.kt", l = {183}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodCartBindingAdapters$collectMroCartDialogEvents$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51284a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f51285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f51286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f51287e;

    /* JADX INFO: renamed from: in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1", f = "FoodCartBindingAdapters.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f51288a;
        public final /* synthetic */ k0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f51289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AppCompatActivity f51290d;

        /* JADX INFO: renamed from: in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1$1", f = "FoodCartBindingAdapters.kt", l = {185}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00751 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51291a;
            public final /* synthetic */ k0 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ View f51292c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AppCompatActivity f51293d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00751(k0 k0Var, View view, AppCompatActivity appCompatActivity, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = k0Var;
                this.f51292c = view;
                this.f51293d = appCompatActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00751(this.b, this.f51292c, this.f51293d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00751) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f51291a;
                if (i2 == 0) {
                    l.b(obj);
                    k0 k0Var = this.b;
                    kotlinx.coroutines.flow.d0 d0Var = k0Var.Q;
                    d dVar = new d(this.f51292c, this.f51293d, k0Var, 0);
                    this.f51291a = 1;
                    if (d0Var.f87958a.collect(dVar, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcartcommons.bindingadapters.FoodCartBindingAdapters$collectMroCartDialogEvents$1$1$2", f = "FoodCartBindingAdapters.kt", l = {190}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51294a;
            public final /* synthetic */ k0 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ View f51295c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AppCompatActivity f51296d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(k0 k0Var, View view, AppCompatActivity appCompatActivity, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = k0Var;
                this.f51295c = view;
                this.f51296d = appCompatActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, this.f51295c, this.f51296d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f51294a;
                int i3 = 1;
                if (i2 == 0) {
                    l.b(obj);
                    k0 k0Var = this.b;
                    kotlinx.coroutines.flow.d0 d0Var = k0Var.S;
                    d dVar = new d(this.f51295c, this.f51296d, k0Var, i3);
                    this.f51294a = 1;
                    if (d0Var.f87958a.collect(dVar, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k0 k0Var, View view, AppCompatActivity appCompatActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = k0Var;
            this.f51289c = view;
            this.f51290d = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f51289c, this.f51290d, dVar);
            anonymousClass1.f51288a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f51288a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            k0 k0Var = this.b;
            View view = this.f51289c;
            AppCompatActivity appCompatActivity = this.f51290d;
            n.w(d0Var, null, null, new C00751(k0Var, view, appCompatActivity, null), 3);
            n.w(d0Var, null, null, new AnonymousClass2(k0Var, view, appCompatActivity, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodCartBindingAdapters$collectMroCartDialogEvents$1(LifecycleOwner lifecycleOwner, k0 k0Var, View view, AppCompatActivity appCompatActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f51285c = k0Var;
        this.f51286d = view;
        this.f51287e = appCompatActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodCartBindingAdapters$collectMroCartDialogEvents$1(this.b, this.f51285c, this.f51286d, this.f51287e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodCartBindingAdapters$collectMroCartDialogEvents$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51284a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f51285c, this.f51286d, this.f51287e, null);
            this.f51284a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

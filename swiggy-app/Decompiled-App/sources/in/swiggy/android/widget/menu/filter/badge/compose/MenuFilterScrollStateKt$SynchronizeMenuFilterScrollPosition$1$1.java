package in.swiggy.android.widget.menu.filter.badge.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1", f = "MenuFilterScrollState.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75186a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75187c;

    /* JADX INFO: renamed from: in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1$2", f = "MenuFilterScrollState.kt", l = {68}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/widget/menu/filter/badge/compose/s;", "position", "", "<anonymous>", "(Lin/swiggy/android/widget/menu/filter/badge/compose/s;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<s, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75188a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75189c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.foundation.lazy.d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f75189c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f75189c, dVar);
            anonymousClass2.b = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((s) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            s sVar = (s) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f75188a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                androidx.compose.foundation.lazy.d0 d0Var = this.f75189c;
                int iA = d0Var.f3759e.a();
                int i3 = sVar.f75305a;
                int i4 = sVar.b;
                if (iA != i3 || d0Var.f3759e.b() != i4) {
                    int i5 = sVar.f75305a;
                    this.b = null;
                    this.f75188a = 1;
                    if (d0Var.k(i5, i4, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1(androidx.compose.foundation.lazy.d0 d0Var, androidx.compose.foundation.lazy.d0 d0Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f75187c = d0Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1(this.b, this.f75187c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75186a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(this.b, 22));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f75187c, null);
            this.f75186a = 1;
            if (kotlinx.coroutines.flow.i.h(f0VarY, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}

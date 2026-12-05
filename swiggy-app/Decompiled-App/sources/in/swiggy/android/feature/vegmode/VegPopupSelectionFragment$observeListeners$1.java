package in.swiggy.android.feature.vegmode;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.vegmode.VegPopupSelectionFragment$observeListeners$1", f = "VegPopupSelectionFragment.kt", l = {149}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VegPopupSelectionFragment$observeListeners$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50574a;
    public final /* synthetic */ VegPopupSelectionFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.vegmode.VegPopupSelectionFragment$observeListeners$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.vegmode.VegPopupSelectionFragment$observeListeners$1$1", f = "VegPopupSelectionFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/feature/vegmode/c;", "it", "", "<anonymous>", "(Lin/swiggy/android/feature/vegmode/c;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<c, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f50575a;
        public final /* synthetic */ VegPopupSelectionFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VegPopupSelectionFragment vegPopupSelectionFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = vegPopupSelectionFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f50575a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((c) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            String string2;
            c cVar = (c) this.f50575a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            boolean z = cVar instanceof d;
            String str = "veg_selection_result";
            VegPopupSelectionFragment vegPopupSelectionFragment = this.b;
            if (z) {
                Bundle arguments = vegPopupSelectionFragment.getArguments();
                if (arguments != null && (string2 = arguments.getString("veg_selection_result_key")) != null) {
                    str = string2;
                }
                vegPopupSelectionFragment.getParentFragmentManager().setFragmentResult(str, com.facebook.appevents.cloudbridge.c.g(new Pair("veg_selection_deeplink", ((d) cVar).f50582a)));
                vegPopupSelectionFragment.dismissAllowingStateLoss();
            } else if (Intrinsics.e(cVar, e.f50583a)) {
                vegPopupSelectionFragment.dismissAllowingStateLoss();
            } else if (!Intrinsics.e(cVar, i.f50585a)) {
                if (cVar instanceof h) {
                    Bundle arguments2 = vegPopupSelectionFragment.getArguments();
                    if (arguments2 != null && (string = arguments2.getString("veg_selection_result_key")) != null) {
                        str = string;
                    }
                    vegPopupSelectionFragment.getParentFragmentManager().setFragmentResult(str, com.facebook.appevents.cloudbridge.c.g(new Pair("veg_selection_deeplink", ((h) cVar).f50584a)));
                } else {
                    if (!(cVar instanceof b)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    vegPopupSelectionFragment.dismissAllowingStateLoss();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegPopupSelectionFragment$observeListeners$1(VegPopupSelectionFragment vegPopupSelectionFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vegPopupSelectionFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VegPopupSelectionFragment$observeListeners$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VegPopupSelectionFragment$observeListeners$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50574a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            VegPopupSelectionFragment vegPopupSelectionFragment = this.b;
            e0 e0Var = vegPopupSelectionFragment.v1().n;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(vegPopupSelectionFragment, null);
            this.f50574a = 1;
            if (kotlinx.coroutines.flow.i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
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

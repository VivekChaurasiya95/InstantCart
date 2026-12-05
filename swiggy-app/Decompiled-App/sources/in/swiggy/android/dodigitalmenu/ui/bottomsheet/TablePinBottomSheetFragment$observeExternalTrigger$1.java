package in.swiggy.android.dodigitalmenu.ui.bottomsheet;

import defpackage.e;
import in.swiggy.android.dodigitalmenu.viewmodel.s0;
import in.swiggy.android.dodigitalmenu.viewmodel.t0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment$observeExternalTrigger$1", f = "TablePinBottomSheetFragment.kt", l = {87}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TablePinBottomSheetFragment$observeExternalTrigger$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46084a;
    public final /* synthetic */ TablePinBottomSheetFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment$observeExternalTrigger$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment$observeExternalTrigger$1$1", f = "TablePinBottomSheetFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/dodigitalmenu/viewmodel/t0;", "it", "", "<anonymous>", "(Lin/swiggy/android/dodigitalmenu/viewmodel/t0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<t0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f46085a;
        public final /* synthetic */ TablePinBottomSheetFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TablePinBottomSheetFragment tablePinBottomSheetFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = tablePinBottomSheetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f46085a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((t0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t0 t0Var = (t0) this.f46085a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (t0Var instanceof t0) {
                this.b.dismissAllowingStateLoss();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TablePinBottomSheetFragment$observeExternalTrigger$1(TablePinBottomSheetFragment tablePinBottomSheetFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = tablePinBottomSheetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TablePinBottomSheetFragment$observeExternalTrigger$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TablePinBottomSheetFragment$observeExternalTrigger$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46084a;
        if (i2 == 0) {
            l.b(obj);
            c cVar = TablePinBottomSheetFragment.Companion;
            TablePinBottomSheetFragment tablePinBottomSheetFragment = this.b;
            e0 e0Var = ((s0) tablePinBottomSheetFragment.W.getF87262a()).f46494f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(tablePinBottomSheetFragment, null);
            this.f46084a = 1;
            if (i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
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

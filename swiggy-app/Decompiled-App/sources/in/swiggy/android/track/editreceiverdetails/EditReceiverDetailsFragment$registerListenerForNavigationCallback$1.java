package in.swiggy.android.track.editreceiverdetails;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import com.google.mlkit.common.MlKitException;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1", f = "EditReceiverDetailsFragment.kt", l = {175}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EditReceiverDetailsFragment$registerListenerForNavigationCallback$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66305a;
    public final /* synthetic */ EditReceiverDetailsFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1", f = "EditReceiverDetailsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f66306a;
        public final /* synthetic */ EditReceiverDetailsFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1$1", f = "EditReceiverDetailsFragment.kt", l = {177}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C01371 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f66307a;
            public final /* synthetic */ EditReceiverDetailsFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01371(EditReceiverDetailsFragment editReceiverDetailsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = editReceiverDetailsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C01371(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01371) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f66307a;
                if (i2 == 0) {
                    l.b(obj);
                    int i3 = EditReceiverDetailsFragment.C1;
                    EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
                    e0 e0VarD = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).f66354k);
                    c cVar = new c(editReceiverDetailsFragment);
                    this.f66307a = 1;
                    if (e0VarD.f87960a.collect(cVar, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment$registerListenerForNavigationCallback$1$1$2", f = "EditReceiverDetailsFragment.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f66308a;
            public final /* synthetic */ EditReceiverDetailsFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(EditReceiverDetailsFragment editReceiverDetailsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = editReceiverDetailsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f66308a;
                if (i2 == 0) {
                    l.b(obj);
                    int i3 = EditReceiverDetailsFragment.C1;
                    EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
                    kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).n;
                    d dVar = new d(editReceiverDetailsFragment);
                    this.f66308a = 1;
                    if (d0Var.f87958a.collect(dVar, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EditReceiverDetailsFragment editReceiverDetailsFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = editReceiverDetailsFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f66306a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f66306a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
            n.w(d0Var, null, null, new C01371(editReceiverDetailsFragment, null), 3);
            n.w(d0Var, null, null, new AnonymousClass2(editReceiverDetailsFragment, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditReceiverDetailsFragment$registerListenerForNavigationCallback$1(EditReceiverDetailsFragment editReceiverDetailsFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = editReceiverDetailsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EditReceiverDetailsFragment$registerListenerForNavigationCallback$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditReceiverDetailsFragment$registerListenerForNavigationCallback$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66305a;
        if (i2 == 0) {
            l.b(obj);
            EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
            LifecycleOwner viewLifecycleOwner = editReceiverDetailsFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(editReceiverDetailsFragment, null);
            this.f66305a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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

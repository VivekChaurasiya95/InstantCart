package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.imCart.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1", f = "MultivariantMiniMxNUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f52561a;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1$1", f = "MultivariantMiniMxNUseCase.kt", l = {504}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52562a;
        public final /* synthetic */ m b;

        /* JADX INFO: renamed from: in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1$1$1", f = "MultivariantMiniMxNUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isUnlocked", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class C00811 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f52563a;
            public final /* synthetic */ m b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00811(m mVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00811 c00811 = new C00811(this.b, dVar);
                c00811.f52563a = ((Boolean) obj).booleanValue();
                return c00811;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C00811) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList;
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2;
                boolean z = this.f52563a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                m mVar = this.b;
                mVar.J = z;
                ((in.swiggy.android.instamart_overlay_kit.minimxn.a) mVar.f52630f.v.getF87262a()).f(z);
                in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = mVar.M;
                if (fVar != null && (observableArrayList = fVar.y) != null) {
                    for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
                        try {
                            in.swiggy.android.instamart_widgets.quantityvariant.b bVar = aVar instanceof in.swiggy.android.instamart_widgets.quantityvariant.b ? (in.swiggy.android.instamart_widgets.quantityvariant.b) aVar : null;
                            if (bVar != null && (observableArrayList2 = bVar.f54868m) != null) {
                                for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList2) {
                                    in.swiggy.android.imCart.listeners.n nVar = aVar2 instanceof in.swiggy.android.imCart.listeners.n ? (in.swiggy.android.imCart.listeners.n) aVar2 : null;
                                    if (nVar != null) {
                                        nVar.f(z);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m mVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52562a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                m mVar = this.b;
                dagger.a aVar = mVar.x;
                if (aVar == null) {
                    Intrinsics.l("imCart");
                    throw null;
                }
                q0 q0VarH = ((y) aVar.get()).h();
                C00811 c00811 = new C00811(mVar, null);
                this.f52562a = 1;
                if (kotlinx.coroutines.flow.i.h(q0VarH, c00811, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1(m mVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52561a = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1(this.f52561a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        m mVar = this.f52561a;
        u1 u1Var = mVar.H;
        if (u1Var != null) {
            u1Var.e(null);
        }
        mVar.H = kotlinx.coroutines.n.w(mVar.f52628d, null, null, new AnonymousClass1(mVar, null), 3);
        return Unit.f87273a;
    }
}

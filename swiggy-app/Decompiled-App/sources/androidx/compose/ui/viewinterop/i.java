package androidx.compose.ui.viewinterop;

import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends p {
    public Function1 o;
    public final Function1 p = new Function1<androidx.compose.ui.geometry.c, Unit>() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1

        /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", f = "AndroidViewHolder.android.kt", l = {764}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8770a;
            public final /* synthetic */ i b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.compose.ui.geometry.c f8771c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i iVar, androidx.compose.ui.geometry.c cVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = iVar;
                this.f8771c = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, this.f8771c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f8770a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    final androidx.compose.ui.geometry.c cVar = this.f8771c;
                    Function0<androidx.compose.ui.geometry.c> function0 = new Function0<androidx.compose.ui.geometry.c>() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode.requester.1.1.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return cVar;
                        }
                    };
                    this.f8770a = 1;
                    if (androidx.compose.ui.relocation.b.a(this.b, function0, this) == coroutineSingletons) {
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

        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj;
            i iVar = this.b;
            if (iVar.n) {
                kotlinx.coroutines.n.w(iVar.O0(), null, null, new AnonymousClass1(iVar, cVar, null), 3);
            }
            return Unit.f87273a;
        }
    };

    public i(Function1 function1) {
        this.o = function1;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        ((AndroidViewHolder$layoutNode$1$coreModifier$4) this.o).invoke(this.p);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        ((AndroidViewHolder$layoutNode$1$coreModifier$4) this.o).invoke(null);
    }
}

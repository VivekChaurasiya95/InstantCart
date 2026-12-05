package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", l = {67}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/t0;", "Landroidx/compose/ui/geometry/b;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/t0;Landroidx/compose/ui/geometry/b;)V"}, k = 3, mv = {2, 1, 0})
final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4544a;
    public /* synthetic */ androidx.compose.foundation.gestures.t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f4545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f4546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f4547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f4548f;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED, 64}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f4549a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f4550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f4551d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.foundation.interaction.l f4552e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.runtime.h1 h1Var, long j2, androidx.compose.foundation.interaction.l lVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f4550c = h1Var;
            this.f4551d = j2;
            this.f4552e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f4550c, this.f4551d, this.f4552e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0051  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        
            if (r3.a(r1, r7) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.runtime.h1 h1Var;
            androidx.compose.foundation.interaction.n nVar;
            androidx.compose.foundation.interaction.n nVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            androidx.compose.foundation.interaction.l lVar = this.f4552e;
            androidx.compose.runtime.h1 h1Var2 = this.f4550c;
            if (i2 != 0) {
                if (i2 == 1) {
                    h1Var = (androidx.compose.runtime.h1) this.f4549a;
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nVar2 = (androidx.compose.foundation.interaction.n) this.f4549a;
                    kotlin.l.b(obj);
                }
                nVar = nVar2;
                h1Var2.setValue(nVar);
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            androidx.compose.foundation.interaction.n nVar3 = (androidx.compose.foundation.interaction.n) h1Var2.getValue();
            if (nVar3 == null) {
                nVar = new androidx.compose.foundation.interaction.n(this.f4551d);
                if (lVar != null) {
                    this.f4549a = nVar;
                    this.b = 2;
                    if (lVar.a(nVar, this) != coroutineSingletons) {
                        nVar2 = nVar;
                        nVar = nVar2;
                    }
                }
                h1Var2.setValue(nVar);
                return Unit.f87273a;
            }
            androidx.compose.foundation.interaction.m mVar = new androidx.compose.foundation.interaction.m(nVar3);
            if (lVar != null) {
                this.f4549a = h1Var2;
                this.b = 1;
            }
            h1Var = h1Var2;
            return coroutineSingletons;
            h1Var.setValue(null);
            nVar = new androidx.compose.foundation.interaction.n(this.f4551d);
            if (lVar != null) {
                this.f4549a = nVar;
                this.b = 2;
                if (lVar.a(nVar, this) != coroutineSingletons) {
                    nVar2 = nVar;
                    nVar = nVar2;
                }
                return coroutineSingletons;
            }
            h1Var2.setValue(nVar);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", l = {76}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.compose.runtime.h1 f4553a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f4554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f4555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.foundation.interaction.l f4556e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.runtime.h1 h1Var, boolean z, androidx.compose.foundation.interaction.l lVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f4554c = h1Var;
            this.f4555d = z;
            this.f4556e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f4554c, this.f4555d, this.f4556e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.runtime.h1 h1Var;
            androidx.compose.runtime.h1 h1Var2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                h1Var = this.f4554c;
                androidx.compose.foundation.interaction.n nVar = (androidx.compose.foundation.interaction.n) h1Var.getValue();
                if (nVar != null) {
                    androidx.compose.foundation.interaction.k oVar = this.f4555d ? new androidx.compose.foundation.interaction.o(nVar) : new androidx.compose.foundation.interaction.m(nVar);
                    androidx.compose.foundation.interaction.l lVar = this.f4556e;
                    if (lVar != null) {
                        this.f4553a = h1Var;
                        this.b = 1;
                        if (lVar.a(oVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        h1Var2 = h1Var;
                    }
                    h1Var.setValue(null);
                }
                return Unit.f87273a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h1Var2 = this.f4553a;
            kotlin.l.b(obj);
            h1Var = h1Var2;
            h1Var.setValue(null);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1(kotlinx.coroutines.d0 d0Var, androidx.compose.runtime.h1 h1Var, androidx.compose.foundation.interaction.l lVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f4546d = d0Var;
        this.f4547e = h1Var;
        this.f4548f = lVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2 = ((androidx.compose.ui.geometry.b) obj2).f6991a;
        androidx.compose.runtime.h1 h1Var = this.f4547e;
        androidx.compose.foundation.interaction.l lVar = this.f4548f;
        TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1(this.f4546d, h1Var, lVar, (kotlin.coroutines.d) obj3);
        textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1.b = (androidx.compose.foundation.gestures.t0) obj;
        textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1.f4545c = j2;
        return textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4544a;
        kotlinx.coroutines.d0 d0Var = this.f4546d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.gestures.t0 t0Var = this.b;
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(this.f4547e, this.f4545c, this.f4548f, null), 3);
            this.f4544a = 1;
            obj = t0Var.d(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(this.f4547e, ((Boolean) obj).booleanValue(), this.f4548f, null), 3);
        return Unit.f87273a;
    }
}

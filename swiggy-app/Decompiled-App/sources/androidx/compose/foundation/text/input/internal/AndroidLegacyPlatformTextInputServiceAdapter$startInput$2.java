package androidx.compose.foundation.text.input.internal;

import android.view.View;
import androidx.compose.foundation.text.v0;
import androidx.compose.ui.platform.i0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {125}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/i0;", "", "<anonymous>", "(Landroidx/compose/ui/platform/i0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
final class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 extends SuspendLambda implements Function2<i0, kotlin.coroutines.d<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4774a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f4775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f4776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f4777e;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {149}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4778a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i0 f4779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f4780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ b f4781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p f4782f;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {140, 141}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
        final class C00031 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f4783a;
            public final /* synthetic */ b b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ n f4784c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00031(b bVar, n nVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
                this.f4784c = nVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00031(this.b, this.f4784c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00031) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if (kotlinx.coroutines.flow.j0.l((kotlinx.coroutines.flow.j0) r7, r1, r6) == r0) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f4783a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    v0 v0Var = new v0(3);
                    this.f4783a = 1;
                    if (androidx.compose.runtime.j.u(v0Var, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                androidx.work.impl.model.p.e();
                return null;
                b0 b0VarI = this.b.i();
                if (b0VarI == null) {
                    return Unit.f87273a;
                }
                a aVar = new a(this.f4784c, 0);
                this.f4783a = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i0 i0Var, Function1 function1, b bVar, p pVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f4779c = i0Var;
            this.f4780d = function1;
            this.f4781e = bVar;
            this.f4782f = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f4779c, this.f4780d, this.f4781e, this.f4782f, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f4778a;
            b bVar = this.f4781e;
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    d0 d0Var = (d0) this.b;
                    Function1 function1 = s.f4825a;
                    i0 i0Var = this.f4779c;
                    View view = i0Var.f8057a;
                    ((LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1) function1).getClass();
                    n nVar = new n(view);
                    t tVar = new t(i0Var.f8057a, new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1(this.f4782f), nVar);
                    if (androidx.compose.foundation.text.handwriting.e.f4742a) {
                        kotlinx.coroutines.n.w(d0Var, null, null, new C00031(bVar, nVar, null), 3);
                    }
                    Function1 function2 = this.f4780d;
                    if (function2 != null) {
                        function2.invoke(tVar);
                    }
                    bVar.f4792c = tVar;
                    this.f4778a = 1;
                    if (i0Var.a(tVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                bVar.f4792c = null;
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(Function1 function1, b bVar, p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f4775c = function1;
        this.f4776d = bVar;
        this.f4777e = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2 = new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(this.f4775c, this.f4776d, this.f4777e, dVar);
        androidLegacyPlatformTextInputServiceAdapter$startInput$2.b = obj;
        return androidLegacyPlatformTextInputServiceAdapter$startInput$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidLegacyPlatformTextInputServiceAdapter$startInput$2) create((i0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4774a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((i0) this.b, this.f4775c, this.f4776d, this.f4777e, null);
            this.f4774a = 1;
            if (kotlinx.coroutines.n.k(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}

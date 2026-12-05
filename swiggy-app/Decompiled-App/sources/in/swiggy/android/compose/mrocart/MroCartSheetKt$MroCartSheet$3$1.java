package in.swiggy.android.compose.mrocart;

import androidx.compose.animation.core.w1;
import com.google.mlkit.common.MlKitException;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1", f = "MroCartSheet.kt", l = {149}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroCartSheetKt$MroCartSheet$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33750a;
    public final /* synthetic */ a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f33751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f33752d;

    /* JADX INFO: renamed from: in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1", f = "MroCartSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super g1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f33753a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.animation.core.b f33754c;

        /* JADX INFO: renamed from: in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1$1", f = "MroCartSheet.kt", l = {150}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00621 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33755a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00621(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00621(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00621) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f33755a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                    this.f33755a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$3$1$1$2", f = "MroCartSheet.kt", l = {151}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33756a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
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
                int i2 = this.f33756a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(1.0f);
                    w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                    this.f33756a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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
        public AnonymousClass1(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f33754c = bVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f33754c, dVar);
            anonymousClass1.f33753a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f33753a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            kotlinx.coroutines.n.w(d0Var, null, null, new C00621(this.b, null), 3);
            return kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(this.f33754c, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroCartSheetKt$MroCartSheet$3$1(a0 a0Var, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a0Var;
        this.f33751c = bVar;
        this.f33752d = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MroCartSheetKt$MroCartSheet$3$1(this.b, this.f33751c, this.f33752d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroCartSheetKt$MroCartSheet$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33750a;
        a0 a0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (a0Var == null) {
                return Unit.f87273a;
            }
            a0Var.f79991a.invoke();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f33751c, this.f33752d, null);
            this.f33750a = 1;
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
        a0Var.b.invoke();
        return Unit.f87273a;
    }
}

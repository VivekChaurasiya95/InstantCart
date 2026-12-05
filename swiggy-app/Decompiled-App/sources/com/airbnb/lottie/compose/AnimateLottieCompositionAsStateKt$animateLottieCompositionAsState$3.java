package com.airbnb.lottie.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3", f = "animateLottieCompositionAsState.kt", l = {73, 78}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
final class AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14141a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f14142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f14143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f14144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f14145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f14146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f14147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f14148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ LottieCancellationBehavior f14149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f14150k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3(boolean z, boolean z2, f fVar, com.airbnb.lottie.j jVar, int i2, boolean z3, float f2, k kVar, LottieCancellationBehavior lottieCancellationBehavior, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f14142c = z2;
        this.f14143d = fVar;
        this.f14144e = jVar;
        this.f14145f = i2;
        this.f14146g = z3;
        this.f14147h = f2;
        this.f14148i = kVar;
        this.f14149j = lottieCancellationBehavior;
        this.f14150k = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3(this.b, this.f14142c, this.f14143d, this.f14144e, this.f14145f, this.f14146g, this.f14147h, this.f14148i, this.f14149j, this.f14150k, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        if (com.airbnb.lottie.compose.c.d(r1, r11.f14144e, r11.f14145f, r11.f14146g, r11.f14147h, r11.f14148i, r7, r11.f14149j, r11, 514) == r0) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f14141a;
        h1 h1Var = this.f14150k;
        boolean z = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (z && !((Boolean) h1Var.getValue()).booleanValue() && this.f14142c) {
            this.f14141a = 1;
            f fVar = this.f14143d;
            com.airbnb.lottie.j jVarF = fVar.f();
            k kVarD = fVar.d();
            float fJ = fVar.j();
            float fB = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (fJ < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && jVarF == null) {
                fB = 1.0f;
            } else if (jVarF != null) {
                if (fJ < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (kVarD != null) {
                        fB = kVarD.a(jVarF);
                    } else {
                        fB = 1.0f;
                    }
                } else if (kVarD != null) {
                    fB = kVarD.b(jVarF);
                }
            }
            Object objH = c.h(fVar, null, fB, this, 9);
            if (objH != obj2) {
                objH = Unit.f87273a;
            }
            if (objH != obj2) {
            }
        }
        return obj2;
        h1Var.setValue(Boolean.valueOf(z));
        if (!z) {
            return Unit.f87273a;
        }
        f fVar2 = this.f14143d;
        float fI = fVar2.i();
        this.f14141a = 2;
    }
}

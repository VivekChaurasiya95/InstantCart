package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.compose.foundation.lazy.o;
import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.c0;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.android.dw.renderer.compose.j;
import com.swiggy.android.dw.renderer.compose.l;
import com.swiggy.android.dw.schema.model.v2.m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.behaviour.ViewBehaviourKt$getViewModifier$2$1", f = "ViewBehaviour.kt", l = {143}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ViewBehaviourKt$getViewModifier$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25476a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m1 f25477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f25478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f25479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewBehaviourKt$getViewModifier$2$1(l lVar, m1 m1Var, h hVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f25477c = m1Var;
        this.f25478d = hVar;
        this.f25479e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ViewBehaviourKt$getViewModifier$2$1(this.b, this.f25477c, this.f25478d, this.f25479e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewBehaviourKt$getViewModifier$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ViewBehaviourKt$getViewModifier$2$1 viewBehaviourKt$getViewModifier$2$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25476a;
        m1 m1Var = this.f25477c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (Intrinsics.e(this.b, j.f25515a) && m1Var.b().f26057h) {
                o oVar = new o(6, this.f25479e);
                this.f25476a = 1;
                viewBehaviourKt$getViewModifier$2$1 = this;
                obj = b.a(oVar, 16L, 1500L, viewBehaviourKt$getViewModifier$2$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        viewBehaviourKt$getViewModifier$2$1 = this;
        com.swiggy.android.dw.renderer.compose.g gVar = new com.swiggy.android.dw.renderer.compose.g(m1Var.a(), (c0) obj);
        h hVar = viewBehaviourKt$getViewModifier$2$1.f25478d;
        hVar.getClass();
        hVar.f25512j.a(gVar);
        return Unit.f87273a;
    }
}

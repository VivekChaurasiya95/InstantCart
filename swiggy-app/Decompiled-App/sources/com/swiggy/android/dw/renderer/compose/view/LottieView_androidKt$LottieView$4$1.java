package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.z2;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.properties.a4;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.LottieView_androidKt$LottieView$4$1", f = "LottieView.android.kt", l = {121}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LottieView_androidKt$LottieView$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25580a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f25581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f25582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f25583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f25584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f25585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f25586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f25587i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieView_androidKt$LottieView$4$1(e0 e0Var, List list, h1 h1Var, h1 h1Var2, g1 g1Var, g1 g1Var2, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f25581c = list;
        this.f25582d = h1Var;
        this.f25583e = h1Var2;
        this.f25584f = g1Var;
        this.f25585g = g1Var2;
        this.f25586h = h1Var3;
        this.f25587i = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LottieView_androidKt$LottieView$4$1(this.b, this.f25581c, this.f25582d, this.f25583e, this.f25584f, this.f25585g, this.f25586h, this.f25587i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LottieView_androidKt$LottieView$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25580a;
        h1 h1Var = this.f25587i;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                z2 z2Var = i.f25616a;
                if (((com.airbnb.lottie.j) this.f25582d.getValue()) != null && !((Boolean) this.f25583e.getValue()).booleanValue()) {
                    a4 a4Var = this.b.f26022j;
                    List list = a4Var != null ? a4Var.b : null;
                    if (list != null && !list.isEmpty() && ((s2) this.f25584f).i() > 0 && ((s2) this.f25585g).i() > 0) {
                        List list2 = this.f25581c;
                        this.f25580a = 1;
                        obj = com.swiggy.android.dw.renderer.compose.view.lottie.e.a(list2, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Unit.f87273a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            h1 h1Var2 = this.f25586h;
            z2 z2Var2 = i.f25616a;
            h1Var2.setValue((Map) obj);
            h1Var.setValue(Boolean.TRUE);
        } catch (Exception unused) {
            z2 z2Var3 = i.f25616a;
            h1Var.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}

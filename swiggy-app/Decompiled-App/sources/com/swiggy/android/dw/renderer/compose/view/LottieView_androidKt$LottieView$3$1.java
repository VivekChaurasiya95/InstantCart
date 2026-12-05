package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.z2;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.properties.a4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.LottieView_androidKt$LottieView$3$1", f = "LottieView.android.kt", l = {95}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LottieView_androidKt$LottieView$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25571a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f25572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f25573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f25574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f25575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f25576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f25577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f25578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f25579j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieView_androidKt$LottieView$3$1(e0 e0Var, c cVar, Context context, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5, h1 h1Var6, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f25572c = cVar;
        this.f25573d = context;
        this.f25574e = h1Var;
        this.f25575f = h1Var2;
        this.f25576g = h1Var3;
        this.f25577h = h1Var4;
        this.f25578i = h1Var5;
        this.f25579j = h1Var6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LottieView_androidKt$LottieView$3$1(this.b, this.f25572c, this.f25573d, this.f25574e, this.f25575f, this.f25576g, this.f25577h, this.f25578i, this.f25579j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LottieView_androidKt$LottieView$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25571a;
        h1 h1Var = this.f25579j;
        h1 h1Var2 = this.f25577h;
        h1 h1Var3 = this.f25575f;
        h1 h1Var4 = this.f25574e;
        h1 h1Var5 = this.f25576g;
        e0 e0Var = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (!StringsKt.T(e0Var.f26016d)) {
                    z2 z2Var = i.f25616a;
                    Boolean bool = Boolean.FALSE;
                    h1Var4.setValue(bool);
                    h1Var3.setValue(bool);
                    h1Var5.setValue(Boolean.TRUE);
                    h1Var2.setValue(null);
                    this.f25578i.setValue(p0.c());
                    h1Var.setValue(bool);
                    c cVar = this.f25572c;
                    Context context = this.f25573d;
                    String str = e0Var.f26016d;
                    this.f25571a = 1;
                    cVar.getClass();
                    obj = c.a(context, str, this);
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
            z2 z2Var2 = i.f25616a;
            h1Var2.setValue((com.airbnb.lottie.j) obj);
            h1Var5.setValue(Boolean.FALSE);
            a4 a4Var = e0Var.f26022j;
            List list = a4Var != null ? a4Var.b : null;
            if (list == null || list.isEmpty()) {
                Boolean bool2 = Boolean.TRUE;
                h1Var3.setValue(bool2);
                h1Var.setValue(bool2);
            }
        } catch (Exception unused) {
            z2 z2Var3 = i.f25616a;
            h1Var4.setValue(Boolean.TRUE);
            h1Var5.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}

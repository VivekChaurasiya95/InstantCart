package com.swiggy.android.dw.renderer.compose;

import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.t7;
import com.swiggy.android.dw.schema.properties.u7;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.MappedViewKt$MappedView$4$1", f = "MappedView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MappedViewKt$MappedView$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f25467a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MappedViewKt$MappedView$4$1(m1 m1Var, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25467a = m1Var;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MappedViewKt$MappedView$4$1(this.f25467a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MappedViewKt$MappedView$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        m1 m1Var = this.f25467a;
        if (m1Var.b().f26057h && (map = m1Var.b().s) != null) {
            h hVar = this.b;
            hVar.getClass();
            for (u7 u7Var : map.values()) {
                if (u7Var instanceof t7) {
                    ((in.swiggy.android.widget.dynamic.widget.compose.factory.i) hVar.f25508f.b).f71222d.b(u7Var);
                }
            }
        }
        return Unit.f87273a;
    }
}

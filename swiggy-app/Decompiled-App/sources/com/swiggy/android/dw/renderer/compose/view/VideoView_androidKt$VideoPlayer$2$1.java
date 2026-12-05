package com.swiggy.android.dw.renderer.compose.view;

import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.v6;
import com.swiggy.android.dw.schema.properties.w6;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.VideoView_androidKt$VideoPlayer$2$1", f = "VideoView.android.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoView_androidKt$VideoPlayer$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.r f25590a;
    public final /* synthetic */ g1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView_androidKt$VideoPlayer$2$1(com.google.android.exoplayer2.r rVar, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25590a = rVar;
        this.b = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VideoView_androidKt$VideoPlayer$2$1(this.f25590a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoView_androidKt$VideoPlayer$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        y6 y6Var = this.b.f26030g;
        if (y6Var instanceof w6) {
            i2 = 2;
        } else {
            if (!(y6Var instanceof v6) && !(y6Var instanceof x6)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            i2 = 0;
        }
        this.f25590a.f0(i2);
        return Unit.f87273a;
    }
}

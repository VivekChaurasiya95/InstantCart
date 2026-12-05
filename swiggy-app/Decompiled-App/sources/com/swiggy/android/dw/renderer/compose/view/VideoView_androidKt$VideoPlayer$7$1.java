package com.swiggy.android.dw.renderer.compose.view;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.VideoView_androidKt$VideoPlayer$7$1", f = "VideoView.android.kt", l = {PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoView_androidKt$VideoPlayer$7$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25597a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.r f25598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f25599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView_androidKt$VideoPlayer$7$1(com.google.android.exoplayer2.r rVar, o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25598c = rVar;
        this.f25599d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VideoView_androidKt$VideoPlayer$7$1 videoView_androidKt$VideoPlayer$7$1 = new VideoView_androidKt$VideoPlayer$7$1(this.f25598c, this.f25599d, dVar);
        videoView_androidKt$VideoPlayer$7$1.b = obj;
        return videoView_androidKt$VideoPlayer$7$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoView_androidKt$VideoPlayer$7$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25597a;
        if (i2 != 0 && i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        while (kotlinx.coroutines.n.u(d0Var)) {
            com.google.android.exoplayer2.r rVar = this.f25598c;
            if (rVar.a0()) {
                this.f25599d.a(rVar.q0());
            }
            this.b = d0Var;
            this.f25597a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}

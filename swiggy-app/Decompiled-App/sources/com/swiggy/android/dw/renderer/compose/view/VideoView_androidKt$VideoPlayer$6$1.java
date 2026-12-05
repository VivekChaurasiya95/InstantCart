package com.swiggy.android.dw.renderer.compose.view;

import com.google.android.exoplayer2.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.VideoView_androidKt$VideoPlayer$6$1", f = "VideoView.android.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoView_androidKt$VideoPlayer$6$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25594a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.r f25595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f25596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView_androidKt$VideoPlayer$6$1(String str, d dVar, com.google.android.exoplayer2.r rVar, o oVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f25594a = str;
        this.b = dVar;
        this.f25595c = rVar;
        this.f25596d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VideoView_androidKt$VideoPlayer$6$1(this.f25594a, this.b, this.f25595c, this.f25596d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoView_androidKt$VideoPlayer$6$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String str = this.f25594a;
        if (str != null && !StringsKt.T(str)) {
            this.b.getClass();
            x0 x0VarB = x0.b(str);
            com.google.android.exoplayer2.r rVar = this.f25595c;
            rVar.G(x0VarB);
            rVar.b();
            this.f25596d.b(true);
        }
        return Unit.f87273a;
    }
}

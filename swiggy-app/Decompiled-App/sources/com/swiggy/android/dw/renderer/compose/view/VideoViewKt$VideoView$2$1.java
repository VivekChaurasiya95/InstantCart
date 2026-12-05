package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.swiggy.android.dw.schema.model.v2.g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.VideoViewKt$VideoView$2$1", f = "VideoView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoViewKt$VideoView$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f25589a;
    public final /* synthetic */ g1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewKt$VideoView$2$1(o oVar, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25589a = oVar;
        this.b = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VideoViewKt$VideoView$2$1(this.f25589a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoViewKt$VideoView$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        g1 g1Var = this.b;
        boolean z = g1Var.f26035l;
        o oVar = this.f25589a;
        ((w2) oVar.b).setValue(Boolean.valueOf(z));
        oVar.f25650i.j(g1Var.f26035l ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
        ((w2) oVar.f25647f).setValue(0);
        ((w2) oVar.f25649h).setValue(Boolean.TRUE);
        oVar.a(0L);
        oVar.f25645d.j(0L);
        h1 h1Var = oVar.f25646e;
        Boolean bool = Boolean.FALSE;
        ((w2) h1Var).setValue(bool);
        ((w2) oVar.f25648g).setValue(bool);
        oVar.b(false);
        return Unit.f87273a;
    }
}

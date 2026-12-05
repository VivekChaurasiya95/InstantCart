package com.swiggy.android.dw.renderer.view.ui.view;

import android.graphics.Rect;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.z0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.a5;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.x4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.view.ui.view.VideoView$scheduleAttachIfStillVisible$1", f = "VideoView.kt", l = {223, 226}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoView$scheduleAttachIfStillVisible$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25742a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f25743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView$scheduleAttachIfStillVisible$1(long j2, s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f25743c = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VideoView$scheduleAttachIfStillVisible$1(this.b, this.f25743c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoView$scheduleAttachIfStillVisible$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r8 == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25742a;
        s sVar = this.f25743c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f25742a = 1;
            if (kotlinx.coroutines.n.l(this.b, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        com.swiggy.android.dw.renderer.view.utils.analytics.r rVar = sVar.p;
        g1 g1Var = sVar.o;
        if (g1Var == null) {
            z = false;
        } else {
            b5 b5Var = g1Var.o;
            if (!sVar.isAttachedToWindow() || sVar.getWidth() == 0 || sVar.getHeight() == 0) {
                z = false;
            } else {
                rVar.getClass();
                if (b5Var == null || b5Var.equals(x4.INSTANCE)) {
                    z2 = rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.o;
                } else {
                    if (!(b5Var instanceof a5)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    z2 = (rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.o) || ((rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.q) && kotlin.ranges.r.d(((com.swiggy.android.dw.renderer.view.utils.analytics.q) rVar).f25810a, 0, 100) >= kotlin.ranges.r.d(((a5) b5Var).b, 0, 100));
                }
                if (z2) {
                    if (!(b5Var instanceof a5)) {
                        if (sVar.isAttachedToWindow() && sVar.getWidth() != 0 && sVar.getHeight() != 0) {
                            Rect rect = new Rect();
                            if (sVar.getGlobalVisibleRect(rect) && rect.width() >= sVar.getWidth() && rect.height() >= sVar.getHeight()) {
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (z) {
            l lVar = sVar.f25784g;
            if (lVar != null) {
                k kVar = lVar.F;
                com.swiggy.android.dw.renderer.view.utils.video.c cVar = sVar.f25790m;
                boolean z3 = cVar.f25838c;
                long j2 = cVar.f25837a;
                com.swiggy.android.dw.renderer.view.h hVar = lVar.B;
                o1 player = lVar.getPlayer();
                if (player != null) {
                    player.l(kVar);
                }
                o1 player2 = lVar.getPlayer();
                if (player2 != null) {
                    player2.stop();
                }
                lVar.setPlayer(null);
                z0 z0Var = lVar.E;
                if (z0Var != null) {
                    com.google.android.exoplayer2.r rVar2 = hVar.f25696g.f58803a;
                    rVar2.stop();
                    rVar2.k(z0Var);
                    lVar.setPlayer(rVar2);
                    o1 player3 = lVar.getPlayer();
                    if (player3 != null) {
                        player3.b();
                    }
                    boolean zU = in.swiggy.android.widget.clustercard.di.a.u(hVar.f25691a);
                    o1 player4 = lVar.getPlayer();
                    if (player4 != null) {
                        player4.v(z3 && !zU);
                    }
                    o1 player5 = lVar.getPlayer();
                    if (player5 != null) {
                        player5.seekTo(j2);
                    }
                    o1 player6 = lVar.getPlayer();
                    if (player6 != null) {
                        player6.W(kVar);
                    }
                }
            }
        } else {
            sVar.q = false;
        }
        return Unit.f87273a;
        this.f25742a = 2;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        if (!sVar.isLaidOut() || sVar.isLayoutRequested()) {
            sVar.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(mVar, 2));
        } else if (mVar.x()) {
            kotlin.k kVar2 = Result.b;
            mVar.resumeWith(Unit.f87273a);
        }
        Object objS = mVar.s();
        if (objS != coroutineSingletons) {
            objS = Unit.f87273a;
        }
    }
}

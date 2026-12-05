package com.swiggy.android.dw.renderer.view.ui.view;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.o1;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.b3;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends FrameLayout implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.swiggy.android.dw.renderer.view.ui.behaviour.c f25779a;
    public final com.swiggy.android.dw.renderer.view.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c f25780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f25781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u1 f25782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.concurrent.futures.q f25783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f25784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f25785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f25786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f25787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f25789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.utils.video.c f25790m;
    public u1 n;
    public g1 o;
    public com.swiggy.android.dw.renderer.view.utils.analytics.r p;
    public boolean q;

    public s(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25779a = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        this.b = hVar;
        this.f25780c = cVar;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f25783f = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(com.swiggy.android.dw.renderer.view.utils.analytics.b.f25796a);
        this.f25786i = q0VarA;
        this.f25787j = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f25789l = new b(getViewContext());
        this.f25790m = getViewContext().f25696g.f58805d;
        this.p = com.swiggy.android.dw.renderer.view.utils.analytics.n.f25807a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setAdditionalOptions(g1 g1Var) {
        g1 g1Var2;
        u1 u1Var = this.f25782e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.f25781d;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.o = g1Var;
        this.p = com.swiggy.android.dw.renderer.view.utils.analytics.n.f25807a;
        this.q = false;
        k1 k1Var = g1Var.f26026c;
        com.swiggy.android.dw.schema.model.v2.r rVar = new com.swiggy.android.dw.schema.model.v2.r("thumbnail", new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, k1Var.f26052c, k1Var.f26053d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139), g1Var.f26028e, g1Var.f26029f, (b3) null, 48);
        b bVar = this.f25789l;
        bVar.c(bVar, rVar, null);
        com.swiggy.android.dw.renderer.view.utils.video.c cVar = this.f25790m;
        if (!cVar.f25839d) {
            cVar.f25839d = true;
            setVideoStateVolume(g1Var.f26035l);
            cVar.f25837a = 0L;
            cVar.f25838c = !in.swiggy.android.widget.clustercard.di.a.u(getViewContext().f25691a);
        }
        com.swiggy.android.dw.renderer.view.h viewContext = getViewContext();
        VideoView$addVideoView$1 videoView$addVideoView$1 = new VideoView$addVideoView$1(1, this, s.class, "generateVideoUrl", "generateVideoUrl(Lcom/swiggy/android/dw/schema/properties/VideoSource;)Ljava/lang/String;", 0);
        q0 q0Var = this.f25786i;
        l lVar = new l(viewContext, g1Var, videoView$addVideoView$1, q0Var);
        this.f25784g = lVar;
        lVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.f25784g);
        boolean z = this.f25788k;
        androidx.concurrent.futures.q qVar = this.f25783f;
        if (z) {
            g1Var2 = g1Var;
        } else {
            g1Var2 = g1Var;
            q qVar2 = new q(getViewContext(), g1Var2, q0Var, this.f25784g, qVar, this.f25790m);
            this.f25785h = qVar2;
            View videoPlayerControlsLayout = qVar2.getVideoPlayerControlsLayout();
            if (videoPlayerControlsLayout != null) {
                videoPlayerControlsLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                addView(videoPlayerControlsLayout);
            }
            this.f25788k = true;
        }
        addView(bVar);
        in.swiggy.android.widget.instamart.item.kit.marker.c.G(bVar, true);
        this.f25782e = kotlinx.coroutines.n.w(qVar, null, null, new VideoView$observeDynamicWidgetConsumerEvents$1(this, g1Var2, null), 3);
        kotlinx.coroutines.n.w(qVar, null, null, new VideoView$observeVideoPlayerEvent$1(this, g1Var2, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVideoStateVolume(boolean z) {
        this.f25790m.b = z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
    }

    public final void b() {
        o1 player;
        l lVar = this.f25784g;
        if (lVar != null && (player = lVar.getPlayer()) != null) {
            player.v(false);
        }
        this.f25790m.f25838c = false;
        l lVar2 = this.f25784g;
        if (lVar2 != null) {
            lVar2.setPlayerPosition(0L);
        }
        q qVar = this.f25785h;
        if (qVar != null) {
            qVar.f();
        }
    }

    public final void c(g1 g1Var) {
        long j2 = (long) (g1Var.f26036m * 1000.0f);
        u1 u1Var = this.f25781d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f25781d = kotlinx.coroutines.n.w(this.f25783f, null, null, new VideoView$scheduleAttachIfStillVisible$1(j2, this, null), 3);
    }

    public final void d(s sVar, g1 g1Var, w wVar) {
        g1Var.getClass();
        this.f25780c.m(sVar, g1Var, wVar);
        setAdditionalOptions(g1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25779a;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    public final void e() {
        this.q = false;
        f();
        u1 u1Var = this.f25781d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        l lVar = this.f25784g;
        if (lVar != null) {
            o1 player = lVar.getPlayer();
            if (player != null) {
                player.stop();
            }
            o1 player2 = lVar.getPlayer();
            if (player2 != null) {
                player2.l(lVar.F);
            }
            lVar.setPlayer(null);
        }
        in.swiggy.android.widget.instamart.item.kit.marker.c.G(this.f25789l, true);
    }

    public final void f() {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.f25780c;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public g1 getDataModel() {
        return (g1) this.f25779a.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25780c.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        e();
        super.onDetachedFromWindow();
        this.f25780c.l();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25779a;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25780c;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25779a.p = z;
    }
}

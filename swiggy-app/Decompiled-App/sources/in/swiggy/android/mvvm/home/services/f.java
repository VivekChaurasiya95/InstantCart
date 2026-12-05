package in.swiggy.android.mvvm.home.services;

import android.animation.Animator;
import android.view.View;
import android.view.ViewAnimationUtils;
import androidx.databinding.z;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f57650a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f57651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.screen.i f57652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f57653e;

    public f(EdgeFadedRevealLayout edgeFadedRevealLayout, z zVar, j jVar, in.swiggy.android.accounts.components.ui.screen.i iVar, Ref$BooleanRef ref$BooleanRef) {
        this.f57650a = edgeFadedRevealLayout;
        this.b = zVar;
        this.f57651c = jVar;
        this.f57652d = iVar;
        this.f57653e = ref$BooleanRef;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f57650a.removeOnAttachStateChangeListener(this);
        z zVar = this.b;
        n5 n5Var = (n5) zVar;
        double dHypot = Math.hypot(n5Var.w.getWidth(), n5Var.w.getHeight());
        j jVar = this.f57651c;
        int iQ = com.google.android.play.core.appupdate.b.Q(40.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) jVar.f57658a.K0().get())).f31949a);
        int width = n5Var.w.getWidth() - iQ;
        int height = n5Var.w.getHeight() - iQ;
        float f2 = (float) dHypot;
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(n5Var.w, width, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
        EdgeFadedRevealLayout edgeFadedRevealLayout = n5Var.w;
        edgeFadedRevealLayout.b = width;
        edgeFadedRevealLayout.f43324c = height;
        edgeFadedRevealLayout.setVisibility(0);
        EdgeFadedRevealLayout edgeFadedRevealLayout2 = n5Var.w;
        edgeFadedRevealLayout2.getClass();
        EdgeFadedRevealLayout.a(edgeFadedRevealLayout2, f2, Long.parseLong("400"));
        animatorCreateCircularReveal.setDuration(Long.parseLong("400"));
        animatorCreateCircularReveal.start();
        animatorCreateCircularReveal.addListener(new in.swiggy.android.feature.collection.service.f(jVar, zVar, this.f57652d, this.f57653e, 2));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}

package in.swiggy.android.mvvm.viewmodels.location;

import android.animation.Animator;
import androidx.databinding.ObservableInt;
import com.wibmo.threeds2.sdk.ui.g;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commonsui.view.i;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.WidgetInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58128a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f58128a = i2;
        this.b = dVar;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f58128a;
        d dVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                g gVar = dVar.K;
                if (gVar != null) {
                    gVar.start();
                    return;
                } else {
                    Intrinsics.l("countTimer");
                    throw null;
                }
            default:
                dVar.J = true;
                if (dVar.I) {
                    dVar.Y3();
                }
                boolean z = dVar.p0;
                ObservableInt observableInt = dVar.S;
                if (z) {
                    observableInt.f(0);
                    return;
                } else {
                    observableInt.f(8);
                    return;
                }
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        WidgetInfo widgetInfo;
        TextInfo textInfo;
        WidgetInfo widgetInfo2;
        TextInfo textInfo2;
        switch (this.f58128a) {
            case 0:
                animator.getClass();
                StringBuilder sb = new StringBuilder();
                d dVar = this.b;
                sb.append(dVar.T3().getString(m.introducing));
                SplashConfig splashConfig = dVar.H;
                String subtitle = null;
                String subtitle2 = (splashConfig == null || (widgetInfo2 = splashConfig.getWidgetInfo()) == null || (textInfo2 = widgetInfo2.getTextInfo()) == null) ? null : textInfo2.getSubtitle();
                if (subtitle2 != null && !StringsKt.T(subtitle2)) {
                    SplashConfig splashConfig2 = dVar.H;
                    if (splashConfig2 != null && (widgetInfo = splashConfig2.getWidgetInfo()) != null && (textInfo = widgetInfo.getTextInfo()) != null) {
                        subtitle = textInfo.getSubtitle();
                    }
                    sb.append("," + subtitle);
                }
                in.swiggy.android.analytics.interfaces.a aVarS3 = dVar.S3();
                aVarS3.a(aVarS3.f(9999, "ux4-home-page", "cbcc_lottie_impression", "cbcc_launch_lottie", sb.toString()));
                break;
        }
    }
}

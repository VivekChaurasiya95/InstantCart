package in.swiggy.android.blpathways.tutorial;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30618a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f30619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f30621e;

    public /* synthetic */ c(View view, Object obj, int i2, Function0 function0, int i3) {
        this.f30618a = i3;
        this.f30619c = view;
        this.f30620d = obj;
        this.b = i2;
        this.f30621e = function0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f30618a;
        Function0 function0 = this.f30621e;
        int i3 = this.b;
        Object obj = this.f30620d;
        View view = this.f30619c;
        animator.getClass();
        switch (i2) {
            case 0:
                ((DLSLottieAnimationView) view).k();
                g gVar = (g) obj;
                if (gVar.f30634g) {
                    gVar.j(i3 + 1, (in.swiggy.android.accounts.components.ui.header.c) function0);
                }
                break;
            default:
                NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) view;
                ViewGroup.LayoutParams layoutParams = nudgeCallOutView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = 0;
                    nudgeCallOutView.requestLayout();
                }
                com.payu.crashlogger.e.W(i3, 0, (List) obj);
                function0.invoke();
                break;
        }
    }
}

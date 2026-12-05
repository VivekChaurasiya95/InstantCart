package in.swiggy.android.fragments.dynamicWidget;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.android.exoplayer2.e0;
import in.swiggy.android.commonapp.databinding.u4;
import in.swiggy.android.commonapp.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DynamicWidgetFragment f51401a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Handler f51402c;

    public f(DynamicWidgetFragment dynamicWidgetFragment, z zVar, Handler handler) {
        this.f51401a = dynamicWidgetFragment;
        this.b = zVar;
        this.f51402c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u4 u4Var = (u4) this.b;
        u4Var.getClass();
        DynamicWidgetFragment dynamicWidgetFragment = this.f51401a;
        ObservableField observableField = dynamicWidgetFragment.O1().f58101j;
        e0 e0Var = dynamicWidgetFragment.D2;
        if (e0Var == null) {
            Intrinsics.l("videoPlayer");
            throw null;
        }
        observableField.f(Integer.valueOf((int) e0Var.V()));
        ProgressBar progressBar = u4Var.C;
        String string = dynamicWidgetFragment.L1().getString(m.progress_animate);
        Object obj = dynamicWidgetFragment.O1().f58101j.b;
        obj.getClass();
        float fIntValue = ((Number) obj).intValue();
        e0 e0Var2 = dynamicWidgetFragment.D2;
        if (e0Var2 == null) {
            Intrinsics.l("videoPlayer");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(progressBar, string, fIntValue, e0Var2.V());
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
        this.f51402c.postDelayed(this, 16L);
    }
}

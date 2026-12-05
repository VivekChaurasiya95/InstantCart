package in.swiggy.android.foodcommons.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends z {
    public final DLSLottieAnimationView A;
    public final MotionLayout B;
    public final DlsTextView C;
    public final View D;
    public final View E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final CardContainer H;
    public in.swiggy.android.discovery.contextualtrigger.triggers.e I;
    public final CardContainer w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final FrameLayout z;

    public b(androidx.databinding.g gVar, View view, CardContainer cardContainer, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FrameLayout frameLayout, DLSLottieAnimationView dLSLottieAnimationView, MotionLayout motionLayout, DlsTextView dlsTextView, View view2, View view3, DlsTextView dlsTextView2, DlsTextView dlsTextView3, CardContainer cardContainer2) {
        super(8, view, gVar);
        this.w = cardContainer;
        this.x = appCompatImageView;
        this.y = appCompatImageView2;
        this.z = frameLayout;
        this.A = dLSLottieAnimationView;
        this.B = motionLayout;
        this.C = dlsTextView;
        this.D = view2;
        this.E = view3;
        this.F = dlsTextView2;
        this.G = dlsTextView3;
        this.H = cardContainer2;
    }

    public abstract void Z(in.swiggy.android.discovery.contextualtrigger.triggers.e eVar);
}

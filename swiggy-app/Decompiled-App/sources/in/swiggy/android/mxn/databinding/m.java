package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m extends androidx.databinding.z {
    public static final /* synthetic */ int B = 0;
    public in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e A;
    public final ImageButton w;
    public final AppCompatImageView x;
    public final ConstraintLayout y;
    public final DLSLottieAnimationView z;

    public m(androidx.databinding.g gVar, View view, ImageButton imageButton, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, DLSLottieAnimationView dLSLottieAnimationView) {
        super(7, view, gVar);
        this.w = imageButton;
        this.x = appCompatImageView;
        this.y = constraintLayout;
        this.z = dLSLottieAnimationView;
    }

    public abstract void Z(in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e eVar);
}

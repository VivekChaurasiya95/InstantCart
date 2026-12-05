package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p5 extends androidx.databinding.z {
    public static final /* synthetic */ int B = 0;
    public in.swiggy.android.discovery.viewmodels.x A;
    public final AppCompatImageView w;
    public final DLSLottieAnimationView x;
    public final View y;
    public final ImageView z;

    public p5(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, DLSLottieAnimationView dLSLottieAnimationView, View view2, ImageView imageView) {
        super(1, view, gVar);
        this.w = appCompatImageView;
        this.x = dLSLottieAnimationView;
        this.y = view2;
        this.z = imageView;
    }

    public abstract void Z(in.swiggy.android.discovery.viewmodels.x xVar);
}

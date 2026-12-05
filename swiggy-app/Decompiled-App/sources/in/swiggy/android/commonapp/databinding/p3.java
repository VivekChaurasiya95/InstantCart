package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p3 extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final l0 w;
    public final DLSLottieAnimationView x;
    public final LinearLayoutCompat y;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.k z;

    public p3(androidx.databinding.g gVar, View view, l0 l0Var, DLSLottieAnimationView dLSLottieAnimationView, LinearLayoutCompat linearLayoutCompat) {
        super(3, view, gVar);
        this.w = l0Var;
        this.x = dLSLottieAnimationView;
        this.y = linearLayoutCompat;
    }

    public abstract void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.k kVar);
}

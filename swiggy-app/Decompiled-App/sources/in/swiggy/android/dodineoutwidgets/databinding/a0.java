package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 extends androidx.databinding.z {
    public static final /* synthetic */ int B = 0;
    public final DlsTextView A;
    public final FrameLayout w;
    public final ConstraintLayout x;
    public final View y;
    public final LinearLayout z;

    public a0(androidx.databinding.g gVar, View view, FrameLayout frameLayout, ConstraintLayout constraintLayout, View view2, LinearLayout linearLayout, DlsTextView dlsTextView) {
        super(0, view, gVar);
        this.w = frameLayout;
        this.x = constraintLayout;
        this.y = view2;
        this.z = linearLayout;
        this.A = dlsTextView;
    }
}

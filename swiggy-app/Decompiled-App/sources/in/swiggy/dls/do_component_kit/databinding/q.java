package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q extends androidx.databinding.z {
    public static final /* synthetic */ int C = 0;
    public final DlsTextView A;
    public final LinearLayout B;
    public final View w;
    public final ShapeableImageView x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    public q(androidx.databinding.g gVar, View view, View view2, ShapeableImageView shapeableImageView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, DlsTextView dlsTextView2, LinearLayout linearLayout) {
        super(0, view, gVar);
        this.w = view2;
        this.x = shapeableImageView;
        this.y = appCompatImageView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = linearLayout;
    }
}

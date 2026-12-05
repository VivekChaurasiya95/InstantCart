package in.swiggy.android.bottombar.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends z {
    public static final /* synthetic */ int F = 0;
    public final View A;
    public final ShimmerFrameLayout B;
    public final AppCompatImageView C;
    public final DlsTextView D;
    public in.swiggy.android.bottombar.d E;
    public final AppCompatImageView w;
    public final androidx.compose.runtime.internal.b x;
    public final ConstraintLayout y;
    public final androidx.compose.runtime.internal.b z;

    public c(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, androidx.compose.runtime.internal.b bVar, ConstraintLayout constraintLayout, androidx.compose.runtime.internal.b bVar2, View view2, ShimmerFrameLayout shimmerFrameLayout, AppCompatImageView appCompatImageView2, DlsTextView dlsTextView) {
        super(4, view, gVar);
        this.w = appCompatImageView;
        this.x = bVar;
        this.y = constraintLayout;
        this.z = bVar2;
        this.A = view2;
        this.B = shimmerFrameLayout;
        this.C = appCompatImageView2;
        this.D = dlsTextView;
    }

    public abstract void Z(in.swiggy.android.bottombar.d dVar);
}

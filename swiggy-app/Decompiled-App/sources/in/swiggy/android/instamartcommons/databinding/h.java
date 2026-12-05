package in.swiggy.android.instamartcommons.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h extends z {
    public static final /* synthetic */ int A = 0;
    public final AppCompatImageView w;
    public final ShimmerFrameLayout x;
    public final DlsTextView y;
    public in.swiggy.android.instamartcommons.imReels.fragment.k z;

    public h(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, ShimmerFrameLayout shimmerFrameLayout, DlsTextView dlsTextView) {
        super(0, view, gVar);
        this.w = appCompatImageView;
        this.x = shimmerFrameLayout;
        this.y = dlsTextView;
    }

    public abstract void Z(in.swiggy.android.instamartcommons.imReels.fragment.k kVar);
}

package in.swiggy.android.bottombar.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends z {
    public static final /* synthetic */ int C = 0;
    public final AppCompatImageView A;
    public in.swiggy.android.bottombar.d B;
    public final androidx.compose.runtime.internal.b w;
    public final ConstraintLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final ShimmerFrameLayout z;

    public e(androidx.databinding.g gVar, View view, androidx.compose.runtime.internal.b bVar, ConstraintLayout constraintLayout, androidx.compose.runtime.internal.b bVar2, ShimmerFrameLayout shimmerFrameLayout, AppCompatImageView appCompatImageView) {
        super(0, view, gVar);
        this.w = bVar;
        this.x = constraintLayout;
        this.y = bVar2;
        this.z = shimmerFrameLayout;
        this.A = appCompatImageView;
    }

    public abstract void Z(in.swiggy.android.bottombar.d dVar);
}

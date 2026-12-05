package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d2 extends androidx.databinding.z {
    public static final /* synthetic */ int C = 0;
    public final ShimmerFrameLayout A;
    public final AppCompatImageView B;
    public final AppCompatImageView w;
    public final ImageCard x;
    public final DlsIcon y;
    public final DlsTextView z;

    public d2(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, ImageCard imageCard, DlsIcon dlsIcon, DlsTextView dlsTextView, ShimmerFrameLayout shimmerFrameLayout, AppCompatImageView appCompatImageView2) {
        super(0, view, gVar);
        this.w = appCompatImageView;
        this.x = imageCard;
        this.y = dlsIcon;
        this.z = dlsTextView;
        this.A = shimmerFrameLayout;
        this.B = appCompatImageView2;
    }
}

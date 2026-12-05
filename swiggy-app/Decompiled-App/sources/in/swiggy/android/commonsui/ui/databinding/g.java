package in.swiggy.android.commonsui.ui.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends z {
    public final FrameLayout A;
    public final ImageView B;
    public final FrameLayout C;
    public final FrameLayout D;
    public final ImageView E;
    public final ImageView F;
    public final StyledPlayerView G;
    public final DlsTextView H;
    public final DefaultTimeBar I;
    public final FrameLayout J;
    public final LinearLayout w;
    public final FrameLayout x;
    public final DlsTextView y;
    public final FrameLayout z;

    public g(androidx.databinding.g gVar, View view, LinearLayout linearLayout, FrameLayout frameLayout, DlsTextView dlsTextView, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView, FrameLayout frameLayout4, FrameLayout frameLayout5, ImageView imageView2, ImageView imageView3, StyledPlayerView styledPlayerView, DlsTextView dlsTextView2, DefaultTimeBar defaultTimeBar, FrameLayout frameLayout6) {
        super(0, view, gVar);
        this.w = linearLayout;
        this.x = frameLayout;
        this.y = dlsTextView;
        this.z = frameLayout2;
        this.A = frameLayout3;
        this.B = imageView;
        this.C = frameLayout4;
        this.D = frameLayout5;
        this.E = imageView2;
        this.F = imageView3;
        this.G = styledPlayerView;
        this.H = dlsTextView2;
        this.I = defaultTimeBar;
        this.J = frameLayout6;
    }
}

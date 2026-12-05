package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l extends z {
    public static final /* synthetic */ int B = 0;
    public final DlsTextView A;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    public l(View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, androidx.databinding.g gVar, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        super(0, view, gVar);
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = appCompatImageView2;
        this.z = constraintLayout;
        this.A = dlsTextView2;
    }
}

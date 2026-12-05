package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends z {
    public static final /* synthetic */ int B = 0;
    public final ConstraintLayout A;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    public c(View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, androidx.databinding.g gVar, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = appCompatImageView2;
        this.z = dlsTextView2;
        this.A = constraintLayout;
    }
}

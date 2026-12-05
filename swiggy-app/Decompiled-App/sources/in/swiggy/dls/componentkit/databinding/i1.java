package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i1 extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    public i1(androidx.databinding.g gVar, View view, ConstraintLayout constraintLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView) {
        super(0, view, gVar);
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = appCompatImageView;
    }
}

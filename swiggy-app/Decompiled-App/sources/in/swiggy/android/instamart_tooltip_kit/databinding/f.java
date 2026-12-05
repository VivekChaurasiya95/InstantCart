package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends z {
    public static final /* synthetic */ int A = 0;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final AppCompatTextView z;

    public f(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        super(0, view, gVar);
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = appCompatTextView;
    }
}

package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends z {
    public static final /* synthetic */ int B = 0;
    public final AppCompatImageView A;
    public final DlsIcon w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    public a(androidx.databinding.g gVar, View view, DlsIcon dlsIcon, DlsTextView dlsTextView, ConstraintLayout constraintLayout, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView) {
        super(0, view, gVar);
        this.w = dlsIcon;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = dlsTextView2;
        this.A = appCompatImageView;
    }
}

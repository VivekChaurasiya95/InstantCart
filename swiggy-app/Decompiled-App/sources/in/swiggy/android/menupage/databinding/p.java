package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p extends androidx.databinding.z {
    public final DlsStrikethroughTextView A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final View G;
    public in.swiggy.android.mvvm.viewmodels.k H;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final LinearLayout z;

    public p(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, ConstraintLayout constraintLayout, DlsTextView dlsTextView2, LinearLayout linearLayout, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5, DlsTextView dlsTextView6, View view2) {
        super(21, view, gVar);
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = dlsTextView2;
        this.z = linearLayout;
        this.A = dlsStrikethroughTextView;
        this.B = appCompatImageView;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.F = dlsTextView6;
        this.G = view2;
    }

    public abstract void Z(in.swiggy.android.mvvm.viewmodels.k kVar);
}

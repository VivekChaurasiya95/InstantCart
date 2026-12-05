package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n0 extends androidx.databinding.z {
    public static final /* synthetic */ int K = 0;
    public final DlsTextView A;
    public final DlsTextView B;
    public final LinearLayout C;
    public final DlsTextView D;
    public final SwiggyEditText E;
    public final AppCompatImageView F;
    public final AppCompatImageView G;
    public final AppCompatImageView H;
    public in.swiggy.android.menupage.viewmodel.s I;
    public in.swiggy.android.menupage.viewmodel.v J;
    public final MaterialCardView w;
    public final ConstraintLayout x;
    public final View y;
    public final DlsIcon z;

    public n0(androidx.databinding.g gVar, View view, MaterialCardView materialCardView, ConstraintLayout constraintLayout, View view2, DlsIcon dlsIcon, DlsTextView dlsTextView, DlsTextView dlsTextView2, LinearLayout linearLayout, DlsTextView dlsTextView3, SwiggyEditText swiggyEditText, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3) {
        super(20, view, gVar);
        this.w = materialCardView;
        this.x = constraintLayout;
        this.y = view2;
        this.z = dlsIcon;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = linearLayout;
        this.D = dlsTextView3;
        this.E = swiggyEditText;
        this.F = appCompatImageView;
        this.G = appCompatImageView2;
        this.H = appCompatImageView3;
    }

    public abstract void Z(in.swiggy.android.menupage.viewmodel.s sVar);

    public abstract void a0(in.swiggy.android.menupage.viewmodel.v vVar);
}

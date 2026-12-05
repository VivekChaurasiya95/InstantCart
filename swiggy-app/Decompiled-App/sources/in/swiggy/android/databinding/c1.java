package in.swiggy.android.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c1 extends androidx.databinding.z {
    public static final /* synthetic */ int C = 0;
    public in.swiggy.android.fragments.outletTiming.d A;
    public Boolean B;
    public final DlsTextView w;
    public final View x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    public c1(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, View view2, ConstraintLayout constraintLayout, DlsTextView dlsTextView2) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = view2;
        this.y = constraintLayout;
        this.z = dlsTextView2;
    }

    public abstract void Z(Boolean bool);

    public abstract void a0(in.swiggy.android.fragments.outletTiming.d dVar);
}

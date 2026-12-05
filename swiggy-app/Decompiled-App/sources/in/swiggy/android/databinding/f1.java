package in.swiggy.android.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f1 extends androidx.databinding.z {
    public static final /* synthetic */ int D = 0;
    public final RecyclerView A;
    public in.swiggy.android.dinersone.dineoutHalfCard.g B;
    public Boolean C;
    public final DlsTextView w;
    public final DlsTextView x;
    public final View y;
    public final ConstraintLayout z;

    public f1(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, DlsTextView dlsTextView2, View view2, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = view2;
        this.z = constraintLayout;
        this.A = recyclerView;
    }

    public abstract void Z(Boolean bool);

    public abstract void a0(in.swiggy.android.dinersone.dineoutHalfCard.g gVar);
}

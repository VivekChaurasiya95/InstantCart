package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u extends androidx.databinding.z {
    public static final /* synthetic */ int z = 0;
    public final View w;
    public final DlsTextView x;
    public final ConstraintLayout y;

    public u(androidx.databinding.g gVar, View view, View view2, DlsTextView dlsTextView, ConstraintLayout constraintLayout) {
        super(0, view, gVar);
        this.w = view2;
        this.x = dlsTextView;
        this.y = constraintLayout;
    }
}

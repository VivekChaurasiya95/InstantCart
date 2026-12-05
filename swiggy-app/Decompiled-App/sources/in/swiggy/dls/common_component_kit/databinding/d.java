package in.swiggy.dls.common_component_kit.databinding;

import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends z {
    public static final /* synthetic */ int B = 0;
    public final RecyclerView A;
    public final DlsTextView w;
    public final View x;
    public final ToggleCrossView y;
    public final View z;

    public d(g gVar, View view, DlsTextView dlsTextView, View view2, ToggleCrossView toggleCrossView, View view3, RecyclerView recyclerView) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = view2;
        this.y = toggleCrossView;
        this.z = view3;
        this.A = recyclerView;
    }
}

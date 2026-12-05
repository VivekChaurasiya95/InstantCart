package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.mxn.GridWidgetOutline;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x extends androidx.databinding.z {
    public static final /* synthetic */ int K = 0;
    public final in.swiggy.android.widget.commons.databinding.d A;
    public final u B;
    public final ImageView C;
    public final FrameLayout D;
    public final View E;
    public final View F;
    public final LinearLayout G;
    public final LinearLayout H;
    public final GridWidgetOutline I;
    public in.swiggy.android.mxn.grid.nativemxn.u J;
    public final androidx.compose.runtime.internal.b w;
    public final ImageView x;
    public final androidx.compose.runtime.internal.b y;
    public final in.swiggy.android.widget.commons.databinding.c z;

    public x(androidx.databinding.g gVar, View view, androidx.compose.runtime.internal.b bVar, ImageView imageView, androidx.compose.runtime.internal.b bVar2, in.swiggy.android.widget.commons.databinding.c cVar, in.swiggy.android.widget.commons.databinding.d dVar, u uVar, ImageView imageView2, FrameLayout frameLayout, View view2, View view3, LinearLayout linearLayout, LinearLayout linearLayout2, GridWidgetOutline gridWidgetOutline) {
        super(9, view, gVar);
        this.w = bVar;
        this.x = imageView;
        this.y = bVar2;
        this.z = cVar;
        this.A = dVar;
        this.B = uVar;
        this.C = imageView2;
        this.D = frameLayout;
        this.E = view2;
        this.F = view3;
        this.G = linearLayout;
        this.H = linearLayout2;
        this.I = gridWidgetOutline;
    }

    public abstract void Z(in.swiggy.android.mxn.grid.nativemxn.u uVar);
}

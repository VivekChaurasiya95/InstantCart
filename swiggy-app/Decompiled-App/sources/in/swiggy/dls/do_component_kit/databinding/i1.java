package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i1 extends androidx.databinding.z {
    public static final /* synthetic */ int F = 0;
    public final RecyclerView A;
    public final StackedImagesView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final View E;
    public final ShapeableImageView w;
    public final DlsTextView x;
    public final View y;
    public final CardContainer z;

    public i1(androidx.databinding.g gVar, View view, ShapeableImageView shapeableImageView, DlsTextView dlsTextView, View view2, CardContainer cardContainer, RecyclerView recyclerView, StackedImagesView stackedImagesView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, View view3) {
        super(0, view, gVar);
        this.w = shapeableImageView;
        this.x = dlsTextView;
        this.y = view2;
        this.z = cardContainer;
        this.A = recyclerView;
        this.B = stackedImagesView;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = view3;
    }
}

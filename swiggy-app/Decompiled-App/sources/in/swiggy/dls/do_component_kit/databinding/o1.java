package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.MapView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.util.ExpandCollapseDlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class o1 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final ShapeableImageView A;
    public final MapView B;
    public final CardView C;
    public final View D;
    public final RecyclerView E;
    public final DlsTextView F;
    public long G;
    public final DlsTextView w;
    public final DlsTextView x;
    public final ShapeableImageView y;
    public final in.swiggy.android.blpathways.databinding.h z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.description_with_limiter_container, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.mapViewParent, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.mapView, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.image, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.address, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.text_with_limiter_recycler_view, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.cta_image, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.additional_info_half_card, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.partition, 10);
    }

    public o1(androidx.databinding.g gVar, View view) {
        in.swiggy.android.blpathways.databinding.h hVar;
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, H);
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[8];
        Object obj = objArrX[1];
        if (obj != null) {
            ExpandCollapseDlsTextView expandCollapseDlsTextView = (ExpandCollapseDlsTextView) ((View) obj);
            hVar = new in.swiggy.android.blpathways.databinding.h(expandCollapseDlsTextView, expandCollapseDlsTextView, 8);
        } else {
            hVar = null;
        }
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) objArrX[5];
        MapView mapView = (MapView) objArrX[4];
        CardView cardView = (CardView) objArrX[3];
        View view2 = (View) objArrX[10];
        RecyclerView recyclerView = (RecyclerView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = shapeableImageView;
        this.z = hVar;
        this.A = shapeableImageView2;
        this.B = mapView;
        this.C = cardView;
        this.D = view2;
        this.E = recyclerView;
        this.F = dlsTextView3;
        this.G = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 1L;
        }
        C();
    }
}

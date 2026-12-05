package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends i1 {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.innerLayout, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.iv_title_logo, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tv_title, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.stacked_images_view, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tv_summary, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.media_card_container, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.rv_media_images, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.divider, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.viewGradient, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.ctaTitle, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.cta_image, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, H);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[11];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        View view2 = (View) objArrX[8];
        super(gVar, view, shapeableImageView, dlsTextView, view2, (CardContainer) objArrX[0], (RecyclerView) objArrX[7], (StackedImagesView) objArrX[4], (DlsTextView) objArrX[5], (DlsTextView) objArrX[3], (View) objArrX[9]);
        this.G = -1L;
        this.z.setTag(null);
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

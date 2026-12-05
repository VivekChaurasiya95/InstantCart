package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public long C;
    public final DlsTextView w;
    public final LinearLayout x;
    public final View y;
    public final ShapeableImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.masthead_title, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_fallback, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.description, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.masthead_image, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.masthead_divider, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        View view2 = (View) objArrX[5];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = linearLayout;
        this.y = view2;
        this.z = shapeableImageView;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = -1L;
        linearLayout.setTag(null);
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
            this.C = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 1L;
        }
        C();
    }
}

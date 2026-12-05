package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DotIndicator w;
    public final ImageView x;
    public final ViewPager2 y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.page_background_image, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.pager, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dot_indicator, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        DotIndicator dotIndicator = (DotIndicator) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[2];
        this.w = dotIndicator;
        this.x = imageView;
        this.y = viewPager2;
        this.z = -1L;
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
            this.z = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 1L;
        }
        C();
    }
}

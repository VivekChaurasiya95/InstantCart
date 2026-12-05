package in.swiggy.android.viewutils.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.c;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.viewutils.f;
import in.swiggy.android.viewutils.h;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray K;
    public final AppCompatImageView A;
    public final AppCompatImageView B;
    public final ShimmerFrameLayout C;
    public final AppCompatImageView D;
    public final AppCompatImageView E;
    public final LinearLayout F;
    public final DlsTextView G;
    public final SwiggyTextView H;
    public final SwiggyTextView I;
    public long J;
    public final View w;
    public final LinearLayout x;
    public final IconTextView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(f.parent_constraint_layout, 2);
        sparseIntArray.put(f.shimmer_container, 3);
        sparseIntArray.put(f.header_container, 4);
        sparseIntArray.put(f.tv_toolbar_title, 5);
        sparseIntArray.put(f.tv_toolbar_dls_title, 6);
        sparseIntArray.put(f.subtitle_linear_layout, 7);
        sparseIntArray.put(f.subtitle_icon_iv, 8);
        sparseIntArray.put(f.tv_toolbar_subtitle, 9);
        sparseIntArray.put(f.search_iv, 10);
        sparseIntArray.put(f.share_iv, 11);
        sparseIntArray.put(f.toolbar_item_iv, 12);
        sparseIntArray.put(f.toolbar_items_container, 13);
        sparseIntArray.put(f.divider_view, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, null, K);
        View view2 = (View) objArrX[14];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        IconTextView iconTextView = (IconTextView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[10];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[11];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[8];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[12];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[9];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[5];
        this.w = view2;
        this.x = linearLayout;
        this.y = iconTextView;
        this.z = frameLayout;
        this.A = appCompatImageView;
        this.B = appCompatImageView2;
        this.C = shimmerFrameLayout;
        this.D = appCompatImageView3;
        this.E = appCompatImageView4;
        this.F = linearLayout2;
        this.G = dlsTextView;
        this.H = swiggyTextView;
        this.I = swiggyTextView2;
        this.J = -1L;
        iconTextView.setTag(null);
        frameLayout.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        if ((j2 & 1) != 0) {
            IconTextView iconTextView = this.y;
            c.W(iconTextView, iconTextView.getResources().getString(h.home_back_button_content_description), this.y.getResources().getString(h.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 1L;
        }
        C();
    }
}

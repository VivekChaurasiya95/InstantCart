package in.swiggy.android.dogallery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.doutils.m;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public final DlsTextView B;
    public final TextButton C;
    public long D;
    public final FrameLayout w;
    public final View x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.parent_constraint_layout, 2);
        sparseIntArray.put(in.swiggy.android.dogallery.e.shimmer_container, 3);
        sparseIntArray.put(in.swiggy.android.dogallery.e.header_container, 4);
        sparseIntArray.put(in.swiggy.android.dogallery.e.tv_toolbar_dls_title, 5);
        sparseIntArray.put(in.swiggy.android.dogallery.e.subtitle_linear_layout, 6);
        sparseIntArray.put(in.swiggy.android.dogallery.e.subtitle_icon_iv, 7);
        sparseIntArray.put(in.swiggy.android.dogallery.e.tv_toolbar_subtitle, 8);
        sparseIntArray.put(in.swiggy.android.dogallery.e.tv_toolbar_description, 9);
        sparseIntArray.put(in.swiggy.android.dogallery.e.fav_lottie_container, 10);
        sparseIntArray.put(in.swiggy.android.dogallery.e.lottie_bg_view, 11);
        sparseIntArray.put(in.swiggy.android.dogallery.e.vertical_list_fav_icon, 12);
        sparseIntArray.put(in.swiggy.android.dogallery.e.share_iv, 13);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_menu_tv, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, null, E);
        FrameLayout frameLayout = (FrameLayout) objArrX[10];
        View view2 = (View) objArrX[11];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        TextButton textButton = (TextButton) objArrX[14];
        this.w = frameLayout;
        this.x = view2;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = textButton;
        this.D = -1L;
        appCompatImageView.setTag(null);
        frameLayout2.setTag(null);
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
            j2 = this.D;
            this.D = 0L;
        }
        if ((j2 & 1) != 0) {
            AppCompatImageView appCompatImageView = this.y;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(m.home_back_button_content_description), this.y.getResources().getString(m.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 1L;
        }
        C();
    }
}

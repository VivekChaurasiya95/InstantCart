package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends z {
    public static final SparseIntArray H;
    public final SwiggyFontTextView A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public long G;
    public final RelativeLayout w;
    public final FrameLayout x;
    public final FrameLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_outline_layout_card_view, 6);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_outline_layout, 7);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_item_add_text, 8);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.customisation_reorder_plus_view, 9);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_customisation_plus_view, 10);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_item_count_increment_decrement_layout, 11);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.view_decrement, 12);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_item_count_text, 13);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.view_plus_1, 14);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.view_plus_2, 15);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.vertical_separator, 16);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_progress_view, 17);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.add_to_cart_customisation_text, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 19, null, H);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[3];
        ImageView imageView = (ImageView) objArrX[4];
        SwiggyFontTextView swiggyFontTextView = (SwiggyFontTextView) objArrX[5];
        View view2 = (View) objArrX[17];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        View view3 = (View) objArrX[16];
        View view4 = (View) objArrX[12];
        View view5 = (View) objArrX[14];
        View view6 = (View) objArrX[15];
        this.w = relativeLayout;
        this.x = frameLayout;
        this.y = frameLayout2;
        this.z = imageView;
        this.A = swiggyFontTextView;
        this.B = view2;
        this.C = view3;
        this.D = view4;
        this.E = view5;
        this.F = view6;
        this.G = -1L;
        relativeLayout.setTag(null);
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        imageView.setTag(null);
        swiggyFontTextView.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        if ((j2 & 1) != 0) {
            RelativeLayout relativeLayout = this.w;
            com.facebook.appevents.c.W(relativeLayout, null, relativeLayout.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
            FrameLayout frameLayout = this.x;
            com.facebook.appevents.c.W(frameLayout, null, frameLayout.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
            FrameLayout frameLayout2 = this.y;
            com.facebook.appevents.c.W(frameLayout2, null, frameLayout2.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
            ImageView imageView = this.z;
            com.facebook.appevents.c.W(imageView, null, imageView.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
            com.facebook.appevents.c.Q(this.A, true);
            if (z.p >= 4) {
                FrameLayout frameLayout3 = this.x;
                frameLayout3.setContentDescription(frameLayout3.getResources().getString(in.swiggy.android.commonsui.ui.n.decrement_quantity));
            }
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

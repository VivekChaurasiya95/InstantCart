package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.z;
import in.swiggy.android.dls.utils.AsyncViewStub;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray H;
    public final FrameLayout A;
    public final NestedScrollView B;
    public final FrameLayout C;
    public final AsyncViewStub D;
    public final FrameLayout E;
    public final LinearLayout F;
    public long G;
    public final ComposeView w;
    public final ComposeView x;
    public final FrameLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.headerContainer, 1);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_toolbar_close, 2);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_toolbar_title, 3);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_scroll_container, 4);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_image_card, 5);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_image, 6);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_compose_body, 7);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_compose_footer, 8);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_shimmer_container, 9);
        sparseIntArray.put(in.swiggy.android.imPdp.m.gift_card_shimmer_stub, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, H);
        ComposeView composeView = (ComposeView) objArrX[7];
        ComposeView composeView2 = (ComposeView) objArrX[8];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[6];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        NestedScrollView nestedScrollView = (NestedScrollView) objArrX[4];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[9];
        AsyncViewStub asyncViewStub = (AsyncViewStub) objArrX[10];
        FrameLayout frameLayout4 = (FrameLayout) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = composeView;
        this.x = composeView2;
        this.y = frameLayout;
        this.z = imageView;
        this.A = frameLayout2;
        this.B = nestedScrollView;
        this.C = frameLayout3;
        this.D = asyncViewStub;
        this.E = frameLayout4;
        this.F = linearLayout;
        this.G = -1L;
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
            j2 = this.G;
            this.G = 0L;
        }
        if ((j2 & 1) != 0) {
            kotlin.jvm.internal.u.f(this.y, true, true);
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

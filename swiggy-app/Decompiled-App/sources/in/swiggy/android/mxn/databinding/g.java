package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.dls.common_component_kit.roundedhexagonwidget.ui.RoundedHexagonFrameLayout;
import in.swiggy.dls.common_component_kit.view.CircleImageView;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends androidx.databinding.z {
    public static final SparseIntArray S;
    public final CircleImageView A;
    public final DlsTextView B;
    public final LinearLayout C;
    public final androidx.compose.runtime.internal.b D;
    public final ConstraintLayout E;
    public final MaterialCardView F;
    public final View G;
    public final View H;
    public final androidx.compose.runtime.internal.b I;
    public final LinearLayout J;
    public final AppCompatImageView K;
    public final AppCompatCheckBox L;
    public final ConstraintLayout M;
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b N;
    public in.swiggy.android.mxn.feature.home.video.f O;
    public EntityMastHeadWidgetItem P;
    public final in.swiggy.android.dochatbot.databinding.b Q;
    public long R;
    public final AutoScrollRecyclerView w;
    public final RoundedHexagonFrameLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.video_card_view, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.rdp_masthead_stub, 3);
        sparseIntArray.put(in.swiggy.android.mxn.k.event_masthead_stub, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.auto_recyler_view, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.video_bottom_gradient, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.video_bottom_view, 7);
        sparseIntArray.put(in.swiggy.android.mxn.k.video_controller_container, 8);
        sparseIntArray.put(in.swiggy.android.mxn.k.video_full_screen_icon, 9);
        sparseIntArray.put(in.swiggy.android.mxn.k.images_number_container, 10);
        sparseIntArray.put(in.swiggy.android.mxn.k.image_count_tv, 11);
        sparseIntArray.put(in.swiggy.android.mxn.k.view_gallery_text, 12);
        sparseIntArray.put(in.swiggy.android.mxn.k.view_gallery_tv, 13);
        sparseIntArray.put(in.swiggy.android.mxn.k.rx_short_info_parent, 14);
        sparseIntArray.put(in.swiggy.android.mxn.k.callout_box, 15);
        sparseIntArray.put(in.swiggy.android.mxn.k.iconImage, 16);
        sparseIntArray.put(in.swiggy.android.mxn.k.iconImageCircle, 17);
    }

    public g(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, S);
        AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) objArrX[5];
        RoundedHexagonFrameLayout roundedHexagonFrameLayout = (RoundedHexagonFrameLayout) objArrX[15];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[16];
        CircleImageView circleImageView = (CircleImageView) objArrX[17];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        LinearLayout linearLayout = (LinearLayout) objArrX[10];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[14];
        View view2 = (View) objArrX[6];
        View view3 = (View) objArrX[7];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[8];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[9];
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[12];
        super(1, view, gVar);
        this.w = autoScrollRecyclerView;
        this.x = roundedHexagonFrameLayout;
        this.y = bVar;
        this.z = appCompatImageView;
        this.A = circleImageView;
        this.B = dlsTextView;
        this.C = linearLayout;
        this.D = bVar2;
        this.E = constraintLayout;
        this.F = materialCardView;
        this.G = view2;
        this.H = view3;
        this.I = bVar3;
        this.J = linearLayout2;
        this.K = appCompatImageView2;
        this.L = appCompatCheckBox;
        this.M = constraintLayout2;
        this.Q = new in.swiggy.android.dochatbot.databinding.b(this, 10);
        this.R = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        constraintLayout.setTag(null);
        bVar3.f6555e = this;
        appCompatCheckBox.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.R |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((in.swiggy.dls.componentkit.rdpmasthead.datamodels.b) obj);
            return true;
        }
        if (221 == i2) {
            a0((in.swiggy.android.mxn.feature.home.video.f) obj);
            return true;
        }
        if (144 != i2) {
            return false;
        }
        Z((EntityMastHeadWidgetItem) obj);
        return true;
    }

    public final void Z(EntityMastHeadWidgetItem entityMastHeadWidgetItem) {
        this.P = entityMastHeadWidgetItem;
        synchronized (this) {
            this.R |= 8;
        }
        c(144);
        C();
    }

    public final void a0(in.swiggy.android.mxn.feature.home.video.f fVar) {
        this.O = fVar;
        synchronized (this) {
            this.R |= 4;
        }
        c(221);
        C();
    }

    public final void c0(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        this.N = bVar;
        synchronized (this) {
            this.R |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[PHI: r2
  0x0039: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:9:0x0020, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        boolean z;
        long j3;
        synchronized (this) {
            j2 = this.R;
            this.R = 0L;
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.N;
        in.swiggy.android.mxn.feature.home.video.f fVar = this.O;
        EntityMastHeadWidgetItem entityMastHeadWidgetItem = this.P;
        if ((j2 & 21) != 0) {
            long j4 = j2 & 20;
            if (j4 == 0) {
                i2 = 0;
            } else {
                boolean z2 = fVar != null;
                if (j4 != 0) {
                    j2 |= z2 ? 64L : 32L;
                }
                if (z2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            ObservableBoolean observableBoolean = fVar != null ? fVar.H : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
        } else {
            i2 = 0;
            z = false;
        }
        if ((j2 & 24) != 0) {
            j3 = 0;
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(144, entityMastHeadWidgetItem);
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(144, entityMastHeadWidgetItem);
            }
        } else {
            j3 = 0;
        }
        if ((18 & j2) != j3) {
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, bVar);
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(225, bVar);
            }
        }
        if ((20 & j2) != j3) {
            if (!this.I.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.I.f6552a, i2);
            }
            if (this.I.m()) {
                ((androidx.databinding.z) this.I.b).N(225, fVar);
            }
        }
        if ((j2 & 21) != j3) {
            in.swiggy.android.discovery.b.P(this.L, z);
        }
        if ((j2 & 16) != j3) {
            AppCompatCheckBox appCompatCheckBox = this.L;
            in.swiggy.android.dochatbot.databinding.b bVar2 = this.Q;
            if (bVar2 == null) {
                appCompatCheckBox.setOnCheckedChangeListener(null);
            } else {
                appCompatCheckBox.setOnCheckedChangeListener(new androidx.databinding.adapters.a(bVar2, 0));
            }
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.D.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.I.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = 16L;
        }
        C();
    }
}

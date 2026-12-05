package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class u2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public c A;
    public long B;
    public final CardView w;
    public final DlsTextView x;
    public final i1 y;
    public in.swiggy.android.mxn.feature.home.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        C = zVar;
        zVar.Q(1, new String[]{"item_multi_creative_video_card"}, new int[]{3}, new int[]{in.swiggy.android.mxn.l.item_multi_creative_video_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.ad_tag_image, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, C, D);
        CardView cardView = (CardView) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        i1 i1Var = (i1) objArrX[3];
        this.w = cardView;
        this.x = dlsTextView;
        this.y = i1Var;
        this.B = -1L;
        cardView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        if (i1Var != null) {
            i1Var.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.mxn.feature.home.b) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        c cVar;
        int i7;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.mxn.feature.home.b bVar = this.z;
        long j5 = 13 & j2;
        c cVar2 = null;
        int i8 = 0;
        if (j5 != 0) {
            if ((j2 & 12) != 0) {
                if (bVar != null) {
                    i4 = bVar.C;
                    i5 = bVar.E;
                    fVar = bVar.x;
                    i7 = bVar.f58949c;
                    i6 = bVar.D;
                    i2 = bVar.B;
                    i3 = bVar.b;
                } else {
                    fVar = null;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i7 = 0;
                    i6 = 0;
                }
                j4 = 12;
                if (fVar != null) {
                    cVar = this.A;
                    if (cVar == null) {
                        cVar = new c(1);
                        this.A = cVar;
                    }
                    cVar.b = fVar;
                } else {
                    cVar = null;
                }
            } else {
                j3 = 0;
                j4 = 12;
                cVar = null;
                fVar = null;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i7 = 0;
                i6 = 0;
            }
            ObservableField observableField = bVar != null ? bVar.H : null;
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            i8 = i7;
            cVar2 = cVar;
        } else {
            j3 = 0;
            j4 = 12;
            str = null;
            fVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0(this.w, cVar2);
            com.facebook.appevents.c.k0(this.w, i8);
            com.facebook.appevents.c.l0(this.w, i3);
            CardView cardView = this.w;
            androidx.compose.foundation.text.contextmenu.internal.z.N(cardView, i5, i6, i4, i2, androidx.databinding.z.n(cardView, in.swiggy.android.imCart.j0.transparent));
            this.y.Z(fVar);
        }
        if (j5 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        this.y.t();
        C();
    }
}

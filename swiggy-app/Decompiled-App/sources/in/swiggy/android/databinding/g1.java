package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 extends f1 {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.item_container, 4);
        sparseIntArray.put(in.swiggy.android.s.linearLayout, 5);
        sparseIntArray.put(in.swiggy.android.s.timings_recycler_view, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        View view2 = (View) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        super(gVar, view, dlsTextView, dlsTextView2, view2, constraintLayout, (RecyclerView) objArrX[6]);
        this.E = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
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
        if (174 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.dinersone.dineoutHalfCard.g) obj);
        return true;
    }

    @Override // in.swiggy.android.databinding.f1
    public final void Z(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 1;
        }
        c(174);
        C();
    }

    @Override // in.swiggy.android.databinding.f1
    public final void a0(in.swiggy.android.dinersone.dineoutHalfCard.g gVar) {
        this.B = gVar;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        TextColor textColor;
        TextColor textColor2;
        String str;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        Boolean bool = this.C;
        in.swiggy.android.dinersone.dineoutHalfCard.g gVar = this.B;
        long j3 = 5 & j2;
        long j4 = j2 & 6;
        String str2 = null;
        if (j4 != 0) {
            ContentBlockV2 contentBlockV2 = gVar != null ? gVar.f41548a : null;
            if (contentBlockV2 != null) {
                doTextInfoV3 = contentBlockV2.f81594a;
                doTextInfoV2 = contentBlockV2.b;
            } else {
                doTextInfoV2 = null;
                doTextInfoV3 = null;
            }
            if (doTextInfoV3 != null) {
                str = doTextInfoV3.f79601a;
                textColor2 = doTextInfoV3.b;
            } else {
                textColor2 = null;
                str = null;
            }
            if (doTextInfoV2 != null) {
                str2 = doTextInfoV2.f79601a;
                textColor = doTextInfoV2.b;
            } else {
                textColor = null;
            }
        } else {
            textColor = null;
            textColor2 = null;
            str = null;
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            this.w.setTextColor(textColor);
            com.bumptech.glide.d.y0(this.x, str);
            this.x.setTextColor(textColor2);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.e(this.y, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 4L;
        }
        C();
    }
}

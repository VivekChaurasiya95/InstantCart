package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.view.SwiggyCustomEllipsisTextView;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.feature.collection.viewmodel.b A;
    public long B;
    public final LinearLayout w;
    public final SwiggyImageView x;
    public final SwiggyCustomEllipsisTextView y;
    public final SwiggyTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.divider, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        SwiggyCustomEllipsisTextView swiggyCustomEllipsisTextView = (SwiggyCustomEllipsisTextView) objArrX[4];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[3];
        this.w = linearLayout;
        this.x = swiggyImageView;
        this.y = swiggyCustomEllipsisTextView;
        this.z = swiggyTextView;
        this.B = -1L;
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
        swiggyImageView.setTag(null);
        swiggyCustomEllipsisTextView.setTag(null);
        swiggyTextView.setTag(null);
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
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.collection.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.viewmodel.b bVar) {
        this.A = bVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int iIntValue;
        int i2;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.b bVar = this.A;
        long j3 = 7 & j2;
        String str4 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || bVar == null) {
                iIntValue = 0;
                i2 = 0;
                str2 = null;
                str3 = null;
            } else {
                str2 = bVar.o;
                iIntValue = ((Number) bVar.f48258i.getF87262a()).intValue();
                str3 = bVar.p;
                i2 = bVar.f48260k;
            }
            ObservableField observableField = bVar != null ? bVar.f48261l : null;
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            str4 = str3;
        } else {
            iIntValue = 0;
            i2 = 0;
            str = null;
            str2 = null;
        }
        if ((j2 & 6) != 0) {
            kotlin.jvm.internal.m.j0(this.w, iIntValue);
            com.facebook.appevents.c.k0(this.x, i2);
            SwiggyCustomEllipsisTextView swiggyCustomEllipsisTextView = this.y;
            swiggyCustomEllipsisTextView.setOriginalText(str4);
            swiggyCustomEllipsisTextView.setText(str4);
            if (com.bumptech.glide.d.a0(str4)) {
                swiggyCustomEllipsisTextView.setNumberOfLines(0);
            }
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if (j3 != 0) {
            com.google.android.play.core.splitinstall.l.K(this.x, str, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 4L;
        }
        C();
    }
}

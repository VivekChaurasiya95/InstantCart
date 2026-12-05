package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.fragments.actionButton.c A;
    public long B;
    public final AppCompatImageView w;
    public final RecyclerView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.recycler_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = recyclerView;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.B = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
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
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.fragments.actionButton.c) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String title;
        Integer num;
        in.swiggy.android.feature.landing.service.a aVar;
        ActionButtonData actionButtonData;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.fragments.actionButton.c cVar = this.A;
        int iF = 0;
        in.swiggy.android.feature.landing.service.a aVar2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                num = null;
            } else {
                ObservableField observableField = cVar != null ? cVar.f51367h : null;
                R(0, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
            }
            if ((j2 & 12) != 0) {
                if (cVar != null) {
                    aVar = new in.swiggy.android.feature.landing.service.a(cVar, 28);
                    actionButtonData = (ActionButtonData) cVar.f51363d.getValue(cVar, in.swiggy.android.fragments.actionButton.c.f51362l[0]);
                } else {
                    actionButtonData = null;
                    aVar = null;
                }
                title = actionButtonData != null ? actionButtonData.getTitle() : null;
            } else {
                j3 = 0;
                title = null;
                aVar = null;
            }
            if ((j2 & 14) != j3) {
                ObservableField observableField2 = cVar != null ? cVar.f51370k : null;
                R(1, observableField2);
                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            }
            aVar2 = aVar;
        } else {
            j3 = 0;
            title = null;
            num = null;
        }
        if ((12 & j2) != j3) {
            com.facebook.appevents.c.o0(this.w, aVar2);
            com.bumptech.glide.d.y0(this.z, title);
        }
        if ((j2 & 14) != j3) {
            kotlin.jvm.internal.m.d(this.w, iF);
        }
        if ((j2 & 13) != j3) {
            ConstraintLayout constraintLayout = this.y;
            if (num == null || constraintLayout == null) {
                return;
            }
            constraintLayout.setBackgroundColor(num.intValue());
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
            this.B = 8L;
        }
        C();
    }
}

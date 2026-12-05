package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final FullWidthButton A;
    public in.swiggy.android.feature.address.dormantNudges.d B;
    public long C;
    public final DlsTextView w;
    public final DlsIcon x;
    public final DlsTextView y;
    public final FullWidthButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.address_info, 6);
        sparseIntArray.put(in.swiggy.android.s.address_annotation_layout, 7);
        sparseIntArray.put(in.swiggy.android.s.illustration, 8);
        sparseIntArray.put(in.swiggy.android.s.dormant_nudge_info, 9);
        sparseIntArray.put(in.swiggy.android.s.guideline, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[5];
        FullWidthButton fullWidthButton2 = (FullWidthButton) objArrX[4];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = dlsTextView2;
        this.z = fullWidthButton;
        this.A = fullWidthButton2;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView2.setTag(null);
        fullWidthButton.setTag(null);
        fullWidthButton2.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.feature.address.dormantNudges.d) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.feature.address.dormantNudges.c cVar;
        in.swiggy.android.dls.button.c cVar2;
        String str;
        Icon icon;
        String str2;
        in.swiggy.android.dls.button.c cVar3;
        in.swiggy.android.feature.address.dormantNudges.c cVar4;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.address.dormantNudges.d dVar = this.B;
        long j3 = 3 & j2;
        if (j3 == 0 || dVar == null) {
            cVar = null;
            cVar2 = null;
            str = null;
            icon = null;
            str2 = null;
            cVar3 = null;
            cVar4 = null;
        } else {
            cVar = dVar.r;
            str = dVar.q;
            icon = dVar.o;
            str2 = dVar.p;
            cVar3 = dVar.n;
            cVar4 = dVar.s;
            cVar2 = dVar.f47646m;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            in.swiggy.android.mvvm.bindingadapters.d.d(this.x, icon);
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.o0(this.z, cVar);
            this.z.setDataModel(cVar3);
            com.facebook.appevents.c.o0(this.A, cVar4);
            this.A.setDataModel(cVar2);
        }
        if ((j2 & 2) != 0) {
            FullWidthButton fullWidthButton = this.z;
            com.facebook.appevents.c.W(fullWidthButton, fullWidthButton.getResources().getString(in.swiggy.android.w.dormant_nudge_change_cta), null, null, null, null);
            FullWidthButton fullWidthButton2 = this.A;
            com.facebook.appevents.c.W(fullWidthButton2, fullWidthButton2.getResources().getString(in.swiggy.android.w.dormant_nudge_continue_cta), null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}

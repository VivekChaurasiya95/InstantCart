package in.swiggy.android.dovoucher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.transition.h;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dovoucher.b.voucher_cart_items_wrapper, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 9, null, F);
        CardContainer cardContainer = (CardContainer) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        super(gVar, view, cardContainer, linearLayout, dlsTextView, dlsTextView2, dlsTextView3, dlsTextView4, (DlsTextView) objArrX[3]);
        this.E = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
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
                this.E |= 1;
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
            this.E |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((k) obj);
        return true;
    }

    @Override // in.swiggy.android.dovoucher.databinding.c
    public final void Z(k kVar) {
        this.D = kVar;
        synchronized (this) {
            this.E |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        in.swiggy.android.dataencryption.c cVar;
        String str4;
        String str5;
        in.swiggy.android.dls.cardcontainer.a aVar;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        k kVar = this.D;
        long j4 = 14;
        boolean z = false;
        in.swiggy.android.dls.cardcontainer.a aVar2 = null;
        if ((15 & j2) != 0) {
            cVar = ((j2 & 12) == 0 || kVar == null) ? null : kVar.q;
            if ((j2 & 13) == 0) {
                aVar = null;
            } else {
                ObservableField observableField = kVar != null ? kVar.f45814k : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = kVar != null ? kVar.p : null;
                j3 = 0;
                R(1, observableField2);
                in.swiggy.android.docombinedinventory.models.a aVar3 = observableField2 != null ? (in.swiggy.android.docombinedinventory.models.a) observableField2.e() : null;
                if (aVar3 != null) {
                    String str6 = aVar3.f45717f;
                    str2 = aVar3.f45716e;
                    str3 = aVar3.b;
                    String str7 = aVar3.f45715d;
                    z = aVar3.f45718g;
                    str4 = str7;
                    str5 = aVar3.f45719h;
                    str = str6;
                }
                aVar2 = aVar;
            } else {
                j3 = 0;
            }
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            aVar2 = aVar;
        } else {
            j3 = 0;
            j4 = 14;
            str = null;
            str2 = null;
            str3 = null;
            cVar = null;
            str4 = null;
            str5 = null;
        }
        if ((13 & j2) != j3) {
            CardContainer cardContainer = this.w;
            cardContainer.getClass();
            if (aVar2 != null) {
                cardContainer.setDataModel(aVar2);
            }
        }
        if ((j2 & 12) != j3) {
            h.S(this.w, Haptic.Weak, cVar);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
            com.bumptech.glide.d.y0(this.y, str2);
            com.bumptech.glide.d.y0(this.z, str3);
            com.bumptech.glide.d.y0(this.A, str);
            com.bumptech.glide.d.y0(this.B, str4);
            com.bumptech.glide.d.y0(this.C, str5);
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
            this.E = 8L;
        }
        C();
    }
}

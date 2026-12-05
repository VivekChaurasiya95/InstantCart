package in.swiggy.android.filters.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.search.facets.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public final AppCompatImageView w;
    public final DlsTextView x;
    public k y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.z = -1L;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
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
        Z((k) obj);
        return true;
    }

    public final void Z(k kVar) {
        this.y = kVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        String str;
        String strP;
        String strI;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        k kVar = this.y;
        long j4 = j2 & 3;
        boolean z2 = false;
        String str2 = null;
        if (j4 != 0) {
            if (kVar != null) {
                str = kVar.f50317m;
                boolean z3 = kVar.f50313i;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = kVar.f50306a;
                if (!z3 ? !((strP = eVar.p()) == null || strP.length() == 0) : !((strI = eVar.i()) == null || StringsKt.T(strI))) {
                    z2 = true;
                }
                boolean z4 = z2;
                z2 = z3;
                z = z4;
            } else {
                z = false;
                str = null;
            }
            if (j4 != 0) {
                j2 = z2 ? j2 | 8 : j2 | 4;
            }
        } else {
            j3 = 0;
            z = false;
            str = null;
        }
        String str3 = ((j2 & 4) == j3 || kVar == null) ? null : (String) kVar.f50315k.getF87262a();
        String str4 = ((j2 & 8) == j3 || kVar == null) ? null : (String) kVar.f50316l.getF87262a();
        long j5 = j2 & 3;
        if (j5 != j3) {
            str2 = z2 ? str4 : str3;
        }
        if (j5 != j3) {
            com.facebook.appevents.c.z0(this.w, z);
            l.K(this.w, str2, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0(this.x, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}

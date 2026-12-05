package in.swiggy.android.accounts.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.accounts.viewmodel.f;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends z {
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public m z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.A = -1L;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((m) obj);
        return true;
    }

    public final void Z(m mVar) {
        R(0, mVar);
        this.z = mVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0E4;
        f fVar;
        f fVar2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        m mVar = this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || mVar == null) {
            function0E4 = null;
            fVar = null;
            fVar2 = null;
        } else {
            function0E4 = mVar.E4();
            fVar = mVar.z3;
            fVar2 = mVar.h3;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, fVar);
            com.facebook.appevents.c.o0(this.x, function0E4);
            com.facebook.appevents.c.o0(this.y, fVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 2L;
        }
        C();
    }
}

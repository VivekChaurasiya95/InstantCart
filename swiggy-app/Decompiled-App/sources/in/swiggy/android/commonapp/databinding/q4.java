package in.swiggy.android.commonapp.databinding;

import android.view.View;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class q4 extends androidx.databinding.z {
    public static final /* synthetic */ int B = 0;
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public String y;
    public String z;

    /* JADX WARN: Illegal instructions before constructor call */
    public q4(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 2, null, null);
        View view = viewArr[0];
        DlsTextView dlsTextView = (DlsTextView) objArrY[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[0];
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (219 == i2) {
            a0((String) obj);
            return true;
        }
        if (199 != i2) {
            return false;
        }
        Z((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.z = str;
        synchronized (this) {
            this.A |= 2;
        }
        c(199);
        C();
    }

    public final void a0(String str) {
        this.y = str;
        synchronized (this) {
            this.A |= 1;
        }
        c(219);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        String str = this.y;
        String str2 = this.z;
        long j3 = 5 & j2;
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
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
            this.A = 4L;
        }
        C();
    }
}

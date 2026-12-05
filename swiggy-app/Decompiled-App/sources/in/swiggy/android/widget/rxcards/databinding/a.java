package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public final DlsTextView w;
    public long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        DlsTextView dlsTextView = (DlsTextView) z.x(gVar, view, 1, null, null)[0];
        this.w = dlsTextView;
        this.x = -1L;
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        long j3 = j2 & 1;
        if (j3 != 0 && j3 != 0) {
            j2 |= androidx.transition.o.b ? 4L : 2L;
        }
        if ((j2 & 1) != 0) {
            kotlin.jvm.internal.m.d(this.w, androidx.transition.o.b ? 0 : 8);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}

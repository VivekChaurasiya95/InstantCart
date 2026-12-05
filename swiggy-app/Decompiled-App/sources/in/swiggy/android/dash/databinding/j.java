package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.github.chrisbanes.photoview.PhotoView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final FrameLayout w;
    public final PhotoView x;
    public in.swiggy.android.dash.expandedImage.a y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.close, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        PhotoView photoView = (PhotoView) objArrX[1];
        this.w = frameLayout;
        this.x = photoView;
        this.A = -1L;
        frameLayout.setTag(null);
        photoView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.z = dlsTextView;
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
        this.y = (in.swiggy.android.dash.expandedImage.a) obj;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        in.swiggy.android.compose.cartcrouton.f fVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dash.expandedImage.a aVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            str = null;
            str2 = null;
            fVar = null;
        } else {
            str = aVar.b;
            str2 = aVar.f40786a;
            fVar = aVar.f40788d;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, fVar);
            com.google.android.play.core.splitinstall.l.K(this.x, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.z, str);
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

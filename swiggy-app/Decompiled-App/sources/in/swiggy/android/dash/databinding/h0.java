package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends androidx.databinding.z {
    public long A;
    public final ImageView w;
    public String x;
    public Function0 y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        this.w = imageView;
        this.A = -1L;
        imageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (29 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (41 != i2) {
            return false;
        }
        a0((String) obj);
        return true;
    }

    public final void Z(Function0 function0) {
        this.y = function0;
        synchronized (this) {
            this.A |= 1;
        }
        c(29);
        C();
    }

    public final void a0(String str) {
        this.x = str;
        synchronized (this) {
            this.A |= 2;
        }
        c(41);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        Function0 function0 = this.y;
        String str = this.x;
        long j3 = 5 & j2;
        if ((j2 & 6) != 0) {
            ImageView imageView = this.w;
            com.google.android.play.core.splitinstall.l.J(imageView, str, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.commonsui.ui.h.delivery_boy_placeholder), BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.z, function0);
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

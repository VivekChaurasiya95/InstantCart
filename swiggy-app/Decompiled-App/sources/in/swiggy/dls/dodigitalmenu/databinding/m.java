package in.swiggy.dls.dodigitalmenu.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends z {
    public long A;
    public final FrameLayout w;
    public final ImageView x;
    public final DLSLottieAnimationView y;
    public in.swiggy.android.dodigitalmenu.model.contextTrigger.a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = frameLayout;
        this.x = imageView;
        this.y = dLSLottieAnimationView;
        this.A = -1L;
        frameLayout.setTag(null);
        imageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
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
        Z((in.swiggy.android.dodigitalmenu.model.contextTrigger.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.model.contextTrigger.a aVar) {
        this.z = aVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int i2;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        boolean z3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodigitalmenu.model.contextTrigger.a aVar = this.z;
        long j3 = j2 & 3;
        String str4 = null;
        int i3 = 0;
        if (j3 != 0) {
            if (aVar != null) {
                z3 = aVar.f45970d;
                str3 = aVar.b;
                str2 = aVar.f45969c;
            } else {
                str2 = null;
                str3 = null;
                z3 = false;
            }
            if (j3 != 0) {
                j2 |= z3 ? 32L : 16L;
            }
            z = !z3;
            int i4 = z3 ? 0 : 8;
            if ((j2 & 3) != 0) {
                j2 = !z3 ? j2 | 128 : j2 | 64;
            }
            int i5 = i4;
            str = str2;
            i2 = i5;
            str4 = str3;
        } else {
            str = null;
            i2 = 0;
            z = false;
        }
        if ((128 & j2) != 0) {
            z2 = !(str4 != null ? str4.isEmpty() : false);
        } else {
            z2 = false;
        }
        long j4 = j2 & 3;
        if (j4 != 0) {
            if (!z) {
                z2 = false;
            }
            if (j4 != 0) {
                j2 |= z2 ? 8L : 4L;
            }
            i3 = z2 ? 0 : 8;
        }
        if ((j2 & 3) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
            ImageView imageView = this.x;
            com.google.android.play.core.splitinstall.l.J(imageView, str4, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.mxn.j.ai_icon), BucketKey$BucketKeyValue.PASSIVE);
            kotlin.jvm.internal.m.d(this.y, i2);
            DLSLottieAnimationView dLSLottieAnimationView = this.y;
            u.v(dLSLottieAnimationView, str, -1, 1, com.bumptech.glide.e.q(dLSLottieAnimationView.getContext(), in.swiggy.android.mxn.j.ai_icon), "DmContextTrigger", null, null, null, null, null, null);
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

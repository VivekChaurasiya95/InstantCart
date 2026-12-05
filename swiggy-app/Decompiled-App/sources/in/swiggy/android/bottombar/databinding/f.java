package in.swiggy.android.bottombar.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.bottombar.q;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends e {
    public static final SparseIntArray E;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(q.image_view_stub, 1);
        sparseIntArray.put(q.lottie_view_stub, 2);
        sparseIntArray.put(q.iv_container, 4);
        sparseIntArray.put(q.shimmer_container, 5);
    }

    public f(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, E);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        super(gVar, view, bVar, constraintLayout, new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]), (ShimmerFrameLayout) objArrX[5], (AppCompatImageView) objArrX[3]);
        this.D = -1L;
        this.w.f6555e = this;
        this.x.setTag(null);
        this.y.f6555e = this;
        this.A.setTag(null);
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
        Z((in.swiggy.android.bottombar.d) obj);
        return true;
    }

    @Override // in.swiggy.android.bottombar.databinding.e
    public final void Z(in.swiggy.android.bottombar.d dVar) {
        this.B = dVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        Drawable drawable;
        String str;
        int i2;
        Drawable drawable2;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.bottombar.d dVar = this.B;
        long j4 = j2 & 3;
        String str4 = null;
        CreativeType creativeType = null;
        int i3 = 0;
        if (j4 != 0) {
            if (dVar != null) {
                creativeType = dVar.f30795j;
                drawable2 = dVar.f30793h;
                str2 = dVar.f30788c;
                str3 = dVar.b;
            } else {
                drawable2 = null;
                str2 = null;
                str3 = null;
            }
            Object[] objArr = creativeType == CreativeType.IMAGE;
            j3 = 0;
            boolean z = creativeType == CreativeType.LOTTIE;
            if (j4 != 0) {
                j2 |= objArr != false ? 8L : 4L;
            }
            if ((j2 & 3) != 0) {
                j2 |= z ? 32L : 16L;
            }
            int i4 = objArr != false ? 0 : 8;
            i2 = z ? 0 : 8;
            drawable = drawable2;
            str4 = str2;
            i3 = i4;
            str = str3;
        } else {
            j3 = 0;
            drawable = null;
            str = null;
            i2 = 0;
        }
        if ((3 & j2) != j3) {
            if (!this.w.m()) {
                m.d((ViewStub) this.w.f6552a, i3);
            }
            if (this.w.m()) {
                ((z) this.w.b).N(225, dVar);
            }
            com.facebook.appevents.c.W(this.x, str4, null, null, null, null);
            if (!this.y.m()) {
                m.d((ViewStub) this.y.f6552a, i2);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, dVar);
            }
            this.A.setImageDrawable(drawable);
            if (z.p >= 4) {
                this.x.setContentDescription(str);
            }
        }
        if ((j2 & 2) != j3) {
            if (this.w.m()) {
                ((z) this.w.b).N(165, this.z);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(165, this.z);
            }
        }
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}

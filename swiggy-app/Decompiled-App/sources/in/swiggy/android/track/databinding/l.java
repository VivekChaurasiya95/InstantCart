package in.swiggy.android.track.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends androidx.databinding.z {
    public final ImageView A;
    public final MaterialCardView B;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.c C;
    public long D;
    public final ImageView w;
    public final MaterialCardView x;
    public final ImageView y;
    public final MaterialCardView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        ImageView imageView = (ImageView) objArrX[6];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[5];
        ImageView imageView2 = (ImageView) objArrX[4];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[3];
        ImageView imageView3 = (ImageView) objArrX[2];
        MaterialCardView materialCardView3 = (MaterialCardView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.x = materialCardView;
        this.y = imageView2;
        this.z = materialCardView2;
        this.A = imageView3;
        this.B = materialCardView3;
        this.D = -1L;
        imageView.setTag(null);
        materialCardView.setTag(null);
        imageView2.setTag(null);
        materialCardView2.setTag(null);
        imageView3.setTag(null);
        materialCardView3.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.widgetvm.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar) {
        this.C = cVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar = this.C;
        long j3 = j2 & 3;
        String str4 = null;
        if (j3 != 0) {
            if (cVar != null) {
                str4 = cVar.t;
                str = cVar.s;
                str3 = cVar.r;
            } else {
                str = null;
                str3 = null;
            }
            z2 = !(str4 != null ? str4.isEmpty() : false);
            z3 = !(str != null ? str.isEmpty() : false);
            str2 = str4;
            str4 = str3;
            z = !(str3 != null ? str3.isEmpty() : false);
        } else {
            str = null;
            z = false;
            z2 = false;
            z3 = false;
            str2 = null;
        }
        if (j3 != 0) {
            ImageView imageView = this.w;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
            com.google.android.play.core.splitinstall.l.K(imageView, str4, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.z0(this.x, z);
            com.google.android.play.core.splitinstall.l.K(this.y, str, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.z0(this.z, z3);
            com.google.android.play.core.splitinstall.l.K(this.A, str2, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.z0(this.B, z2);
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

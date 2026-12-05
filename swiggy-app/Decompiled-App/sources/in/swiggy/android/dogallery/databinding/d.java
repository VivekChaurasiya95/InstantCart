package in.swiggy.android.dogallery.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final SparseIntArray A;
    public final ShapeableImageView w;
    public final AppCompatImageView x;
    public in.swiggy.android.dogallery.ui.gallery.d y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.video_play_icon, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        this.w = shapeableImageView;
        this.x = appCompatImageView;
        this.z = -1L;
        shapeableImageView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        Z((in.swiggy.android.dogallery.ui.gallery.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dogallery.ui.gallery.d dVar) {
        this.y = dVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int i2;
        Drawable drawable;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dogallery.ui.gallery.d dVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || dVar == null) {
            str = null;
            i2 = 0;
            drawable = null;
        } else {
            i2 = dVar.f47118a;
            str = dVar.b;
            drawable = dVar.f47119c;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.k0(this.w, i2);
            com.google.android.play.core.splitinstall.l.J(this.w, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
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

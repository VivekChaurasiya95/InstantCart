package in.swiggy.android.menupage.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public final DLSLottieAnimationView B;
    public in.swiggy.android.menucommons.viewmodel.d C;
    public long D;
    public final ShapeableImageView w;
    public final DlsTextView x;
    public final DlsStrikethroughTextView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.item_detail_card, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, E);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[4];
        ImageView imageView = (ImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = shapeableImageView;
        this.x = dlsTextView;
        this.y = dlsStrikethroughTextView;
        this.z = imageView;
        this.A = dlsTextView2;
        this.B = dLSLottieAnimationView;
        this.D = -1L;
        shapeableImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.menucommons.viewmodel.d) obj;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Drawable drawable;
        String str6;
        int i4;
        int i5;
        int iIntValue;
        String str7;
        String str8;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.menucommons.viewmodel.d dVar = this.C;
        long j4 = 7 & j2;
        long j5 = 6;
        int i6 = 0;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || dVar == null) {
                z = false;
                i4 = 0;
                i5 = 0;
                iIntValue = 0;
                str2 = null;
                str3 = null;
                str7 = null;
                str5 = null;
                str8 = null;
                drawable = null;
            } else {
                str5 = (String) dVar.s.getF87262a();
                str8 = (String) dVar.x.getF87262a();
                i5 = dVar.f56179l;
                iIntValue = ((Number) dVar.u.getF87262a()).intValue();
                drawable = (Drawable) dVar.t.getF87262a();
                str2 = dVar.f56180m;
                z = dVar.o;
                i4 = dVar.f56178k;
                str3 = dVar.n;
                str7 = (String) dVar.w.getF87262a();
            }
            ObservableField observableField = dVar != null ? dVar.r : null;
            R(0, observableField);
            if (observableField != null) {
                str = (String) observableField.e();
                i2 = i4;
                str6 = str7;
                str4 = str8;
                i3 = i5;
                i6 = iIntValue;
            } else {
                i2 = i4;
                str6 = str7;
                str4 = str8;
                i3 = i5;
                i6 = iIntValue;
                str = null;
            }
        } else {
            j3 = 0;
            j5 = 6;
            z = false;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            drawable = null;
            str6 = null;
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.l0(this.w, i6);
            kotlin.jvm.internal.m.d0(this.w, i6);
            com.facebook.appevents.c.z0(this.w, z);
            com.google.android.play.core.splitinstall.l.K(this.w, str4, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.x, str2);
            com.bumptech.glide.d.y0(this.y, str3);
            this.z.setImageDrawable(drawable);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.B, str6, i2, i3, null, "MenuFreebieViewModel", null, null, null, null, null, null);
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str5);
            }
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.A, str);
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
            this.D = 4L;
        }
        C();
    }
}

package in.swiggy.android.track.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.o C;
    public final ConstraintLayout D;
    public long E;
    public final ImageView w;
    public final ImageView x;
    public final DlsTextView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.title_subtitle_container, 7);
        sparseIntArray.put(in.swiggy.android.track.j.title_subtitle_text_container, 8);
        sparseIntArray.put(in.swiggy.android.track.j.end_image_container, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, F);
        ImageView imageView = (ImageView) objArrX[6];
        ImageView imageView2 = (ImageView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ImageView imageView3 = (ImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = imageView2;
        this.y = dlsTextView;
        this.z = imageView3;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        imageView.setTag(null);
        imageView2.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        imageView3.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
        this.C = (in.swiggy.android.track.v4.viewmodels.widgetvm.o) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        in.swiggy.android.track.v4.viewmodels.widgetvm.n nVar;
        Drawable drawable;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z6;
        int iIntValue;
        String str7;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.o oVar = this.C;
        long j3 = j2 & 3;
        int i2 = 0;
        boolean z7 = false;
        String str8 = null;
        if (j3 != 0) {
            if (oVar != null) {
                str8 = oVar.o;
                nVar = new in.swiggy.android.track.v4.viewmodels.widgetvm.n(oVar, 0);
                String str9 = oVar.f67759m;
                boolean z8 = oVar.n;
                iIntValue = ((Number) oVar.w.getF87262a()).intValue();
                str3 = oVar.u;
                z2 = oVar.t;
                z3 = oVar.x;
                str4 = oVar.s;
                str5 = oVar.r;
                z4 = oVar.q;
                z5 = oVar.v;
                str6 = oVar.p;
                drawable = (Drawable) oVar.f67758l.getF87262a();
                str7 = str9;
                z7 = z8;
            } else {
                iIntValue = 0;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                str7 = null;
                nVar = null;
                drawable = null;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
            }
            int i3 = iIntValue;
            str2 = str7;
            z = true;
            str = str8;
            z6 = z7;
            i2 = i3;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            str = null;
            nVar = null;
            drawable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            z6 = false;
        }
        if (j3 != 0) {
            String str10 = str;
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.w, i2);
            com.facebook.appevents.c.o0(this.w, nVar);
            com.facebook.appevents.c.z0(this.w, z3);
            ImageView imageView = this.w;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
            com.google.android.play.core.splitinstall.l.Q(imageView, str5, drawable, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.o0(this.x, nVar);
            com.facebook.appevents.c.z0(this.x, z2);
            com.google.android.play.core.splitinstall.l.Q(this.x, str4, drawable, bucketKey$BucketKeyValue);
            this.y.setText(str3);
            com.facebook.appevents.c.z0(this.y, z5);
            com.facebook.appevents.c.o0(this.D, nVar);
            this.D.setClickable(z);
            com.facebook.appevents.c.z0(this.z, z6);
            com.google.android.play.core.splitinstall.l.Q(this.z, str2, drawable, bucketKey$BucketKeyValue);
            this.A.setText(str6);
            com.facebook.appevents.c.z0(this.A, z4);
            com.bumptech.glide.d.y0(this.B, str10);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 2L;
        }
        C();
    }
}

package in.swiggy.android.instamart_widgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.instamart_widgets.inlinebanner.d C;
    public final ConstraintLayout D;
    public long E;
    public final DlsTextView w;
    public final ImageCard x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.anchor_label, 7);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.anchor_sold_out, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, F);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ImageCard imageCard = (ImageCard) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = imageCard;
        this.y = dlsTextView2;
        this.z = dlsTextView3;
        this.A = dlsTextView4;
        this.B = dlsTextView5;
        this.E = -1L;
        dlsTextView.setTag(null);
        imageCard.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.D = constraintLayout;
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
        this.C = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj;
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
        long j3;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        in.swiggy.android.instamart_widgets.inlinebanner.usecase.c cVarS3;
        String str7;
        String str8;
        String str9;
        boolean z6;
        boolean z7;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.instamart_widgets.inlinebanner.d dVar = this.C;
        long j4 = 3;
        long j5 = j2 & 3;
        String str10 = null;
        if (j5 != 0) {
            if (dVar != null) {
                cVarS3 = dVar.S3();
                hVar = (in.swiggy.android.dls.imageloading.h) dVar.M.getF87262a();
            } else {
                hVar = null;
                cVarS3 = null;
            }
            in.swiggy.android.instamart_widgets.inlinebanner.b bVarM = cVarS3 != null ? cVarS3.m() : null;
            if (bVarM != null) {
                str8 = bVarM.f54633d;
                str9 = bVarM.b;
                z5 = !StringsKt.T(str8);
                str = bVarM.f54634e;
                str2 = bVarM.f54632c;
                z7 = !StringsKt.T(str);
                str3 = bVarM.f54636g;
                z6 = !StringsKt.T(str3);
                str7 = bVarM.f54635f;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str7 = null;
                str8 = null;
                str9 = null;
                z6 = false;
                z5 = false;
                z7 = false;
            }
            z4 = bVarM != null;
            boolean z8 = str9 == null;
            if (j5 != 0) {
                j2 |= z8 ? 8L : 4L;
            }
            z2 = z6;
            z = z7;
            str6 = str9;
            str5 = str8;
            str4 = str7;
            z3 = z8;
        } else {
            j3 = 0;
            j4 = 3;
            hVar = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        long j6 = j2 & j4;
        if (j6 != j3) {
            str10 = z3 ? "" : str6;
        }
        if (j6 != j3) {
            com.bumptech.glide.d.y0(this.w, str);
            com.facebook.appevents.c.z0(this.w, z);
            in.swiggy.android.commonsui.bindingadapters.u.f(this.x, str10, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.y, str3);
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.z, str2);
            com.bumptech.glide.d.y0(this.A, str4);
            com.bumptech.glide.d.y0(this.B, str5);
            com.facebook.appevents.c.z0(this.B, z5);
            com.facebook.appevents.c.z0(this.D, z4);
        }
        if ((j2 & 2) != j3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.y, true);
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

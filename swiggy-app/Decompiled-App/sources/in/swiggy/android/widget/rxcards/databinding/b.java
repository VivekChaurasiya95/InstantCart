package in.swiggy.android.widget.rxcards.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray F;
    public final View A;
    public in.swiggy.android.widget.rxcards.viewmodels.cta.b B;
    public final ConstraintLayout C;
    public in.swiggy.android.splash_revamped.databinding.c D;
    public long E;
    public final View w;
    public final ImageView x;
    public final DlsTextView y;
    public final ImageCard z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.arrow_shape, 4);
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.spacer, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, F);
        View view2 = (View) objArrX[4];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ImageCard imageCard = (ImageCard) objArrX[2];
        View view3 = (View) objArrX[5];
        this.w = view2;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = imageCard;
        this.A = view3;
        this.E = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        imageCard.setTag(null);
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
            this.E |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.widget.rxcards.viewmodels.cta.b) obj;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int iF;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        String str;
        String str2;
        in.swiggy.android.dls.imageloading.h hVar;
        int iF2;
        String text;
        ObservableField observableField;
        String str3;
        in.swiggy.android.dls.imageloading.h hVarM0;
        Integer num;
        ExploreEntity exploreEntity;
        Integer num2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.cta.b bVar = this.B;
        long j3 = 7 & j2;
        int i2 = 0;
        String str4 = null;
        if (j3 != 0) {
            if ((j2 & 6) != 0) {
                if (bVar != null) {
                    cVar = this.D;
                    if (cVar == null) {
                        cVar = new in.swiggy.android.splash_revamped.databinding.c(16);
                        this.D = cVar;
                    }
                    cVar.b = bVar;
                    num = bVar.n;
                    exploreEntity = bVar.f77953k;
                    num2 = bVar.f77955m;
                } else {
                    cVar = null;
                    num = null;
                    exploreEntity = null;
                    num2 = null;
                }
                iF2 = z.F(num);
                iF = z.F(num2);
                text = exploreEntity != null ? exploreEntity.getText() : null;
            } else {
                iF2 = 0;
                iF = 0;
                cVar = null;
                text = null;
            }
            if (bVar != null) {
                str3 = bVar.p;
                hVarM0 = bVar.M0();
                observableField = (ObservableField) bVar.v.getF87262a();
            } else {
                observableField = null;
                str3 = null;
                hVarM0 = null;
            }
            R(0, observableField);
            str2 = observableField != null ? (String) observableField.e() : null;
            i2 = iF2;
            str4 = text;
            hVar = hVarM0;
            str = str3;
        } else {
            iF = 0;
            cVar = null;
            str = null;
            str2 = null;
            hVar = null;
        }
        if ((j2 & 6) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.x, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.x, iF);
            com.bumptech.glide.d.y0(this.y, str4);
            kotlin.jvm.internal.m.c0(i2, this.C);
            kotlin.jvm.internal.m.k0(iF, this.C);
            com.facebook.appevents.c.o0(this.C, cVar);
        }
        if (j3 != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.g(this.z, str, str2, hVar, true, BucketKey$BucketKeyValue.AGGRESSIVE);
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
            this.E = 4L;
        }
        C();
    }
}

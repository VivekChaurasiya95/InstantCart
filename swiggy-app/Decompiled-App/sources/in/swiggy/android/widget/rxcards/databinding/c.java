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
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray F;
    public final View A;
    public in.swiggy.android.widget.rxcards.viewmodels.cta.c B;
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
    public c(androidx.databinding.g gVar, View view) {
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
        this.B = (in.swiggy.android.widget.rxcards.viewmodels.cta.c) obj;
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
        long j3;
        int iS;
        int iS2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        TextStyle textStyle;
        String str;
        String str2;
        in.swiggy.android.dls.imageloading.h hVar;
        int iF;
        String text;
        ObservableField observableField;
        String str3;
        in.swiggy.android.dls.imageloading.h hVarM0;
        ExploreEntity exploreEntity;
        Integer num;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.cta.c cVar2 = this.B;
        long j4 = 7 & j2;
        int i2 = 0;
        String str4 = null;
        if (j4 != 0) {
            if ((j2 & 6) != 0) {
                if (cVar2 != null) {
                    cVar = this.D;
                    if (cVar == null) {
                        cVar = new in.swiggy.android.splash_revamped.databinding.c(17);
                        this.D = cVar;
                    }
                    cVar.b = cVar2;
                    exploreEntity = cVar2.f77953k;
                    textStyle = TextStyle.BODY2_MEDIUM;
                    iS2 = (int) cVar2.r.s(in.swiggy.android.commonsui.ui.g.dimen_148dp);
                    num = cVar2.f77955m;
                    iS = (int) cVar2.r.s(in.swiggy.android.widget.rxcards.c.dimen_129dp);
                } else {
                    iS = 0;
                    iS2 = 0;
                    cVar = null;
                    exploreEntity = null;
                    textStyle = null;
                    num = null;
                }
                text = exploreEntity != null ? exploreEntity.getText() : null;
                iF = z.F(num);
            } else {
                j3 = 0;
                iS = 0;
                iF = 0;
                iS2 = 0;
                text = null;
                cVar = null;
                textStyle = null;
            }
            if (cVar2 != null) {
                str3 = cVar2.p;
                hVarM0 = cVar2.M0();
                observableField = (ObservableField) cVar2.v.getF87262a();
            } else {
                observableField = null;
                str3 = null;
                hVarM0 = null;
            }
            R(0, observableField);
            str2 = observableField != null ? (String) observableField.e() : null;
            i2 = iF;
            str = str3;
            hVar = hVarM0;
            str4 = text;
        } else {
            j3 = 0;
            iS = 0;
            iS2 = 0;
            cVar = null;
            textStyle = null;
            str = null;
            str2 = null;
            hVar = null;
        }
        if ((j2 & 6) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.x, i2);
            com.bumptech.glide.d.y0(this.y, str4);
            DlsTextView dlsTextView = this.y;
            dlsTextView.getClass();
            if (textStyle != null) {
                dlsTextView.setTextStyle(textStyle);
            }
            kotlin.jvm.internal.m.k0(i2, this.C);
            com.facebook.appevents.c.o0(this.C, cVar);
            kotlin.jvm.internal.m.k0(iS, this.z);
            kotlin.jvm.internal.m.c0(iS2, this.z);
        }
        if (j4 != 0) {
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

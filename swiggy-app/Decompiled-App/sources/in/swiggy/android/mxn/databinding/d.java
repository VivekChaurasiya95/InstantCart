package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final AppCompatImageView A;
    public final ConstraintLayout B;
    public final i1 C;
    public in.swiggy.android.mxn.feature.home.a D;
    public c E;
    public long F;
    public final CardView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        zVar.Q(1, new String[]{"item_multi_creative_video_card"}, new int[]{6}, new int[]{in.swiggy.android.mxn.l.item_multi_creative_video_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.ad_tag_image, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, G, H);
        CardView cardView = (CardView) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        i1 i1Var = (i1) objArrX[6];
        this.w = cardView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = appCompatImageView;
        this.B = constraintLayout2;
        this.C = i1Var;
        this.F = -1L;
        cardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout2.setTag(null);
        if (i1Var != null) {
            i1Var.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.mxn.feature.home.a) obj;
        synchronized (this) {
            this.F |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        LabelFont labelFont;
        int i2;
        int i3;
        String str;
        c cVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        int i11;
        String str3;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        c cVar2;
        in.swiggy.android.mxn.feature.home.video.f fVar2;
        String str4;
        LabelFont labelFont2;
        String strF;
        int i21;
        synchronized (this) {
            j2 = this.F;
            j3 = 0;
            this.F = 0L;
        }
        in.swiggy.android.mxn.feature.home.a aVar = this.D;
        long j5 = 14;
        long j6 = j2 & 14;
        long j7 = 12;
        if (j6 != 0) {
            if ((j2 & 12) != 0) {
                if (aVar != null) {
                    int i22 = aVar.P;
                    String str5 = aVar.E;
                    int i23 = aVar.f58937c;
                    int i24 = aVar.Q;
                    int i25 = aVar.M;
                    int i26 = aVar.O;
                    int i27 = aVar.N;
                    String str6 = aVar.F;
                    LabelFont labelFont3 = aVar.H;
                    int i28 = aVar.b;
                    int i29 = aVar.I;
                    int i30 = aVar.R;
                    in.swiggy.android.mxn.feature.home.video.f fVar3 = aVar.A;
                    CollectionDiscoveryCard collectionDiscoveryCard = aVar.f58936a;
                    strF = !StringsKt.T(collectionDiscoveryCard.getThumbnail().getImageId()) ? in.swiggy.android.commons.utils.contextservice.c.f(aVar.f58942h, aVar.M, aVar.N, collectionDiscoveryCard.getThumbnail().getImageId(), null, aVar.S, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE) : null;
                    i20 = aVar.J;
                    i21 = i30;
                    i18 = i23;
                    str3 = str5;
                    i11 = i22;
                    i10 = i29;
                    i17 = i28;
                    labelFont2 = labelFont3;
                    str4 = str6;
                    i16 = i27;
                    i15 = i26;
                    i14 = i25;
                    i13 = i24;
                    fVar2 = fVar3;
                } else {
                    i21 = 0;
                    i20 = 0;
                    fVar2 = null;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    str4 = null;
                    labelFont2 = null;
                    i17 = 0;
                    i10 = 0;
                    i11 = 0;
                    str3 = null;
                    i18 = 0;
                    strF = null;
                }
                i19 = i21;
                if (fVar2 != null) {
                    cVar2 = this.E;
                    if (cVar2 == null) {
                        cVar2 = new c(0);
                        this.E = cVar2;
                    }
                    cVar2.b = fVar2;
                } else {
                    i20 = i20;
                    cVar2 = null;
                }
            } else {
                j2 = j2;
                j3 = 0;
                j5 = 14;
                j7 = 12;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 0;
                i10 = 0;
                i11 = 0;
                i18 = 0;
                i19 = 0;
                i20 = 0;
                cVar2 = null;
                fVar2 = null;
                str4 = null;
                labelFont2 = null;
                str3 = null;
                strF = null;
            }
            ObservableBoolean observableBoolean = aVar != null ? aVar.L : null;
            R(1, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j6 != 0) {
                j2 |= z ? 32L : 16L;
            }
            i12 = z ? 0 : 8;
            i3 = i14;
            i4 = i16;
            labelFont = labelFont2;
            j4 = j2;
            i6 = i19;
            fVar = fVar2;
            i7 = i13;
            str2 = str4;
            str = strF;
            cVar = cVar2;
            i8 = i15;
            i5 = i17;
            i9 = i18;
            i2 = i20;
        } else {
            j3 = 0;
            j5 = 14;
            j7 = 12;
            j4 = j2;
            labelFont = null;
            i2 = 0;
            i3 = 0;
            str = null;
            cVar = null;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            str2 = null;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            str3 = null;
            fVar = null;
            i12 = 0;
        }
        if ((j4 & j7) != j3) {
            c cVar3 = cVar;
            com.facebook.appevents.c.k0(this.w, i9);
            com.facebook.appevents.c.l0(this.w, i5);
            CardView cardView = this.w;
            androidx.compose.foundation.text.contextmenu.internal.z.N(cardView, i6, i7, i11, i8, androidx.databinding.z.n(cardView, in.swiggy.android.imCart.j0.transparent));
            com.bumptech.glide.d.y0(this.y, str2);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.z, i10);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.z, i2);
            com.bumptech.glide.d.y0(this.z, str3);
            in.swiggy.android.mxn.bindingadapters.w.r(this.z, labelFont);
            com.facebook.appevents.c.k0(this.A, i3);
            com.facebook.appevents.c.l0(this.A, i4);
            com.google.android.play.core.splitinstall.l.K(this.A, str, BucketKey$BucketKeyValue.MODERATE_LOW);
            com.facebook.appevents.c.o0(this.B, cVar3);
            this.C.Z(fVar);
        }
        if ((j4 & j5) != j3) {
            kotlin.jvm.internal.m.d(this.x, i12);
        }
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 8L;
        }
        this.C.t();
        C();
    }
}

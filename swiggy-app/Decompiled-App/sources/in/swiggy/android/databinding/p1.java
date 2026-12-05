package in.swiggy.android.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;

/* JADX INFO: loaded from: classes6.dex */
public final class p1 extends androidx.databinding.z {
    public static final /* synthetic */ int E = 0;
    public final DlsTextView A;
    public in.swiggy.android.dinersone.dineoutHalfCard.g B;
    public Boolean C;
    public long D;
    public final DlsTextView w;
    public final View x;
    public final ConstraintLayout y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = constraintLayout;
        this.z = imageView;
        this.A = dlsTextView2;
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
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
        if (174 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.dinersone.dineoutHalfCard.g) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.D |= 1;
        }
        c(174);
        C();
    }

    public final void a0(in.swiggy.android.dinersone.dineoutHalfCard.g gVar) {
        this.B = gVar;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        DoTextInfoV2 doTextInfoV2;
        String str;
        DoTextInfoV2 doTextInfoV3;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        CtaBlock ctaBlock;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        Boolean bool = this.C;
        in.swiggy.android.dinersone.dineoutHalfCard.g gVar = this.B;
        long j3 = 5 & j2;
        long j4 = j2 & 6;
        String str3 = null;
        if (j4 != 0) {
            ContentBlockV2 contentBlockV2 = gVar != null ? gVar.f41548a : null;
            if (contentBlockV2 != null) {
                ctaBlock = contentBlockV2.f81596d;
                doTextInfoV3 = contentBlockV2.f81594a;
                doTextInfoV2 = contentBlockV2.b;
            } else {
                doTextInfoV2 = null;
                ctaBlock = null;
                doTextInfoV3 = null;
            }
            str = ctaBlock != null ? ctaBlock.f81599d : null;
            if (doTextInfoV3 != null) {
                str2 = doTextInfoV3.f79601a;
                textColor = doTextInfoV3.b;
            } else {
                str2 = null;
                textColor = null;
            }
            if (doTextInfoV2 != null) {
                str3 = doTextInfoV2.f79601a;
                textColor2 = doTextInfoV2.b;
            } else {
                textColor2 = null;
            }
        } else {
            doTextInfoV2 = null;
            str = null;
            doTextInfoV3 = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
            DoCkViewUtilsKt.setDoTextInfoV2(this.w, doTextInfoV2);
            this.w.setTextColor(textColor2);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
            com.bumptech.glide.d.y0(this.A, str2);
            DoCkViewUtilsKt.setDoTextInfoV2(this.A, doTextInfoV3);
            this.A.setTextColor(textColor);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.e(this.x, bool);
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

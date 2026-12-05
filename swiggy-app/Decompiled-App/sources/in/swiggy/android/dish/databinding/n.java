package in.swiggy.android.dish.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z {
    public in.swiggy.android.dish.dishviewmodels.m A;
    public Boolean B;
    public long C;
    public final ConstraintLayout w;
    public final MaterialTextView x;
    public final AppCompatImageView y;
    public final MaterialTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        MaterialTextView materialTextView2 = (MaterialTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = materialTextView;
        this.y = appCompatImageView;
        this.z = materialTextView2;
        this.C = -1L;
        constraintLayout.setTag(null);
        materialTextView.setTag(null);
        appCompatImageView.setTag(null);
        materialTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.dish.dishviewmodels.m) obj);
            return true;
        }
        if (168 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.C |= 2;
        }
        c(168);
        C();
    }

    public final void a0(in.swiggy.android.dish.dishviewmodels.m mVar) {
        this.A = mVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x009a A[PHI: r2
  0x009a: PHI (r2v3 long) = (r2v2 long), (r2v11 long) binds: [B:39:0x0083, B:48:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Font font;
        String str;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.m mVar = this.A;
        Boolean bool = this.B;
        long j3 = j2 & 7;
        String str2 = null;
        int i4 = 0;
        if (j3 != 0) {
            z = mVar != null ? mVar.f43622c : false;
            if (j3 != 0) {
                j2 = z ? j2 | 64 : j2 | 32;
            }
            if ((j2 & 5) == 0 || mVar == null) {
                font = null;
                str = null;
                i2 = 0;
            } else {
                Font font2 = Font.DLSGilroyMedium;
                String str3 = mVar.b;
                String str4 = mVar.f43621a;
                i2 = mVar.f43623d;
                str = str3;
                font = font2;
                str2 = str4;
            }
        } else {
            font = null;
            str = null;
            z = false;
            i2 = 0;
        }
        long j4 = j2 & 32;
        if (j4 != 0) {
            if (mVar != null) {
                str2 = mVar.f43621a;
            }
            boolean zIsEmpty = str2 != null ? str2.isEmpty() : false;
            z2 = !zIsEmpty;
            if (j4 != 0) {
                j2 = !zIsEmpty ? j2 | 16 : j2 | 8;
            }
        } else {
            z2 = false;
        }
        boolean zG = (j2 & 16) != 0 ? androidx.databinding.z.G(bool) : false;
        long j5 = 32 & j2;
        if (j5 == 0) {
            i3 = 0;
        } else {
            if (!z2) {
                zG = false;
            }
            if (j5 != 0) {
                j2 |= zG ? 256L : 128L;
            }
            if (zG) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        }
        long j6 = j2 & 7;
        if (j6 != 0) {
            if (z) {
                i3 = 4;
            }
            i4 = i3;
        }
        if (j6 != 0) {
            kotlin.jvm.internal.m.d(this.w, i4);
        }
        if ((j2 & 5) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            MaterialTextView materialTextView = this.x;
            materialTextView.getClass();
            if (font != null) {
                com.moengage.core.internal.repository.e eVar = in.swiggy.android.commonsui.view.fonts.d.b;
                Context context = materialTextView.getContext();
                context.getClass();
                materialTextView.setTypeface(eVar.e(context, font));
            }
            com.bumptech.glide.d.y0(this.z, str2);
            MaterialTextView materialTextView2 = this.z;
            materialTextView2.getClass();
            if (font != null) {
                com.moengage.core.internal.repository.e eVar2 = in.swiggy.android.commonsui.view.fonts.d.b;
                Context context2 = materialTextView2.getContext();
                context2.getClass();
                materialTextView2.setTypeface(eVar2.e(context2, font));
            }
            this.z.setTextColor(i2);
            if (androidx.databinding.z.p >= 21) {
                this.y.setImageTintList(ColorStateList.valueOf(i2));
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        C();
    }
}

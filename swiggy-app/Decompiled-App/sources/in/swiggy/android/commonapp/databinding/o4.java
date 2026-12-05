package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.view.SwiggyTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class o4 extends androidx.databinding.z {
    public boolean A;
    public boolean B;
    public Icon C;
    public int D;
    public long E;
    public final DlsIcon w;
    public final ConstraintLayout x;
    public final SwiggyTextView y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        this.w = dlsIcon;
        this.x = constraintLayout;
        this.y = swiggyTextView;
        this.E = -1L;
        dlsIcon.setTag(null);
        constraintLayout.setTag(null);
        swiggyTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (197 == i2) {
            this.B = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.E |= 1;
            }
            c(197);
            C();
            return true;
        }
        if (85 == i2) {
            this.C = (Icon) obj;
            synchronized (this) {
                this.E |= 2;
            }
            c(85);
            C();
            return true;
        }
        if (198 == i2) {
            this.z = (String) obj;
            synchronized (this) {
                this.E |= 4;
            }
            c(198);
            C();
            return true;
        }
        if (164 == i2) {
            this.A = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.E |= 8;
            }
            c(164);
            C();
            return true;
        }
        if (150 != i2) {
            return false;
        }
        this.D = ((Integer) obj).intValue();
        synchronized (this) {
            this.E |= 16;
        }
        c(150);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a5 A[PHI: r2
  0x00a5: PHI (r2v2 long) = (r2v1 long), (r2v17 long) binds: [B:25:0x0066, B:41:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Drawable drawableQ;
        IconColor iconColor;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        boolean z = this.B;
        Icon icon = this.C;
        String str = this.z;
        boolean z2 = this.A;
        int iN = this.D;
        long j3 = j2 & 41;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j3 != 0) {
            if (j3 != 0) {
                j2 = z ? j2 | 512 : j2 | 256;
            }
            if ((j2 & 33) != 0) {
                j2 |= z ? 2048L : FileUtils.ONE_KB;
            }
            if ((j2 & 33) != 0) {
                f2 = z ? 0.4f : 1.0f;
            }
        }
        float f3 = f2;
        long j4 = j2 & 56;
        IconColor iconColor2 = null;
        if (j4 == 0) {
            drawableQ = null;
        } else {
            if (j4 != 0) {
                j2 = z2 ? j2 | 128 : j2 | 64;
            }
            if ((j2 & 256) != 0) {
                j2 = z2 ? j2 | 8192 : j2 | 4096;
            }
            if ((j2 & 40) != 0) {
                j2 = z2 ? j2 | 32768 : j2 | 16384;
            }
            if ((j2 & 40) != 0) {
                drawableQ = com.bumptech.glide.e.q(this.x.getContext(), z2 ? in.swiggy.android.commonapp.g.bg_address_tag_selected : in.swiggy.android.commonapp.g.bg_address_tag_normal);
            } else {
                drawableQ = null;
            }
        }
        if ((j2 & 256) != r4) {
            if ((j2 & 56) != r4) {
                j2 = z2 ? j2 | 128 : j2 | 64;
            }
            if ((256 & j2) != r4) {
                j2 = z2 ? j2 | 8192 : j2 | 4096;
            }
            if ((j2 & 40) != 0) {
                j2 = z2 ? j2 | 32768 : j2 | 16384;
            }
            iconColor = z2 ? IconColor.SPECIAL_BUTTON_TEXT : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        } else {
            iconColor = null;
        }
        long j5 = 41 & j2;
        if (j5 != r4) {
            iconColor2 = z ? IconColor.TEXT_COLOR_DISABLED : iconColor;
        }
        IconColor iconColor3 = iconColor2;
        long j6 = j2 & 56;
        if (j6 == r4) {
            iN = 0;
        } else if (!z2) {
            iN = androidx.databinding.z.n(this.y, in.swiggy.android.commonsui.ui.f.dark_five);
        }
        if (j5 != r4) {
            com.facebook.appevents.c.d0(this.w, iconColor3);
        }
        if ((34 & j2) != r4) {
            in.swiggy.android.mvvm.bindingadapters.d.d(this.w, icon);
        }
        if ((j2 & 33) != r4) {
            this.x.setAlpha(f3);
        }
        if ((j2 & 40) != r4) {
            this.x.setBackground(drawableQ);
            SwiggyTextView swiggyTextView = this.y;
            if (z2) {
                swiggyTextView.setTextAppearance(in.swiggy.android.commonsui.ui.o.TextBold14sp);
            } else {
                swiggyTextView.setTextAppearance(in.swiggy.android.commonsui.ui.o.TextMedium14spBlackGrape100);
            }
            SwiggyTextView swiggyTextView2 = this.y;
            com.facebook.appevents.c.W(swiggyTextView2, null, swiggyTextView2.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), Boolean.valueOf(z2), null, null);
        }
        if ((j2 & 36) != r4) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if (j6 != r4) {
            this.y.setTextColor(iN);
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
            this.E = 32L;
        }
        C();
    }
}

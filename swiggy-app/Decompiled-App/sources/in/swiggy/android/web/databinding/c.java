package in.swiggy.android.web.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.airbnb.lottie.j;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends z {
    public long A;
    public final DLSLottieAnimationView w;
    public in.swiggy.android.web.loader.a x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = dLSLottieAnimationView;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.z = dlsTextView;
        dlsTextView.setTag(null);
        dLSLottieAnimationView.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.web.loader.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.web.loader.a aVar) {
        this.x = aVar;
        synchronized (this) {
            this.A |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        boolean z;
        boolean z2;
        j jVar;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z3;
        String str;
        int i3;
        int i4;
        Drawable drawable;
        String str2;
        Drawable drawable2;
        int iIntValue;
        int i5;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.web.loader.a aVar = this.x;
        long j6 = 127 & j2;
        long j7 = 96;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 109) != 0) {
                if (aVar != null) {
                    observableField = aVar.f68589d;
                    drawable2 = aVar.f68593h;
                    j4 = 112;
                    observableBoolean = aVar.f68590e;
                    iIntValue = ((Number) aVar.f68595j.getF87262a()).intValue();
                    j5 = 98;
                    i5 = aVar.f68594i;
                    observableField2 = aVar.f68591f;
                } else {
                    j4 = 112;
                    j5 = 98;
                    iIntValue = 0;
                    i5 = 0;
                    drawable2 = null;
                    observableField = null;
                    observableBoolean = null;
                    observableField2 = null;
                }
                R(0, observableField);
                R(2, observableBoolean);
                R(3, observableField2);
                str2 = observableField != null ? (String) observableField.e() : null;
                z2 = observableBoolean != null ? observableBoolean.b : false;
                jVar = observableField2 != null ? (j) observableField2.e() : null;
            } else {
                j4 = 112;
                j5 = 98;
                str2 = null;
                drawable2 = null;
                z2 = false;
                jVar = null;
                iIntValue = 0;
                i5 = 0;
            }
            if ((j2 & 96) == 0 || aVar == null) {
                i2 = 0;
                spannableStringBuilder = null;
            } else {
                i2 = aVar.f68588c;
                spannableStringBuilder = aVar.f68596k;
                f3 = aVar.f68592g;
            }
            if ((j2 & j5) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = aVar != null ? aVar.f68598a : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableBoolean observableBoolean3 = aVar != null ? aVar.f68597l : null;
                j3 = 109;
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                    str = str2;
                    drawable = drawable2;
                    i4 = iIntValue;
                    i3 = i5;
                    f2 = f3;
                }
            } else {
                j3 = 109;
            }
            str = str2;
            drawable = drawable2;
            i4 = iIntValue;
            i3 = i5;
            f2 = f3;
            z = false;
        } else {
            j7 = 96;
            j3 = 109;
            j4 = 112;
            j5 = 98;
            f2 = 0.0f;
            z = false;
            z2 = false;
            jVar = null;
            i2 = 0;
            spannableStringBuilder = null;
            z3 = false;
            str = null;
            i3 = 0;
            i4 = 0;
            drawable = null;
        }
        if ((j2 & j7) != 0) {
            v.A(this.y, i2);
            com.bumptech.glide.d.y0(this.z, spannableStringBuilder);
            if (z.p >= 11) {
                this.w.setScaleX(f2);
                this.w.setScaleY(f2);
            }
        }
        if ((j2 & j5) != 0) {
            ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            constraintLayout.setVisibility(z3 ? 0 : 8);
            if (z3) {
                Object systemService = constraintLayout.getContext().getSystemService("accessibility");
                AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    constraintLayout.announceForAccessibility(constraintLayout.getContentDescription());
                }
            }
        }
        if ((j2 & j4) != 0) {
            com.google.android.gms.common.wrappers.b.e(this.z, z);
        }
        if ((j2 & j3) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            dLSLottieAnimationView.getClass();
            drawable.getClass();
            if (z2) {
                ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
                in.swiggy.android.commonsui.utils.v.e(dLSLottieAnimationView, str, i3, i4, drawable, false, "InstamartLoaderViewModel", true, null, null);
                return;
            }
            Drawable drawable3 = drawable;
            if (jVar != null) {
                ConcurrentHashMap concurrentHashMap2 = in.swiggy.android.commonsui.utils.v.f32681a;
                dLSLottieAnimationView.setImageDrawable(drawable3);
                dLSLottieAnimationView.setComposition(jVar);
                dLSLottieAnimationView.j();
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 64L;
        }
        C();
    }
}

package in.swiggy.android.commonapp.databinding;

import android.text.Html;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class u5 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public in.swiggy.android.dodineoutwidgets.viewmodels.h x;
    public final ConstraintLayout y;
    public com.example.widget_inline_filters.databinding.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.green_tick_icon, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.chevron, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.h hVar) {
        this.x = hVar;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        com.example.widget_inline_filters.databinding.b bVar;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = this.x;
        if ((31 & j2) != 0) {
            long j4 = j2 & 27;
            if (j4 != 0) {
                ObservableBoolean observableBoolean = hVar != null ? hVar.f46800k : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j4 != 0) {
                    j2 = z ? j2 | 64 : j2 | 32;
                }
            } else {
                z = false;
            }
            if ((j2 & 24) == 0 || hVar == null) {
                bVar = null;
            } else {
                bVar = this.z;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(10);
                    this.z = bVar;
                }
                bVar.b = hVar;
            }
            if ((j2 & 28) != 0) {
                ObservableField observableField = hVar != null ? hVar.f46801l : null;
                j3 = 28;
                R(2, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
            } else {
                j3 = 28;
            }
            str = null;
        } else {
            j3 = 28;
            str = null;
            bVar = null;
            z = false;
        }
        if ((j2 & 64) == 0) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean2 = hVar != null ? hVar.f46799j : null;
            R(1, observableBoolean2);
            if (observableBoolean2 != null) {
                z2 = observableBoolean2.b;
            } else {
                z2 = false;
            }
        }
        long j5 = j2 & 27;
        if (j5 == 0 || !z) {
            z2 = false;
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((25 & j2) != 0) {
            ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            if (z) {
                constraintLayout.setTranslationY(constraintLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_48dp));
                constraintLayout.animate().setStartDelay(400L).setDuration(286L).setInterpolator(new in.swiggy.dls.componentkit.snackbar.helpers.a(0.25f, 0.1f, 0.25f, 1.0f)).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).start();
            }
        }
        if ((j2 & 24) != 0) {
            androidx.transition.h.S(this.y, Haptic.Weak, bVar);
        }
        if ((j2 & j3) != 0) {
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            str.getClass();
            dlsTextView.setText(Html.fromHtml(str));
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
            this.A = 16L;
        }
        C();
    }
}

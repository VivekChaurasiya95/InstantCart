package in.swiggy.android.dynamicwidget.shared.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.c;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.android.dw.schema.model.v2.l;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.mxn.feature.dynamicwidget.i;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public final w0 A;
    public long B;
    public final DynamicWidget w;
    public final ImageButton x;
    public e y;
    public final FrameLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DynamicWidget dynamicWidget = (DynamicWidget) objArrX[1];
        ImageButton imageButton = (ImageButton) objArrX[2];
        this.w = dynamicWidget;
        this.x = imageButton;
        this.B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.z = frameLayout;
        frameLayout.setTag(null);
        dynamicWidget.setTag(null);
        imageButton.setTag(null);
        K(view);
        this.A = new w0(this, 12);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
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
            this.B |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((e) obj);
        return true;
    }

    public final void Z(e eVar) {
        this.y = eVar;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0056 A[PHI: r2
  0x0056: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:14:0x0032, B:27:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        int i3;
        i iVarU0;
        int i4;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        e eVar = this.y;
        long j4 = 25;
        l lVar = null;
        int i5 = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || eVar == null) {
                i2 = 0;
                i4 = 0;
            } else {
                i2 = eVar.f58778m;
                i4 = eVar.f58777l;
            }
            long j5 = j2 & 26;
            j3 = 28;
            if (j5 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean = eVar != null ? eVar.U1 : null;
                R(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            if ((j2 & 29) != 0) {
                iVarU0 = eVar != null ? eVar.U0() : null;
                j4 = 25;
                if ((j2 & 25) != 0) {
                    R(0, iVarU0 != null ? iVarU0.A : null);
                }
                if ((j2 & 28) != 0) {
                    ObservableField observableField = iVarU0 != null ? iVarU0.B : null;
                    R(2, observableField);
                    if (observableField != null) {
                        lVar = (l) observableField.e();
                    }
                }
                i5 = i4;
            } else {
                i5 = i4;
            }
            if ((j2 & 24) != 0) {
                m.k0(i5, this.z);
                m.c0(i2, this.z);
                c.k0(this.z, i2);
                c.l0(this.z, i5);
                s.e(this.w, eVar);
            }
            if ((j2 & j4) != 0) {
                DynamicWidget dynamicWidget = this.w;
                dynamicWidget.getClass();
                DynamicWidget.h(dynamicWidget);
            }
            if ((j2 & j3) != 0) {
                s.G(this.w, lVar, iVarU0);
            }
            if ((16 & j2) != 0) {
                c.o0(this.x, this.A);
            }
            if ((j2 & 26) != 0) {
                m.d(this.x, i3);
            }
        }
        j3 = 28;
        i2 = 0;
        i3 = 0;
        iVarU0 = null;
        if ((j2 & 24) != 0) {
            m.k0(i5, this.z);
            m.c0(i2, this.z);
            c.k0(this.z, i2);
            c.l0(this.z, i5);
            s.e(this.w, eVar);
        }
        if ((j2 & j4) != 0) {
            DynamicWidget dynamicWidget2 = this.w;
            dynamicWidget2.getClass();
            DynamicWidget.h(dynamicWidget2);
        }
        if ((j2 & j3) != 0) {
            s.G(this.w, lVar, iVarU0);
        }
        if ((16 & j2) != 0) {
            c.o0(this.x, this.A);
        }
        if ((j2 & 26) != 0) {
            m.d(this.x, i3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 16L;
        }
        C();
    }
}

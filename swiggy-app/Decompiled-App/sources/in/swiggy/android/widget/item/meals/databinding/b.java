package in.swiggy.android.widget.item.meals.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.android.dw.schema.model.v2.l;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.mxn.feature.dynamicwidget.i;
import in.swiggy.android.widget.item.meals.c;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public final DynamicWidget w;
    public c x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(2, view, gVar);
        DynamicWidget dynamicWidget = (DynamicWidget) z.x(gVar, view, 1, null, null)[0];
        this.w = dynamicWidget;
        this.y = -1L;
        dynamicWidget.setTag(null);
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
                this.y |= 1;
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
            this.y |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((c) obj);
        return true;
    }

    public final void Z(c cVar) {
        this.x = cVar;
        synchronized (this) {
            this.y |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        i iVarU0;
        l lVar;
        int i3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        c cVar = this.x;
        int i4 = 0;
        e eVar = null;
        if ((15 & j2) != 0) {
            e eVar2 = cVar != null ? cVar.f74515a : null;
            if ((j2 & 12) == 0 || eVar2 == null) {
                i2 = 0;
                i3 = 0;
            } else {
                i2 = eVar2.f58778m;
                i3 = eVar2.f58777l;
            }
            if (eVar2 != null) {
                iVarU0 = eVar2.U0();
                j3 = 0;
            } else {
                j3 = 0;
                iVarU0 = null;
            }
            if ((j2 & 13) == j3) {
                lVar = null;
            } else {
                ObservableField observableField = iVarU0 != null ? iVarU0.B : null;
                R(0, observableField);
                if (observableField != null) {
                    lVar = (l) observableField.e();
                } else {
                    lVar = null;
                }
            }
            if ((j2 & 14) != j3) {
                R(1, iVarU0 != null ? iVarU0.A : null);
            }
            eVar = eVar2;
            i4 = i3;
        } else {
            j3 = 0;
            i2 = 0;
            iVarU0 = null;
            lVar = null;
        }
        if ((12 & j2) != j3) {
            m.k0(i4, this.w);
            m.c0(i2, this.w);
            s.e(this.w, eVar);
            com.facebook.appevents.c.k0(this.w, i2);
            com.facebook.appevents.c.l0(this.w, i4);
        }
        if ((j2 & 14) != j3) {
            DynamicWidget dynamicWidget = this.w;
            dynamicWidget.getClass();
            DynamicWidget.h(dynamicWidget);
        }
        if ((j2 & 13) != j3) {
            s.G(this.w, lVar, iVarU0);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 8L;
        }
        C();
    }
}

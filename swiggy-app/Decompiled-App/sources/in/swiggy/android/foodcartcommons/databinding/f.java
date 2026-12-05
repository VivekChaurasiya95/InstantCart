package in.swiggy.android.foodcartcommons.databinding;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.w1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final CroutonsHalfCard w;
    public k0 x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        CroutonsHalfCard croutonsHalfCard = (CroutonsHalfCard) z.x(gVar, view, 1, null, null)[0];
        this.w = croutonsHalfCard;
        this.z = -1L;
        croutonsHalfCard.setTag(null);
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
                this.z |= 1;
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
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((k0) obj);
            return true;
        }
        if (203 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.y = z;
        synchronized (this) {
            this.z |= 8;
        }
        c(MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE);
        C();
    }

    public final void a0(k0 k0Var) {
        this.x = k0Var;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[PHI: r2
  0x0041: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x001a, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[PHI: r16
  0x008d: PHI (r16v2 in.swiggy.dls.componentkit.basecrouton.models.z) = (r16v1 in.swiggy.dls.componentkit.basecrouton.models.z), (r16v13 in.swiggy.dls.componentkit.basecrouton.models.z) binds: [B:41:0x0074, B:47:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableField observableField;
        in.swiggy.dls.componentkit.basecrouton.models.z zVar;
        boolean z;
        boolean z2;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        k0 k0Var = this.x;
        boolean z3 = this.y;
        long j3 = j2 & 31;
        if (j3 == 0) {
            observableField = null;
            zVar = null;
        } else {
            if (j3 != 0) {
                j2 = z3 ? j2 | 64 : j2 | 32;
            }
            if ((j2 & 21) != 0) {
                observableField = k0Var != null ? k0Var.O : null;
                R(0, observableField);
                zVar = observableField != null ? (in.swiggy.dls.componentkit.basecrouton.models.z) observableField.e() : null;
            } else {
                observableField = null;
                zVar = null;
            }
        }
        if ((64 & j2) == 0) {
            z = false;
        } else {
            ObservableBoolean observableBoolean = k0Var != null ? k0Var.L : null;
            R(1, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            } else {
                z = false;
            }
        }
        long j4 = j2 & 31;
        if (j4 != 0) {
            if (!z3) {
                z = false;
            }
            if (j4 != 0) {
                j2 = z ? j2 | 256 : j2 | 128;
            }
        } else {
            z = false;
        }
        if ((j2 & 256) == 0) {
            z2 = false;
        } else {
            if (k0Var != null) {
                observableField = k0Var.O;
            }
            R(0, observableField);
            if (observableField != null) {
                zVar = (in.swiggy.dls.componentkit.basecrouton.models.z) observableField.e();
            }
            if (zVar != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        in.swiggy.dls.componentkit.basecrouton.models.z zVar2 = zVar;
        long j5 = j2 & 31;
        if (j5 != 0) {
            if (!z) {
                z2 = false;
            }
            if (j5 != 0) {
                j2 |= z2 ? FileUtils.ONE_KB : 512L;
            }
            i2 = z2 ? 0 : 8;
        } else {
            z2 = false;
            i2 = 0;
        }
        if ((j2 & 16) != 0) {
            CroutonsHalfCard croutonsHalfCard = this.w;
            croutonsHalfCard.getClass();
            View viewFindViewById = croutonsHalfCard.findViewById(in.swiggy.dls.componentkit.g.sheet_root);
            viewFindViewById.getClass();
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).width = 0;
            eVar.L = 2;
            Context context = croutonsHalfCard.getContext();
            context.getClass();
            eVar.R = com.facebook.appevents.c.E(context) ? 0.6f : 1.0f;
            viewFindViewById.setLayoutParams(eVar);
        }
        if ((j2 & 31) != r4) {
            m.d(this.w, i2);
            CroutonsHalfCard croutonsHalfCard2 = this.w;
            croutonsHalfCard2.getClass();
            if (z2) {
                croutonsHalfCard2.post(new w1((Object) croutonsHalfCard2, (Object) k0Var, true, 5));
            }
        }
        if ((j2 & 21) != 0) {
            CroutonsHalfCard croutonsHalfCard3 = this.w;
            croutonsHalfCard3.getClass();
            croutonsHalfCard3.setDataModel(zVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 16L;
        }
        C();
    }
}

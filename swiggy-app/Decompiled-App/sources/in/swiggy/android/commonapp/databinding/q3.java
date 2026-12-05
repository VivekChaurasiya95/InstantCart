package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class q3 extends p3 {
    public static final androidx.work.impl.model.z C;
    public long B;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"dbb_popup_text"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.dbb_popup_text});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, C, null);
        super(gVar, view, (l0) objArrX[2], (DLSLottieAnimationView) objArrX[1], (LinearLayoutCompat) objArrX[0]);
        this.B = -1L;
        l0 l0Var = this.w;
        if (l0Var != null) {
            l0Var.f10148k = this;
        }
        this.x.setTag(null);
        this.y.setTag(null);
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.k) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.p3
    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.k kVar) {
        this.z = kVar;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.dls.bottomhalfcards.c cVar;
        String str;
        Drawable drawable;
        String str2;
        androidx.camera.view.n nVar;
        Drawable drawable2;
        ObservableField observableField;
        String str3;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.k kVar = this.z;
        long j4 = 26;
        boolean z = false;
        androidx.camera.view.n nVar2 = null;
        if ((27 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableBoolean observableBoolean = kVar != null ? kVar.y : null;
                R(0, observableBoolean);
                z = !(observableBoolean != null ? observableBoolean.b : false);
            }
            if ((j2 & 24) == 0 || kVar == null) {
                nVar = null;
                cVar = null;
            } else {
                cVar = kVar.v;
                nVar = kVar.A;
            }
            if ((j2 & 26) != j3) {
                if (kVar != null) {
                    drawable2 = kVar.z;
                    observableField = kVar.x;
                    str3 = kVar.w;
                } else {
                    drawable2 = null;
                    observableField = null;
                    str3 = null;
                }
                R(1, observableField);
                drawable = drawable2;
                str2 = str3;
                str = observableField != null ? (String) observableField.e() : null;
            } else {
                j4 = 26;
                str = null;
                drawable = null;
                str2 = null;
            }
            nVar2 = nVar;
        } else {
            j3 = 0;
            j4 = 26;
            cVar = null;
            str = null;
            drawable = null;
            str2 = null;
        }
        if ((j2 & 24) != j3) {
            this.w.Z(kVar);
            DLSLottieAnimationView dLSLottieAnimationView = this.x;
            dLSLottieAnimationView.getClass();
            nVar2.getClass();
            dLSLottieAnimationView.k();
            dLSLottieAnimationView.c(nVar2);
            this.y.setOnTouchListener(cVar);
        }
        if ((j2 & 25) != j3) {
            this.x.setIsInForeground(z);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str, 0, 0, drawable, str2, null, null, null, null, null, null);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.w.p();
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
        this.w.t();
        C();
    }
}

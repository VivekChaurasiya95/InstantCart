package in.swiggy.android.web.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public long A;
    public final DlsTextView w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.web.loader.d y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = dlsTextView;
        this.x = dLSLottieAnimationView;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.web.loader.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.web.loader.d dVar) {
        this.y = dVar;
        synchronized (this) {
            this.A |= 2;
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
        String str;
        Drawable drawable;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        String str2;
        Drawable drawable2;
        String str3;
        int i4;
        int i5;
        int iIntValue;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.web.loader.d dVar = this.y;
        long j4 = 7 & j2;
        String str4 = null;
        int i6 = 0;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || dVar == null) {
                str2 = null;
                drawable2 = null;
                str3 = null;
                i4 = 0;
                z2 = false;
                i5 = 0;
                iIntValue = 0;
            } else {
                str2 = (String) dVar.f68601d.getF87262a();
                i5 = dVar.f68607j;
                drawable2 = dVar.f68602e;
                str3 = dVar.f68605h;
                iIntValue = ((Number) dVar.f68604g.getF87262a()).intValue();
                i4 = dVar.f68603f;
                z2 = dVar.f68606i;
            }
            ObservableBoolean observableBoolean = dVar != null ? dVar.f68598a : null;
            R(0, observableBoolean);
            i2 = i4;
            z = observableBoolean != null ? observableBoolean.b : false;
            str = str2;
            i6 = i5;
            drawable = drawable2;
            str4 = str3;
            i3 = iIntValue;
        } else {
            j3 = 0;
            str = null;
            drawable = null;
            z = false;
            z2 = false;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 6) != j3) {
            this.z.setBackgroundColor(i6);
            com.bumptech.glide.d.y0(this.w, str4);
            com.google.android.gms.common.wrappers.b.e(this.w, z2);
            u.v(this.x, str, i2, i3, drawable, "QuizLoaderViewModel", null, null, null, null, null, null);
        }
        if (j4 != 0) {
            com.google.android.gms.common.wrappers.b.e(this.z, z);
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
            this.A = 4L;
        }
        C();
    }
}

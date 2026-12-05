package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final LinearLayout A;
    public in.swiggy.android.mxn.feature.home.stores.a B;
    public long C;
    public final IconTextView w;
    public final IconTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.offer1_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        IconTextView iconTextView = (IconTextView) objArrX[1];
        IconTextView iconTextView2 = (IconTextView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        this.w = iconTextView;
        this.x = iconTextView2;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = linearLayout;
        this.C = -1L;
        iconTextView.setTag(null);
        iconTextView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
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
                this.C |= 1;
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
            this.C |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.home.stores.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.home.stores.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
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
        long j4;
        String str;
        boolean z;
        int i2;
        boolean z2;
        String str2;
        int i3;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.mxn.feature.home.stores.a aVar = this.B;
        String str3 = null;
        int i4 = 0;
        z = false;
        boolean z3 = false;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || aVar == null) {
                str2 = null;
                str = null;
                i2 = 0;
                i3 = 0;
            } else {
                str2 = aVar.I;
                str = aVar.J;
                i2 = aVar.L;
                i3 = aVar.M;
            }
            if ((j2 & 13) != j3) {
                j4 = 14;
                ObservableBoolean observableBoolean2 = aVar != null ? aVar.H : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & j4) != j3) {
                    observableBoolean = aVar != null ? aVar.K : null;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                }
                str3 = str2;
                z = z3;
                i4 = i3;
            } else {
                j4 = 14;
            }
            z2 = false;
            if ((j2 & j4) != j3) {
                if (aVar != null) {
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                }
            }
            str3 = str2;
            z = z3;
            i4 = i3;
        } else {
            j3 = 0;
            j4 = 14;
            str = null;
            z = false;
            i2 = 0;
            z2 = false;
        }
        if ((j2 & 12) != j3) {
            this.w.setTextColor(i4);
            this.w.setFontIcon(i2);
            this.x.setTextColor(i4);
            this.x.setFontIcon(i2);
            com.bumptech.glide.d.y0(this.y, str3);
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 13) != j3) {
            com.facebook.appevents.c.z0(this.A, z2);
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
            this.C = 8L;
        }
        C();
    }
}

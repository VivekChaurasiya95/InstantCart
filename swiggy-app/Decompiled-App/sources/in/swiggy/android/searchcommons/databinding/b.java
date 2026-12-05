package in.swiggy.android.searchcommons.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.nux.databinding.d0;
import in.swiggy.android.nux.g;
import in.swiggy.android.searchcommons.k;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z C;
    public final DlsTextView A;
    public long B;
    public in.swiggy.android.searchcommons.error.c w;
    public final d0 x;
    public final FrameLayout y;
    public final a z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        C = zVar;
        zVar.Q(0, new String[]{"v3_error_layout", "layout_gifting_search_error"}, new int[]{2, 3}, new int[]{g.v3_error_layout, k.layout_gifting_search_error});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, C, null);
        this.B = -1L;
        d0 d0Var = (d0) objArrX[2];
        this.x = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.y = frameLayout;
        frameLayout.setTag(null);
        a aVar = (a) objArrX[3];
        this.z = aVar;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.A = dlsTextView;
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
                this.B |= 1;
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
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.searchcommons.error.c cVar = (in.swiggy.android.searchcommons.error.c) obj;
        R(1, cVar);
        this.w = cVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
        return true;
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
        boolean z;
        int i2;
        boolean z2;
        in.swiggy.android.searchcommons.error.b bVar;
        boolean z3;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.searchcommons.error.c cVar = this.w;
        long j4 = 7;
        in.swiggy.android.searchcommons.error.b bVar2 = null;
        int i3 = 0;
        if ((j2 & 7) != 0) {
            long j5 = j2 & 6;
            if (j5 != 0) {
                if (cVar != null) {
                    z3 = !cVar.y.b;
                    bVar = cVar.v;
                    z = cVar.w;
                    str = cVar.x;
                } else {
                    bVar = null;
                    str = null;
                    z = false;
                    z3 = false;
                }
                if (j5 != 0) {
                    j2 |= z3 ? 64L : 32L;
                }
                i2 = z3 ? 0 : 8;
            } else {
                j3 = 0;
                j4 = 7;
                bVar = null;
                str = null;
                z = false;
                i2 = 0;
            }
            ObservableBoolean observableBoolean = cVar != null ? cVar.y : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            if ((j2 & j4) != j3) {
                j2 |= z2 ? 16L : 8L;
            }
            i3 = z2 ? 0 : 8;
            bVar2 = bVar;
        } else {
            j3 = 0;
            j4 = 7;
            str = null;
            z = false;
            i2 = 0;
            z2 = false;
        }
        if ((j2 & j4) != j3) {
            m.d(this.x.f10142e, i3);
            this.x.Z(Boolean.valueOf(z2));
        }
        if ((6 & j2) != j3) {
            this.x.a0(cVar);
            m.d(this.z.f10142e, i2);
            this.z.Z(bVar2);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j2 & 4) != j3) {
            com.facebook.appevents.c.Q(this.y, true);
        }
        this.x.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.x.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 4L;
        }
        this.x.t();
        this.z.t();
        C();
    }
}

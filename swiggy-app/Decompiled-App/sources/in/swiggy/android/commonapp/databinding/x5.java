package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.FlowLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class x5 extends androidx.databinding.z {
    public in.swiggy.android.feature.search.e0 A;
    public long B;
    public final FlowLayout w;
    public final LinearLayout x;
    public final TextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        FlowLayout flowLayout = (FlowLayout) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        TextView textView = (TextView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = flowLayout;
        this.x = linearLayout;
        this.y = textView;
        this.z = dlsTextView;
        this.B = -1L;
        flowLayout.setTag(null);
        linearLayout.setTag(null);
        textView.setTag(null);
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
        Z((in.swiggy.android.feature.search.e0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.e0 e0Var) {
        this.A = e0Var;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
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
        String str;
        String str2;
        ObservableArrayList observableArrayList;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.search.e0 e0Var = this.A;
        long j3 = 26 & j2;
        ObservableArrayList observableArrayList2 = null;
        str = null;
        String str3 = null;
        HashMap mapB = j3 != 0 ? in.swiggy.android.commonapp.a.b() : null;
        if ((31 & j2) != 0) {
            in.swiggy.android.feature.search.nextquery.a aVar = e0Var != null ? e0Var.U2 : null;
            if ((j2 & 25) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.p : null;
                R(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if (j3 != 0) {
                observableArrayList = aVar != null ? aVar.n : null;
                T(1, observableArrayList);
            } else {
                observableArrayList = null;
            }
            if ((j2 & 28) != 0) {
                ObservableField observableField2 = aVar != null ? aVar.o : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                }
            }
            str = str3;
            observableArrayList2 = observableArrayList;
        } else {
            str = null;
            str2 = null;
        }
        if (j3 != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, mapB, observableArrayList2);
        }
        if ((j2 & 25) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(str2);
            }
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 28) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str);
            }
            com.bumptech.glide.d.y0(this.z, str);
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

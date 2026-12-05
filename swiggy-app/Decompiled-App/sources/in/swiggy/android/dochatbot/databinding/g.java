package in.swiggy.android.dochatbot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.viewmodels.q;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray C;
    public in.swiggy.android.dochatbot.viewmodels.e A;
    public long B;
    public final AppCompatImageView w;
    public final View x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dochatbot.d.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        View view2 = (View) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = view2;
        this.y = appCompatImageView2;
        this.z = dlsTextView;
        this.B = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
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
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dochatbot.viewmodels.e) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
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
        Drawable drawable;
        String str;
        in.swiggy.android.dochatbot.viewmodels.d dVar;
        Drawable drawable2;
        in.swiggy.android.dochatbot.viewmodels.e eVar;
        in.swiggy.android.dochatbot.viewmodels.d dVar2;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.dochatbot.viewmodels.e eVar2 = this.A;
        in.swiggy.android.dochatbot.viewmodels.d dVar3 = null;
        drawable = null;
        Drawable drawable3 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                drawable2 = null;
            } else {
                ObservableField observableField = eVar2 != null ? eVar2.f45635i : null;
                R(0, observableField);
                if (observableField != null) {
                    drawable2 = (Drawable) observableField.e();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 12) == 0 || eVar2 == null) {
                str = null;
                dVar = null;
                eVar = null;
                dVar2 = null;
            } else {
                eVar = eVar2.f45634h;
                dVar2 = eVar2.n;
                str = eVar2.f45633g;
                dVar = eVar2.f45639m;
            }
            if ((j2 & 14) != j3) {
                ObservableField observableField2 = eVar2 != null ? eVar2.f45636j : null;
                j4 = 14;
                R(1, observableField2);
                if (observableField2 != null) {
                    drawable3 = (Drawable) observableField2.e();
                }
            } else {
                j4 = 14;
            }
            drawable = drawable3;
            dVar3 = dVar2;
        } else {
            j3 = 0;
            j4 = 14;
            drawable = null;
            str = null;
            dVar = null;
            drawable2 = null;
            eVar = null;
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.w, dVar3);
            com.facebook.appevents.c.o0(this.y, dVar);
            q.c(this.z, str, eVar);
        }
        if ((j2 & j4) != j3) {
            this.w.setImageDrawable(drawable);
        }
        if ((j2 & 13) != j3) {
            this.y.setImageDrawable(drawable2);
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
            this.B = 8L;
        }
        C();
    }
}

package in.swiggy.android.widget.restaurant.commons.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final View x;
    public final DlsTextView y;
    public in.swiggy.android.widget.restaurant.commons.k z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.separator_marker, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = view2;
        this.y = dlsTextView;
        this.A = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.z = kVar;
        synchronized (this) {
            this.A |= 1;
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
        String text;
        Drawable drawable;
        Restaurant restaurant;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.z;
        long j3 = j2 & 3;
        Drawable drawable2 = null;
        if (j3 != 0) {
            if (kVar != null) {
                drawable = kVar.u0;
                restaurant = kVar.f77207a;
            } else {
                drawable = null;
                restaurant = null;
            }
            RxPersonalisationMarker rxPersonalisationMarker = restaurant != null ? restaurant.rxPersonalisationMarker : null;
            Drawable drawable3 = drawable;
            text = rxPersonalisationMarker != null ? rxPersonalisationMarker.getText() : null;
            drawable2 = drawable3;
        } else {
            text = null;
        }
        if (j3 != 0) {
            this.w.setImageDrawable(drawable2);
            com.bumptech.glide.d.y0(this.y, text);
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
            this.A = 2L;
        }
        C();
    }
}

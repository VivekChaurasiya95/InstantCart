package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final AppCompatImageView A;
    public in.swiggy.android.dish.toppicks.c B;
    public final ConstraintLayout C;
    public long D;
    public final AddItemButton w;
    public final DlsTextView x;
    public final DlsStrikethroughTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.card_right_guilde, 7);
        sparseIntArray.put(in.swiggy.android.dish.g.card_bottom_guilde, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, E);
        AddItemButton addItemButton = (AddItemButton) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        this.w = addItemButton;
        this.x = dlsTextView;
        this.y = dlsStrikethroughTextView;
        this.z = dlsTextView2;
        this.A = appCompatImageView;
        this.D = -1L;
        addItemButton.setTag(null);
        dlsTextView.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((CardView) objArrX[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dish.toppicks.c) obj;
        synchronized (this) {
            this.D |= 2;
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
        long j4;
        String str;
        Spanned spanned;
        String str2;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        in.swiggy.android.dls.addbutton.f fVar;
        boolean zD4;
        in.swiggy.android.dish.dishviewmodels.q qVarH4;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.dish.toppicks.c cVar = this.B;
        long j5 = 7 & j2;
        in.swiggy.android.dls.addbutton.f fVar2 = null;
        boolean z3 = false;
        if (j5 != 0) {
            if ((j2 & 6) != 0) {
                if (cVar != null) {
                    fVar = (in.swiggy.android.dls.addbutton.f) cVar.l3.getF87262a();
                    i4 = cVar.t3;
                    z = cVar.z;
                    qVarH4 = cVar.h4();
                    str2 = (String) cVar.w3.getF87262a();
                    i3 = cVar.u3;
                    zD4 = cVar.d4();
                } else {
                    fVar = null;
                    qVarH4 = null;
                    str2 = null;
                    i3 = 0;
                    zD4 = false;
                    i4 = 0;
                    z = false;
                }
                j4 = 6;
                if (qVarH4 != null) {
                    str = qVarH4.f43660k;
                    spanned = qVarH4.f43657h;
                } else {
                    str = null;
                    spanned = null;
                }
                z2 = (str != null ? str.length() : 0) > 0;
            } else {
                j3 = 0;
                j4 = 6;
                str = null;
                spanned = null;
                fVar = null;
                str2 = null;
                i3 = 0;
                zD4 = false;
                i4 = 0;
                z = false;
                z2 = false;
            }
            ObservableInt observableInt = cVar != null ? cVar.x : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            fVar2 = fVar;
            z3 = zD4;
        } else {
            j3 = 0;
            j4 = 6;
            str = null;
            spanned = null;
            str2 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & j4) != j3) {
            this.w.setDataModel(fVar2);
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.y, str);
            com.bumptech.glide.d.y0(this.z, spanned);
            kotlin.jvm.internal.m.c0(i3, this.C);
            kotlin.jvm.internal.m.k0(i4, this.C);
            com.google.android.play.core.splitinstall.l.N(this.A, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if (j5 != 0) {
            this.w.o(i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 4L;
        }
        C();
    }
}

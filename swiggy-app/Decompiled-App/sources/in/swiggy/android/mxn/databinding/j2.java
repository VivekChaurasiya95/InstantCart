package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class j2 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final RecyclerView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public in.swiggy.android.mxn.coloredChips.i z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.headerBarrier, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = recyclerView;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.A = -1L;
        recyclerView.setTag(null);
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
        this.z = (in.swiggy.android.mxn.coloredChips.i) obj;
        synchronized (this) {
            this.A |= 1;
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
        String str2;
        int i2;
        ArrayList arrayList;
        int i3;
        boolean z;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.mxn.coloredChips.i iVar = this.z;
        ArrayList arrayList2 = null;
        String str3 = null;
        HashMap map = (j2 & 2) != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59456h.getF87262a() : null;
        long j4 = j2 & 3;
        int i4 = 0;
        if (j4 != 0) {
            if (iVar != null) {
                str3 = iVar.f58416k;
                z = iVar.f58418m;
                arrayList = iVar.o;
                str2 = iVar.f58417l;
                i3 = iVar.n;
            } else {
                str2 = null;
                arrayList = null;
                i3 = 0;
                z = false;
            }
            if (j4 != 0) {
                j2 |= z ? 8L : 4L;
            }
            i4 = z ? 0 : 8;
            i2 = i3;
            str = str3;
            arrayList2 = arrayList;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            i2 = 0;
        }
        if ((3 & j2) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, arrayList2);
            kotlin.jvm.internal.m.d(this.x, i4);
            com.google.android.play.core.splitinstall.l.K(this.x, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            this.y.setGravity(i2);
            this.y.setText(str);
        }
        if ((j2 & 2) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, false, false, null, null, 0, 0, null, false, null);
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

package in.swiggy.android.filters.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.filterchip.inline.CompactInlineChip;
import in.swiggy.android.dls.filterchip.inline.p;
import in.swiggy.android.n;
import in.swiggy.android.view.filtergroup.k;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final CompactInlineChip w;
    public k x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        CompactInlineChip compactInlineChip = (CompactInlineChip) z.x(gVar, view, 1, null, null)[0];
        this.w = compactInlineChip;
        this.y = -1L;
        compactInlineChip.setTag(null);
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
                this.y |= 1;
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
            this.y |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (k) obj;
        synchronized (this) {
            this.y |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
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
        int i2;
        boolean z;
        String str;
        p pVar;
        String strD;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        k kVar = this.x;
        Function0<Unit> function0 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                ObservableField observableField = kVar != null ? kVar.f68240d : null;
                R(0, observableField);
                if (observableField != null && observableField.e() != null) {
                    defpackage.e.c();
                    return;
                }
            }
            if ((j2 & 12) == 0 || kVar == null) {
                z = false;
                function0 = null;
                pVar = null;
                strD = null;
            } else {
                z = kVar.b;
                pVar = kVar.f68238a;
                strD = kVar.d();
                function0 = kVar.f68239c;
            }
            if ((j2 & 14) == j3) {
                i2 = 0;
            } else {
                ObservableInt observableInt = kVar != null ? kVar.f68242f : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            str = strD;
        } else {
            j3 = 0;
            i2 = 0;
            z = false;
            str = null;
            pVar = null;
        }
        if ((12 & j2) != j3) {
            this.w.setChecked(z);
            CompactInlineChip compactInlineChip = this.w;
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            compactInlineChip.getClass();
            compactInlineChip.setOnClickChip(function0);
            this.w.setDataModel(pVar);
            if (z.p >= 4) {
                this.w.setContentDescription(str);
            }
        }
        if ((j2 & 14) != j3) {
            CompactInlineChip compactInlineChip2 = this.w;
            int i3 = n.f60174a;
            compactInlineChip2.getClass();
            if (i2 != -1) {
                compactInlineChip2.setChecked(false);
            }
        }
        if ((j2 & 13) != j3) {
            CompactInlineChip compactInlineChip3 = this.w;
            WeakHashMap weakHashMap2 = in.swiggy.android.g.f51602a;
            compactInlineChip3.getClass();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 8L;
        }
        C();
    }
}

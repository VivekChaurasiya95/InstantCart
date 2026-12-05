package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final n w;
    public final LinearLayout x;
    public final LinearLayout y;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        B = zVar;
        zVar.Q(0, new String[]{"dineout_restaurant_collection_header"}, new int[]{2}, new int[]{in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_collection_header});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, B, null);
        n nVar = (n) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        this.w = nVar;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.A = -1L;
        if (nVar != null) {
            nVar.f10148k = this;
        }
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a aVar) {
        this.z = aVar;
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
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar;
        ArrayList arrayList;
        int i2;
        int i3;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar;
        boolean z;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a aVar = this.z;
        long j3 = j2 & 6;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar2 = null;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar2 = null;
        if (j3 != 0) {
            if (aVar != null) {
                hVar2 = aVar.f46890e;
                bVar = aVar.f46893h;
                arrayList = aVar.f46894i;
                z = aVar.f46895j;
                i2 = aVar.f46892g;
            } else {
                bVar = null;
                arrayList = null;
                i2 = 0;
                z = false;
            }
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
            i3 = z ? 0 : 8;
            in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar3 = bVar;
            hVar = hVar2;
            bVar2 = bVar3;
        } else {
            hVar = null;
            arrayList = null;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 6) != 0) {
            this.w.Z(bVar2);
            kotlin.jvm.internal.m.d(this.x, i3);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.f(this.x, arrayList, Integer.valueOf(i2));
            LinearLayout linearLayout = this.y;
            linearLayout.getClass();
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.a(linearLayout, hVar, false);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 4L;
        }
        this.w.t();
        C();
    }
}

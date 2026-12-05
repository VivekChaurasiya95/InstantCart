package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends z {
    public in.swiggy.android.widget.rxcards.viewmodels.p w;
    public final RestaurantListItem x;
    public t y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 1, null, null);
        this.z = -1L;
        RestaurantListItem restaurantListItem = (RestaurantListItem) objArrX[0];
        this.x = restaurantListItem;
        restaurantListItem.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.rxcards.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.rxcards.viewmodels.p pVar) {
        this.w = pVar;
        synchronized (this) {
            this.z |= 2;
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
        t tVar;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVarF0;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.p pVar = this.w;
        long j3 = 7 & j2;
        boolean z = false;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || pVar == null) {
                mVarF0 = null;
                tVar = null;
            } else {
                mVarF0 = pVar.F0();
                tVar = this.y;
                if (tVar == null) {
                    tVar = new t(2);
                    this.y = tVar;
                }
                tVar.b = pVar;
            }
            ObservableBoolean observableBoolean = pVar != null ? pVar.f2 : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            mVar = mVarF0;
        } else {
            tVar = null;
        }
        if ((j2 & 6) != 0) {
            this.x.setDataModel(mVar);
            androidx.transition.h.S(this.x, Haptic.Weak, tVar);
        }
        if (j3 != 0) {
            this.x.setFavorite(z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}

package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.EdpBookNowWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public in.swiggy.android.dodineoutwidgets.viewmodels.footer.e w;
    public final FrameLayout x;
    public final EdpBookNowWidget y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        this.z = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
        EdpBookNowWidget edpBookNowWidget = (EdpBookNowWidget) objArrX[1];
        this.y = edpBookNowWidget;
        edpBookNowWidget.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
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
            this.z |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.footer.e) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar) {
        this.w = eVar;
        synchronized (this) {
            this.z |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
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
        boolean z;
        in.swiggy.dls.do_component_kit.dineout.datamodel.a aVar;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar = this.w;
        int i2 = 0;
        in.swiggy.dls.do_component_kit.dineout.datamodel.a aVar2 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                aVar = null;
            } else {
                ObservableField observableField = eVar != null ? eVar.q : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.dls.do_component_kit.dineout.datamodel.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = eVar != null ? eVar.f46783j : null;
                j3 = 0;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
                if ((j2 & 28) != j3) {
                    observableInt = eVar != null ? (ObservableInt) eVar.f46782i.getF87262a() : null;
                    R(2, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    }
                }
                aVar2 = aVar;
            } else {
                j3 = 0;
            }
            z = false;
            if ((j2 & 28) != j3) {
                if (eVar != null) {
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            aVar2 = aVar;
        } else {
            j3 = 0;
            z = false;
        }
        if ((j2 & 28) != j3) {
            kotlin.jvm.internal.m.c0(i2, this.x);
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
        }
        if ((j2 & 25) != j3) {
            this.y.setEdpBookNowDataModel(aVar2);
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
            this.z = 16L;
        }
        C();
    }
}

package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;

/* JADX INFO: loaded from: classes4.dex */
public final class z2 extends androidx.databinding.z {
    public final ImAddressSelectorItem w;
    public in.swiggy.android.discovery.viewmodels.i x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        ImAddressSelectorItem imAddressSelectorItem = (ImAddressSelectorItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = imAddressSelectorItem;
        this.z = -1L;
        imAddressSelectorItem.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.x = (in.swiggy.android.discovery.viewmodels.i) obj;
            synchronized (this) {
                this.z |= 4;
            }
            c(225);
            C();
            return true;
        }
        if (223 != i2) {
            return false;
        }
        this.y = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.z |= 8;
        }
        c(223);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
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
        in.swiggy.dls.componentkit.addressSelector.datamodel.h hVar;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = this.x;
        boolean z = this.y;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar2 = null;
        hVar = null;
        in.swiggy.dls.componentkit.addressSelector.datamodel.h hVar2 = null;
        if ((23 & j2) != 0) {
            if ((j2 & 21) == 0) {
                aVar = null;
            } else {
                ObservableField observableField = iVar != null ? iVar.m0 : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 22) != 0) {
                ObservableField observableField2 = iVar != null ? iVar.n0 : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    hVar2 = (in.swiggy.dls.componentkit.addressSelector.datamodel.h) observableField2.e();
                }
            }
            hVar = hVar2;
            aVar2 = aVar;
        } else {
            hVar = null;
        }
        if ((24 & j2) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 21) != 0) {
            this.w.setDataModel(aVar2);
        }
        if ((j2 & 22) != 0) {
            ImAddressSelectorItem imAddressSelectorItem = this.w;
            imAddressSelectorItem.getClass();
            if (hVar != null) {
                imAddressSelectorItem.q(hVar);
            }
        }
        if ((j2 & 16) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.W(this.w);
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

package in.swiggy.android.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final in.swiggy.android.dish.databinding.z w;
    public final ImageCard x;
    public final in.swiggy.android.widget.restaurant.commons.databinding.i y;
    public in.swiggy.android.feature.menuv2.viewmodel.f z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"layout_dish_v4_info_restaurant_view", "layout_dish_v4_for_pdp"}, new int[]{2, 3}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view, in.swiggy.android.dish.h.layout_dish_v4_for_pdp});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, B, null);
        in.swiggy.android.dish.databinding.z zVar = (in.swiggy.android.dish.databinding.z) objArrX[3];
        ImageCard imageCard = (ImageCard) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.i iVar = (in.swiggy.android.widget.restaurant.commons.databinding.i) objArrX[2];
        this.w = zVar;
        this.x = imageCard;
        this.y = iVar;
        this.A = -1L;
        if (zVar != null) {
            zVar.f10148k = this;
        }
        imageCard.setTag(null);
        linearLayout.setTag(null);
        if (iVar != null) {
            iVar.f10148k = this;
        }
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.menuv2.viewmodel.f fVar = (in.swiggy.android.feature.menuv2.viewmodel.f) obj;
        R(1, fVar);
        this.z = fVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [in.swiggy.android.dls.imageloading.h] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r16v0, types: [androidx.databinding.z, in.swiggy.android.databinding.x1] */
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
        in.swiggy.android.widget.restaurant.commons.k kVar;
        String str;
        String str2;
        ?? r13;
        in.swiggy.android.widget.restaurant.commons.k kVar2;
        in.swiggy.android.dish.dishviewmodels.j jVar;
        String str3;
        String str4;
        Object obj;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.menuv2.viewmodel.f fVar = this.z;
        long j3 = 22 & j2;
        in.swiggy.android.dish.dishviewmodels.j jVar2 = null;
        int i2 = 0;
        if (j3 != 0) {
            if ((j2 & 18) != 0) {
                if (fVar != null) {
                    kVar2 = fVar.O;
                    if (kVar2 == null) {
                        Intrinsics.l("restaurantDetailsDataModel");
                        throw null;
                    }
                    jVar = fVar.N;
                    if (jVar == null) {
                        Intrinsics.l("dishDetailsDataModel");
                        throw null;
                    }
                } else {
                    kVar2 = null;
                    jVar = null;
                }
                if (jVar != null) {
                    str3 = jVar.n;
                    str4 = jVar.f43591m;
                    obj = (in.swiggy.android.dls.imageloading.h) jVar.o.getF87262a();
                } else {
                    str3 = null;
                }
                ObservableInt observableInt = fVar != null ? fVar.U : null;
                R(2, observableInt);
                i2 = observableInt != null ? observableInt.b : 0;
                kVar = kVar2;
                jVar2 = jVar;
                str2 = str3;
                str = str4;
                r13 = obj;
            } else {
                kVar2 = null;
                jVar = null;
                str3 = null;
            }
            str4 = str3;
            obj = str4;
            if (fVar != null) {
            }
            R(2, observableInt);
            if (observableInt != null) {
            }
            kVar = kVar2;
            jVar2 = jVar;
            str2 = str3;
            str = str4;
            r13 = obj;
        } else {
            kVar = null;
            str = null;
            str2 = null;
            r13 = 0;
        }
        if ((j2 & 18) != 0) {
            this.w.Z(jVar2);
            in.swiggy.android.commonsui.bindingadapters.u.g(this.x, str, str2, r13, false, BucketKey$BucketKeyValue.AGGRESSIVE);
            this.y.Z(kVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.k0(this.x, i2);
        }
        this.y.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.y.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        this.y.t();
        this.w.t();
        C();
    }
}

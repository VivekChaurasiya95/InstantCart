package in.swiggy.android.overlays.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.overlays.f;
import in.swiggy.android.overlays.h;
import in.swiggy.dls.componentkit.basecrouton.models.i;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final CroutonView w;
    public final FrameLayout x;
    public final androidx.compose.runtime.internal.b y;
    public in.swiggy.android.overlays.trackCrouton.ui.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(f.stub_crouton_dark, 2);
    }

    public a(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 3, null, B);
        CroutonView croutonView = (CroutonView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(2, view, gVar);
        this.w = croutonView;
        this.x = frameLayout;
        this.y = bVar;
        this.A = -1L;
        croutonView.setTag(null);
        frameLayout.setTag(null);
        bVar.f6555e = this;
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (111 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.overlays.trackCrouton.ui.b) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(111);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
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
        int i2;
        i iVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.overlays.trackCrouton.ui.b bVar = this.z;
        i iVar2 = null;
        boolean z = false;
        if ((15 & j2) == 0) {
            i2 = 0;
        } else {
            if ((j2 & 13) == 0) {
                iVar = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f61575h : null;
                R(0, observableField);
                if (observableField != null) {
                    iVar = (i) observableField.e();
                } else {
                    iVar = null;
                }
            }
            long j3 = j2 & 14;
            if (j3 != 0) {
                ObservableBoolean observableBoolean = bVar != null ? bVar.r : null;
                R(1, observableBoolean);
                boolean z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j3 != 0) {
                    j2 |= z2 ? 32L : 16L;
                }
                int i3 = z2 ? 0 : 8;
                boolean z3 = !z2;
                iVar2 = iVar;
                i2 = i3;
                z = z3;
            } else {
                iVar2 = iVar;
                i2 = 0;
            }
        }
        if ((14 & j2) != 0) {
            com.google.android.gms.common.wrappers.b.e(this.w, z);
            if (!this.y.m()) {
                m.d((ViewStub) this.y.f6552a, i2);
            }
        }
        if ((8 & j2) != 0) {
            in.swiggy.android.widget.clustercard.di.a.F(this.w);
            FrameLayout frameLayout = this.x;
            com.facebook.appevents.c.W(frameLayout, frameLayout.getResources().getString(h.accessibility_go_to_track_page), null, null, null, null);
        }
        if ((j2 & 13) != 0) {
            this.w.setDataModel(iVar2);
        }
        if ((j2 & 12) != 0 && this.y.m()) {
            ((z) this.y.b).N(111, bVar);
        }
        z zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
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
            this.A = 8L;
        }
        C();
    }
}

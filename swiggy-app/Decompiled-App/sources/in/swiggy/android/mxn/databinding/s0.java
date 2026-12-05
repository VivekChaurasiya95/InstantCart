package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public in.swiggy.android.mxn.grid.viewmodels.w A;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g B;
    public long C;
    public final MaterialCardView w;
    public final View x;
    public final LinearLayout y;
    public final i1 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        D = zVar;
        zVar.Q(1, new String[]{"item_multi_creative_video_card"}, new int[]{2}, new int[]{in.swiggy.android.mxn.l.item_multi_creative_video_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.gradientOverlay, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, D, E);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        View view2 = (View) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        i1 i1Var = (i1) objArrX[2];
        this.w = materialCardView;
        this.x = view2;
        this.y = linearLayout;
        this.z = i1Var;
        this.C = -1L;
        materialCardView.setTag(null);
        linearLayout.setTag(null);
        if (i1Var != null) {
            i1Var.f10148k = this;
        }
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mxn.grid.viewmodels.w) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int iIntValue;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        int i2;
        int iIntValue2;
        int i3;
        com.google.android.material.shape.o oVar;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        GridGyroConfig gridGyroConfig;
        in.swiggy.dls.componentkit.scenes.datamodel.h hVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.w wVar = this.A;
        long j3 = j2 & 6;
        if (j3 == 0 || wVar == null) {
            iIntValue = 0;
            fVar = null;
            i2 = 0;
            iIntValue2 = 0;
            i3 = 0;
            oVar = null;
            gVar = null;
            gridGyroConfig = null;
            hVar = null;
        } else {
            iIntValue = ((Number) wVar.I.getF87262a()).intValue();
            fVar = wVar.A;
            i2 = wVar.f59720c;
            gVar = this.B;
            if (gVar == null) {
                gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(29);
                this.B = gVar;
            }
            gVar.b = wVar;
            gridGyroConfig = wVar.y;
            iIntValue2 = ((Number) wVar.H.getF87262a()).intValue();
            hVar = (in.swiggy.dls.componentkit.scenes.datamodel.h) wVar.J.getF87262a();
            i3 = wVar.b;
            oVar = (com.google.android.material.shape.o) wVar.G.getF87262a();
        }
        if (j3 != 0) {
            this.w.setShapeAppearanceModel(oVar);
            this.w.setStrokeColor(iIntValue2);
            in.swiggy.android.swiggylynx.utils.f.M(this.w, iIntValue);
            in.swiggy.android.mxn.bindingadapters.c0.i(this.w, hVar);
            in.swiggy.android.mxn.bindingadapters.w.e(this.w, gridGyroConfig);
            com.facebook.appevents.c.o0(this.y, gVar);
            com.facebook.appevents.c.k0(this.y, i2);
            com.facebook.appevents.c.l0(this.y, i3);
            this.z.Z(fVar);
        }
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        this.z.t();
        C();
    }
}

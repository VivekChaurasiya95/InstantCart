package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public final FrameLayout A;
    public final AppCompatImageView B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g C;
    public long D;
    public in.swiggy.android.mxn.grid.viewmodels.m w;
    public final f0 x;
    public final FrameLayout y;
    public final w1 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        E = zVar;
        zVar.Q(0, new String[]{"grid_image_item", "layout_sla_tag"}, new int[]{3, 4}, new int[]{in.swiggy.android.mxn.l.grid_image_item, in.swiggy.android.mxn.l.layout_sla_tag});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, E, null);
        this.D = -1L;
        f0 f0Var = (f0) objArrX[3];
        this.x = f0Var;
        if (f0Var != null) {
            f0Var.f10148k = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.y = frameLayout;
        frameLayout.setTag(null);
        w1 w1Var = (w1) objArrX[4];
        this.z = w1Var;
        if (w1Var != null) {
            w1Var.f10148k = this;
        }
        FrameLayout frameLayout2 = (FrameLayout) objArrX[1];
        this.A = frameLayout2;
        frameLayout2.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        this.B = appCompatImageView;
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.w = (in.swiggy.android.mxn.grid.viewmodels.m) obj;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float fFloatValue;
        float f2;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        String text;
        String str;
        long j4;
        boolean z2;
        float f3;
        boolean z3;
        GridImageItem gridImageItem;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.m mVar = this.w;
        long j5 = 7;
        long j6 = j2 & 7;
        long j7 = 6;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            long j8 = j2 & 6;
            if (j8 != 0) {
                if (mVar != null) {
                    gridImageItem = mVar.f59648k;
                    i5 = mVar.r2;
                    i6 = mVar.j2;
                    gVar = this.C;
                    if (gVar == null) {
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(22);
                        this.C = gVar;
                    }
                    gVar.b = mVar;
                    f3 = mVar.i2;
                    z3 = mVar.l2;
                    i3 = mVar.p;
                    i4 = mVar.o;
                    fFloatValue = ((Number) mVar.p2.getF87262a()).floatValue();
                    str = (String) mVar.q2.getF87262a();
                    f2 = mVar.h2;
                } else {
                    f3 = 0.0f;
                    fFloatValue = 0.0f;
                    f2 = 0.0f;
                    gVar = null;
                    z3 = false;
                    i3 = 0;
                    i4 = 0;
                    gridImageItem = null;
                    str = null;
                    i5 = 0;
                    i6 = 0;
                }
                if (j8 != 0) {
                    j2 |= z3 ? 16L : 8L;
                }
                OverlayIcon overlayIcon = gridImageItem != null ? gridImageItem.getOverlayIcon() : null;
                boolean z4 = i5 != 0;
                i2 = z3 ? 8 : 0;
                CTA cta = overlayIcon != null ? overlayIcon.getCta() : null;
                if (cta != null) {
                    text = cta.getText();
                    boolean z5 = z4;
                    f4 = f3;
                    z = z5;
                } else {
                    boolean z6 = z4;
                    f4 = f3;
                    z = z6;
                    text = null;
                }
            } else {
                j3 = 0;
                j5 = 7;
                j7 = 6;
                fFloatValue = 0.0f;
                f2 = 0.0f;
                gVar = null;
                z = false;
                i2 = 0;
                i3 = 0;
                text = null;
                i4 = 0;
                str = null;
                i5 = 0;
                i6 = 0;
            }
            long j9 = j2;
            ObservableBoolean observableBoolean = mVar != null ? mVar.V1 : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            j4 = j9;
        } else {
            j3 = 0;
            j5 = 7;
            j7 = 6;
            fFloatValue = 0.0f;
            f2 = 0.0f;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            gVar = null;
            text = null;
            str = null;
            j4 = j2;
            z2 = false;
        }
        if ((j4 & j7) != j3) {
            this.x.Z(mVar);
            kotlin.jvm.internal.m.k0(i4, this.y);
            kotlin.jvm.internal.m.c0(i3, this.y);
            kotlin.jvm.internal.m.j0(this.z.f10142e, f4);
            kotlin.jvm.internal.m.e0(this.z.f10142e, f2);
            kotlin.jvm.internal.m.d(this.z.f10142e, i2);
            View view = this.z.f10142e;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = i6;
            }
            this.z.Z(mVar);
            com.facebook.appevents.c.o0(this.A, gVar);
            com.facebook.appevents.c.z0(this.A, z);
            FrameLayout frameLayout = this.A;
            frameLayout.getClass();
            ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.gravity = i5;
            }
            com.google.android.play.core.splitinstall.l.G(this.B, str, -1.0f, fFloatValue, BucketKey$BucketKeyValue.MODERATE_LOW);
            if (androidx.databinding.z.p >= 4) {
                this.B.setContentDescription(text);
            }
        }
        if ((j4 & j5) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.h(this.y, z2);
        }
        this.x.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.p() || this.z.p();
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
        this.x.t();
        this.z.t();
        C();
    }
}

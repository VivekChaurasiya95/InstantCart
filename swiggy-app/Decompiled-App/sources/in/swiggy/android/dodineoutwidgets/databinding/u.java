package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends androidx.databinding.z implements in.swiggy.android.dodineoutwidgets.generated.callback.a {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final NormalButton w;
    public final t x;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u y;
    public final w0 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        B = zVar;
        zVar.Q(0, new String[]{"dineout_restaurant_small_tile"}, new int[]{2}, new int[]{in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_small_tile});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, B, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        NormalButton normalButton = (NormalButton) objArrX[1];
        t tVar = (t) objArrX[2];
        this.w = normalButton;
        this.x = tVar;
        this.A = -1L;
        constraintLayout.setTag(null);
        normalButton.setTag(null);
        if (tVar != null) {
            tVar.f10148k = this;
        }
        K(view);
        this.z = new w0(this, 10);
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
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.dodineoutwidgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u uVar = this.y;
        if (uVar == null) {
            return null;
        }
        uVar.f47015c.invoke(uVar.f47014a);
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String strB0;
        int i2;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u uVar = this.y;
        long j3 = 6 & j2;
        int i3 = 0;
        if (j3 == 0 || uVar == null) {
            strB0 = null;
            i2 = 0;
            tVar = null;
            str = null;
        } else {
            List listJ = kotlin.collections.a0.j(uVar.b.y, uVar.f47016d);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
            i3 = StringsKt.T(uVar.f47016d) ? 8 : 0;
            str = uVar.f47016d;
            i2 = uVar.f47017e;
            tVar = uVar.b;
        }
        if (j3 != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(strB0);
            }
            com.bumptech.glide.d.y0(this.w, str);
            kotlin.jvm.internal.m.d(this.w, i3);
            this.w.setCornerRadius(i2);
            this.x.Z(tVar);
        }
        if ((j2 & 4) != 0) {
            com.facebook.appevents.c.o0(this.w, this.z);
            this.w.setButtonSize(NormalButtonSize.Small);
            this.w.setButtonType(ButtonType.Primary);
            NormalButton normalButton = this.w;
            com.facebook.appevents.c.W(normalButton, null, normalButton.getResources().getString(in.swiggy.android.doutils.m.accessibility_role_button), null, null, null);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.x.p();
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
        this.x.t();
        C();
    }
}

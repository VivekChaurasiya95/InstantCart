package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends z {
    public static final androidx.work.impl.model.z D;
    public final SwiggyCommonRecyclerView A;
    public in.swiggy.android.widget.rxcards.viewmodels.rig.u B;
    public long C;
    public final MaterialCardView w;
    public final in.swiggy.android.widget.restaurant.commons.databinding.b x;
    public final n y;
    public final in.swiggy.android.widget.restaurant.commons.databinding.k z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(1, new String[]{"layout_dish_markers", "layout_dish_v4_info_restaurant_view_optimised_toing", "menu_item_title_layout"}, new int[]{3, 4, 5}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_markers, in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view_optimised_toing, in.swiggy.android.widget.rxcards.f.menu_item_title_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, D, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.b bVar = (in.swiggy.android.widget.restaurant.commons.databinding.b) objArrX[3];
        n nVar = (n) objArrX[5];
        in.swiggy.android.widget.restaurant.commons.databinding.k kVar = (in.swiggy.android.widget.restaurant.commons.databinding.k) objArrX[4];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = materialCardView;
        this.x = bVar;
        this.y = nVar;
        this.z = kVar;
        this.A = swiggyCommonRecyclerView;
        this.C = -1L;
        materialCardView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (nVar != null) {
            nVar.f10148k = this;
        }
        if (kVar != null) {
            kVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        linearLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.widget.rxcards.viewmodels.rig.u) obj;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        int i2;
        boolean z;
        int i3;
        TextStyleV2 textStyleV2;
        String str;
        in.swiggy.android.dash.tracking.m mVar;
        int i4;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        int i5;
        ArrayList arrayList;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        TextColor textColor;
        boolean z2;
        int i6;
        int iIntValue;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.u uVar = this.B;
        long j8 = 384;
        if ((455 & j2) != 0) {
            if ((j2 & 385) == 0) {
                str = null;
            } else {
                ObservableField observableField = uVar != null ? uVar.p1 : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 386) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt = uVar != null ? uVar.O : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 384) != 0) {
                if (uVar != null) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                    j6 = 448;
                    mVar = uVar.V;
                    i4 = uVar.H;
                    j7 = 388;
                    lVar = uVar.Z1;
                    i5 = uVar.G;
                    in.swiggy.android.widget.restaurant.commons.k kVarI = uVar.i();
                    iIntValue = ((Number) uVar.Y1.getF87262a()).intValue();
                    arrayList = uVar.E;
                    textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    j4 = 386;
                    kVar = kVarI;
                } else {
                    j6 = 448;
                    j7 = 388;
                    j4 = 386;
                    textStyleV2 = null;
                    mVar = null;
                    i4 = 0;
                    lVar = null;
                    i5 = 0;
                    iIntValue = 0;
                    arrayList = null;
                    kVar = null;
                    textColor = null;
                }
                j5 = 385;
                z2 = kVar != null ? kVar.g0 : false;
                j3 = j2;
                if ((j2 & j7) == 0) {
                    z = false;
                } else {
                    if (uVar != null) {
                        observableBoolean = uVar.x1;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j3 & j6) == 0) {
                    i2 = i6;
                    i3 = iIntValue;
                    f2 = 0.0f;
                } else {
                    if (uVar != null) {
                        observableFloat = uVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                        i2 = i6;
                        i3 = iIntValue;
                    } else {
                        i2 = i6;
                        i3 = iIntValue;
                        f2 = 0.0f;
                    }
                }
            } else {
                j8 = 384;
                j4 = 386;
                j5 = 385;
                j6 = 448;
                j7 = 388;
                textStyleV2 = null;
                mVar = null;
                i4 = 0;
                lVar = null;
                i5 = 0;
                iIntValue = 0;
                arrayList = null;
                kVar = null;
                textColor = null;
            }
            j3 = j2;
            if ((j2 & j7) == 0) {
                z = false;
            } else {
                if (uVar != null) {
                    observableBoolean = uVar.x1;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j3 & j6) == 0) {
                i2 = i6;
                i3 = iIntValue;
                f2 = 0.0f;
            } else {
                if (uVar != null) {
                    observableFloat = uVar.I;
                } else {
                    observableFloat = null;
                }
                R(6, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                    i2 = i6;
                    i3 = iIntValue;
                } else {
                    i2 = i6;
                    i3 = iIntValue;
                    f2 = 0.0f;
                }
            }
        } else {
            j3 = j2;
            j8 = 384;
            j4 = 386;
            j5 = 385;
            j6 = 448;
            j7 = 388;
            f2 = 0.0f;
            i2 = 0;
            z = false;
            i3 = 0;
            textStyleV2 = null;
            str = null;
            mVar = null;
            i4 = 0;
            lVar = null;
            i5 = 0;
            arrayList = null;
            kVar = null;
            textColor = null;
            z2 = false;
        }
        long j9 = j3 & 256;
        HashMap mapA = j9 != 0 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if ((j3 & j6) != 0) {
            this.w.setCardElevation(f2);
        }
        if ((j3 & j8) != 0) {
            kotlin.jvm.internal.m.e0(this.w, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i5, i4);
            com.facebook.appevents.c.z0(this.x.f10142e, z2);
            this.x.Z(kVar);
            this.y.c0(textStyleV2);
            this.y.a0(textColor);
            this.z.Z(kVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, arrayList);
            com.facebook.appevents.c.q0(this.A, mVar);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.A, lVar);
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
        }
        if ((j3 & j5) != 0) {
            this.y.Z(str);
        }
        if (j9 != 0) {
            coil3.svg.internal.a.M(this.A);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, mapA, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.A, i2);
        }
        this.x.h();
        this.z.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.z.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 256L;
        }
        this.x.t();
        this.z.t();
        this.y.t();
        C();
    }
}

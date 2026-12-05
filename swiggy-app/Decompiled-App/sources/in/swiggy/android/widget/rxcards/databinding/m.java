package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends z {
    public static final androidx.work.impl.model.z E;
    public final in.swiggy.android.widget.restaurant.commons.databinding.l A;
    public final RecyclerView B;
    public in.swiggy.android.widget.rxcards.viewmodels.rig.s C;
    public long D;
    public final MaterialCardView w;
    public final in.swiggy.android.widget.restaurant.commons.databinding.b x;
    public final n y;
    public final in.swiggy.android.widget.restaurant.commons.databinding.j z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        E = zVar;
        zVar.Q(1, new String[]{"layout_dish_markers", "layout_dish_v4_info_restaurant_view_optimised", "layout_dish_v4_info_restaurant_view_optimised_v1", "menu_item_title_layout"}, new int[]{3, 4, 5, 6}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_markers, in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view_optimised, in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view_optimised_v1, in.swiggy.android.widget.rxcards.f.menu_item_title_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, E, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.b bVar = (in.swiggy.android.widget.restaurant.commons.databinding.b) objArrX[3];
        n nVar = (n) objArrX[6];
        in.swiggy.android.widget.restaurant.commons.databinding.j jVar = (in.swiggy.android.widget.restaurant.commons.databinding.j) objArrX[4];
        in.swiggy.android.widget.restaurant.commons.databinding.l lVar = (in.swiggy.android.widget.restaurant.commons.databinding.l) objArrX[5];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = materialCardView;
        this.x = bVar;
        this.y = nVar;
        this.z = jVar;
        this.A = lVar;
        this.B = recyclerView;
        this.D = -1L;
        materialCardView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (nVar != null) {
            nVar.f10148k = this;
        }
        if (jVar != null) {
            jVar.f10148k = this;
        }
        if (lVar != null) {
            lVar.f10148k = this;
        }
        recyclerView.setTag(null);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 256;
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
        this.A.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.widget.rxcards.viewmodels.rig.s) obj;
        synchronized (this) {
            this.D |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        int i2;
        ObservableField observableField;
        int iF;
        TextStyleV2 textStyleV2;
        String str;
        boolean zBooleanValue;
        in.swiggy.android.dash.tracking.m mVar;
        int i3;
        int i4;
        ArrayList arrayList;
        TextColor textColor;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        boolean z2;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        ObservableField observableField2;
        Integer num;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.s sVar = this.C;
        long j8 = 1536;
        if ((1927 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = sVar != null ? sVar.p1 : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 1538) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = sVar != null ? sVar.O : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 1536) != 0) {
                if (sVar != null) {
                    textStyleV2 = sVar.K;
                    j5 = 1792;
                    zBooleanValue = ((Boolean) sVar.C0.getF87262a()).booleanValue();
                    mVar = sVar.V;
                    j6 = 1664;
                    i3 = sVar.H;
                    i4 = sVar.G;
                    in.swiggy.android.widget.restaurant.commons.k kVarI = sVar.i();
                    j7 = 1540;
                    arrayList = sVar.E;
                    textColor = sVar.L;
                    kVar = kVarI;
                } else {
                    j5 = 1792;
                    j6 = 1664;
                    j7 = 1540;
                    textStyleV2 = null;
                    zBooleanValue = false;
                    mVar = null;
                    i3 = 0;
                    i4 = 0;
                    arrayList = null;
                    textColor = null;
                    kVar = null;
                }
                z2 = !zBooleanValue;
                j4 = 1538;
                z3 = kVar != null ? kVar.g0 : false;
                j3 = j2;
                if ((j2 & j7) == 0) {
                    z4 = false;
                } else {
                    if (sVar != null) {
                        observableBoolean = sVar.x1;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (sVar != null) {
                        observableField = sVar.T;
                    } else {
                        observableField = null;
                    }
                    z5 = z4;
                    R(7, observableField);
                    if (observableField != null) {
                    }
                } else {
                    z5 = z4;
                    observableField = null;
                }
                if ((j3 & j5) != 0) {
                    if (sVar != null) {
                        observableField2 = sVar.g1;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    i2 = i5;
                    iF = z.F(num);
                    z = z5;
                } else {
                    i2 = i5;
                    z = z5;
                    iF = 0;
                }
            } else {
                j8 = 1536;
                j4 = 1538;
                j5 = 1792;
                j6 = 1664;
                j7 = 1540;
                textStyleV2 = null;
                zBooleanValue = false;
                mVar = null;
                i3 = 0;
                i4 = 0;
                arrayList = null;
                textColor = null;
                kVar = null;
                z2 = false;
            }
            j3 = j2;
            if ((j2 & j7) == 0) {
                z4 = false;
            } else {
                if (sVar != null) {
                    observableBoolean = sVar.x1;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j3 & j6) != 0) {
                if (sVar != null) {
                    observableField = sVar.T;
                } else {
                    observableField = null;
                }
                z5 = z4;
                R(7, observableField);
                if (observableField != null) {
                }
            } else {
                z5 = z4;
                observableField = null;
            }
            if ((j3 & j5) != 0) {
                if (sVar != null) {
                    observableField2 = sVar.g1;
                } else {
                    observableField2 = null;
                }
                R(8, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                i2 = i5;
                iF = z.F(num);
                z = z5;
            } else {
                i2 = i5;
                z = z5;
                iF = 0;
            }
        } else {
            j3 = j2;
            j8 = 1536;
            j4 = 1538;
            j5 = 1792;
            j6 = 1664;
            j7 = 1540;
            z = false;
            i2 = 0;
            observableField = null;
            iF = 0;
            textStyleV2 = null;
            str = null;
            zBooleanValue = false;
            mVar = null;
            i3 = 0;
            i4 = 0;
            arrayList = null;
            textColor = null;
            kVar = null;
            z2 = false;
            z3 = false;
        }
        long j9 = j3 & FileUtils.ONE_KB;
        HashMap mapA = j9 != 0 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.e0(this.w, iF);
        }
        if ((j3 & j8) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i4, i3);
            com.facebook.appevents.c.z0(this.x.f10142e, z3);
            this.x.Z(kVar);
            this.y.c0(textStyleV2);
            this.y.a0(textColor);
            this.z.Z(kVar);
            com.facebook.appevents.c.z0(this.z.f10142e, z2);
            this.A.Z(kVar);
            com.facebook.appevents.c.z0(this.A.f10142e, zBooleanValue);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, arrayList);
            com.facebook.appevents.c.q0(this.B, mVar);
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
        }
        if ((j3 & 1537) != 0) {
            this.y.Z(str);
        }
        if (j9 != 0) {
            coil3.svg.internal.a.M(this.B);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, mapA, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & j6) != 0) {
            coil3.svg.internal.a.O(this.B, observableField);
        }
        if ((j3 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.B, i2);
        }
        this.x.h();
        this.z.h();
        this.A.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.p() || this.z.p() || this.A.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = FileUtils.ONE_KB;
        }
        this.x.t();
        this.z.t();
        this.A.t();
        this.y.t();
        C();
    }
}

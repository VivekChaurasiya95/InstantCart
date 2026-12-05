package in.swiggy.android.menupage.databinding;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.view.filtergroup.FilterGroup;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 extends androidx.databinding.z {
    public final FilterGroup w;
    public in.swiggy.android.menupage.widgetviewmodel.r x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        FilterGroup filterGroup = (FilterGroup) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = filterGroup;
        this.y = -1L;
        filterGroup.setTag(null);
        constraintLayout.setTag(null);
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
                    this.y |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (106 == i2) {
            ((Boolean) obj).booleanValue();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menupage.widgetviewmodel.r) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menupage.widgetviewmodel.r rVar) {
        this.x = rVar;
        synchronized (this) {
            this.y |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float f2;
        androidx.databinding.q qVar;
        int i2;
        boolean z;
        FilterUiType filterUiType;
        String str;
        boolean z2;
        in.swiggy.android.menupage.widgetviewmodel.g gVar;
        boolean z3;
        String resourceEntryName;
        int i3;
        androidx.databinding.q qVar2;
        ObservableField observableField;
        Float f3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menupage.widgetviewmodel.r rVar = this.x;
        long j5 = 895 & j2;
        long j6 = 772;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            if ((j2 & 769) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = rVar != null ? rVar.f57080i : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 874) != 0) {
                if (rVar != null) {
                    qVar2 = rVar.f57073a;
                    observableBoolean2 = rVar.f57074c;
                    j3 = 784;
                    observableField2 = rVar.f57078g;
                    observableField3 = rVar.f57075d;
                } else {
                    j3 = 784;
                    qVar2 = null;
                    observableBoolean2 = null;
                    observableField2 = null;
                    observableField3 = null;
                }
                T(1, qVar2);
                j4 = 768;
                R(3, observableBoolean2);
                R(5, observableField2);
                R(6, observableField3);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                filterUiType = observableField2 != null ? (FilterUiType) observableField2.e() : null;
                str = observableField3 != null ? (String) observableField3.e() : null;
                if ((j2 & 772) == 0) {
                    z2 = false;
                } else {
                    if (rVar != null) {
                        observableBoolean = rVar.f57076e;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                }
                if ((j2 & j4) != 0 || rVar == null) {
                    gVar = null;
                } else {
                    gVar = rVar.f57077f;
                }
                if ((j2 & j3) == 0) {
                    if (rVar != null) {
                        observableField = rVar.f57079h;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        f3 = (Float) observableField.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                }
                androidx.databinding.q qVar3 = qVar2;
                i2 = i3;
                qVar = qVar3;
                f2 = fD;
            } else {
                j3 = 784;
                j4 = 768;
                qVar2 = null;
                z = false;
                filterUiType = null;
            }
            if ((j2 & 772) == 0) {
                z2 = false;
            } else {
                if (rVar != null) {
                    observableBoolean = rVar.f57076e;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) != 0) {
                gVar = null;
            } else {
                gVar = null;
            }
            if ((j2 & j3) == 0) {
                if (rVar != null) {
                    observableField = rVar.f57079h;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    f3 = (Float) observableField.e();
                } else {
                    f3 = null;
                }
                fD = androidx.databinding.z.D(f3);
            }
            androidx.databinding.q qVar4 = qVar2;
            i2 = i3;
            qVar = qVar4;
            f2 = fD;
        } else {
            j6 = 772;
            j3 = 784;
            j4 = 768;
            f2 = 0.0f;
            qVar = null;
            i2 = 0;
            z = false;
            filterUiType = null;
            str = null;
            z2 = false;
            gVar = null;
        }
        if ((j2 & j6) != 0) {
            this.w.setTooltipVisibility(z2);
        }
        if ((j2 & j4) != 0) {
            this.w.setTooltipVisibilityCallback(gVar);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.w, f2);
        }
        if ((j2 & 874) != 0) {
            FilterGroup filterGroup = this.w;
            filterGroup.getClass();
            if (qVar != null) {
                List listE0 = CollectionsKt.E0(qVar);
                if (filterUiType == null) {
                    filterUiType = FilterUiType.Old;
                }
                filterGroup.l(listE0, str, filterUiType, z);
            }
        }
        if ((j2 & 769) != 0) {
            FilterGroup filterGroup2 = this.w;
            filterGroup2.getClass();
            SwiggyCommonRecyclerView recyclerView = filterGroup2.getRecyclerView();
            if (i2 < 0) {
                return;
            }
            int i4 = in.swiggy.android.menupage.i.filter_scroll_tag;
            Object tag = recyclerView.getTag(i4);
            Boolean boolValueOf = tag instanceof Boolean ? (Boolean) tag : null;
            if (boolValueOf == null) {
                try {
                    ViewParent parent = recyclerView.getParent();
                    loop0: while (true) {
                        Object obj = parent;
                        while (true) {
                            if (obj == null) {
                                z3 = true;
                                break loop0;
                            }
                            if (obj instanceof View) {
                                try {
                                    resourceEntryName = ((View) obj).getResources().getResourceEntryName(((View) obj).getId());
                                } catch (Exception e2) {
                                    in.swiggy.android.commons.utils.w.l("MenuFragmentViewModel", e2);
                                    resourceEntryName = null;
                                }
                                if (resourceEntryName != null && StringsKt.K(resourceEntryName, "menu_sticky", true)) {
                                    z3 = false;
                                    break loop0;
                                }
                            }
                            View view = obj instanceof View ? (View) obj : null;
                            if (view != null) {
                                parent = view.getParent();
                            } else {
                                obj = null;
                            }
                        }
                    }
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("MenuFragmentViewModel", e3);
                }
                boolValueOf = Boolean.valueOf(z3);
                recyclerView.setTag(i4, boolValueOf);
            }
            if (boolValueOf.booleanValue()) {
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null) {
                    return;
                }
                int iY0 = linearLayoutManager.Y0();
                int iC1 = linearLayoutManager.c1();
                if (iY0 != -1 && iC1 != -1 && iY0 <= i2 && i2 <= iC1) {
                    recyclerView.post(new androidx.activity.q(rVar, recyclerView, i2, 17));
                    return;
                }
                int i5 = in.swiggy.android.menupage.i.filter_scroll_listener_tag;
                Object tag2 = recyclerView.getTag(i5);
                i1 i1Var = tag2 instanceof i1 ? (i1) tag2 : null;
                if (i1Var != null) {
                    recyclerView.p0(i1Var);
                }
                Context context = recyclerView.getContext();
                context.getClass();
                com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(context, 10);
                zVar.f11538a = i2;
                linearLayoutManager.O0(zVar);
                in.swiggy.android.feature.filters.b bVar = new in.swiggy.android.feature.filters.b(rVar, i5, i2, 1);
                recyclerView.setTag(i5, bVar);
                recyclerView.l(bVar);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 512L;
        }
        C();
    }
}

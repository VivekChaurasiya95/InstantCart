package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public final ConstraintLayout A;
    public final PageNumberIndicator B;
    public final ViewPager2 C;
    public Integer D;
    public in.swiggy.android.mxn.grid.nativemxn.x E;
    public final d0 F;
    public long G;
    public final View w;
    public final FrameLayout x;
    public final GridScrollBarView y;
    public final DotIndicator z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"grid_footer_item"}, new int[]{8}, new int[]{in.swiggy.android.mxn.l.grid_footer_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, H, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        View view2 = (View) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        GridScrollBarView gridScrollBarView = (GridScrollBarView) objArrX[4];
        DotIndicator dotIndicator = (DotIndicator) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        PageNumberIndicator pageNumberIndicator = (PageNumberIndicator) objArrX[7];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[2];
        this.w = view2;
        this.x = frameLayout;
        this.y = gridScrollBarView;
        this.z = dotIndicator;
        this.A = constraintLayout;
        this.B = pageNumberIndicator;
        this.C = viewPager2;
        this.G = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        frameLayout.setTag(null);
        gridScrollBarView.setTag(null);
        dotIndicator.setTag(null);
        constraintLayout.setTag(null);
        d0 d0Var = (d0) objArrX[8];
        this.F = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        pageNumberIndicator.setTag(null);
        viewPager2.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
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
            this.G |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.mxn.grid.nativemxn.x) obj);
            return true;
        }
        if (155 != i2) {
            return false;
        }
        Z((Integer) obj);
        return true;
    }

    public final void Z(Integer num) {
        this.D = num;
        synchronized (this) {
            this.G |= 16;
        }
        c(155);
        C();
    }

    public final void a0(in.swiggy.android.mxn.grid.nativemxn.x xVar) {
        this.E = xVar;
        synchronized (this) {
            this.G |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:61:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0157  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:80:0x0205  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar;
        ThemeType themeType;
        ArrayList arrayList;
        in.swiggy.android.commonsui.bindingadapters.x xVar;
        HashMap mapA;
        in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar2;
        BusinessLine businessLine;
        in.swiggy.android.mxn.grid.viewmodels.a0 a0Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iB;
        int i11;
        boolean z;
        int i12;
        boolean z2;
        int i13;
        int i14;
        int iF;
        boolean z3;
        int i15;
        int i16;
        boolean z4;
        ArrayList arrayList2;
        boolean z5;
        boolean z6;
        int i17;
        int iA;
        in.swiggy.android.mxn.grid.nativemxn.x xVar2;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar2;
        in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator.c cVarQ0;
        int i18;
        ObservableBoolean observableBoolean;
        int i19;
        boolean z7;
        in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar3;
        Integer num;
        int i20;
        int i21;
        int i22;
        int i23;
        ObservableBoolean observableBoolean2;
        boolean z8;
        in.swiggy.android.mxn.grid.viewmodels.y yVar;
        int i24;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.widget.commons.cardheader.c cVar;
        in.swiggy.android.mxn.grid.nativemxn.j jVarP0;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.x xVar3 = this.E;
        Integer num2 = this.D;
        if ((47 & j2) != 0) {
            long j6 = j2 & 40;
            if (j6 != 0) {
                if (xVar3 != null) {
                    z5 = xVar3.l3;
                    j3 = 41;
                    xVar = (in.swiggy.android.commonsui.bindingadapters.x) xVar3.h4.getF87262a();
                    themeType = xVar3.U;
                    j4 = 42;
                    businessLine = xVar3.r;
                    jVarP0 = xVar3.P0();
                    j5 = 44;
                    aVar = xVar3.u2;
                    arrayList = xVar3.I;
                    cVar = xVar3.i2;
                } else {
                    j3 = 41;
                    j4 = 42;
                    j5 = 44;
                    cVar = null;
                    xVar = null;
                    themeType = null;
                    businessLine = null;
                    jVarP0 = null;
                    aVar = null;
                    arrayList = null;
                    z5 = false;
                }
                mapA = jVarP0 != null ? jVarP0.a() : null;
                if (cVar != null) {
                    i13 = cVar.f69540c;
                    i14 = cVar.b;
                } else {
                    i14 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (xVar3 != null) {
                        yVar = xVar3.B2;
                    } else {
                        yVar = null;
                    }
                    if (j6 != 0 || yVar == null) {
                        i24 = 0;
                        i17 = 0;
                        iA = 0;
                        i5 = 0;
                        iB = 0;
                        i11 = 0;
                        i3 = 0;
                        i10 = 0;
                    } else {
                        iA = yVar.a();
                        int i25 = yVar.q;
                        i17 = yVar.o;
                        i5 = i25;
                        int i26 = yVar.f59741k;
                        iB = yVar.b();
                        i11 = i26;
                        i3 = yVar.n;
                        i10 = yVar.p;
                        i24 = yVar.f59742l;
                    }
                    if (yVar != null) {
                        observableBoolean3 = yVar.f59740j;
                    } else {
                        observableBoolean3 = null;
                    }
                    i9 = i24;
                    R(2, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z6 = observableBoolean3.b;
                    } else {
                        z6 = false;
                    }
                } else {
                    j2 = j2;
                    z6 = false;
                    i17 = 0;
                    iA = 0;
                    i5 = 0;
                    iB = 0;
                    i11 = 0;
                    i3 = 0;
                    i10 = 0;
                    i9 = 0;
                }
                if ((j2 & j4) != 0) {
                    if (xVar3 != null) {
                        a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) xVar3.C2.getF87262a();
                    } else {
                        a0Var = null;
                    }
                    xVar2 = xVar3;
                    if (a0Var != null) {
                        observableBoolean2 = a0Var.f59511h;
                    } else {
                        observableBoolean2 = null;
                    }
                    z3 = z6;
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z8 = observableBoolean2.b;
                    } else {
                        z8 = false;
                    }
                    if (j6 != 0 || a0Var == null) {
                        z4 = z8;
                        fVar2 = null;
                        i2 = 0;
                    } else {
                        i2 = a0Var.f59513j;
                        z4 = z8;
                        i8 = a0Var.f59515l;
                        fVar2 = a0Var.f59516m;
                    }
                    if ((j2 & j3) != 0) {
                        if (xVar2 != null) {
                            cVarQ0 = xVar2.Q0();
                        } else {
                            cVarQ0 = null;
                        }
                        i18 = i2;
                        if (cVarQ0 != null) {
                            observableBoolean = cVarQ0.f59601f;
                        } else {
                            observableBoolean = null;
                        }
                        i19 = i17;
                        R(0, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                        if (j6 != 0) {
                            if (cVarQ0 != null) {
                                i21 = cVarQ0.f59604i;
                                num = cVarQ0.f59607l;
                                in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar4 = cVarQ0.f59608m;
                                i23 = cVarQ0.f59606k;
                                int i27 = cVarQ0.f59603h;
                                i22 = cVarQ0.f59605j;
                                i20 = i27;
                                aVar3 = aVar4;
                            } else {
                                aVar3 = null;
                                num = null;
                                i20 = 0;
                                i21 = 0;
                                i22 = 0;
                                i23 = 0;
                            }
                            boolean z9 = z5;
                            i6 = i20;
                            fVar = fVar2;
                            i14 = i14;
                            aVar = aVar;
                            z = z9;
                            boolean z10 = z3;
                            aVar2 = aVar3;
                            i2 = i18;
                            z3 = z10;
                            int i28 = i22;
                            i16 = i21;
                            i3 = i3;
                            xVar = xVar;
                            i8 = i8;
                            iF = androidx.databinding.z.F(num);
                            i4 = i19;
                            a0Var = a0Var;
                            i7 = i28;
                            int i29 = iA;
                            num2 = num2;
                            i5 = i5;
                            themeType = themeType;
                            i9 = i9;
                            i13 = i13;
                            i10 = i10;
                            mapA = mapA;
                            i11 = i11;
                            arrayList = arrayList;
                            i12 = i29;
                            z4 = z4;
                            businessLine = businessLine;
                            iB = iB;
                            z2 = z7;
                            i15 = i23;
                        } else {
                            boolean z11 = z7;
                            i12 = iA;
                            fVar = fVar2;
                            i2 = i18;
                            i4 = i19;
                            i16 = 0;
                            z2 = z11;
                            i7 = 0;
                            iF = 0;
                            i15 = 0;
                        }
                    } else {
                        i12 = iA;
                        fVar = fVar2;
                        i4 = i17;
                        i15 = 0;
                        i16 = 0;
                        i7 = 0;
                        z2 = false;
                        iF = 0;
                    }
                    z = z5;
                    aVar2 = null;
                    i6 = 0;
                } else {
                    xVar2 = xVar3;
                    z3 = z6;
                    fVar2 = null;
                    a0Var = null;
                    i2 = 0;
                    z4 = false;
                }
                i8 = 0;
                if ((j2 & j3) != 0) {
                    if (xVar2 != null) {
                        cVarQ0 = xVar2.Q0();
                    } else {
                        cVarQ0 = null;
                    }
                    i18 = i2;
                    if (cVarQ0 != null) {
                        observableBoolean = cVarQ0.f59601f;
                    } else {
                        observableBoolean = null;
                    }
                    i19 = i17;
                    R(0, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                    if (j6 != 0) {
                        if (cVarQ0 != null) {
                            i21 = cVarQ0.f59604i;
                            num = cVarQ0.f59607l;
                            in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar5 = cVarQ0.f59608m;
                            i23 = cVarQ0.f59606k;
                            int i210 = cVarQ0.f59603h;
                            i22 = cVarQ0.f59605j;
                            i20 = i210;
                            aVar3 = aVar5;
                        } else {
                            aVar3 = null;
                            num = null;
                            i20 = 0;
                            i21 = 0;
                            i22 = 0;
                            i23 = 0;
                        }
                        boolean z12 = z5;
                        i6 = i20;
                        fVar = fVar2;
                        i14 = i14;
                        aVar = aVar;
                        z = z12;
                        boolean z13 = z3;
                        aVar2 = aVar3;
                        i2 = i18;
                        z3 = z13;
                        int i211 = i22;
                        i16 = i21;
                        i3 = i3;
                        xVar = xVar;
                        i8 = i8;
                        iF = androidx.databinding.z.F(num);
                        i4 = i19;
                        a0Var = a0Var;
                        i7 = i211;
                        int i212 = iA;
                        num2 = num2;
                        i5 = i5;
                        themeType = themeType;
                        i9 = i9;
                        i13 = i13;
                        i10 = i10;
                        mapA = mapA;
                        i11 = i11;
                        arrayList = arrayList;
                        i12 = i212;
                        z4 = z4;
                        businessLine = businessLine;
                        iB = iB;
                        z2 = z7;
                        i15 = i23;
                    } else {
                        boolean z14 = z7;
                        i12 = iA;
                        fVar = fVar2;
                        i2 = i18;
                        i4 = i19;
                        i16 = 0;
                        z2 = z14;
                        i7 = 0;
                        iF = 0;
                        i15 = 0;
                    }
                } else {
                    i12 = iA;
                    fVar = fVar2;
                    i4 = i17;
                    i15 = 0;
                    i16 = 0;
                    i7 = 0;
                    z2 = false;
                    iF = 0;
                }
                z = z5;
                aVar2 = null;
                i6 = 0;
            } else {
                j3 = 41;
                j4 = 42;
                j5 = 44;
                xVar = null;
                themeType = null;
                businessLine = null;
                mapA = null;
                aVar = null;
                arrayList = null;
                i14 = 0;
                z5 = false;
            }
            i13 = 0;
            if ((j2 & j5) != 0) {
                if (xVar3 != null) {
                    yVar = xVar3.B2;
                } else {
                    yVar = null;
                }
                if (j6 != 0) {
                    i24 = 0;
                    i17 = 0;
                    iA = 0;
                    i5 = 0;
                    iB = 0;
                    i11 = 0;
                    i3 = 0;
                    i10 = 0;
                } else {
                    i24 = 0;
                    i17 = 0;
                    iA = 0;
                    i5 = 0;
                    iB = 0;
                    i11 = 0;
                    i3 = 0;
                    i10 = 0;
                }
                if (yVar != null) {
                    observableBoolean3 = yVar.f59740j;
                } else {
                    observableBoolean3 = null;
                }
                i9 = i24;
                R(2, observableBoolean3);
                if (observableBoolean3 != null) {
                    z6 = observableBoolean3.b;
                } else {
                    z6 = false;
                }
            } else {
                j2 = j2;
                z6 = false;
                i17 = 0;
                iA = 0;
                i5 = 0;
                iB = 0;
                i11 = 0;
                i3 = 0;
                i10 = 0;
                i9 = 0;
            }
            if ((j2 & j4) != 0) {
                if (xVar3 != null) {
                    a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) xVar3.C2.getF87262a();
                } else {
                    a0Var = null;
                }
                xVar2 = xVar3;
                if (a0Var != null) {
                    observableBoolean2 = a0Var.f59511h;
                } else {
                    observableBoolean2 = null;
                }
                z3 = z6;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z8 = observableBoolean2.b;
                } else {
                    z8 = false;
                }
                if (j6 != 0) {
                }
                z4 = z8;
                fVar2 = null;
                i2 = 0;
            } else {
                xVar2 = xVar3;
                z3 = z6;
                fVar2 = null;
                a0Var = null;
                i2 = 0;
                z4 = false;
            }
            i8 = 0;
            if ((j2 & j3) != 0) {
                if (xVar2 != null) {
                    cVarQ0 = xVar2.Q0();
                } else {
                    cVarQ0 = null;
                }
                i18 = i2;
                if (cVarQ0 != null) {
                    observableBoolean = cVarQ0.f59601f;
                } else {
                    observableBoolean = null;
                }
                i19 = i17;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
                if (j6 != 0) {
                    if (cVarQ0 != null) {
                        i21 = cVarQ0.f59604i;
                        num = cVarQ0.f59607l;
                        in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar6 = cVarQ0.f59608m;
                        i23 = cVarQ0.f59606k;
                        int i213 = cVarQ0.f59603h;
                        i22 = cVarQ0.f59605j;
                        i20 = i213;
                        aVar3 = aVar6;
                    } else {
                        aVar3 = null;
                        num = null;
                        i20 = 0;
                        i21 = 0;
                        i22 = 0;
                        i23 = 0;
                    }
                    boolean z15 = z5;
                    i6 = i20;
                    fVar = fVar2;
                    i14 = i14;
                    aVar = aVar;
                    z = z15;
                    boolean z16 = z3;
                    aVar2 = aVar3;
                    i2 = i18;
                    z3 = z16;
                    int i214 = i22;
                    i16 = i21;
                    i3 = i3;
                    xVar = xVar;
                    i8 = i8;
                    iF = androidx.databinding.z.F(num);
                    i4 = i19;
                    a0Var = a0Var;
                    i7 = i214;
                    int i215 = iA;
                    num2 = num2;
                    i5 = i5;
                    themeType = themeType;
                    i9 = i9;
                    i13 = i13;
                    i10 = i10;
                    mapA = mapA;
                    i11 = i11;
                    arrayList = arrayList;
                    i12 = i215;
                    z4 = z4;
                    businessLine = businessLine;
                    iB = iB;
                    z2 = z7;
                    i15 = i23;
                } else {
                    boolean z17 = z7;
                    i12 = iA;
                    fVar = fVar2;
                    i2 = i18;
                    i4 = i19;
                    i16 = 0;
                    z2 = z17;
                    i7 = 0;
                    iF = 0;
                    i15 = 0;
                }
            } else {
                i12 = iA;
                fVar = fVar2;
                i4 = i17;
                i15 = 0;
                i16 = 0;
                i7 = 0;
                z2 = false;
                iF = 0;
            }
            z = z5;
            aVar2 = null;
            i6 = 0;
        } else {
            j2 = j2;
            j3 = 41;
            j4 = 42;
            j5 = 44;
            num2 = num2;
            fVar = null;
            aVar = null;
            themeType = null;
            arrayList = null;
            xVar = null;
            mapA = null;
            aVar2 = null;
            businessLine = null;
            a0Var = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            iB = 0;
            i11 = 0;
            z = false;
            i12 = 0;
            z2 = false;
            i13 = 0;
            i14 = 0;
            iF = 0;
            z3 = false;
            i15 = 0;
            i16 = 0;
            z4 = false;
        }
        long j7 = j2 & 48;
        int iF2 = j7 != 0 ? androidx.databinding.z.F(num2) : 0;
        if ((j2 & 40) != 0) {
            com.facebook.appevents.c.z0(this.w, false);
            kotlin.jvm.internal.m.f0(this.x, i2);
            kotlin.jvm.internal.m.e0(this.x, i8);
            kotlin.jvm.internal.m.g0(this.y, i3);
            kotlin.jvm.internal.m.j0(this.y, i10);
            kotlin.jvm.internal.m.h0(this.y, i4);
            kotlin.jvm.internal.m.e0(this.y, i5);
            com.facebook.appevents.c.k0(this.y, i9);
            com.facebook.appevents.c.l0(this.y, i11);
            this.y.setThumbColor(i12);
            this.y.setTrackColor(iB);
            this.z.setDataModel(fVar);
            com.facebook.appevents.c.z0(this.F.f10142e, z);
            this.F.Z(aVar);
            kotlin.jvm.internal.m.i0(this.B, i6);
            kotlin.jvm.internal.m.j0(this.B, i7);
            kotlin.jvm.internal.m.f0(this.B, i16);
            kotlin.jvm.internal.m.e0(this.B, i15);
            com.facebook.appevents.c.k0(this.B, iF);
            this.B.setDataModel(aVar2);
            in.swiggy.android.network.interceptors.v.F(this.C, i14);
            in.swiggy.android.network.interceptors.v.A(this.C, i13);
            ViewPager2 viewPager2 = this.C;
            try {
                in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) viewPager2.getAdapter();
                viewPager2.setPageTransformer(new in.swiggy.android.mxn.grid.viewmodels.f0(viewPager2, arrayList.size(), 1.07f, 1.07f, false));
                viewPager2.setClipToOutline(false);
                viewPager2.setClipToOutline(false);
                if (eVar != null) {
                    arrayList2 = arrayList;
                    eVar.C(arrayList2);
                } else {
                    arrayList2 = arrayList;
                }
                viewPager2.setTag(-201, arrayList2);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("ViewPagerBindingAdapters", e2);
            }
            ViewPager2 viewPager3 = this.C;
            viewPager3.f(new in.swiggy.android.commonsui.bindingadapters.h0(3, viewPager3, xVar));
            ViewPager2 viewPager4 = this.C;
            try {
                Collection collection = (Collection) viewPager4.getTag(-201);
                in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) viewPager4.getTag(-202);
                if (viewPager4.getTag(-203) != null) {
                    throw new ClassCastException();
                }
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(viewPager4);
                if (lifecycleOwner == null) {
                    Context context = viewPager4.getContext();
                    context.getClass();
                    lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, kotlin.jvm.internal.q.a(LifecycleOwner.class));
                }
                LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                if (themeType == null) {
                    themeType = ThemeType.THEME_TYPE_LIGHT;
                }
                in.swiggy.android.mxn_common.bindingadapters.e eVar2 = new in.swiggy.android.mxn_common.bindingadapters.e(themeType, mapA, collection, lifecycleOwner2, null, businessLine, null);
                if (dVar != null) {
                    eVar2.s = dVar;
                }
                eVar2.f60132k = true;
                viewPager4.setAdapter(eVar2);
                ViewPager2 viewPager5 = this.C;
                DotIndicator dotIndicator = this.z;
                int i30 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                viewPager5.getClass();
                a0Var.getClass();
                dotIndicator.getClass();
                in.swiggy.android.mxn.grid.viewmodels.a0 a0Var2 = a0Var;
                if (a0Var2.f59511h.b) {
                    dotIndicator.setDataModel(a0Var2.f59516m);
                    Object tag = viewPager5.getTag(in.swiggy.android.mxn.k.gridScrollDots);
                    androidx.viewpager2.widget.j jVar = tag instanceof androidx.viewpager2.widget.j ? (androidx.viewpager2.widget.j) tag : null;
                    if (jVar != null) {
                        viewPager5.k(jVar);
                    }
                    in.swiggy.android.commonsui.bindingadapters.h0 h0Var = new in.swiggy.android.commonsui.bindingadapters.h0(2, a0Var2, dotIndicator);
                    viewPager5.f(h0Var);
                    viewPager5.setTag(in.swiggy.android.mxn.k.gridScrollDots, h0Var);
                }
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l("ViewPagerBindingAdapters", e3);
            }
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if (j7 != 0) {
            kotlin.jvm.internal.m.d(this.A, iF2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.B, z2);
        }
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 32L;
        }
        this.F.t();
        C();
    }
}

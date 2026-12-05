package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.HashMap;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class n2 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.mxn.feature.stackedwidget.g A;
    public final LinearLayout B;
    public long C;
    public final androidx.compose.runtime.internal.b w;
    public final ShimmerFrameLayout x;
    public final RecyclerView y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.tab_header_stub, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.cta_detail_layout, 3);
    }

    public n2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(6, view, gVar);
        this.w = bVar;
        this.x = shimmerFrameLayout;
        this.y = recyclerView;
        this.z = bVar2;
        this.C = -1L;
        bVar.f6555e = this;
        shimmerFrameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.B = linearLayout;
        linearLayout.setTag(null);
        recyclerView.setTag(null);
        bVar2.f6555e = this;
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.stackedwidget.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.stackedwidget.g gVar) {
        this.A = gVar;
        synchronized (this) {
            this.C |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0211  */
    /* JADX WARN: Code duplicated, block: B:102:0x0215  */
    /* JADX WARN: Code duplicated, block: B:103:0x0218  */
    /* JADX WARN: Code duplicated, block: B:105:0x021f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x022b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0231  */
    /* JADX WARN: Code duplicated, block: B:114:0x0239  */
    /* JADX WARN: Code duplicated, block: B:116:0x0273  */
    /* JADX WARN: Code duplicated, block: B:117:0x0280  */
    /* JADX WARN: Code duplicated, block: B:145:0x033a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x033d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0343  */
    /* JADX WARN: Code duplicated, block: B:151:0x0346  */
    /* JADX WARN: Code duplicated, block: B:152:0x034c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0354 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0356  */
    /* JADX WARN: Code duplicated, block: B:157:0x0359  */
    /* JADX WARN: Code duplicated, block: B:158:0x035b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0362 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0364  */
    /* JADX WARN: Code duplicated, block: B:164:0x0369  */
    /* JADX WARN: Code duplicated, block: B:166:0x036e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0375 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0378  */
    /* JADX WARN: Code duplicated, block: B:173:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x037d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0383  */
    /* JADX WARN: Code duplicated, block: B:178:0x0389  */
    /* JADX WARN: Code duplicated, block: B:179:0x038c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0393  */
    /* JADX WARN: Code duplicated, block: B:185:0x039b  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:188:0x03af  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:193:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:196:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:202:0x0407  */
    /* JADX WARN: Code duplicated, block: B:205:0x040f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0477 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0479  */
    /* JADX WARN: Code duplicated, block: B:212:0x047d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0488  */
    /* JADX WARN: Code duplicated, block: B:218:0x0499  */
    /* JADX WARN: Code duplicated, block: B:226:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:229:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:232:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:235:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:238:0x0501  */
    /* JADX WARN: Code duplicated, block: B:241:0x050e  */
    /* JADX WARN: Code duplicated, block: B:244:0x051e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0529  */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01da  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        androidx.recyclerview.widget.u uVar;
        in.swiggy.android.commonsui.bindingadapters.h hVar;
        in.swiggy.android.listingkit.rv.b bVar;
        in.swiggy.android.mxn.feature.stackedwidget.header.a aVar;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar2;
        in.swiggy.android.dls.titleBar.delegate.f fVar;
        in.swiggy.android.feature.home.stackedwidget.c cVar;
        in.swiggy.android.feature.scenes.viewmodel.a aVar3;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        ObservableInt observableInt;
        GridLayoutOrientation gridLayoutOrientation;
        ThemeType themeType;
        BusinessLine businessLine;
        ThemeCategories themeCategories;
        HashMap map;
        androidx.databinding.q qVar;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        boolean z6;
        boolean z7;
        int i10;
        long j7;
        int i11;
        boolean z8;
        long j8;
        int i12;
        long j9;
        int i13;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.h1 h1Var;
        int i14;
        long j10;
        boolean z9;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar4;
        in.swiggy.android.dls.titleBar.delegate.f fVar2;
        HashMap map2;
        in.swiggy.android.feature.scenes.viewmodel.a aVar5;
        BusinessLine businessLine2;
        in.swiggy.android.widget.commons.cardheader.b bVar3;
        androidx.recyclerview.widget.u uVar2;
        ThemeType themeType2;
        int i15;
        boolean z10;
        int i16;
        int i17;
        in.swiggy.android.commonsui.bindingadapters.h hVar2;
        GridLayoutOrientation gridLayoutOrientation2;
        long j11;
        int i18;
        int i19;
        long j12;
        int i20;
        in.swiggy.android.listingkit.rv.b bVar4;
        long j13;
        boolean z11;
        boolean z12;
        long j14;
        boolean z13;
        androidx.databinding.q qVar2;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean;
        boolean z14;
        ObservableBoolean observableBoolean2;
        long j15;
        ObservableInt observableInt3;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
        in.swiggy.android.dls.titleBar.delegate.f fVar3;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        in.swiggy.android.feature.scenes.viewmodel.a aVar7;
        BusinessLine businessLine3;
        ThemeCategories themeCategories2;
        androidx.recyclerview.widget.u uVar3;
        in.swiggy.android.commonsui.bindingadapters.h hVar3;
        GridLayoutOrientation gridLayoutOrientation3;
        int iIntValue;
        boolean z15;
        int i21;
        boolean z16;
        ThemeCategories themeCategories3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.g gVar = this.A;
        if ((255 & j2) != 0) {
            long j16 = j2 & 192;
            if (j16 != 0) {
                if (gVar != null) {
                    int i22 = gVar.J;
                    j4 = 208;
                    if (gVar.q == BusinessLine.Dineout) {
                        themeCategories3 = gVar.f59161i.g().i() ? ThemeCategories.THEME_DINEOUT_DARK : ThemeCategories.THEME_DEFAULT;
                    } else {
                        themeCategories3 = gVar.C;
                        if (themeCategories3 == null) {
                            themeCategories3 = ThemeCategories.THEME_DEFAULT;
                        }
                    }
                    j5 = 4096;
                    androidx.recyclerview.widget.u uVar4 = new androidx.recyclerview.widget.u(gVar, 24);
                    boolean zV3 = gVar.V3();
                    in.swiggy.android.commonsui.bindingadapters.h hVar4 = (in.swiggy.android.commonsui.bindingadapters.h) gVar.U1.getF87262a();
                    j6 = 512;
                    GridLayoutOrientation gridLayoutOrientation4 = gVar.T;
                    in.swiggy.android.mxn.feature.stackedwidget.header.a aVar8 = (in.swiggy.android.mxn.feature.stackedwidget.header.a) gVar.y1.getF87262a();
                    BusinessLine businessLine4 = gVar.q;
                    in.swiggy.android.mxn.grid.nativemxn.j jVar2 = gVar.z;
                    in.swiggy.android.feature.scenes.viewmodel.a aVar9 = gVar.b2;
                    boolean z17 = gVar.p1;
                    in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar10 = gVar.T1;
                    in.swiggy.android.dls.titleBar.delegate.f fVar4 = gVar.c2;
                    themeType2 = gVar.P;
                    i16 = gVar.Q;
                    cVar = gVar.U;
                    i17 = gVar.I;
                    iIntValue = ((Number) gVar.X1.getF87262a()).intValue();
                    aVar6 = aVar10;
                    aVar = aVar8;
                    gridLayoutOrientation3 = gridLayoutOrientation4;
                    hVar3 = hVar4;
                    z16 = zV3;
                    uVar3 = uVar4;
                    themeCategories2 = themeCategories3;
                    i21 = i22;
                    z15 = z17;
                    businessLine3 = businessLine4;
                    aVar7 = aVar9;
                    jVar = jVar2;
                    fVar3 = fVar4;
                } else {
                    j4 = 208;
                    j5 = 4096;
                    j6 = 512;
                    aVar6 = null;
                    fVar3 = null;
                    jVar = null;
                    aVar7 = null;
                    businessLine3 = null;
                    themeCategories2 = null;
                    uVar3 = null;
                    hVar3 = null;
                    gridLayoutOrientation3 = null;
                    aVar = null;
                    themeType2 = null;
                    cVar = null;
                    iIntValue = 0;
                    z15 = false;
                    i21 = 0;
                    z16 = false;
                    i16 = 0;
                    i17 = 0;
                }
                if (j16 != 0) {
                    j2 |= z15 ? 2048L : FileUtils.ONE_KB;
                }
                int i23 = z15 ? 0 : 8;
                HashMap map3 = jVar != null ? (HashMap) jVar.f59464g.getF87262a() : null;
                if (aVar6 != null) {
                    in.swiggy.android.widget.commons.cardheader.b bVar5 = aVar6.H;
                    in.swiggy.android.dls.titleBar.delegate.f fVar5 = fVar3;
                    aVar4 = aVar6;
                    HashMap map4 = map3;
                    i15 = iIntValue;
                    j2 = j2;
                    hVar2 = hVar3;
                    gridLayoutOrientation2 = gridLayoutOrientation3;
                    uVar2 = uVar3;
                    z10 = z16;
                    i2 = i21;
                    themeCategories = themeCategories2;
                    businessLine2 = businessLine3;
                    bVar3 = bVar5;
                    i5 = i23;
                    aVar5 = aVar7;
                    fVar2 = fVar5;
                    map2 = map4;
                } else {
                    aVar5 = aVar7;
                    map2 = map3;
                    i15 = iIntValue;
                    in.swiggy.android.dls.titleBar.delegate.f fVar6 = fVar3;
                    aVar4 = aVar6;
                    j2 = j2;
                    hVar2 = hVar3;
                    gridLayoutOrientation2 = gridLayoutOrientation3;
                    uVar2 = uVar3;
                    z10 = z16;
                    i2 = i21;
                    themeCategories = themeCategories2;
                    bVar3 = null;
                    businessLine2 = businessLine3;
                    i5 = i23;
                    fVar2 = fVar6;
                }
            } else {
                j4 = 208;
                j5 = 4096;
                j6 = 512;
                aVar4 = null;
                fVar2 = null;
                map2 = null;
                aVar5 = null;
                businessLine2 = null;
                bVar3 = null;
                themeCategories = null;
                uVar2 = null;
                aVar = null;
                themeType2 = null;
                cVar = null;
                i15 = 0;
                i5 = 0;
                i2 = 0;
                z10 = false;
                i16 = 0;
                i17 = 0;
                hVar2 = null;
                gridLayoutOrientation2 = null;
            }
            if ((j2 & 193) != 0) {
                j11 = j2;
                ObservableInt observableInt4 = gVar != null ? gVar.V : null;
                i18 = 0;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i19 = observableInt4.b;
                }
                if ((j11 & 194) != 0) {
                    if (gVar != null) {
                        observableInt3 = gVar.W;
                    } else {
                        observableInt3 = null;
                    }
                    i9 = i19;
                    R(1, observableInt3);
                    int i24 = observableInt3 != null ? observableInt3.b : 0;
                    j12 = j11 & 196;
                    i20 = i24;
                    if (j12 != 0) {
                        if (gVar != null) {
                            z12 = gVar.E;
                            ObservableBoolean observableBoolean3 = gVar.c0;
                            bVar4 = gVar.A0;
                            observableBoolean2 = observableBoolean3;
                        } else {
                            observableBoolean2 = null;
                            bVar4 = null;
                            z12 = false;
                        }
                        R(2, observableBoolean2);
                        if (j12 != 0) {
                            if (z12) {
                                j15 = 32768;
                            } else {
                                j15 = 16384;
                            }
                            j11 |= j15;
                        }
                        if (observableBoolean2 != null) {
                            long j17 = j11;
                            z11 = observableBoolean2.b;
                            j13 = j17;
                        } else {
                            j13 = j11;
                            z11 = false;
                        }
                    } else {
                        bVar4 = null;
                        j13 = j11;
                        z11 = false;
                        z12 = false;
                    }
                    j14 = j13;
                    if ((j13 & 232) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.C1;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z14 = observableBoolean.b;
                        } else {
                            z14 = false;
                        }
                        if ((j14 & 200) != 0) {
                            if (z14) {
                                j14 |= j6;
                            } else {
                                j14 |= 256;
                            }
                        }
                        if ((j14 & 232) != 0) {
                            if (z14) {
                                j14 |= 8192;
                            } else {
                                j14 |= j5;
                            }
                        }
                        z13 = z14;
                        j13 = j14;
                    } else {
                        z13 = false;
                    }
                    if ((j13 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.p0;
                        } else {
                            qVar2 = null;
                        }
                        T(4, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j13 & 224) != 0) {
                        if (gVar != null) {
                            observableInt2 = gVar.A1;
                        } else {
                            observableInt2 = null;
                        }
                        androidx.databinding.q qVar3 = qVar2;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                        ThemeType themeType3 = themeType2;
                        observableInt = observableInt2;
                        uVar = uVar2;
                        aVar3 = aVar5;
                        aVar2 = aVar4;
                        hVar = hVar2;
                        BusinessLine businessLine5 = businessLine2;
                        i4 = i15;
                        bVar = bVar4;
                        map = map2;
                        i3 = i17;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        j3 = j13;
                        qVar = qVar3;
                        i8 = i20;
                        z4 = z12;
                        z3 = z10;
                        i7 = i16;
                        z2 = z13;
                        businessLine = businessLine5;
                        bVar2 = bVar3;
                        fVar = fVar2;
                        z = z11;
                        themeType = themeType3;
                    } else {
                        androidx.databinding.q qVar4 = qVar2;
                        i2 = i2;
                        uVar = uVar2;
                        cVar = cVar;
                        i9 = i9;
                        aVar3 = aVar5;
                        themeCategories = themeCategories;
                        aVar2 = aVar4;
                        i5 = i5;
                        hVar = hVar2;
                        aVar = aVar;
                        i6 = 0;
                        BusinessLine businessLine6 = businessLine2;
                        i4 = i15;
                        bVar = bVar4;
                        map = map2;
                        i3 = i17;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        j3 = j13;
                        qVar = qVar4;
                        i8 = i20;
                        z4 = z12;
                        z3 = z10;
                        i7 = i16;
                        z2 = z13;
                        businessLine = businessLine6;
                        bVar2 = bVar3;
                        fVar = fVar2;
                        z = z11;
                        themeType = themeType2;
                        observableInt = null;
                    }
                } else {
                    i9 = i19;
                }
                j12 = j11 & 196;
                i20 = i24;
                if (j12 != 0) {
                    if (gVar != null) {
                        z12 = gVar.E;
                        ObservableBoolean observableBoolean4 = gVar.c0;
                        bVar4 = gVar.A0;
                        observableBoolean2 = observableBoolean4;
                    } else {
                        observableBoolean2 = null;
                        bVar4 = null;
                        z12 = false;
                    }
                    R(2, observableBoolean2);
                    if (j12 != 0) {
                        if (z12) {
                            j15 = 32768;
                        } else {
                            j15 = 16384;
                        }
                        j11 |= j15;
                    }
                    if (observableBoolean2 != null) {
                        long j18 = j11;
                        z11 = observableBoolean2.b;
                        j13 = j18;
                    } else {
                        j13 = j11;
                        z11 = false;
                    }
                } else {
                    bVar4 = null;
                    j13 = j11;
                    z11 = false;
                    z12 = false;
                }
                j14 = j13;
                if ((j13 & 232) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.C1;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z14 = observableBoolean.b;
                    } else {
                        z14 = false;
                    }
                    if ((j14 & 200) != 0) {
                        if (z14) {
                            j14 |= j6;
                        } else {
                            j14 |= 256;
                        }
                    }
                    if ((j14 & 232) != 0) {
                        if (z14) {
                            j14 |= 8192;
                        } else {
                            j14 |= j5;
                        }
                    }
                    z13 = z14;
                    j13 = j14;
                } else {
                    z13 = false;
                }
                if ((j13 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.p0;
                    } else {
                        qVar2 = null;
                    }
                    T(4, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j13 & 224) != 0) {
                    if (gVar != null) {
                        observableInt2 = gVar.A1;
                    } else {
                        observableInt2 = null;
                    }
                    androidx.databinding.q qVar5 = qVar2;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    ThemeType themeType4 = themeType2;
                    observableInt = observableInt2;
                    uVar = uVar2;
                    aVar3 = aVar5;
                    aVar2 = aVar4;
                    hVar = hVar2;
                    BusinessLine businessLine7 = businessLine2;
                    i4 = i15;
                    bVar = bVar4;
                    map = map2;
                    i3 = i17;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    j3 = j13;
                    qVar = qVar5;
                    i8 = i20;
                    z4 = z12;
                    z3 = z10;
                    i7 = i16;
                    z2 = z13;
                    businessLine = businessLine7;
                    bVar2 = bVar3;
                    fVar = fVar2;
                    z = z11;
                    themeType = themeType4;
                } else {
                    androidx.databinding.q qVar6 = qVar2;
                    i2 = i2;
                    uVar = uVar2;
                    cVar = cVar;
                    i9 = i9;
                    aVar3 = aVar5;
                    themeCategories = themeCategories;
                    aVar2 = aVar4;
                    i5 = i5;
                    hVar = hVar2;
                    aVar = aVar;
                    i6 = 0;
                    BusinessLine businessLine8 = businessLine2;
                    i4 = i15;
                    bVar = bVar4;
                    map = map2;
                    i3 = i17;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    j3 = j13;
                    qVar = qVar6;
                    i8 = i20;
                    z4 = z12;
                    z3 = z10;
                    i7 = i16;
                    z2 = z13;
                    businessLine = businessLine8;
                    bVar2 = bVar3;
                    fVar = fVar2;
                    z = z11;
                    themeType = themeType2;
                    observableInt = null;
                }
            } else {
                j11 = j2;
                i18 = 0;
            }
            i19 = i18;
            if ((j11 & 194) != 0) {
                if (gVar != null) {
                    observableInt3 = gVar.W;
                } else {
                    observableInt3 = null;
                }
                i9 = i19;
                R(1, observableInt3);
                if (observableInt3 != null) {
                }
                j12 = j11 & 196;
                i20 = i24;
                if (j12 != 0) {
                    if (gVar != null) {
                        z12 = gVar.E;
                        ObservableBoolean observableBoolean5 = gVar.c0;
                        bVar4 = gVar.A0;
                        observableBoolean2 = observableBoolean5;
                    } else {
                        observableBoolean2 = null;
                        bVar4 = null;
                        z12 = false;
                    }
                    R(2, observableBoolean2);
                    if (j12 != 0) {
                        if (z12) {
                            j15 = 32768;
                        } else {
                            j15 = 16384;
                        }
                        j11 |= j15;
                    }
                    if (observableBoolean2 != null) {
                        long j19 = j11;
                        z11 = observableBoolean2.b;
                        j13 = j19;
                    } else {
                        j13 = j11;
                        z11 = false;
                    }
                } else {
                    bVar4 = null;
                    j13 = j11;
                    z11 = false;
                    z12 = false;
                }
                j14 = j13;
                if ((j13 & 232) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.C1;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z14 = observableBoolean.b;
                    } else {
                        z14 = false;
                    }
                    if ((j14 & 200) != 0) {
                        if (z14) {
                            j14 |= j6;
                        } else {
                            j14 |= 256;
                        }
                    }
                    if ((j14 & 232) != 0) {
                        if (z14) {
                            j14 |= 8192;
                        } else {
                            j14 |= j5;
                        }
                    }
                    z13 = z14;
                    j13 = j14;
                } else {
                    z13 = false;
                }
                if ((j13 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.p0;
                    } else {
                        qVar2 = null;
                    }
                    T(4, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j13 & 224) != 0) {
                    if (gVar != null) {
                        observableInt2 = gVar.A1;
                    } else {
                        observableInt2 = null;
                    }
                    androidx.databinding.q qVar7 = qVar2;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    ThemeType themeType5 = themeType2;
                    observableInt = observableInt2;
                    uVar = uVar2;
                    aVar3 = aVar5;
                    aVar2 = aVar4;
                    hVar = hVar2;
                    BusinessLine businessLine9 = businessLine2;
                    i4 = i15;
                    bVar = bVar4;
                    map = map2;
                    i3 = i17;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    j3 = j13;
                    qVar = qVar7;
                    i8 = i20;
                    z4 = z12;
                    z3 = z10;
                    i7 = i16;
                    z2 = z13;
                    businessLine = businessLine9;
                    bVar2 = bVar3;
                    fVar = fVar2;
                    z = z11;
                    themeType = themeType5;
                } else {
                    androidx.databinding.q qVar8 = qVar2;
                    i2 = i2;
                    uVar = uVar2;
                    cVar = cVar;
                    i9 = i9;
                    aVar3 = aVar5;
                    themeCategories = themeCategories;
                    aVar2 = aVar4;
                    i5 = i5;
                    hVar = hVar2;
                    aVar = aVar;
                    i6 = 0;
                    BusinessLine businessLine10 = businessLine2;
                    i4 = i15;
                    bVar = bVar4;
                    map = map2;
                    i3 = i17;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    j3 = j13;
                    qVar = qVar8;
                    i8 = i20;
                    z4 = z12;
                    z3 = z10;
                    i7 = i16;
                    z2 = z13;
                    businessLine = businessLine10;
                    bVar2 = bVar3;
                    fVar = fVar2;
                    z = z11;
                    themeType = themeType2;
                    observableInt = null;
                }
            } else {
                i9 = i19;
            }
            j12 = j11 & 196;
            i20 = i24;
            if (j12 != 0) {
                if (gVar != null) {
                    z12 = gVar.E;
                    ObservableBoolean observableBoolean6 = gVar.c0;
                    bVar4 = gVar.A0;
                    observableBoolean2 = observableBoolean6;
                } else {
                    observableBoolean2 = null;
                    bVar4 = null;
                    z12 = false;
                }
                R(2, observableBoolean2);
                if (j12 != 0) {
                    if (z12) {
                        j15 = 32768;
                    } else {
                        j15 = 16384;
                    }
                    j11 |= j15;
                }
                if (observableBoolean2 != null) {
                    long j110 = j11;
                    z11 = observableBoolean2.b;
                    j13 = j110;
                } else {
                    j13 = j11;
                    z11 = false;
                }
            } else {
                bVar4 = null;
                j13 = j11;
                z11 = false;
                z12 = false;
            }
            j14 = j13;
            if ((j13 & 232) != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.C1;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z14 = observableBoolean.b;
                } else {
                    z14 = false;
                }
                if ((j14 & 200) != 0) {
                    if (z14) {
                        j14 |= j6;
                    } else {
                        j14 |= 256;
                    }
                }
                if ((j14 & 232) != 0) {
                    if (z14) {
                        j14 |= 8192;
                    } else {
                        j14 |= j5;
                    }
                }
                z13 = z14;
                j13 = j14;
            } else {
                z13 = false;
            }
            if ((j13 & j4) != 0) {
                if (gVar != null) {
                    qVar2 = gVar.p0;
                } else {
                    qVar2 = null;
                }
                T(4, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j13 & 224) != 0) {
                if (gVar != null) {
                    observableInt2 = gVar.A1;
                } else {
                    observableInt2 = null;
                }
                androidx.databinding.q qVar9 = qVar2;
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
                ThemeType themeType6 = themeType2;
                observableInt = observableInt2;
                uVar = uVar2;
                aVar3 = aVar5;
                aVar2 = aVar4;
                hVar = hVar2;
                BusinessLine businessLine11 = businessLine2;
                i4 = i15;
                bVar = bVar4;
                map = map2;
                i3 = i17;
                gridLayoutOrientation = gridLayoutOrientation2;
                j3 = j13;
                qVar = qVar9;
                i8 = i20;
                z4 = z12;
                z3 = z10;
                i7 = i16;
                z2 = z13;
                businessLine = businessLine11;
                bVar2 = bVar3;
                fVar = fVar2;
                z = z11;
                themeType = themeType6;
            } else {
                androidx.databinding.q qVar10 = qVar2;
                i2 = i2;
                uVar = uVar2;
                cVar = cVar;
                i9 = i9;
                aVar3 = aVar5;
                themeCategories = themeCategories;
                aVar2 = aVar4;
                i5 = i5;
                hVar = hVar2;
                aVar = aVar;
                i6 = 0;
                BusinessLine businessLine12 = businessLine2;
                i4 = i15;
                bVar = bVar4;
                map = map2;
                i3 = i17;
                gridLayoutOrientation = gridLayoutOrientation2;
                j3 = j13;
                qVar = qVar10;
                i8 = i20;
                z4 = z12;
                z3 = z10;
                i7 = i16;
                z2 = z13;
                businessLine = businessLine12;
                bVar2 = bVar3;
                fVar = fVar2;
                z = z11;
                themeType = themeType2;
                observableInt = null;
            }
        } else {
            j3 = j2;
            j4 = 208;
            j5 = 4096;
            j6 = 512;
            uVar = null;
            hVar = null;
            bVar = null;
            aVar = null;
            aVar2 = null;
            fVar = null;
            cVar = null;
            aVar3 = null;
            bVar2 = null;
            observableInt = null;
            gridLayoutOrientation = null;
            themeType = null;
            businessLine = null;
            themeCategories = null;
            map = null;
            qVar = null;
            i2 = 0;
            z = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z2 = false;
            z3 = false;
            i7 = 0;
            i8 = 0;
            z4 = false;
            i9 = 0;
        }
        boolean zW3 = ((j3 & j6) == 0 || gVar == null) ? false : gVar.W3();
        if ((j3 & 196) != 0) {
            z5 = z4 ? z : false;
        } else {
            z5 = false;
        }
        if ((j3 & j5) != 0) {
            z7 = z;
            ObservableInt observableInt5 = gVar != null ? gVar.A1 : observableInt;
            z6 = z5;
            R(5, observableInt5);
            if (observableInt5 != null) {
                i10 = observableInt5.b;
            }
            j7 = j3 & 200;
            if (j7 != 0) {
                if (!z2) {
                    zW3 = false;
                }
                if (j7 != 0) {
                    if (zW3) {
                        j3 |= 524288;
                    } else {
                        j3 |= 262144;
                    }
                }
            } else {
                zW3 = false;
            }
            if ((j3 & 232) != 0) {
                i11 = 0;
            } else if (z2) {
                i11 = 8;
            } else {
                i11 = i10;
            }
            if ((j3 & 524288) != 0) {
                if (gVar != null) {
                    z9 = gVar.O;
                } else {
                    z9 = false;
                }
                z8 = !z9;
            } else {
                z8 = false;
            }
            j8 = j3 & 200;
            if (j8 != 0) {
                if (!zW3) {
                    z8 = false;
                }
                if (j8 != 0) {
                    if (z8) {
                        j10 = 131072;
                    } else {
                        j10 = 65536;
                    }
                    j3 |= j10;
                }
                if (z8) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
                i12 = i14;
            } else {
                i12 = 0;
            }
            j9 = j3;
            if ((j9 & 232) != 0) {
                i13 = i10;
                if (!this.w.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i11);
                }
            } else {
                i13 = i10;
            }
            if ((j9 & 192) != 0) {
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(3, bVar2);
                }
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(225, aVar2);
                }
                com.facebook.appevents.c.m0(this.B, i4);
                in.swiggy.android.network.interceptors.v.F(this.y, i3);
                in.swiggy.android.network.interceptors.v.A(this.y, i2);
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, aVar3);
                in.swiggy.android.mxn.bindingadapters.w.t(this.y, cVar);
                recyclerView = this.y;
                recyclerView.getClass();
                if (fVar != null) {
                    Object tag = recyclerView.getTag();
                    h1Var = tag instanceof androidx.recyclerview.widget.h1 ? (androidx.recyclerview.widget.h1) tag : null;
                    if (h1Var != null) {
                        recyclerView.o0(h1Var);
                    }
                    float f2 = recyclerView.getContext().getResources().getDisplayMetrics().widthPixels * 0.12f;
                    Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    in.swiggy.android.mxn.feature.stackedwidget.j jVar3 = new in.swiggy.android.mxn.feature.stackedwidget.j(new GestureDetector(recyclerView.getContext(), new in.swiggy.android.mxn.feature.stackedwidget.i(recyclerView, ref$BooleanRef, fVar)), ref$FloatRef, ref$BooleanRef, f2, fVar);
                    recyclerView.setTag(jVar3);
                    recyclerView.k(jVar3);
                }
                in.swiggy.android.mvvm.bindingadapters.b.L0(this.y, map, i7, false, false, gridLayoutOrientation, themeType, false, businessLine, themeCategories);
                in.swiggy.android.mvvm.bindingadapters.b.E0(this.y, uVar, Boolean.valueOf(z3));
                recyclerView2 = this.y;
                recyclerView2.getClass();
                if (hVar != null) {
                    if (z4) {
                        in.swiggy.android.commonsui.bindingadapters.g.o0(recyclerView2, hVar);
                    } else {
                        in.swiggy.android.commonsui.bindingadapters.g.m0(recyclerView2, hVar);
                    }
                }
                if (!this.z.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, aVar);
                }
            }
            if ((j9 & 224) != 0 && this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(172, Integer.valueOf(i13));
            }
            if ((j9 & 200) != 0) {
                kotlin.jvm.internal.m.d(this.x, i12);
            }
            if ((j9 & 196) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.q0(this.y, z6);
                in.swiggy.android.mxn.bindingadapters.w.u(this.y, bVar, z7);
            }
            if ((j9 & 128) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, true);
            }
            if ((j9 & 193) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.L(this.y, i9);
            }
            if ((j9 & j4) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
            }
            if ((j9 & 194) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.y, i8, true);
            }
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        z6 = z5;
        z7 = z;
        i10 = i6;
        j7 = j3 & 200;
        if (j7 != 0) {
            if (!z2) {
                zW3 = false;
            }
            if (j7 != 0) {
                if (zW3) {
                    j3 |= 524288;
                } else {
                    j3 |= 262144;
                }
            }
        } else {
            zW3 = false;
        }
        if ((j3 & 232) != 0) {
            i11 = 0;
        } else if (z2) {
            i11 = 8;
        } else {
            i11 = i10;
        }
        if ((j3 & 524288) != 0) {
            if (gVar != null) {
                z9 = gVar.O;
            } else {
                z9 = false;
            }
            z8 = !z9;
        } else {
            z8 = false;
        }
        j8 = j3 & 200;
        if (j8 != 0) {
            if (!zW3) {
                z8 = false;
            }
            if (j8 != 0) {
                if (z8) {
                    j10 = 131072;
                } else {
                    j10 = 65536;
                }
                j3 |= j10;
            }
            if (z8) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            i12 = i14;
        } else {
            i12 = 0;
        }
        j9 = j3;
        if ((j9 & 232) != 0) {
            i13 = i10;
            if (!this.w.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i11);
            }
        } else {
            i13 = i10;
        }
        if ((j9 & 192) != 0) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(3, bVar2);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, aVar2);
            }
            com.facebook.appevents.c.m0(this.B, i4);
            in.swiggy.android.network.interceptors.v.F(this.y, i3);
            in.swiggy.android.network.interceptors.v.A(this.y, i2);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, aVar3);
            in.swiggy.android.mxn.bindingadapters.w.t(this.y, cVar);
            recyclerView = this.y;
            recyclerView.getClass();
            if (fVar != null) {
                Object tag2 = recyclerView.getTag();
                h1Var = tag2 instanceof androidx.recyclerview.widget.h1 ? (androidx.recyclerview.widget.h1) tag2 : null;
                if (h1Var != null) {
                    recyclerView.o0(h1Var);
                }
                float f3 = recyclerView.getContext().getResources().getDisplayMetrics().widthPixels * 0.12f;
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                in.swiggy.android.mxn.feature.stackedwidget.j jVar4 = new in.swiggy.android.mxn.feature.stackedwidget.j(new GestureDetector(recyclerView.getContext(), new in.swiggy.android.mxn.feature.stackedwidget.i(recyclerView, ref$BooleanRef2, fVar)), ref$FloatRef2, ref$BooleanRef2, f3, fVar);
                recyclerView.setTag(jVar4);
                recyclerView.k(jVar4);
            }
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.y, map, i7, false, false, gridLayoutOrientation, themeType, false, businessLine, themeCategories);
            in.swiggy.android.mvvm.bindingadapters.b.E0(this.y, uVar, Boolean.valueOf(z3));
            recyclerView2 = this.y;
            recyclerView2.getClass();
            if (hVar != null) {
                if (z4) {
                    in.swiggy.android.commonsui.bindingadapters.g.o0(recyclerView2, hVar);
                } else {
                    in.swiggy.android.commonsui.bindingadapters.g.m0(recyclerView2, hVar);
                }
            }
            if (!this.z.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, aVar);
            }
        }
        if ((j9 & 224) != 0) {
            ((androidx.databinding.z) this.w.b).N(172, Integer.valueOf(i13));
        }
        if ((j9 & 200) != 0) {
            kotlin.jvm.internal.m.d(this.x, i12);
        }
        if ((j9 & 196) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.y, z6);
            in.swiggy.android.mxn.bindingadapters.w.u(this.y, bVar, z7);
        }
        if ((j9 & 128) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, true);
        }
        if ((j9 & 193) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.y, i9);
        }
        if ((j9 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j9 & 194) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.y, i8, true);
        }
        zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 128L;
        }
        C();
    }
}

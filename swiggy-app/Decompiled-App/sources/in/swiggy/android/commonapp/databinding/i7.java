package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.feature.home.stackedwidget.StackedItemViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class i7 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public final in.swiggy.android.widget.commons.databinding.h A;
    public final StackedItemViewPager B;
    public final ImageView C;
    public final FrameLayout D;
    public in.swiggy.android.mxn.feature.stackedwidget.n E;
    public long F;
    public final in.swiggy.android.widget.commons.databinding.h w;
    public final in.swiggy.android.widget.commons.databinding.c x;
    public final k7 y;
    public final MaterialCardView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        G = zVar;
        int i2 = in.swiggy.android.widget.commons.g.separator_config;
        zVar.Q(1, new String[]{"separator_config", "separator_config"}, new int[]{6, 9}, new int[]{i2, i2});
        zVar.Q(4, new String[]{"card_header_dls", "stacked_widget_tabs_variants"}, new int[]{7, 8}, new int[]{in.swiggy.android.widget.commons.g.card_header_dls, in.swiggy.android.commonapp.i.stacked_widget_tabs_variants});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, G, null);
        in.swiggy.android.widget.commons.databinding.h hVar = (in.swiggy.android.widget.commons.databinding.h) objArrX[9];
        in.swiggy.android.widget.commons.databinding.c cVar = (in.swiggy.android.widget.commons.databinding.c) objArrX[7];
        k7 k7Var = (k7) objArrX[8];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        in.swiggy.android.widget.commons.databinding.h hVar2 = (in.swiggy.android.widget.commons.databinding.h) objArrX[6];
        StackedItemViewPager stackedItemViewPager = (StackedItemViewPager) objArrX[5];
        ImageView imageView = (ImageView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[4];
        this.w = hVar;
        this.x = cVar;
        this.y = k7Var;
        this.z = materialCardView;
        this.A = hVar2;
        this.B = stackedItemViewPager;
        this.C = imageView;
        this.D = frameLayout;
        this.F = -1L;
        if (hVar != null) {
            hVar.f10148k = this;
        }
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (k7Var != null) {
            k7Var.f10148k = this;
        }
        linearLayout.setTag(null);
        materialCardView.setTag(null);
        if (hVar2 != null) {
            hVar2.f10148k = this;
        }
        stackedItemViewPager.setTag(null);
        imageView.setTag(null);
        frameLayout.setTag(null);
        linearLayout2.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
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
        this.A.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.mxn.feature.stackedwidget.n) obj;
        synchronized (this) {
            this.F |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x017c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0188  */
    /* JADX WARN: Code duplicated, block: B:43:0x0190  */
    /* JADX WARN: Code duplicated, block: B:44:0x0193  */
    /* JADX WARN: Code duplicated, block: B:48:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x019f  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        com.google.android.material.shape.o oVar;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVarS3;
        in.swiggy.android.widget.commons.i iVar;
        in.swiggy.android.widget.commons.i iVar2;
        String str;
        in.swiggy.android.commons.utils.e0 e0Var;
        ArrayList arrayList;
        in.swiggy.android.commons.utils.e0 e0Var2;
        long j8;
        long j9;
        long j10;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        boolean z4;
        boolean z5;
        long j11;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        long j12;
        boolean z6;
        boolean z7;
        int i11;
        in.swiggy.android.widget.commons.i iVar3;
        long j13;
        int i12;
        int i13;
        long j14;
        long j15;
        long j16;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i14;
        ObservableInt observableInt3;
        com.google.android.material.shape.o oVar2;
        in.swiggy.android.widget.commons.i iVar4;
        in.swiggy.android.commons.utils.e0 e0Var3;
        String str2;
        in.swiggy.android.widget.commons.i iVar5;
        long j17;
        long j18;
        boolean z8;
        int i15;
        boolean z9;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        final in.swiggy.android.mxn.feature.stackedwidget.n nVar = this.E;
        if ((807 & j2) != 0) {
            long j19 = j2 & 768;
            final int i16 = 1;
            if (j19 != 0) {
                if (nVar != null) {
                    j3 = 800;
                    in.swiggy.android.widget.commons.i iVar6 = nVar.R;
                    int iIntValue = ((Number) nVar.A0.getF87262a()).intValue();
                    j4 = FileUtils.ONE_KB;
                    boolean z10 = nVar.V;
                    in.swiggy.android.widget.commons.i iVar7 = nVar.S;
                    j5 = 772;
                    in.swiggy.android.commons.utils.e0 e0Var4 = new in.swiggy.android.commons.utils.e0() { // from class: in.swiggy.android.mxn.feature.stackedwidget.k
                        @Override // in.swiggy.android.commons.utils.e0
                        public final void run() {
                            int i17 = i16;
                            n nVar2 = nVar;
                            switch (i17) {
                                case 0:
                                    nVar2.U1.f(0);
                                    break;
                                default:
                                    nVar2.U1.f(8);
                                    break;
                            }
                        }
                    };
                    String str3 = (String) nVar.T1.getF87262a();
                    j6 = 770;
                    boolean z11 = nVar.y1;
                    iVar5 = iVar6;
                    long j20 = nVar.b2;
                    boolean z12 = nVar.d2;
                    long j21 = nVar.c2;
                    j7 = 769;
                    int iIntValue2 = ((Number) nVar.c1.getF87262a()).intValue();
                    boolean zBooleanValue = ((Boolean) nVar.x1.getF87262a()).booleanValue();
                    int iIntValue3 = ((Number) nVar.C0.getF87262a()).intValue();
                    bVar2 = (in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a();
                    i11 = iIntValue3;
                    final int i17 = 0;
                    e0Var2 = new in.swiggy.android.commons.utils.e0() { // from class: in.swiggy.android.mxn.feature.stackedwidget.k
                        @Override // in.swiggy.android.commons.utils.e0
                        public final void run() {
                            int i18 = i17;
                            n nVar2 = nVar;
                            switch (i18) {
                                case 0:
                                    nVar2.U1.f(0);
                                    break;
                                default:
                                    nVar2.U1.f(8);
                                    break;
                            }
                        }
                    };
                    gVar = (in.swiggy.android.widget.commons.cardheader.g) nVar.Q.getF87262a();
                    j8 = nVar.a2;
                    ArrayList arrayList2 = nVar.p0;
                    int iIntValue4 = ((Number) nVar.e1.getF87262a()).intValue();
                    rVarS3 = nVar.S3();
                    arrayList = arrayList2;
                    oVar2 = (com.google.android.material.shape.o) nVar.g1.getF87262a();
                    z8 = zBooleanValue;
                    i2 = iIntValue2;
                    z = z12;
                    z2 = z11;
                    str2 = str3;
                    e0Var3 = e0Var4;
                    iVar4 = iVar7;
                    z9 = z10;
                    i4 = iIntValue;
                    j18 = j20;
                    j17 = j21;
                    i15 = iIntValue4;
                } else {
                    j3 = 800;
                    j4 = FileUtils.ONE_KB;
                    j5 = 772;
                    j6 = 770;
                    j7 = 769;
                    oVar2 = null;
                    iVar4 = null;
                    e0Var3 = null;
                    str2 = null;
                    iVar5 = null;
                    bVar2 = null;
                    e0Var2 = null;
                    gVar = null;
                    rVarS3 = null;
                    arrayList = null;
                    j17 = 0;
                    j18 = 0;
                    j8 = 0;
                    z8 = false;
                    i15 = 0;
                    i4 = 0;
                    z9 = false;
                    z2 = false;
                    z = false;
                    i2 = 0;
                    i11 = 0;
                }
                if (j19 != 0) {
                    j2 |= z9 ? 8192L : 4096L;
                }
                i5 = z9 ? 0 : 8;
                z7 = !z8;
                int i18 = i15;
                z6 = z8;
                long j22 = j17;
                oVar = oVar2;
                i6 = i18;
                j2 = j2;
                str = str2;
                iVar3 = iVar5;
                iVar2 = iVar4;
                e0Var = e0Var3;
                j9 = j18;
                j12 = j22;
            } else {
                j3 = 800;
                j4 = FileUtils.ONE_KB;
                j5 = 772;
                j6 = 770;
                j7 = 769;
                oVar = null;
                iVar2 = null;
                e0Var = null;
                bVar2 = null;
                e0Var2 = null;
                gVar = null;
                rVarS3 = null;
                arrayList = null;
                j12 = 0;
                j9 = 0;
                j8 = 0;
                z6 = false;
                i6 = 0;
                i4 = 0;
                i5 = 0;
                z2 = false;
                z = false;
                i2 = 0;
                z7 = false;
                i11 = 0;
                str = null;
                iVar3 = null;
            }
            if ((j2 & j7) != 0) {
                j13 = j2;
                ObservableInt observableInt4 = nVar != null ? nVar.p1 : null;
                i12 = 0;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i13 = observableInt4.b;
                }
                if ((j13 & j6) != 0) {
                    if (nVar != null) {
                        observableInt3 = (ObservableInt) nVar.e2.getF87262a();
                    } else {
                        observableInt3 = null;
                    }
                    i10 = i13;
                    R(1, observableInt3);
                    i8 = observableInt3 != null ? observableInt3.b : 0;
                    j14 = j13 & j5;
                    if (j14 != 0) {
                        if (nVar != null) {
                            observableInt2 = nVar.U1;
                        } else {
                            observableInt2 = null;
                        }
                        R(2, observableInt2);
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        if (i14 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (j14 != 0) {
                            if (z5) {
                                j13 |= 2048;
                            } else {
                                j13 |= j4;
                            }
                        }
                        long j23 = j13;
                        i9 = i14;
                        j15 = j23;
                    } else {
                        j15 = j13;
                        i9 = 0;
                        z5 = false;
                    }
                    if ((j15 & j3) != 0) {
                        j16 = j15;
                        if (nVar != null) {
                            observableInt = nVar.W1;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            j10 = j16;
                            boolean z13 = z7;
                            i7 = observableInt.b;
                            z4 = z13;
                        }
                        int i19 = i11;
                        z3 = z6;
                        bVar = bVar2;
                        iVar = iVar3;
                        j11 = j12;
                        i3 = i19;
                    } else {
                        j16 = j15;
                    }
                    j10 = j16;
                    z4 = z7;
                    i7 = 0;
                    int i110 = i11;
                    z3 = z6;
                    bVar = bVar2;
                    iVar = iVar3;
                    j11 = j12;
                    i3 = i110;
                } else {
                    i10 = i13;
                }
                j14 = j13 & j5;
                if (j14 != 0) {
                    if (nVar != null) {
                        observableInt2 = nVar.U1;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    if (i14 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j14 != 0) {
                        if (z5) {
                            j13 |= 2048;
                        } else {
                            j13 |= j4;
                        }
                    }
                    long j24 = j13;
                    i9 = i14;
                    j15 = j24;
                } else {
                    j15 = j13;
                    i9 = 0;
                    z5 = false;
                }
                if ((j15 & j3) != 0) {
                    j16 = j15;
                    if (nVar != null) {
                        observableInt = nVar.W1;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        j10 = j16;
                        boolean z14 = z7;
                        i7 = observableInt.b;
                        z4 = z14;
                    }
                    int i111 = i11;
                    z3 = z6;
                    bVar = bVar2;
                    iVar = iVar3;
                    j11 = j12;
                    i3 = i111;
                } else {
                    j16 = j15;
                }
                j10 = j16;
                z4 = z7;
                i7 = 0;
                int i112 = i11;
                z3 = z6;
                bVar = bVar2;
                iVar = iVar3;
                j11 = j12;
                i3 = i112;
            } else {
                j13 = j2;
                i12 = 0;
            }
            i13 = i12;
            if ((j13 & j6) != 0) {
                if (nVar != null) {
                    observableInt3 = (ObservableInt) nVar.e2.getF87262a();
                } else {
                    observableInt3 = null;
                }
                i10 = i13;
                R(1, observableInt3);
                if (observableInt3 != null) {
                }
                j14 = j13 & j5;
                if (j14 != 0) {
                    if (nVar != null) {
                        observableInt2 = nVar.U1;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    if (i14 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j14 != 0) {
                        if (z5) {
                            j13 |= 2048;
                        } else {
                            j13 |= j4;
                        }
                    }
                    long j25 = j13;
                    i9 = i14;
                    j15 = j25;
                } else {
                    j15 = j13;
                    i9 = 0;
                    z5 = false;
                }
                if ((j15 & j3) != 0) {
                    j16 = j15;
                    if (nVar != null) {
                        observableInt = nVar.W1;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        j10 = j16;
                        boolean z15 = z7;
                        i7 = observableInt.b;
                        z4 = z15;
                    }
                    int i113 = i11;
                    z3 = z6;
                    bVar = bVar2;
                    iVar = iVar3;
                    j11 = j12;
                    i3 = i113;
                } else {
                    j16 = j15;
                }
                j10 = j16;
                z4 = z7;
                i7 = 0;
                int i114 = i11;
                z3 = z6;
                bVar = bVar2;
                iVar = iVar3;
                j11 = j12;
                i3 = i114;
            } else {
                i10 = i13;
            }
            j14 = j13 & j5;
            if (j14 != 0) {
                if (nVar != null) {
                    observableInt2 = nVar.U1;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i14 = observableInt2.b;
                } else {
                    i14 = 0;
                }
                if (i14 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (j14 != 0) {
                    if (z5) {
                        j13 |= 2048;
                    } else {
                        j13 |= j4;
                    }
                }
                long j26 = j13;
                i9 = i14;
                j15 = j26;
            } else {
                j15 = j13;
                i9 = 0;
                z5 = false;
            }
            if ((j15 & j3) != 0) {
                j16 = j15;
                if (nVar != null) {
                    observableInt = nVar.W1;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    j10 = j16;
                    boolean z16 = z7;
                    i7 = observableInt.b;
                    z4 = z16;
                }
                int i115 = i11;
                z3 = z6;
                bVar = bVar2;
                iVar = iVar3;
                j11 = j12;
                i3 = i115;
            } else {
                j16 = j15;
            }
            j10 = j16;
            z4 = z7;
            i7 = 0;
            int i116 = i11;
            z3 = z6;
            bVar = bVar2;
            iVar = iVar3;
            j11 = j12;
            i3 = i116;
        } else {
            j3 = 800;
            j4 = FileUtils.ONE_KB;
            j5 = 772;
            j6 = 770;
            j7 = 769;
            gVar = null;
            oVar = null;
            bVar = null;
            rVarS3 = null;
            iVar = null;
            iVar2 = null;
            str = null;
            e0Var = null;
            arrayList = null;
            e0Var2 = null;
            j8 = 0;
            j9 = 0;
            j10 = j2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z = false;
            z2 = false;
            i7 = 0;
            i8 = 0;
            z3 = false;
            i9 = 0;
            i10 = 0;
            z4 = false;
            z5 = false;
            j11 = 0;
        }
        long j27 = j10 & 768;
        HashMap<Class<?>, in.swiggy.android.mvvm.recyclerview.adapter.a> map = j27 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59451c.getF87262a() : null;
        int iN = ((j10 & j4) == 0 || nVar == null) ? 0 : nVar.A1;
        long j28 = j10 & j5;
        if (j28 == 0) {
            iN = 0;
        } else if (z5) {
            iN = androidx.databinding.z.n(this.D, in.swiggy.android.orderdetails.c.transparent);
        }
        if (j27 != 0) {
            this.w.Z(iVar2);
            this.x.Z(bVar);
            this.x.d0(Boolean.valueOf(z3));
            this.x.e0(Boolean.valueOf(z2));
            this.x.f0(gVar);
            kotlin.jvm.internal.m.d(this.y.f10142e, i5);
            this.y.Z(rVarS3);
            kotlin.jvm.internal.m.i0(this.z, i4);
            kotlin.jvm.internal.m.f0(this.z, i3);
            kotlin.jvm.internal.m.j0(this.z, i2);
            kotlin.jvm.internal.m.e0(this.z, i6);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.f0(this.z, oVar);
            this.A.Z(iVar);
            this.B.setAnimationDelay(j8);
            this.B.setAnimationDuration(j9);
            this.B.setSlideAnimationDuration(j11);
            StackedItemViewPager stackedItemViewPager = this.B;
            stackedItemViewPager.getClass();
            stackedItemViewPager.setSlideTransitionEnabled(z);
            StackedItemViewPager stackedItemViewPager2 = this.B;
            stackedItemViewPager2.getClass();
            map.getClass();
            arrayList.getClass();
            stackedItemViewPager2.setViewMapper(map);
            stackedItemViewPager2.setItems(arrayList);
            com.google.android.play.core.splitinstall.l.L(this.C, str, e0Var, e0Var2, BucketKey$BucketKeyValue.PASSIVE);
            com.facebook.appevents.c.Q(this.D, z4);
        }
        if ((j10 & j7) != 0) {
            this.z.setCardBackgroundColor(i10);
        }
        if ((j10 & j6) != 0) {
            com.facebook.appevents.c.m0(this.B, i8);
        }
        if ((j10 & j3) != 0) {
            StackedItemViewPager stackedItemViewPager3 = this.B;
            stackedItemViewPager3.getClass();
            int i20 = i7;
            if (i20 != -1) {
                stackedItemViewPager3.setCurrentPosition(i20);
            }
        }
        if (j28 != 0) {
            kotlin.jvm.internal.m.d(this.C, i9);
            this.D.setBackgroundColor(iN);
        }
        this.A.h();
        this.x.h();
        this.y.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.A.p() || this.x.p() || this.y.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 512L;
        }
        this.A.t();
        this.x.t();
        this.y.t();
        this.w.t();
        C();
    }
}

package in.swiggy.android.food.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.network.interceptors.v;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final g A;
    public final androidx.compose.runtime.internal.b B;
    public final ComposeView C;
    public final androidx.compose.runtime.internal.b D;
    public final LinearLayout E;
    public y F;
    public final LinearLayout G;
    public long H;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final l y;
    public final p z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        I = zVar;
        zVar.Q(0, new String[]{"fragment_food_listing_container"}, new int[]{7}, new int[]{in.swiggy.android.food.e.fragment_food_listing_container});
        zVar.Q(3, new String[]{"food_search_bar_layout"}, new int[]{9}, new int[]{in.swiggy.android.food.e.food_search_bar_layout});
        zVar.Q(5, new String[]{"item_address_selector"}, new int[]{8}, new int[]{in.swiggy.android.food.e.item_address_selector});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_layout, 1);
        sparseIntArray.put(in.swiggy.android.food.d.food_text_loader_viewstub, 2);
        sparseIntArray.put(in.swiggy.android.food.d.sticky_container_layout, 10);
    }

    public b(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 11, I, J);
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        l lVar = (l) objArrX[7];
        p pVar = (p) objArrX[8];
        g gVar2 = (g) objArrX[9];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        ComposeView composeView = (ComposeView) objArrX[4];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[6];
        super(16, view, gVar);
        this.w = linearLayout;
        this.x = constraintLayout;
        this.y = lVar;
        this.z = pVar;
        this.A = gVar2;
        this.B = bVar;
        this.C = composeView;
        this.D = bVar2;
        this.E = linearLayout2;
        this.H = -1L;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        if (lVar != null) {
            lVar.f10148k = this;
        }
        if (pVar != null) {
            pVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        bVar.f6555e = this;
        composeView.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[3];
        this.G = linearLayout3;
        linearLayout3.setTag(null);
        bVar2.f6555e = this;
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32768;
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
        this.y.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (y) obj;
        synchronized (this) {
            this.H |= 65536;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0165  */
    /* JADX WARN: Code duplicated, block: B:101:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0173  */
    /* JADX WARN: Code duplicated, block: B:107:0x0178  */
    /* JADX WARN: Code duplicated, block: B:110:0x0181  */
    /* JADX WARN: Code duplicated, block: B:111:0x0184  */
    /* JADX WARN: Code duplicated, block: B:113:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0189  */
    /* JADX WARN: Code duplicated, block: B:116:0x018f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0193  */
    /* JADX WARN: Code duplicated, block: B:120:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:128:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:232:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0307  */
    /* JADX WARN: Code duplicated, block: B:237:0x030c  */
    /* JADX WARN: Code duplicated, block: B:239:0x0310  */
    /* JADX WARN: Code duplicated, block: B:244:0x031d  */
    /* JADX WARN: Code duplicated, block: B:247:0x0324  */
    /* JADX WARN: Code duplicated, block: B:248:0x0331  */
    /* JADX WARN: Code duplicated, block: B:251:0x0339  */
    /* JADX WARN: Code duplicated, block: B:253:0x0340  */
    /* JADX WARN: Code duplicated, block: B:256:0x034b  */
    /* JADX WARN: Code duplicated, block: B:258:0x035f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0374  */
    /* JADX WARN: Code duplicated, block: B:264:0x038a  */
    /* JADX WARN: Code duplicated, block: B:267:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:269:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:271:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:274:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:277:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:280:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:288:0x041a  */
    /* JADX WARN: Code duplicated, block: B:300:0x044c  */
    /* JADX WARN: Code duplicated, block: B:303:0x0468  */
    /* JADX WARN: Code duplicated, block: B:306:0x0473  */
    /* JADX WARN: Code duplicated, block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:90:0x0148  */
    /* JADX WARN: Code duplicated, block: B:92:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0156  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x015e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f2;
        boolean z2;
        boolean z3;
        in.swiggy.android.discovery.viewmodels.i iVar;
        int i2;
        in.swiggy.android.food.behaviour.b bVar;
        int i3;
        int iIntValue;
        int i4;
        int i5;
        boolean z4;
        int i6;
        boolean zG;
        float dimension;
        long j8;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        long j9;
        boolean z9;
        long j10;
        boolean z10;
        z zVar;
        z zVar2;
        long j11;
        int i7;
        long j12;
        long j13;
        long j14;
        in.swiggy.android.clusterwidget.masthead.i iVarS4;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        long j15;
        ObservableBoolean observableBoolean2;
        long j16;
        i0 i0VarN5;
        ObservableBoolean observableBoolean3;
        ObservableInt observableInt2;
        in.swiggy.android.feature.header.e eVarG4;
        ObservableBoolean observableBoolean4;
        boolean z11;
        long j17;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        y yVar = this.F;
        long j18 = 261979 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j18 != 0) {
            if ((j2 & 196610) == 0) {
                iVar = null;
            } else {
                ObservableField observableField = yVar != null ? yVar.J : null;
                R(1, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                } else {
                    iVar = null;
                }
            }
            j4 = 229376;
            if ((j2 & 196880) != 0) {
                bVar = yVar != null ? yVar.o : null;
                long j19 = j2 & 196864;
                j5 = FileUtils.ONE_GB;
                if (j19 == 0) {
                    f2 = 0.0f;
                } else {
                    androidx.browser.customtabs.d dVar = bVar != null ? bVar.f50781j : null;
                    ObservableFloat observableFloat = dVar != null ? (ObservableFloat) dVar.f899f : null;
                    R(8, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = 0.0f;
                    }
                }
                if ((j2 & 196624) == 0) {
                    i2 = 0;
                } else {
                    ObservableInt observableInt3 = bVar != null ? bVar.f50777f : null;
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                        i2 = observableInt3.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j2 & 196608) == 0 || bVar == null) {
                    j6 = 198144;
                } else {
                    in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) bVar.f50773a;
                    j6 = 198144;
                    iIntValue = ((Number) bVar.f50780i.getF87262a()).intValue() + com.google.android.play.core.appupdate.b.Q(bVar.f50774c.c(), bVar2.f31949a) + bVar2.u().z().intValue() + bVar.f50778g;
                }
                j11 = j2 & 204800;
                if (j11 != 0) {
                    if (yVar != null) {
                        eVarG4 = yVar.G4();
                    } else {
                        eVarG4 = null;
                    }
                    if (eVarG4 != null) {
                        observableBoolean4 = eVarG4.f48922f;
                    } else {
                        observableBoolean4 = null;
                    }
                    j7 = 196672;
                    R(13, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z11 = observableBoolean4.b;
                    } else {
                        z11 = false;
                    }
                    if (j11 != 0) {
                        if (z11) {
                            j17 = 42949672960L;
                        } else {
                            j17 = 21474836480L;
                        }
                        j2 |= j17;
                    }
                    if (z11) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    i7 = z11 ? 8 : 0;
                    if ((j2 & j7) == 0) {
                        i4 = 0;
                    } else {
                        if (yVar != null) {
                            observableInt2 = yVar.y4;
                        } else {
                            observableInt2 = null;
                        }
                        R(6, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    j12 = j2 & j6;
                    if (j12 != 0) {
                        if (yVar != null) {
                            i0VarN5 = yVar.n5();
                        } else {
                            i0VarN5 = null;
                        }
                        if (i0VarN5 != null) {
                            observableBoolean3 = i0VarN5.q;
                        } else {
                            observableBoolean3 = null;
                        }
                        j3 = 204800;
                        R(9, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z4 = observableBoolean3.b;
                        } else {
                            z4 = false;
                        }
                        if (j12 != 0) {
                            if (z4) {
                                j2 |= 2147483648L;
                            } else {
                                j2 |= j5;
                            }
                        }
                    } else {
                        j3 = 204800;
                        z4 = false;
                    }
                    j13 = j2 & 202753;
                    if (j13 != 0) {
                        if (yVar != null) {
                            observableBoolean2 = yVar.S3;
                        } else {
                            observableBoolean2 = null;
                        }
                        z = true;
                        R(12, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z2 = observableBoolean2.b;
                        } else {
                            z2 = false;
                        }
                        if (j13 != 0) {
                            if (z2) {
                                j16 = 536870912;
                            } else {
                                j16 = 268435456;
                            }
                            j2 |= j16;
                        }
                    } else {
                        z = true;
                        z2 = false;
                    }
                    j14 = j2 & 213001;
                    if (j14 != 0) {
                        if (yVar != null) {
                            observableBoolean = yVar.P3;
                        } else {
                            observableBoolean = null;
                        }
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                        } else {
                            z3 = false;
                        }
                        if (j14 != 0) {
                            if (z3) {
                                j15 = 33554432;
                            } else {
                                j15 = 16777216;
                            }
                            j2 |= j15;
                        }
                    } else {
                        z3 = false;
                    }
                    if ((j2 & 229376) == 0) {
                        i6 = i7;
                        i5 = 0;
                    } else {
                        if (yVar != null) {
                            iVarS4 = yVar.S4();
                        } else {
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.K;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                            i6 = i7;
                        } else {
                            i6 = i7;
                            i5 = 0;
                        }
                    }
                } else {
                    j7 = 196672;
                    i3 = 0;
                }
                if ((j2 & j7) == 0) {
                    i4 = 0;
                } else {
                    if (yVar != null) {
                        observableInt2 = yVar.y4;
                    } else {
                        observableInt2 = null;
                    }
                    R(6, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                j12 = j2 & j6;
                if (j12 != 0) {
                    if (yVar != null) {
                        i0VarN5 = yVar.n5();
                    } else {
                        i0VarN5 = null;
                    }
                    if (i0VarN5 != null) {
                        observableBoolean3 = i0VarN5.q;
                    } else {
                        observableBoolean3 = null;
                    }
                    j3 = 204800;
                    R(9, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    } else {
                        z4 = false;
                    }
                    if (j12 != 0) {
                        if (z4) {
                            j2 |= 2147483648L;
                        } else {
                            j2 |= j5;
                        }
                    }
                } else {
                    j3 = 204800;
                    z4 = false;
                }
                j13 = j2 & 202753;
                if (j13 != 0) {
                    if (yVar != null) {
                        observableBoolean2 = yVar.S3;
                    } else {
                        observableBoolean2 = null;
                    }
                    z = true;
                    R(12, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j13 != 0) {
                        if (z2) {
                            j16 = 536870912;
                        } else {
                            j16 = 268435456;
                        }
                        j2 |= j16;
                    }
                } else {
                    z = true;
                    z2 = false;
                }
                j14 = j2 & 213001;
                if (j14 != 0) {
                    if (yVar != null) {
                        observableBoolean = yVar.P3;
                    } else {
                        observableBoolean = null;
                    }
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                    if (j14 != 0) {
                        if (z3) {
                            j15 = 33554432;
                        } else {
                            j15 = 16777216;
                        }
                        j2 |= j15;
                    }
                } else {
                    z3 = false;
                }
                if ((j2 & 229376) == 0) {
                    i6 = i7;
                    i5 = 0;
                } else {
                    if (yVar != null) {
                        iVarS4 = yVar.S4();
                    } else {
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.K;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i6 = i7;
                    } else {
                        i6 = i7;
                        i5 = 0;
                    }
                }
            } else {
                j5 = FileUtils.ONE_GB;
                j6 = 198144;
                f2 = 0.0f;
                i2 = 0;
                bVar = null;
            }
            iIntValue = 0;
            j11 = j2 & 204800;
            if (j11 != 0) {
                if (yVar != null) {
                    eVarG4 = yVar.G4();
                } else {
                    eVarG4 = null;
                }
                if (eVarG4 != null) {
                    observableBoolean4 = eVarG4.f48922f;
                } else {
                    observableBoolean4 = null;
                }
                j7 = 196672;
                R(13, observableBoolean4);
                if (observableBoolean4 != null) {
                    z11 = observableBoolean4.b;
                } else {
                    z11 = false;
                }
                if (j11 != 0) {
                    if (z11) {
                        j17 = 42949672960L;
                    } else {
                        j17 = 21474836480L;
                    }
                    j2 |= j17;
                }
                if (z11) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                if (z11) {
                }
                if ((j2 & j7) == 0) {
                    i4 = 0;
                } else {
                    if (yVar != null) {
                        observableInt2 = yVar.y4;
                    } else {
                        observableInt2 = null;
                    }
                    R(6, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                j12 = j2 & j6;
                if (j12 != 0) {
                    if (yVar != null) {
                        i0VarN5 = yVar.n5();
                    } else {
                        i0VarN5 = null;
                    }
                    if (i0VarN5 != null) {
                        observableBoolean3 = i0VarN5.q;
                    } else {
                        observableBoolean3 = null;
                    }
                    j3 = 204800;
                    R(9, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    } else {
                        z4 = false;
                    }
                    if (j12 != 0) {
                        if (z4) {
                            j2 |= 2147483648L;
                        } else {
                            j2 |= j5;
                        }
                    }
                } else {
                    j3 = 204800;
                    z4 = false;
                }
                j13 = j2 & 202753;
                if (j13 != 0) {
                    if (yVar != null) {
                        observableBoolean2 = yVar.S3;
                    } else {
                        observableBoolean2 = null;
                    }
                    z = true;
                    R(12, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j13 != 0) {
                        if (z2) {
                            j16 = 536870912;
                        } else {
                            j16 = 268435456;
                        }
                        j2 |= j16;
                    }
                } else {
                    z = true;
                    z2 = false;
                }
                j14 = j2 & 213001;
                if (j14 != 0) {
                    if (yVar != null) {
                        observableBoolean = yVar.P3;
                    } else {
                        observableBoolean = null;
                    }
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                    if (j14 != 0) {
                        if (z3) {
                            j15 = 33554432;
                        } else {
                            j15 = 16777216;
                        }
                        j2 |= j15;
                    }
                } else {
                    z3 = false;
                }
                if ((j2 & 229376) == 0) {
                    i6 = i7;
                    i5 = 0;
                } else {
                    if (yVar != null) {
                        iVarS4 = yVar.S4();
                    } else {
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.K;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                        i6 = i7;
                    } else {
                        i6 = i7;
                        i5 = 0;
                    }
                }
            } else {
                j7 = 196672;
                i3 = 0;
            }
            if ((j2 & j7) == 0) {
                i4 = 0;
            } else {
                if (yVar != null) {
                    observableInt2 = yVar.y4;
                } else {
                    observableInt2 = null;
                }
                R(6, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            j12 = j2 & j6;
            if (j12 != 0) {
                if (yVar != null) {
                    i0VarN5 = yVar.n5();
                } else {
                    i0VarN5 = null;
                }
                if (i0VarN5 != null) {
                    observableBoolean3 = i0VarN5.q;
                } else {
                    observableBoolean3 = null;
                }
                j3 = 204800;
                R(9, observableBoolean3);
                if (observableBoolean3 != null) {
                    z4 = observableBoolean3.b;
                } else {
                    z4 = false;
                }
                if (j12 != 0) {
                    if (z4) {
                        j2 |= 2147483648L;
                    } else {
                        j2 |= j5;
                    }
                }
            } else {
                j3 = 204800;
                z4 = false;
            }
            j13 = j2 & 202753;
            if (j13 != 0) {
                if (yVar != null) {
                    observableBoolean2 = yVar.S3;
                } else {
                    observableBoolean2 = null;
                }
                z = true;
                R(12, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j13 != 0) {
                    if (z2) {
                        j16 = 536870912;
                    } else {
                        j16 = 268435456;
                    }
                    j2 |= j16;
                }
            } else {
                z = true;
                z2 = false;
            }
            j14 = j2 & 213001;
            if (j14 != 0) {
                if (yVar != null) {
                    observableBoolean = yVar.P3;
                } else {
                    observableBoolean = null;
                }
                R(14, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                } else {
                    z3 = false;
                }
                if (j14 != 0) {
                    if (z3) {
                        j15 = 33554432;
                    } else {
                        j15 = 16777216;
                    }
                    j2 |= j15;
                }
            } else {
                z3 = false;
            }
            if ((j2 & 229376) == 0) {
                i6 = i7;
                i5 = 0;
            } else {
                if (yVar != null) {
                    iVarS4 = yVar.S4();
                } else {
                    iVarS4 = null;
                }
                if (iVarS4 != null) {
                    observableInt = iVarS4.K;
                } else {
                    observableInt = null;
                }
                R(15, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                    i6 = i7;
                } else {
                    i6 = i7;
                    i5 = 0;
                }
            }
        } else {
            j3 = 204800;
            j4 = 229376;
            j5 = FileUtils.ONE_GB;
            j6 = 198144;
            j7 = 196672;
            z = true;
            f2 = 0.0f;
            z2 = false;
            z3 = false;
            iVar = null;
            i2 = 0;
            bVar = null;
            i3 = 0;
            iIntValue = 0;
            i4 = 0;
            i5 = 0;
            z4 = false;
            i6 = 0;
        }
        long j20 = j2;
        if ((j2 & 553648128) != 0) {
            ObservableField observableField2 = yVar != null ? yVar.K : null;
            R(0, observableField2);
            zG = z.G(observableField2 != null ? (Boolean) observableField2.e() : null);
        } else {
            zG = false;
        }
        long j21 = j20 & j5;
        if (j21 != 0) {
            if (yVar != null) {
                bVar = yVar.o;
            }
            ObservableBoolean observableBoolean5 = bVar != null ? bVar.f50783l : null;
            R(10, observableBoolean5);
            boolean z12 = observableBoolean5 != null ? observableBoolean5.b : false;
            if (j21 != 0) {
                j8 = j20 | (z12 ? 8388608L : 4194304L);
            } else {
                j8 = j20;
            }
            dimension = z12 ? this.G.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp) : 0.0f;
        } else {
            dimension = 0.0f;
            j8 = j20;
        }
        long j22 = j8 & 213001;
        if (j22 != 0) {
            z5 = z3 ? z : zG;
            if (j22 != 0) {
                j8 = z5 ? j8 | 134217728 : j8 | 67108864;
            }
        } else {
            z5 = false;
        }
        long j23 = j8 & 202753;
        if (j23 != 0) {
            if (!z2) {
                zG = false;
            }
            if (j23 != 0) {
                j8 = zG ? j8 | 2621440 : j8 | 1310720;
            }
        } else {
            zG = false;
        }
        long j24 = j8 & j6;
        if (j24 != 0) {
            if (z4) {
                dimension = this.G.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            }
            f3 = dimension;
        }
        float f4 = f3;
        if ((j8 & 134217728) != 0) {
            ObservableBoolean observableBoolean6 = yVar != null ? yVar.I : null;
            R(3, observableBoolean6);
            z6 = !(observableBoolean6 != null ? observableBoolean6.b : false);
        } else {
            z6 = false;
        }
        boolean z13 = z6;
        if ((j8 & 2621440) != 0) {
            ObservableBoolean observableBoolean7 = yVar != null ? yVar.T3 : null;
            R(11, observableBoolean7);
            z7 = observableBoolean7 != null ? observableBoolean7.b : false;
            z8 = (j8 & 524288) != 0 ? !z7 : false;
            j9 = j8 & 202753;
            if (j9 != 0) {
                if (zG == 0) {
                    z8 = false;
                }
                if (!zG) {
                    z7 = false;
                }
                z9 = z8;
            } else {
                z9 = false;
                z7 = false;
            }
            j10 = j8 & 213001;
            if (j10 == 0 && z5) {
                z10 = z13;
            } else {
                z10 = false;
            }
            if ((j8 & j3) != 0) {
                kotlin.jvm.internal.m.d(this.w, i6);
                kotlin.jvm.internal.m.d(this.C, i3);
            }
            if ((j8 & 196864) != 0) {
                this.w.setAlpha(f2);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.x, z10);
            }
            if ((j8 & 196608) != 0) {
                this.y.a0(yVar);
                this.A.c0(yVar);
                if (this.B.m()) {
                    ((z) this.B.b).N(115, Integer.valueOf(iIntValue));
                }
                if (this.D.m()) {
                    ((z) this.D.b).N(115, Integer.valueOf(iIntValue));
                }
            }
            if ((j8 & 131072) != 0) {
                this.y.Z(Boolean.FALSE);
                this.A.Z(z);
                LinearLayout linearLayout = this.E;
                linearLayout.setTag(linearLayout.getResources().getString(in.swiggy.android.food.f.food_sticky_container_tag_v3));
            }
            if ((j8 & 196610) != 0) {
                this.z.Z(iVar);
            }
            if (j9 != 0) {
                if (!this.B.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z7);
                }
                if (this.B.m()) {
                    ((z) this.B.b).N(96, Boolean.valueOf(z7));
                }
                if (!this.D.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z9);
                }
                if (this.D.m()) {
                    ((z) this.D.b).N(96, Boolean.valueOf(z9));
                }
            }
            if ((j8 & 196624) != 0 && z.p >= 11) {
                this.G.setTranslationY(i2);
            }
            if ((j8 & j7) != 0) {
                v.F(this.G, i4);
            }
            if ((j8 & j4) != 0 && z.p >= 16) {
                this.G.setBackground(new ColorDrawable(i5));
            }
            if (j24 != 0 && z.p >= 21) {
                this.G.setElevation(f4);
            }
            if ((j8 & 197120) != 0) {
                com.facebook.appevents.c.z0(this.E, z4);
            }
            this.y.h();
            this.z.h();
            this.A.h();
            zVar = (z) this.B.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.D.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        z7 = false;
        j9 = j8 & 202753;
        if (j9 != 0) {
            if (zG == 0) {
                z8 = false;
            }
            if (!zG) {
                z7 = false;
            }
            z9 = z8;
        } else {
            z9 = false;
            z7 = false;
        }
        j10 = j8 & 213001;
        if (j10 == 0) {
            z10 = false;
        } else {
            z10 = false;
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.w, i6);
            kotlin.jvm.internal.m.d(this.C, i3);
        }
        if ((j8 & 196864) != 0) {
            this.w.setAlpha(f2);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.x, z10);
        }
        if ((j8 & 196608) != 0) {
            this.y.a0(yVar);
            this.A.c0(yVar);
            if (this.B.m()) {
                ((z) this.B.b).N(115, Integer.valueOf(iIntValue));
            }
            if (this.D.m()) {
                ((z) this.D.b).N(115, Integer.valueOf(iIntValue));
            }
        }
        if ((j8 & 131072) != 0) {
            this.y.Z(Boolean.FALSE);
            this.A.Z(z);
            LinearLayout linearLayout2 = this.E;
            linearLayout2.setTag(linearLayout2.getResources().getString(in.swiggy.android.food.f.food_sticky_container_tag_v3));
        }
        if ((j8 & 196610) != 0) {
            this.z.Z(iVar);
        }
        if (j9 != 0) {
            if (!this.B.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z7);
            }
            if (this.B.m()) {
                ((z) this.B.b).N(96, Boolean.valueOf(z7));
            }
            if (!this.D.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z9);
            }
            if (this.D.m()) {
                ((z) this.D.b).N(96, Boolean.valueOf(z9));
            }
        }
        if ((j8 & 196624) != 0) {
            this.G.setTranslationY(i2);
        }
        if ((j8 & j7) != 0) {
            v.F(this.G, i4);
        }
        if ((j8 & j4) != 0) {
            this.G.setBackground(new ColorDrawable(i5));
        }
        if (j24 != 0) {
            this.G.setElevation(f4);
        }
        if ((j8 & 197120) != 0) {
            com.facebook.appevents.c.z0(this.E, z4);
        }
        this.y.h();
        this.z.h();
        this.A.h();
        zVar = (z) this.B.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (z) this.D.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.y.p() || this.z.p() || this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 131072L;
        }
        this.y.t();
        this.z.t();
        this.A.t();
        C();
    }
}

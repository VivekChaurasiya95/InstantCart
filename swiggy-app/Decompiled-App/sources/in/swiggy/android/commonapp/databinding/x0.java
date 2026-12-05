package in.swiggy.android.commonapp.databinding;

import android.animation.LayoutTransition;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.view.filtergroup.FilterGroup;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.feature.search.facets.f A;
    public final FilterGroup B;
    public long C;
    public final LinearLayoutCompat w;
    public final DLSLottieAnimationView x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.fixed_filter, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container, 4);
    }

    public x0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        super(14, view, gVar);
        this.w = linearLayoutCompat;
        this.x = dLSLottieAnimationView;
        this.y = bVar;
        this.z = bVar2;
        this.C = -1L;
        linearLayoutCompat.setTag(null);
        dLSLottieAnimationView.setTag(null);
        bVar.f6555e = this;
        FilterGroup filterGroup = (FilterGroup) objArrX[3];
        this.B = filterGroup;
        filterGroup.setTag(null);
        bVar2.f6555e = this;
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8192;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.search.facets.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.facets.f fVar) {
        this.A = fVar;
        synchronized (this) {
            this.C |= 16384;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:105:0x0184  */
    /* JADX WARN: Code duplicated, block: B:107:0x0194  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01df  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:141:0x021d  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:179:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0301  */
    /* JADX WARN: Code duplicated, block: B:199:0x0304  */
    /* JADX WARN: Code duplicated, block: B:201:0x0309  */
    /* JADX WARN: Code duplicated, block: B:204:0x0310  */
    /* JADX WARN: Code duplicated, block: B:206:0x0316  */
    /* JADX WARN: Code duplicated, block: B:207:0x0321  */
    /* JADX WARN: Code duplicated, block: B:208:0x0328  */
    /* JADX WARN: Code duplicated, block: B:211:0x0332  */
    /* JADX WARN: Code duplicated, block: B:214:0x0343  */
    /* JADX WARN: Code duplicated, block: B:217:0x0354  */
    /* JADX WARN: Code duplicated, block: B:220:0x035f  */
    /* JADX WARN: Code duplicated, block: B:228:0x037e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0393  */
    /* JADX WARN: Code duplicated, block: B:234:0x039e  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:244:0x03df  */
    /* JADX WARN: Code duplicated, block: B:246:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:252:0x0400  */
    /* JADX WARN: Code duplicated, block: B:255:0x0413  */
    /* JADX WARN: Code duplicated, block: B:258:0x0436  */
    /* JADX WARN: Code duplicated, block: B:260:0x043e  */
    /* JADX WARN: Code duplicated, block: B:261:0x044a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0454  */
    /* JADX WARN: Code duplicated, block: B:267:0x046b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0476  */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x010f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:81:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0130  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:90:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0153  */
    /* JADX WARN: Code duplicated, block: B:97:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0162  */
    /* JADX WARN: Code duplicated, block: B:99:0x0167  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.listingkit.f fVar;
        FilterUiType filterUiTypeT0;
        boolean z;
        int i2;
        String str;
        in.swiggy.android.feature.search.facets.e eVar;
        in.swiggy.android.feature.search.facets.u uVar;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        Function0 function0Y0;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ObservableArrayList observableArrayList;
        ObservableBoolean observableBooleanK1;
        boolean z7;
        String str2;
        Drawable drawable;
        ObservableArrayList observableArrayList2;
        boolean z8;
        int i7;
        boolean z9;
        boolean z10;
        long j7;
        long j8;
        long j9;
        boolean z11;
        boolean z12;
        long j10;
        boolean z13;
        FilterUiType filterUiType;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        boolean z14;
        DLSLottieAnimationView dLSLottieAnimationView;
        FilterGroup filterGroup;
        LinearLayoutCompat linearLayoutCompat;
        boolean z15;
        ObservableBoolean observableBoolean;
        int i8;
        int i9;
        in.swiggy.android.feature.search.facets.u uVar2;
        int i10;
        long j11;
        long j12;
        boolean z16;
        long j13;
        long j14;
        String str3;
        ObservableBoolean observableBooleanK2;
        boolean z17;
        int i11;
        int i12;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt;
        String str4;
        ObservableArrayList observableArrayList3;
        boolean zIsEmpty;
        boolean z18;
        long j15;
        ObservableBoolean observableBoolean3;
        boolean z19;
        ObservableInt observableInt2;
        ObservableInt observableIntA1;
        ObservableField observableFieldL1;
        ObservableField observableFieldM1;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.search.facets.f fVar2 = this.A;
        int i13 = 1;
        if ((65535 & j2) != 0) {
            if ((j2 & 49153) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean4 = fVar2 != null ? fVar2.L : null;
                R(0, observableBoolean4);
                if (observableBoolean4 != null) {
                    z2 = observableBoolean4.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 49666) != 0) {
                if (fVar2 != null) {
                    observableInt4 = fVar2.U1;
                    observableInt3 = fVar2.V1;
                } else {
                    observableInt3 = null;
                    observableInt4 = null;
                }
                R(1, observableInt4);
                j4 = 50176;
                R(9, observableInt3);
                i8 = observableInt4 != null ? observableInt4.b : 0;
                i3 = observableInt3 != null ? observableInt3.b : 0;
            } else {
                j4 = 50176;
                i3 = 0;
                i8 = 0;
            }
            if ((j2 & 49164) != 0) {
                if (fVar2 != null) {
                    observableFieldL1 = fVar2.l1();
                    observableFieldM1 = fVar2.m1();
                } else {
                    observableFieldL1 = null;
                    observableFieldM1 = null;
                }
                j5 = 49408;
                R(2, observableFieldL1);
                R(3, observableFieldM1);
                str2 = observableFieldL1 != null ? (String) observableFieldL1.e() : null;
                drawable = observableFieldM1 != null ? (Drawable) observableFieldM1.e() : null;
                if ((j2 & 49168) == 0) {
                    i9 = 0;
                } else {
                    if (fVar2 != null) {
                        observableIntA1 = fVar2.a1();
                    } else {
                        observableIntA1 = null;
                    }
                    R(4, observableIntA1);
                    if (observableIntA1 != null) {
                        i9 = observableIntA1.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j2 & 49152) != 0 || fVar2 == null) {
                    j6 = 51200;
                    eVar = null;
                    uVar2 = null;
                    function0Y0 = null;
                    fVar = null;
                } else {
                    function0Y0 = fVar2.Y0();
                    j6 = 51200;
                    fVar = fVar2.p1;
                    eVar = fVar2.j2;
                    uVar2 = fVar2.T1;
                }
                if ((j2 & 49184) == 0) {
                    i10 = 0;
                } else {
                    if (fVar2 != null) {
                        observableInt2 = fVar2.E;
                    } else {
                        observableInt2 = null;
                    }
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i10 = observableInt2.b;
                    } else {
                        i10 = 0;
                    }
                }
                j11 = j2 & 51520;
                j12 = j2;
                if (j11 != 0) {
                    if (fVar2 != null) {
                        observableBoolean3 = fVar2.C1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(6, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z19 = observableBoolean3.b;
                    } else {
                        z19 = false;
                    }
                    boolean z20 = !z19;
                    if (j11 != 0) {
                        if (z19) {
                            j12 |= 65536;
                        } else {
                            j12 |= 131072;
                        }
                    }
                    z3 = z19;
                    long j16 = j12;
                    z16 = z20;
                    j2 = j16;
                } else {
                    z3 = false;
                    z16 = false;
                }
                j13 = j2 & 57472;
                j14 = j2;
                if (j13 != 0) {
                    if (fVar2 != null) {
                        observableArrayList3 = fVar2.K;
                    } else {
                        observableArrayList3 = null;
                    }
                    T(7, observableArrayList3);
                    if (observableArrayList3 != null) {
                        zIsEmpty = observableArrayList3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z18 = !zIsEmpty;
                    if (j13 != 0) {
                        if (zIsEmpty) {
                            j15 = j14 | 262144;
                        } else {
                            j15 = j14 | 524288;
                        }
                        long j17 = j15;
                        z4 = z18;
                        j2 = j17;
                    } else {
                        z4 = z18;
                        j2 = j14;
                    }
                } else {
                    z4 = false;
                }
                if ((j2 & j6) != 0) {
                    if (fVar2 != null) {
                        filterUiTypeT0 = fVar2.T0();
                        boolean z21 = fVar2.F;
                        String str5 = fVar2.D;
                        z6 = z21;
                        observableArrayList = fVar2.U;
                        str4 = str5;
                    } else {
                        observableArrayList = null;
                        filterUiTypeT0 = null;
                        z6 = false;
                        str4 = null;
                    }
                    T(11, observableArrayList);
                    str3 = str4;
                } else {
                    j2 = j2;
                    observableArrayList = null;
                    str3 = null;
                    filterUiTypeT0 = null;
                    z6 = false;
                }
                if ((j2 & j5) != 0) {
                    if (fVar2 != null) {
                        observableBooleanK2 = fVar2.k1();
                    } else {
                        observableBooleanK2 = null;
                    }
                    str = str3;
                    R(8, observableBooleanK2);
                    z17 = observableBooleanK2 != null ? observableBooleanK2.b : false;
                    if ((j2 & j4) != 0) {
                        observableBooleanK1 = observableBooleanK2;
                        if (fVar2 != null) {
                            observableInt = fVar2.G;
                        } else {
                            observableInt = null;
                        }
                        z7 = z17;
                        R(10, observableInt);
                        i11 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & 53248) != 0) {
                            if (fVar2 != null) {
                                observableBoolean2 = fVar2.P;
                            } else {
                                observableBoolean2 = null;
                            }
                            i12 = i11;
                            R(12, observableBoolean2);
                            z = observableBoolean2 != null ? observableBoolean2.b : false;
                            i6 = i9;
                            i5 = i10;
                            i4 = i8;
                            uVar = uVar2;
                            i2 = i12;
                            long j18 = j2;
                            z5 = z16;
                            j3 = j18;
                        } else {
                            i12 = i11;
                        }
                        i6 = i9;
                        i5 = i10;
                        i4 = i8;
                        uVar = uVar2;
                        i2 = i12;
                        long j19 = j2;
                        z5 = z16;
                        j3 = j19;
                    } else {
                        observableBooleanK1 = observableBooleanK2;
                        z7 = z17;
                    }
                    if ((j2 & 53248) != 0) {
                        if (fVar2 != null) {
                            observableBoolean2 = fVar2.P;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i11;
                        R(12, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        i6 = i9;
                        i5 = i10;
                        i4 = i8;
                        uVar = uVar2;
                        i2 = i12;
                        long j110 = j2;
                        z5 = z16;
                        j3 = j110;
                    } else {
                        i12 = i11;
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j111 = j2;
                    z5 = z16;
                    j3 = j111;
                } else {
                    observableArrayList = observableArrayList;
                    str = str3;
                    observableBooleanK2 = null;
                }
                if ((j2 & j4) != 0) {
                    observableBooleanK1 = observableBooleanK2;
                    if (fVar2 != null) {
                        observableInt = fVar2.G;
                    } else {
                        observableInt = null;
                    }
                    z7 = z17;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 53248) != 0) {
                        if (fVar2 != null) {
                            observableBoolean2 = fVar2.P;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i11;
                        R(12, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        i6 = i9;
                        i5 = i10;
                        i4 = i8;
                        uVar = uVar2;
                        i2 = i12;
                        long j112 = j2;
                        z5 = z16;
                        j3 = j112;
                    } else {
                        i12 = i11;
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j113 = j2;
                    z5 = z16;
                    j3 = j113;
                } else {
                    observableBooleanK1 = observableBooleanK2;
                    z7 = z17;
                }
                if ((j2 & 53248) != 0) {
                    if (fVar2 != null) {
                        observableBoolean2 = fVar2.P;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i11;
                    R(12, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j114 = j2;
                    z5 = z16;
                    j3 = j114;
                } else {
                    i12 = i11;
                }
                i6 = i9;
                i5 = i10;
                i4 = i8;
                uVar = uVar2;
                i2 = i12;
                long j115 = j2;
                z5 = z16;
                j3 = j115;
            } else {
                j5 = 49408;
                str2 = null;
            }
            if ((j2 & 49168) == 0) {
                i9 = 0;
            } else {
                if (fVar2 != null) {
                    observableIntA1 = fVar2.a1();
                } else {
                    observableIntA1 = null;
                }
                R(4, observableIntA1);
                if (observableIntA1 != null) {
                    i9 = observableIntA1.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j2 & 49152) != 0) {
                j6 = 51200;
                eVar = null;
                uVar2 = null;
                function0Y0 = null;
                fVar = null;
            } else {
                j6 = 51200;
                eVar = null;
                uVar2 = null;
                function0Y0 = null;
                fVar = null;
            }
            if ((j2 & 49184) == 0) {
                i10 = 0;
            } else {
                if (fVar2 != null) {
                    observableInt2 = fVar2.E;
                } else {
                    observableInt2 = null;
                }
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i10 = observableInt2.b;
                } else {
                    i10 = 0;
                }
            }
            j11 = j2 & 51520;
            j12 = j2;
            if (j11 != 0) {
                if (fVar2 != null) {
                    observableBoolean3 = fVar2.C1;
                } else {
                    observableBoolean3 = null;
                }
                R(6, observableBoolean3);
                if (observableBoolean3 != null) {
                    z19 = observableBoolean3.b;
                } else {
                    z19 = false;
                }
                boolean z22 = !z19;
                if (j11 != 0) {
                    if (z19) {
                        j12 |= 131072;
                    } else {
                        j12 |= 65536;
                    }
                }
                z3 = z19;
                long j116 = j12;
                z16 = z22;
                j2 = j116;
            } else {
                z3 = false;
                z16 = false;
            }
            j13 = j2 & 57472;
            j14 = j2;
            if (j13 != 0) {
                if (fVar2 != null) {
                    observableArrayList3 = fVar2.K;
                } else {
                    observableArrayList3 = null;
                }
                T(7, observableArrayList3);
                if (observableArrayList3 != null) {
                    zIsEmpty = observableArrayList3.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z18 = !zIsEmpty;
                if (j13 != 0) {
                    if (zIsEmpty) {
                        j15 = j14 | 524288;
                    } else {
                        j15 = j14 | 262144;
                    }
                    long j117 = j15;
                    z4 = z18;
                    j2 = j117;
                } else {
                    z4 = z18;
                    j2 = j14;
                }
            } else {
                z4 = false;
            }
            if ((j2 & j6) != 0) {
                if (fVar2 != null) {
                    filterUiTypeT0 = fVar2.T0();
                    boolean z23 = fVar2.F;
                    String str6 = fVar2.D;
                    z6 = z23;
                    observableArrayList = fVar2.U;
                    str4 = str6;
                } else {
                    observableArrayList = null;
                    filterUiTypeT0 = null;
                    z6 = false;
                    str4 = null;
                }
                T(11, observableArrayList);
                str3 = str4;
            } else {
                j2 = j2;
                observableArrayList = null;
                str3 = null;
                filterUiTypeT0 = null;
                z6 = false;
            }
            if ((j2 & j5) != 0) {
                if (fVar2 != null) {
                    observableBooleanK2 = fVar2.k1();
                } else {
                    observableBooleanK2 = null;
                }
                str = str3;
                R(8, observableBooleanK2);
                if (observableBooleanK2 != null) {
                }
                if ((j2 & j4) != 0) {
                    observableBooleanK1 = observableBooleanK2;
                    if (fVar2 != null) {
                        observableInt = fVar2.G;
                    } else {
                        observableInt = null;
                    }
                    z7 = z17;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 53248) != 0) {
                        if (fVar2 != null) {
                            observableBoolean2 = fVar2.P;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i11;
                        R(12, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        i6 = i9;
                        i5 = i10;
                        i4 = i8;
                        uVar = uVar2;
                        i2 = i12;
                        long j118 = j2;
                        z5 = z16;
                        j3 = j118;
                    } else {
                        i12 = i11;
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j119 = j2;
                    z5 = z16;
                    j3 = j119;
                } else {
                    observableBooleanK1 = observableBooleanK2;
                    z7 = z17;
                }
                if ((j2 & 53248) != 0) {
                    if (fVar2 != null) {
                        observableBoolean2 = fVar2.P;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i11;
                    R(12, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j1110 = j2;
                    z5 = z16;
                    j3 = j1110;
                } else {
                    i12 = i11;
                }
                i6 = i9;
                i5 = i10;
                i4 = i8;
                uVar = uVar2;
                i2 = i12;
                long j1111 = j2;
                z5 = z16;
                j3 = j1111;
            } else {
                observableArrayList = observableArrayList;
                str = str3;
                observableBooleanK2 = null;
            }
            if ((j2 & j4) != 0) {
                observableBooleanK1 = observableBooleanK2;
                if (fVar2 != null) {
                    observableInt = fVar2.G;
                } else {
                    observableInt = null;
                }
                z7 = z17;
                R(10, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 53248) != 0) {
                    if (fVar2 != null) {
                        observableBoolean2 = fVar2.P;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i11;
                    R(12, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    i6 = i9;
                    i5 = i10;
                    i4 = i8;
                    uVar = uVar2;
                    i2 = i12;
                    long j1112 = j2;
                    z5 = z16;
                    j3 = j1112;
                } else {
                    i12 = i11;
                }
                i6 = i9;
                i5 = i10;
                i4 = i8;
                uVar = uVar2;
                i2 = i12;
                long j1113 = j2;
                z5 = z16;
                j3 = j1113;
            } else {
                observableBooleanK1 = observableBooleanK2;
                z7 = z17;
            }
            if ((j2 & 53248) != 0) {
                if (fVar2 != null) {
                    observableBoolean2 = fVar2.P;
                } else {
                    observableBoolean2 = null;
                }
                i12 = i11;
                R(12, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                i6 = i9;
                i5 = i10;
                i4 = i8;
                uVar = uVar2;
                i2 = i12;
                long j1114 = j2;
                z5 = z16;
                j3 = j1114;
            } else {
                i12 = i11;
            }
            i6 = i9;
            i5 = i10;
            i4 = i8;
            uVar = uVar2;
            i2 = i12;
            long j1115 = j2;
            z5 = z16;
            j3 = j1115;
        } else {
            j3 = j2;
            i13 = 1;
            j4 = 50176;
            j5 = 49408;
            j6 = 51200;
            fVar = null;
            filterUiTypeT0 = null;
            z = false;
            i2 = 0;
            str = null;
            eVar = null;
            uVar = null;
            z2 = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            function0Y0 = null;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            observableArrayList = null;
            observableBooleanK1 = null;
            z7 = false;
            str2 = null;
            drawable = null;
        }
        if ((j3 & 131072) != 0) {
            observableArrayList2 = fVar2 != null ? fVar2.U : observableArrayList;
            T(11, observableArrayList2);
            z8 = !(observableArrayList2 != null ? observableArrayList2.isEmpty() : false);
        } else {
            observableArrayList2 = observableArrayList;
            z8 = false;
        }
        if ((j3 & 524288) != 0) {
            z9 = z8;
            ObservableBoolean observableBoolean5 = fVar2 != null ? fVar2.O : null;
            i7 = i3;
            R(13, observableBoolean5);
            z10 = observableBoolean5 != null ? observableBoolean5.b : false;
            j7 = j3 & 51520;
            if (j7 != 0) {
                if (!z5) {
                    z9 = false;
                }
                if (j7 != 0) {
                    j8 = j3;
                } else if (z9) {
                    j8 = j3 | 2097152;
                } else {
                    j8 = j3 | FileUtils.ONE_MB;
                }
            } else {
                j8 = j3;
                z9 = false;
            }
            j9 = j8 & 57472;
            if (j9 != 0 || !z4) {
                z10 = false;
            }
            if ((j8 & 2097152) != 0) {
                if (fVar2 != null) {
                    observableBooleanK1 = fVar2.k1();
                }
                observableBoolean = observableBooleanK1;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                }
                z11 = !z7;
            } else {
                z11 = false;
            }
            z12 = z7;
            j10 = j8 & 51520;
            if (j10 != 0) {
                if (z9) {
                    z15 = z11;
                } else {
                    z15 = false;
                }
                z13 = z15;
            } else {
                z13 = false;
            }
            if ((j8 & 53248) != 0) {
                filterUiType = filterUiTypeT0;
                linearLayoutCompat = this.w;
                if (z) {
                    linearLayoutCompat.setLayoutTransition(new LayoutTransition());
                } else {
                    linearLayoutCompat.setLayoutTransition(null);
                }
            } else {
                filterUiType = filterUiTypeT0;
            }
            if ((j8 & 49184) != 0) {
                float f2 = i5;
                in.swiggy.android.network.interceptors.v.F(this.x, f2);
                in.swiggy.android.network.interceptors.v.F(this.B, f2);
            }
            if ((j8 & 49168) != 0) {
                float f3 = i6;
                in.swiggy.android.network.interceptors.v.A(this.x, f3);
                in.swiggy.android.network.interceptors.v.A(this.B, f3);
            }
            if ((j8 & j5) != 0) {
                com.facebook.appevents.c.z0(this.x, z12);
            }
            if ((j8 & 49152) != 0) {
                dLSLottieAnimationView = this.x;
                if (dLSLottieAnimationView != null && function0Y0 != null) {
                    dLSLottieAnimationView.k();
                    dLSLottieAnimationView.c(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(i13, function0Y0));
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, fVar2);
                }
                this.B.setAnalyticsImpressionHandler(fVar);
                filterGroup = this.B;
                filterGroup.getClass();
                if (eVar != null) {
                    filterGroup.setOnScrollListener(eVar);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, uVar);
                }
            }
            if ((j8 & 49164) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str2, 0, 0, drawable, null, null, null, null, null, null, Boolean.TRUE);
            }
            if (j9 != 0 && !this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z10);
            }
            if ((j8 & 49153) != 0) {
                this.B.setTooltipVisibility(z2);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.B, z13);
            }
            if ((j8 & j4) != 0) {
                this.B.b.o.f(i2);
            }
            if ((j8 & j6) != 0) {
                in.swiggy.android.notificationkit.processors.b.G(this.B, observableArrayList2, str, filterUiType, Boolean.valueOf(z6));
            }
            if ((j8 & 49666) != 0) {
                FilterGroup filterGroup2 = this.B;
                filterGroup2.getClass();
                in.swiggy.android.filtergroup.b bVar = filterGroup2.b;
                bVar.f50696j.f(i4);
                bVar.f50696j.b();
                bVar.f50697k.f(i7);
            }
            if ((j8 & 49216) != 0) {
                if (this.z.m()) {
                    z14 = z3;
                } else {
                    z14 = z3;
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z14);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(168, Boolean.valueOf(z14));
                }
            }
            zVar = (androidx.databinding.z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        i7 = i3;
        z9 = z8;
        j7 = j3 & 51520;
        if (j7 != 0) {
            if (!z5) {
                z9 = false;
            }
            if (j7 != 0) {
                j8 = j3;
            } else if (z9) {
                j8 = j3 | 2097152;
            } else {
                j8 = j3 | FileUtils.ONE_MB;
            }
        } else {
            j8 = j3;
            z9 = false;
        }
        j9 = j8 & 57472;
        if (j9 != 0) {
            z10 = false;
        } else {
            z10 = false;
        }
        if ((j8 & 2097152) != 0) {
            if (fVar2 != null) {
                observableBooleanK1 = fVar2.k1();
            }
            observableBoolean = observableBooleanK1;
            R(8, observableBoolean);
            if (observableBoolean != null) {
                z7 = observableBoolean.b;
            }
            z11 = !z7;
        } else {
            z11 = false;
        }
        z12 = z7;
        j10 = j8 & 51520;
        if (j10 != 0) {
            if (z9) {
                z15 = z11;
            } else {
                z15 = false;
            }
            z13 = z15;
        } else {
            z13 = false;
        }
        if ((j8 & 53248) != 0) {
            filterUiType = filterUiTypeT0;
            linearLayoutCompat = this.w;
            if (z) {
                linearLayoutCompat.setLayoutTransition(new LayoutTransition());
            } else {
                linearLayoutCompat.setLayoutTransition(null);
            }
        } else {
            filterUiType = filterUiTypeT0;
        }
        if ((j8 & 49184) != 0) {
            float f4 = i5;
            in.swiggy.android.network.interceptors.v.F(this.x, f4);
            in.swiggy.android.network.interceptors.v.F(this.B, f4);
        }
        if ((j8 & 49168) != 0) {
            float f5 = i6;
            in.swiggy.android.network.interceptors.v.A(this.x, f5);
            in.swiggy.android.network.interceptors.v.A(this.B, f5);
        }
        if ((j8 & j5) != 0) {
            com.facebook.appevents.c.z0(this.x, z12);
        }
        if ((j8 & 49152) != 0) {
            dLSLottieAnimationView = this.x;
            if (dLSLottieAnimationView != null) {
                dLSLottieAnimationView.k();
                dLSLottieAnimationView.c(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(i13, function0Y0));
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, fVar2);
            }
            this.B.setAnalyticsImpressionHandler(fVar);
            filterGroup = this.B;
            filterGroup.getClass();
            if (eVar != null) {
                filterGroup.setOnScrollListener(eVar);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, uVar);
            }
        }
        if ((j8 & 49164) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str2, 0, 0, drawable, null, null, null, null, null, null, Boolean.TRUE);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z10);
        }
        if ((j8 & 49153) != 0) {
            this.B.setTooltipVisibility(z2);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.B, z13);
        }
        if ((j8 & j4) != 0) {
            this.B.b.o.f(i2);
        }
        if ((j8 & j6) != 0) {
            in.swiggy.android.notificationkit.processors.b.G(this.B, observableArrayList2, str, filterUiType, Boolean.valueOf(z6));
        }
        if ((j8 & 49666) != 0) {
            FilterGroup filterGroup3 = this.B;
            filterGroup3.getClass();
            in.swiggy.android.filtergroup.b bVar2 = filterGroup3.b;
            bVar2.f50696j.f(i4);
            bVar2.f50696j.b();
            bVar2.f50697k.f(i7);
        }
        if ((j8 & 49216) != 0) {
            if (this.z.m()) {
                z14 = z3;
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z14);
            } else {
                z14 = z3;
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(168, Boolean.valueOf(z14));
            }
        }
        zVar = (androidx.databinding.z) this.y.b;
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
            this.C = 32768L;
        }
        C();
    }
}

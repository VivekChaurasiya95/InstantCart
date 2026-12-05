package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final DLSLottieAnimationView A;
    public final ConstraintLayout B;
    public final ImageButton C;
    public final d0 D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final DlsTextView H;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b I;
    public k J;
    public long K;
    public final ConstraintLayout w;
    public final h x;
    public final Group y;
    public final x z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        L = zVar;
        zVar.Q(0, new String[]{"frag_gift_intrigue_normal_flow"}, new int[]{9}, new int[]{in.swiggy.android.nux.g.frag_gift_intrigue_normal_flow});
        zVar.Q(1, new String[]{"shimmer_gift_intrigue_loading", "v3_error_layout"}, new int[]{10, 11}, new int[]{in.swiggy.android.nux.g.shimmer_gift_intrigue_loading, in.swiggy.android.nux.g.v3_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.clMultipleLineDesc_referee, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, L, M);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[12];
        h hVar = (h) objArrX[9];
        Group group = (Group) objArrX[7];
        x xVar = (x) objArrX[10];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        ImageButton imageButton = (ImageButton) objArrX[8];
        d0 d0Var = (d0) objArrX[11];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
        this.w = constraintLayout;
        this.x = hVar;
        this.y = group;
        this.z = xVar;
        this.A = dLSLottieAnimationView;
        this.B = constraintLayout2;
        this.C = imageButton;
        this.D = d0Var;
        this.E = dlsTextView;
        this.F = dlsTextView2;
        this.G = dlsTextView3;
        this.H = dlsTextView4;
        this.K = -1L;
        if (hVar != null) {
            hVar.f10148k = this;
        }
        group.setTag(null);
        if (xVar != null) {
            xVar.f10148k = this;
        }
        dLSLottieAnimationView.setTag(null);
        constraintLayout2.setTag(null);
        imageButton.setTag(null);
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        constraintLayout3.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16384;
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
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) obj;
        synchronized (this) {
            this.K |= 32768;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0165  */
    /* JADX WARN: Code duplicated, block: B:105:0x0168  */
    /* JADX WARN: Code duplicated, block: B:108:0x0170  */
    /* JADX WARN: Code duplicated, block: B:109:0x0177  */
    /* JADX WARN: Code duplicated, block: B:111:0x017d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0186  */
    /* JADX WARN: Code duplicated, block: B:117:0x018b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0194  */
    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01da  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:150:0x0203  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:83:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x012b  */
    /* JADX WARN: Code duplicated, block: B:85:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:89:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0145  */
    /* JADX WARN: Code duplicated, block: B:95:0x014c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a aVar;
        k kVar;
        String str;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        int i2;
        String str2;
        int i3;
        int i4;
        int i5;
        String str3;
        int i6;
        int iF;
        String str4;
        String str5;
        boolean z;
        List<in.swiggy.android.nux.onboarding.models.a> list;
        String str6;
        String str7;
        String str8;
        long j9;
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a aVar2;
        k kVar2;
        List list2;
        String str9;
        in.swiggy.android.viewmodelfactoryutils.f fVar2;
        String str10;
        String str11;
        int iF2;
        String str12;
        String str13;
        int iF3;
        ObservableField observableField;
        Integer num;
        int iF4;
        ObservableField observableField2;
        Integer num2;
        ObservableField observableField3;
        ObservableField observableField4;
        Integer num3;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        Integer num4;
        ObservableField observableField9;
        boolean zV3;
        long j10;
        ObservableField observableField10;
        ObservableField observableField11;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = this.I;
        if ((114173 & j2) != 0) {
            if ((j2 & 98337) != 0) {
                if (bVar != null) {
                    observableField10 = bVar.f60689i;
                    j3 = 106496;
                    observableField11 = bVar.f60690j;
                } else {
                    j3 = 106496;
                    observableField10 = null;
                    observableField11 = null;
                }
                R(0, observableField10);
                R(5, observableField11);
                str7 = observableField10 != null ? (String) observableField10.e() : null;
                str8 = observableField11 != null ? (String) observableField11.e() : null;
                j9 = j2 & 98304;
                j4 = 102400;
                if (j9 != 0) {
                    if (bVar != null) {
                        aVar2 = new in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a(bVar);
                        j5 = 100352;
                        kVar2 = this.J;
                        if (kVar2 == null) {
                            kVar2 = new k(0);
                            this.J = kVar2;
                        }
                        kVar2.b = bVar;
                        zV3 = bVar.V3();
                    } else {
                        j5 = 100352;
                        zV3 = false;
                        aVar2 = null;
                        kVar2 = null;
                    }
                    if (j9 != 0) {
                        if (zV3) {
                            j10 = 1310720;
                        } else {
                            j10 = 655360;
                        }
                        j2 |= j10;
                    }
                    if (zV3) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (zV3) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                } else {
                    j5 = 100352;
                    i3 = 0;
                    i6 = 0;
                    aVar2 = null;
                    kVar2 = null;
                }
                if ((j2 & 98308) != 0) {
                    if (bVar != null) {
                        observableField9 = bVar.w;
                    } else {
                        observableField9 = null;
                    }
                    j6 = 99328;
                    R(2, observableField9);
                    list2 = observableField9 != null ? (List) observableField9.e() : null;
                    if ((j2 & 98312) != 0) {
                        if (bVar != null) {
                            observableField8 = bVar.x;
                        } else {
                            observableField8 = null;
                        }
                        R(3, observableField8);
                        if (observableField8 != null) {
                            num4 = (Integer) observableField8.e();
                        } else {
                            num4 = null;
                        }
                        iF = androidx.databinding.z.F(num4);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & 98320) != 0) {
                        if (bVar != null) {
                            observableField7 = bVar.f60691k;
                        } else {
                            observableField7 = null;
                        }
                        j7 = 98560;
                        R(4, observableField7);
                        str9 = observableField7 != null ? (String) observableField7.e() : null;
                        if ((j2 & 98368) != 0) {
                            if (bVar != null) {
                                fVar2 = bVar.B;
                            } else {
                                fVar2 = null;
                            }
                            R(6, fVar2);
                        } else {
                            fVar2 = null;
                        }
                        if ((j2 & 98432) == 0) {
                            str10 = null;
                        } else {
                            if (bVar != null) {
                                observableField6 = bVar.f60692l;
                            } else {
                                observableField6 = null;
                            }
                            R(7, observableField6);
                            if (observableField6 != null) {
                                str10 = (String) observableField6.e();
                            } else {
                                str10 = null;
                            }
                        }
                        if ((j2 & j7) != 0) {
                            if (bVar != null) {
                                observableField5 = bVar.n;
                            } else {
                                observableField5 = null;
                            }
                            j8 = j2;
                            R(8, observableField5);
                            str11 = observableField5 != null ? (String) observableField5.e() : null;
                            if ((j8 & j6) != 0) {
                                if (bVar != null) {
                                    observableField4 = bVar.y;
                                } else {
                                    observableField4 = null;
                                }
                                R(10, observableField4);
                                if (observableField4 != null) {
                                    num3 = (Integer) observableField4.e();
                                } else {
                                    num3 = null;
                                }
                                iF2 = androidx.databinding.z.F(num3);
                            } else {
                                iF2 = 0;
                            }
                            if ((j8 & j5) != 0) {
                                if (bVar != null) {
                                    observableField3 = bVar.f60693m;
                                } else {
                                    observableField3 = null;
                                }
                                str12 = str11;
                                R(11, observableField3);
                                str13 = observableField3 != null ? (String) observableField3.e() : null;
                                if ((j8 & 102400) != 0) {
                                    if (bVar != null) {
                                        observableField2 = bVar.q;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(12, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j8 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.r;
                                    } else {
                                        observableField = null;
                                    }
                                    int i7 = iF3;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        num = (Integer) observableField.e();
                                    } else {
                                        num = null;
                                    }
                                    iF4 = androidx.databinding.z.F(num);
                                    if (iF4 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    String str14 = str7;
                                    i2 = iF2;
                                    kVar = kVar2;
                                    str3 = str10;
                                    fVar = fVar2;
                                    str5 = str8;
                                    str2 = str9;
                                    str4 = str14;
                                    String str15 = str12;
                                    list = list2;
                                    str = str13;
                                    str6 = str15;
                                    i4 = iF4;
                                    aVar = aVar2;
                                    i5 = i7;
                                } else {
                                    int i8 = iF3;
                                    String str16 = str7;
                                    i2 = iF2;
                                    kVar = kVar2;
                                    str3 = str10;
                                    fVar = fVar2;
                                    str5 = str8;
                                    str2 = str9;
                                    str4 = str16;
                                    String str17 = str12;
                                    list = list2;
                                    str = str13;
                                    str6 = str17;
                                    aVar = aVar2;
                                    i5 = i8;
                                    i4 = 0;
                                    z = false;
                                }
                            } else {
                                str12 = str11;
                            }
                            if ((j8 & 102400) != 0) {
                                if (bVar != null) {
                                    observableField2 = bVar.q;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j8 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.r;
                                } else {
                                    observableField = null;
                                }
                                int i9 = iF3;
                                R(13, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF4 = androidx.databinding.z.F(num);
                                if (iF4 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str18 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str18;
                                String str19 = str12;
                                list = list2;
                                str = str13;
                                str6 = str19;
                                i4 = iF4;
                                aVar = aVar2;
                                i5 = i9;
                            } else {
                                int i10 = iF3;
                                String str110 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str110;
                                String str111 = str12;
                                list = list2;
                                str = str13;
                                str6 = str111;
                                aVar = aVar2;
                                i5 = i10;
                                i4 = 0;
                                z = false;
                            }
                        } else {
                            j8 = j2;
                        }
                        if ((j8 & j6) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.y;
                            } else {
                                observableField4 = null;
                            }
                            R(10, observableField4);
                            if (observableField4 != null) {
                                num3 = (Integer) observableField4.e();
                            } else {
                                num3 = null;
                            }
                            iF2 = androidx.databinding.z.F(num3);
                        } else {
                            iF2 = 0;
                        }
                        if ((j8 & j5) != 0) {
                            if (bVar != null) {
                                observableField3 = bVar.f60693m;
                            } else {
                                observableField3 = null;
                            }
                            str12 = str11;
                            R(11, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j8 & 102400) != 0) {
                                if (bVar != null) {
                                    observableField2 = bVar.q;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j8 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.r;
                                } else {
                                    observableField = null;
                                }
                                int i11 = iF3;
                                R(13, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF4 = androidx.databinding.z.F(num);
                                if (iF4 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str112 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str112;
                                String str113 = str12;
                                list = list2;
                                str = str13;
                                str6 = str113;
                                i4 = iF4;
                                aVar = aVar2;
                                i5 = i11;
                            } else {
                                int i12 = iF3;
                                String str114 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str114;
                                String str115 = str12;
                                list = list2;
                                str = str13;
                                str6 = str115;
                                aVar = aVar2;
                                i5 = i12;
                                i4 = 0;
                                z = false;
                            }
                        } else {
                            str12 = str11;
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i13 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str116 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str116;
                            String str117 = str12;
                            list = list2;
                            str = str13;
                            str6 = str117;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i13;
                        } else {
                            int i14 = iF3;
                            String str118 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str118;
                            String str119 = str12;
                            list = list2;
                            str = str13;
                            str6 = str119;
                            aVar = aVar2;
                            i5 = i14;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        j7 = 98560;
                    }
                    if ((j2 & 98368) != 0) {
                        if (bVar != null) {
                            fVar2 = bVar.B;
                        } else {
                            fVar2 = null;
                        }
                        R(6, fVar2);
                    } else {
                        fVar2 = null;
                    }
                    if ((j2 & 98432) == 0) {
                        str10 = null;
                    } else {
                        if (bVar != null) {
                            observableField6 = bVar.f60692l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            str10 = (String) observableField6.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j2 & j7) != 0) {
                        if (bVar != null) {
                            observableField5 = bVar.n;
                        } else {
                            observableField5 = null;
                        }
                        j8 = j2;
                        R(8, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j8 & j6) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.y;
                            } else {
                                observableField4 = null;
                            }
                            R(10, observableField4);
                            if (observableField4 != null) {
                                num3 = (Integer) observableField4.e();
                            } else {
                                num3 = null;
                            }
                            iF2 = androidx.databinding.z.F(num3);
                        } else {
                            iF2 = 0;
                        }
                        if ((j8 & j5) != 0) {
                            if (bVar != null) {
                                observableField3 = bVar.f60693m;
                            } else {
                                observableField3 = null;
                            }
                            str12 = str11;
                            R(11, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j8 & 102400) != 0) {
                                if (bVar != null) {
                                    observableField2 = bVar.q;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j8 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.r;
                                } else {
                                    observableField = null;
                                }
                                int i15 = iF3;
                                R(13, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF4 = androidx.databinding.z.F(num);
                                if (iF4 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str1110 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str1110;
                                String str1111 = str12;
                                list = list2;
                                str = str13;
                                str6 = str1111;
                                i4 = iF4;
                                aVar = aVar2;
                                i5 = i15;
                            } else {
                                int i16 = iF3;
                                String str1112 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str1112;
                                String str1113 = str12;
                                list = list2;
                                str = str13;
                                str6 = str1113;
                                aVar = aVar2;
                                i5 = i16;
                                i4 = 0;
                                z = false;
                            }
                        } else {
                            str12 = str11;
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i17 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str1114 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1114;
                            String str1115 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1115;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i17;
                        } else {
                            int i18 = iF3;
                            String str1116 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1116;
                            String str1117 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1117;
                            aVar = aVar2;
                            i5 = i18;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        j8 = j2;
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i19 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str1118 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1118;
                            String str1119 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1119;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i19;
                        } else {
                            int i110 = iF3;
                            String str11110 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str11110;
                            String str11111 = str12;
                            list = list2;
                            str = str13;
                            str6 = str11111;
                            aVar = aVar2;
                            i5 = i110;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i111 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str11112 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11112;
                        String str11113 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11113;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i111;
                    } else {
                        int i112 = iF3;
                        String str11114 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11114;
                        String str11115 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11115;
                        aVar = aVar2;
                        i5 = i112;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j6 = 99328;
                }
                if ((j2 & 98312) != 0) {
                    if (bVar != null) {
                        observableField8 = bVar.x;
                    } else {
                        observableField8 = null;
                    }
                    R(3, observableField8);
                    if (observableField8 != null) {
                        num4 = (Integer) observableField8.e();
                    } else {
                        num4 = null;
                    }
                    iF = androidx.databinding.z.F(num4);
                } else {
                    iF = 0;
                }
                if ((j2 & 98320) != 0) {
                    if (bVar != null) {
                        observableField7 = bVar.f60691k;
                    } else {
                        observableField7 = null;
                    }
                    j7 = 98560;
                    R(4, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 98368) != 0) {
                        if (bVar != null) {
                            fVar2 = bVar.B;
                        } else {
                            fVar2 = null;
                        }
                        R(6, fVar2);
                    } else {
                        fVar2 = null;
                    }
                    if ((j2 & 98432) == 0) {
                        str10 = null;
                    } else {
                        if (bVar != null) {
                            observableField6 = bVar.f60692l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            str10 = (String) observableField6.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j2 & j7) != 0) {
                        if (bVar != null) {
                            observableField5 = bVar.n;
                        } else {
                            observableField5 = null;
                        }
                        j8 = j2;
                        R(8, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j8 & j6) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.y;
                            } else {
                                observableField4 = null;
                            }
                            R(10, observableField4);
                            if (observableField4 != null) {
                                num3 = (Integer) observableField4.e();
                            } else {
                                num3 = null;
                            }
                            iF2 = androidx.databinding.z.F(num3);
                        } else {
                            iF2 = 0;
                        }
                        if ((j8 & j5) != 0) {
                            if (bVar != null) {
                                observableField3 = bVar.f60693m;
                            } else {
                                observableField3 = null;
                            }
                            str12 = str11;
                            R(11, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j8 & 102400) != 0) {
                                if (bVar != null) {
                                    observableField2 = bVar.q;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j8 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.r;
                                } else {
                                    observableField = null;
                                }
                                int i113 = iF3;
                                R(13, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF4 = androidx.databinding.z.F(num);
                                if (iF4 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str11116 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str11116;
                                String str11117 = str12;
                                list = list2;
                                str = str13;
                                str6 = str11117;
                                i4 = iF4;
                                aVar = aVar2;
                                i5 = i113;
                            } else {
                                int i114 = iF3;
                                String str11118 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str11118;
                                String str11119 = str12;
                                list = list2;
                                str = str13;
                                str6 = str11119;
                                aVar = aVar2;
                                i5 = i114;
                                i4 = 0;
                                z = false;
                            }
                        } else {
                            str12 = str11;
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i115 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str111110 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111110;
                            String str111111 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i115;
                        } else {
                            int i116 = iF3;
                            String str111112 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111112;
                            String str111113 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111113;
                            aVar = aVar2;
                            i5 = i116;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        j8 = j2;
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i117 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str111114 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111114;
                            String str111115 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111115;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i117;
                        } else {
                            int i118 = iF3;
                            String str111116 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111116;
                            String str111117 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111117;
                            aVar = aVar2;
                            i5 = i118;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i119 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str111118 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str111118;
                        String str111119 = str12;
                        list = list2;
                        str = str13;
                        str6 = str111119;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i119;
                    } else {
                        int i1110 = iF3;
                        String str1111110 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111110;
                        String str1111111 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111;
                        aVar = aVar2;
                        i5 = i1110;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j7 = 98560;
                }
                if ((j2 & 98368) != 0) {
                    if (bVar != null) {
                        fVar2 = bVar.B;
                    } else {
                        fVar2 = null;
                    }
                    R(6, fVar2);
                } else {
                    fVar2 = null;
                }
                if ((j2 & 98432) == 0) {
                    str10 = null;
                } else {
                    if (bVar != null) {
                        observableField6 = bVar.f60692l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        str10 = (String) observableField6.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableField5 = bVar.n;
                    } else {
                        observableField5 = null;
                    }
                    j8 = j2;
                    R(8, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i1111 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str1111112 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1111112;
                            String str1111113 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1111113;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i1111;
                        } else {
                            int i1112 = iF3;
                            String str1111114 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1111114;
                            String str1111115 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1111115;
                            aVar = aVar2;
                            i5 = i1112;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i1113 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str1111116 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111116;
                        String str1111117 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111117;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i1113;
                    } else {
                        int i1114 = iF3;
                        String str1111118 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111118;
                        String str1111119 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111119;
                        aVar = aVar2;
                        i5 = i1114;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j8 = j2;
                }
                if ((j8 & j6) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.y;
                    } else {
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j8 & j5) != 0) {
                    if (bVar != null) {
                        observableField3 = bVar.f60693m;
                    } else {
                        observableField3 = null;
                    }
                    str12 = str11;
                    R(11, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i1115 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str11111110 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11111110;
                        String str11111111 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11111111;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i1115;
                    } else {
                        int i1116 = iF3;
                        String str11111112 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11111112;
                        String str11111113 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11111113;
                        aVar = aVar2;
                        i5 = i1116;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    str12 = str11;
                }
                if ((j8 & 102400) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j8 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.r;
                    } else {
                        observableField = null;
                    }
                    int i1117 = iF3;
                    R(13, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF4 = androidx.databinding.z.F(num);
                    if (iF4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str11111114 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111114;
                    String str11111115 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111115;
                    i4 = iF4;
                    aVar = aVar2;
                    i5 = i1117;
                } else {
                    int i1118 = iF3;
                    String str11111116 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111116;
                    String str11111117 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111117;
                    aVar = aVar2;
                    i5 = i1118;
                    i4 = 0;
                    z = false;
                }
            } else {
                j3 = 106496;
                str7 = null;
            }
            j9 = j2 & 98304;
            j4 = 102400;
            if (j9 != 0) {
                if (bVar != null) {
                    aVar2 = new in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a(bVar);
                    j5 = 100352;
                    kVar2 = this.J;
                    if (kVar2 == null) {
                        kVar2 = new k(0);
                        this.J = kVar2;
                    }
                    kVar2.b = bVar;
                    zV3 = bVar.V3();
                } else {
                    j5 = 100352;
                    zV3 = false;
                    aVar2 = null;
                    kVar2 = null;
                }
                if (j9 != 0) {
                    if (zV3) {
                        j10 = 1310720;
                    } else {
                        j10 = 655360;
                    }
                    j2 |= j10;
                }
                if (zV3) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                if (zV3) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
            } else {
                j5 = 100352;
                i3 = 0;
                i6 = 0;
                aVar2 = null;
                kVar2 = null;
            }
            if ((j2 & 98308) != 0) {
                if (bVar != null) {
                    observableField9 = bVar.w;
                } else {
                    observableField9 = null;
                }
                j6 = 99328;
                R(2, observableField9);
                if (observableField9 != null) {
                }
                if ((j2 & 98312) != 0) {
                    if (bVar != null) {
                        observableField8 = bVar.x;
                    } else {
                        observableField8 = null;
                    }
                    R(3, observableField8);
                    if (observableField8 != null) {
                        num4 = (Integer) observableField8.e();
                    } else {
                        num4 = null;
                    }
                    iF = androidx.databinding.z.F(num4);
                } else {
                    iF = 0;
                }
                if ((j2 & 98320) != 0) {
                    if (bVar != null) {
                        observableField7 = bVar.f60691k;
                    } else {
                        observableField7 = null;
                    }
                    j7 = 98560;
                    R(4, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 98368) != 0) {
                        if (bVar != null) {
                            fVar2 = bVar.B;
                        } else {
                            fVar2 = null;
                        }
                        R(6, fVar2);
                    } else {
                        fVar2 = null;
                    }
                    if ((j2 & 98432) == 0) {
                        str10 = null;
                    } else {
                        if (bVar != null) {
                            observableField6 = bVar.f60692l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            str10 = (String) observableField6.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j2 & j7) != 0) {
                        if (bVar != null) {
                            observableField5 = bVar.n;
                        } else {
                            observableField5 = null;
                        }
                        j8 = j2;
                        R(8, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j8 & j6) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.y;
                            } else {
                                observableField4 = null;
                            }
                            R(10, observableField4);
                            if (observableField4 != null) {
                                num3 = (Integer) observableField4.e();
                            } else {
                                num3 = null;
                            }
                            iF2 = androidx.databinding.z.F(num3);
                        } else {
                            iF2 = 0;
                        }
                        if ((j8 & j5) != 0) {
                            if (bVar != null) {
                                observableField3 = bVar.f60693m;
                            } else {
                                observableField3 = null;
                            }
                            str12 = str11;
                            R(11, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j8 & 102400) != 0) {
                                if (bVar != null) {
                                    observableField2 = bVar.q;
                                } else {
                                    observableField2 = null;
                                }
                                R(12, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j8 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.r;
                                } else {
                                    observableField = null;
                                }
                                int i1119 = iF3;
                                R(13, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF4 = androidx.databinding.z.F(num);
                                if (iF4 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str11111118 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str11111118;
                                String str11111119 = str12;
                                list = list2;
                                str = str13;
                                str6 = str11111119;
                                i4 = iF4;
                                aVar = aVar2;
                                i5 = i1119;
                            } else {
                                int i11110 = iF3;
                                String str111111110 = str7;
                                i2 = iF2;
                                kVar = kVar2;
                                str3 = str10;
                                fVar = fVar2;
                                str5 = str8;
                                str2 = str9;
                                str4 = str111111110;
                                String str111111111 = str12;
                                list = list2;
                                str = str13;
                                str6 = str111111111;
                                aVar = aVar2;
                                i5 = i11110;
                                i4 = 0;
                                z = false;
                            }
                        } else {
                            str12 = str11;
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i11111 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str111111112 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111112;
                            String str111111113 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111113;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i11111;
                        } else {
                            int i11112 = iF3;
                            String str111111114 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111114;
                            String str111111115 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111115;
                            aVar = aVar2;
                            i5 = i11112;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        j8 = j2;
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i11113 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str111111116 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111116;
                            String str111111117 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111117;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i11113;
                        } else {
                            int i11114 = iF3;
                            String str111111118 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111118;
                            String str111111119 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111119;
                            aVar = aVar2;
                            i5 = i11114;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i11115 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str1111111110 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111110;
                        String str1111111111 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111111;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i11115;
                    } else {
                        int i11116 = iF3;
                        String str1111111112 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111112;
                        String str1111111113 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111113;
                        aVar = aVar2;
                        i5 = i11116;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j7 = 98560;
                }
                if ((j2 & 98368) != 0) {
                    if (bVar != null) {
                        fVar2 = bVar.B;
                    } else {
                        fVar2 = null;
                    }
                    R(6, fVar2);
                } else {
                    fVar2 = null;
                }
                if ((j2 & 98432) == 0) {
                    str10 = null;
                } else {
                    if (bVar != null) {
                        observableField6 = bVar.f60692l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        str10 = (String) observableField6.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableField5 = bVar.n;
                    } else {
                        observableField5 = null;
                    }
                    j8 = j2;
                    R(8, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i11117 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str1111111114 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1111111114;
                            String str1111111115 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1111111115;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i11117;
                        } else {
                            int i11118 = iF3;
                            String str1111111116 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str1111111116;
                            String str1111111117 = str12;
                            list = list2;
                            str = str13;
                            str6 = str1111111117;
                            aVar = aVar2;
                            i5 = i11118;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i11119 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str1111111118 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111118;
                        String str1111111119 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111119;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i11119;
                    } else {
                        int i111110 = iF3;
                        String str11111111110 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11111111110;
                        String str11111111111 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11111111111;
                        aVar = aVar2;
                        i5 = i111110;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j8 = j2;
                }
                if ((j8 & j6) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.y;
                    } else {
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j8 & j5) != 0) {
                    if (bVar != null) {
                        observableField3 = bVar.f60693m;
                    } else {
                        observableField3 = null;
                    }
                    str12 = str11;
                    R(11, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i111111 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str11111111112 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11111111112;
                        String str11111111113 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11111111113;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i111111;
                    } else {
                        int i111112 = iF3;
                        String str11111111114 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str11111111114;
                        String str11111111115 = str12;
                        list = list2;
                        str = str13;
                        str6 = str11111111115;
                        aVar = aVar2;
                        i5 = i111112;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    str12 = str11;
                }
                if ((j8 & 102400) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j8 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.r;
                    } else {
                        observableField = null;
                    }
                    int i111113 = iF3;
                    R(13, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF4 = androidx.databinding.z.F(num);
                    if (iF4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str11111111116 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111116;
                    String str11111111117 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111117;
                    i4 = iF4;
                    aVar = aVar2;
                    i5 = i111113;
                } else {
                    int i111114 = iF3;
                    String str11111111118 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111118;
                    String str11111111119 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111119;
                    aVar = aVar2;
                    i5 = i111114;
                    i4 = 0;
                    z = false;
                }
            } else {
                j6 = 99328;
            }
            if ((j2 & 98312) != 0) {
                if (bVar != null) {
                    observableField8 = bVar.x;
                } else {
                    observableField8 = null;
                }
                R(3, observableField8);
                if (observableField8 != null) {
                    num4 = (Integer) observableField8.e();
                } else {
                    num4 = null;
                }
                iF = androidx.databinding.z.F(num4);
            } else {
                iF = 0;
            }
            if ((j2 & 98320) != 0) {
                if (bVar != null) {
                    observableField7 = bVar.f60691k;
                } else {
                    observableField7 = null;
                }
                j7 = 98560;
                R(4, observableField7);
                if (observableField7 != null) {
                }
                if ((j2 & 98368) != 0) {
                    if (bVar != null) {
                        fVar2 = bVar.B;
                    } else {
                        fVar2 = null;
                    }
                    R(6, fVar2);
                } else {
                    fVar2 = null;
                }
                if ((j2 & 98432) == 0) {
                    str10 = null;
                } else {
                    if (bVar != null) {
                        observableField6 = bVar.f60692l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        str10 = (String) observableField6.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableField5 = bVar.n;
                    } else {
                        observableField5 = null;
                    }
                    j8 = j2;
                    R(8, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j8 & j6) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.y;
                        } else {
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        if (observableField4 != null) {
                            num3 = (Integer) observableField4.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = androidx.databinding.z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        if (bVar != null) {
                            observableField3 = bVar.f60693m;
                        } else {
                            observableField3 = null;
                        }
                        str12 = str11;
                        R(11, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j8 & 102400) != 0) {
                            if (bVar != null) {
                                observableField2 = bVar.q;
                            } else {
                                observableField2 = null;
                            }
                            R(12, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j8 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.r;
                            } else {
                                observableField = null;
                            }
                            int i111115 = iF3;
                            R(13, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF4 = androidx.databinding.z.F(num);
                            if (iF4 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str111111111110 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111111110;
                            String str111111111111 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111111111;
                            i4 = iF4;
                            aVar = aVar2;
                            i5 = i111115;
                        } else {
                            int i111116 = iF3;
                            String str111111111112 = str7;
                            i2 = iF2;
                            kVar = kVar2;
                            str3 = str10;
                            fVar = fVar2;
                            str5 = str8;
                            str2 = str9;
                            str4 = str111111111112;
                            String str111111111113 = str12;
                            list = list2;
                            str = str13;
                            str6 = str111111111113;
                            aVar = aVar2;
                            i5 = i111116;
                            i4 = 0;
                            z = false;
                        }
                    } else {
                        str12 = str11;
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i111117 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str111111111114 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str111111111114;
                        String str111111111115 = str12;
                        list = list2;
                        str = str13;
                        str6 = str111111111115;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i111117;
                    } else {
                        int i111118 = iF3;
                        String str111111111116 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str111111111116;
                        String str111111111117 = str12;
                        list = list2;
                        str = str13;
                        str6 = str111111111117;
                        aVar = aVar2;
                        i5 = i111118;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    j8 = j2;
                }
                if ((j8 & j6) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.y;
                    } else {
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j8 & j5) != 0) {
                    if (bVar != null) {
                        observableField3 = bVar.f60693m;
                    } else {
                        observableField3 = null;
                    }
                    str12 = str11;
                    R(11, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i111119 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str111111111118 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str111111111118;
                        String str111111111119 = str12;
                        list = list2;
                        str = str13;
                        str6 = str111111111119;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i111119;
                    } else {
                        int i1111110 = iF3;
                        String str1111111111110 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111111110;
                        String str1111111111111 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111111111;
                        aVar = aVar2;
                        i5 = i1111110;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    str12 = str11;
                }
                if ((j8 & 102400) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j8 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.r;
                    } else {
                        observableField = null;
                    }
                    int i1111111 = iF3;
                    R(13, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF4 = androidx.databinding.z.F(num);
                    if (iF4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str1111111111112 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str1111111111112;
                    String str1111111111113 = str12;
                    list = list2;
                    str = str13;
                    str6 = str1111111111113;
                    i4 = iF4;
                    aVar = aVar2;
                    i5 = i1111111;
                } else {
                    int i1111112 = iF3;
                    String str1111111111114 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str1111111111114;
                    String str1111111111115 = str12;
                    list = list2;
                    str = str13;
                    str6 = str1111111111115;
                    aVar = aVar2;
                    i5 = i1111112;
                    i4 = 0;
                    z = false;
                }
            } else {
                j7 = 98560;
            }
            if ((j2 & 98368) != 0) {
                if (bVar != null) {
                    fVar2 = bVar.B;
                } else {
                    fVar2 = null;
                }
                R(6, fVar2);
            } else {
                fVar2 = null;
            }
            if ((j2 & 98432) == 0) {
                str10 = null;
            } else {
                if (bVar != null) {
                    observableField6 = bVar.f60692l;
                } else {
                    observableField6 = null;
                }
                R(7, observableField6);
                if (observableField6 != null) {
                    str10 = (String) observableField6.e();
                } else {
                    str10 = null;
                }
            }
            if ((j2 & j7) != 0) {
                if (bVar != null) {
                    observableField5 = bVar.n;
                } else {
                    observableField5 = null;
                }
                j8 = j2;
                R(8, observableField5);
                if (observableField5 != null) {
                }
                if ((j8 & j6) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.y;
                    } else {
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j8 & j5) != 0) {
                    if (bVar != null) {
                        observableField3 = bVar.f60693m;
                    } else {
                        observableField3 = null;
                    }
                    str12 = str11;
                    R(11, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j8 & 102400) != 0) {
                        if (bVar != null) {
                            observableField2 = bVar.q;
                        } else {
                            observableField2 = null;
                        }
                        R(12, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j8 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.r;
                        } else {
                            observableField = null;
                        }
                        int i1111113 = iF3;
                        R(13, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF4 = androidx.databinding.z.F(num);
                        if (iF4 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str1111111111116 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111111116;
                        String str1111111111117 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111111117;
                        i4 = iF4;
                        aVar = aVar2;
                        i5 = i1111113;
                    } else {
                        int i1111114 = iF3;
                        String str1111111111118 = str7;
                        i2 = iF2;
                        kVar = kVar2;
                        str3 = str10;
                        fVar = fVar2;
                        str5 = str8;
                        str2 = str9;
                        str4 = str1111111111118;
                        String str1111111111119 = str12;
                        list = list2;
                        str = str13;
                        str6 = str1111111111119;
                        aVar = aVar2;
                        i5 = i1111114;
                        i4 = 0;
                        z = false;
                    }
                } else {
                    str12 = str11;
                }
                if ((j8 & 102400) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j8 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.r;
                    } else {
                        observableField = null;
                    }
                    int i1111115 = iF3;
                    R(13, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF4 = androidx.databinding.z.F(num);
                    if (iF4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str11111111111110 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111111110;
                    String str11111111111111 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111111111;
                    i4 = iF4;
                    aVar = aVar2;
                    i5 = i1111115;
                } else {
                    int i1111116 = iF3;
                    String str11111111111112 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111111112;
                    String str11111111111113 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111111113;
                    aVar = aVar2;
                    i5 = i1111116;
                    i4 = 0;
                    z = false;
                }
            } else {
                j8 = j2;
            }
            if ((j8 & j6) != 0) {
                if (bVar != null) {
                    observableField4 = bVar.y;
                } else {
                    observableField4 = null;
                }
                R(10, observableField4);
                if (observableField4 != null) {
                    num3 = (Integer) observableField4.e();
                } else {
                    num3 = null;
                }
                iF2 = androidx.databinding.z.F(num3);
            } else {
                iF2 = 0;
            }
            if ((j8 & j5) != 0) {
                if (bVar != null) {
                    observableField3 = bVar.f60693m;
                } else {
                    observableField3 = null;
                }
                str12 = str11;
                R(11, observableField3);
                if (observableField3 != null) {
                }
                if ((j8 & 102400) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(12, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j8 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.r;
                    } else {
                        observableField = null;
                    }
                    int i1111117 = iF3;
                    R(13, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF4 = androidx.databinding.z.F(num);
                    if (iF4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str11111111111114 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111111114;
                    String str11111111111115 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111111115;
                    i4 = iF4;
                    aVar = aVar2;
                    i5 = i1111117;
                } else {
                    int i1111118 = iF3;
                    String str11111111111116 = str7;
                    i2 = iF2;
                    kVar = kVar2;
                    str3 = str10;
                    fVar = fVar2;
                    str5 = str8;
                    str2 = str9;
                    str4 = str11111111111116;
                    String str11111111111117 = str12;
                    list = list2;
                    str = str13;
                    str6 = str11111111111117;
                    aVar = aVar2;
                    i5 = i1111118;
                    i4 = 0;
                    z = false;
                }
            } else {
                str12 = str11;
            }
            if ((j8 & 102400) != 0) {
                if (bVar != null) {
                    observableField2 = bVar.q;
                } else {
                    observableField2 = null;
                }
                R(12, observableField2);
                if (observableField2 != null) {
                    num2 = (Integer) observableField2.e();
                } else {
                    num2 = null;
                }
                iF3 = androidx.databinding.z.F(num2);
            } else {
                iF3 = 0;
            }
            if ((j8 & j3) != 0) {
                if (bVar != null) {
                    observableField = bVar.r;
                } else {
                    observableField = null;
                }
                int i1111119 = iF3;
                R(13, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF4 = androidx.databinding.z.F(num);
                if (iF4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str11111111111118 = str7;
                i2 = iF2;
                kVar = kVar2;
                str3 = str10;
                fVar = fVar2;
                str5 = str8;
                str2 = str9;
                str4 = str11111111111118;
                String str11111111111119 = str12;
                list = list2;
                str = str13;
                str6 = str11111111111119;
                i4 = iF4;
                aVar = aVar2;
                i5 = i1111119;
            } else {
                int i11111110 = iF3;
                String str111111111111110 = str7;
                i2 = iF2;
                kVar = kVar2;
                str3 = str10;
                fVar = fVar2;
                str5 = str8;
                str2 = str9;
                str4 = str111111111111110;
                String str111111111111111 = str12;
                list = list2;
                str = str13;
                str6 = str111111111111111;
                aVar = aVar2;
                i5 = i11111110;
                i4 = 0;
                z = false;
            }
        } else {
            j3 = 106496;
            j4 = 102400;
            j5 = 100352;
            j6 = 99328;
            j7 = 98560;
            j8 = j2;
            aVar = null;
            kVar = null;
            str = null;
            fVar = null;
            i2 = 0;
            str2 = null;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            str3 = null;
            i6 = 0;
            iF = 0;
            str4 = null;
            str5 = null;
            z = false;
            list = null;
            str6 = null;
        }
        if ((j8 & 98304) != 0) {
            kotlin.jvm.internal.m.d(this.x.f10142e, i3);
            this.x.Z(bVar);
            this.z.Z(bVar);
            in.swiggy.android.commonsui.bindingadapters.u.u(this.A, aVar);
            kotlin.jvm.internal.m.d(this.B, i6);
            com.facebook.appevents.c.o0(this.C, kVar);
        }
        if ((j8 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j8 & 98312) != 0) {
            kotlin.jvm.internal.m.d(this.z.f10142e, iF);
        }
        if ((j8 & 98308) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.A;
            dLSLottieAnimationView.getClass();
            list.getClass();
            com.bumptech.glide.l lVarK = com.bumptech.glide.c.d(dLSLottieAnimationView.getContext()).k();
            lVarK.getClass();
            for (in.swiggy.android.nux.onboarding.models.a aVar3 : list) {
                aVar3.getClass();
                try {
                    com.bumptech.glide.l lVarX = lVarK.X(aVar3.f60883a);
                    try {
                        lVarX.Q(new in.swiggy.android.discovery.shimmercomms.c(aVar3, dLSLottieAnimationView, "image_2"), null, lVarX, com.bumptech.glide.util.f.f15609a);
                    } catch (Throwable th) {
                        th = th;
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        if ((j8 & 98337) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.w(str5, this.A, str4);
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.C, i4);
            kotlin.jvm.internal.m.d(this.D.f10142e, i4);
            this.D.Z(Boolean.valueOf(z));
        }
        if ((j8 & 98368) != 0) {
            this.D.a0(fVar);
        }
        if ((j8 & 98320) != 0) {
            com.bumptech.glide.d.y0(this.E, str2);
        }
        if ((j8 & 98432) != 0) {
            com.bumptech.glide.d.y0(this.F, str3);
        }
        if ((j8 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.F, i5);
            kotlin.jvm.internal.m.d(this.G, i5);
        }
        if ((j8 & j5) != 0) {
            com.bumptech.glide.d.y0(this.G, str);
        }
        if ((j8 & j7) != 0) {
            com.bumptech.glide.d.y0(this.H, str6);
        }
        this.x.h();
        this.z.h();
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.x.p() || this.z.p() || this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 65536L;
        }
        this.x.t();
        this.z.t();
        this.D.t();
        C();
    }
}

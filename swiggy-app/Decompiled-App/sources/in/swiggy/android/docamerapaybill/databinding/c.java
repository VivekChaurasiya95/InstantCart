package in.swiggy.android.docamerapaybill.databinding;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.docamerapaybill.ui.MaskView;
import in.swiggy.android.docamerapaybill.viewmodels.h;
import in.swiggy.android.docamerapaybill.viewmodels.j;
import in.swiggy.android.mndutils.k;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.scanwidget.ui.ScanQrWidget;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z M;
    public final ConstraintLayout A;
    public final SwiggyImageView B;
    public final PayModalOfferWidget C;
    public final f D;
    public final ProgressBar E;
    public final MaskView F;
    public final ScanQrWidget G;
    public final DlsTextView H;
    public final DlsTextView I;
    public in.swiggy.android.doutils.viewmodels.a J;
    public in.swiggy.android.docamerapaybill.viewmodels.e K;
    public long L;
    public final AppCompatImageView w;
    public final in.swiggy.android.dodineoutwidgets.databinding.c x;
    public final in.swiggy.android.mndutils.databinding.b y;
    public final ShimmerFrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        M = zVar;
        zVar.Q(0, new String[]{"dineout_error_layout", "dineout_no_internet_error_layout"}, new int[]{11, 12}, new int[]{in.swiggy.android.dodineoutwidgets.e.dineout_error_layout, k.dineout_no_internet_error_layout});
        zVar.Q(9, new String[]{"pay_bill_shimmer"}, new int[]{10}, new int[]{in.swiggy.android.docamerapaybill.d.pay_bill_shimmer});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, M, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        in.swiggy.android.dodineoutwidgets.databinding.c cVar = (in.swiggy.android.dodineoutwidgets.databinding.c) objArrX[11];
        in.swiggy.android.mndutils.databinding.b bVar = (in.swiggy.android.mndutils.databinding.b) objArrX[12];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[6];
        PayModalOfferWidget payModalOfferWidget = (PayModalOfferWidget) objArrX[7];
        f fVar = (f) objArrX[10];
        ProgressBar progressBar = (ProgressBar) objArrX[1];
        MaskView maskView = (MaskView) objArrX[3];
        ScanQrWidget scanQrWidget = (ScanQrWidget) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = cVar;
        this.y = bVar;
        this.z = shimmerFrameLayout;
        this.A = constraintLayout;
        this.B = swiggyImageView;
        this.C = payModalOfferWidget;
        this.D = fVar;
        this.E = progressBar;
        this.F = maskView;
        this.G = scanQrWidget;
        this.H = dlsTextView;
        this.I = dlsTextView2;
        this.L = -1L;
        appCompatImageView.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
        swiggyImageView.setTag(null);
        payModalOfferWidget.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        progressBar.setTag(null);
        maskView.setTag(null);
        scanQrWidget.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2048;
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
        this.D.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (56 != i2) {
                return false;
            }
            Z((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        this.K = (in.swiggy.android.docamerapaybill.viewmodels.e) obj;
        synchronized (this) {
            this.L |= 4096;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.J = aVar;
        synchronized (this) {
            this.L |= 8192;
        }
        c(56);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0154  */
    /* JADX WARN: Code duplicated, block: B:103:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x015f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0162  */
    /* JADX WARN: Code duplicated, block: B:108:0x016a  */
    /* JADX WARN: Code duplicated, block: B:109:0x016d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0172  */
    /* JADX WARN: Code duplicated, block: B:114:0x0178  */
    /* JADX WARN: Code duplicated, block: B:115:0x017c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0180  */
    /* JADX WARN: Code duplicated, block: B:118:0x0183  */
    /* JADX WARN: Code duplicated, block: B:120:0x018c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0239  */
    /* JADX WARN: Code duplicated, block: B:178:0x023d  */
    /* JADX WARN: Code duplicated, block: B:179:0x023f  */
    /* JADX WARN: Code duplicated, block: B:184:0x024b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0252  */
    /* JADX WARN: Code duplicated, block: B:188:0x0269  */
    /* JADX WARN: Code duplicated, block: B:190:0x026d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0283  */
    /* JADX WARN: Code duplicated, block: B:196:0x028e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0299  */
    /* JADX WARN: Code duplicated, block: B:202:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:205:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:207:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:213:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103  */
    /* JADX WARN: Code duplicated, block: B:72:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x011c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:81:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:85:0x012d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0130  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0145  */
    /* JADX WARN: Code duplicated, block: B:95:0x0148  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.dls.componentkit.scanwidget.datamodel.c cVar;
        int i2;
        in.swiggy.android.doutils.viewmodels.b bVar;
        boolean z;
        ObservableBoolean observableBoolean;
        boolean z2;
        ObservableBoolean observableBoolean2;
        boolean z3;
        String str;
        DoTextInfoV2 doTextInfoV2C;
        DoTextInfoV2 doTextInfoV2C2;
        boolean z4;
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b bVarA;
        boolean z5;
        in.swiggy.android.doutils.viewmodels.b bVar2;
        boolean z6;
        boolean z7;
        long j7;
        long j8;
        boolean z8;
        long j9;
        in.swiggy.dls.componentkit.scanwidget.datamodel.c cVarF0;
        long j10;
        long j11;
        long j12;
        ObservableBoolean observableBoolean3;
        boolean z9;
        long j13;
        int i3;
        long j14;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.docamerapaybill.viewmodels.f fVarE4;
        long j15;
        ObservableField observableField;
        ObservableField observableField2;
        h hVar;
        ObservableBoolean observableBoolean5;
        ObservableField observableField3;
        j jVar;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.docamerapaybill.viewmodels.e eVar = this.K;
        in.swiggy.android.doutils.viewmodels.a aVar = this.J;
        if ((24502 & j2) != 0) {
            if ((j2 & 20496) != 0) {
                observableBoolean = eVar != null ? eVar.Q : null;
                R(4, observableBoolean);
                j3 = 20480;
                z3 = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 22166) != 0) {
                    if (eVar != null) {
                        fVarE4 = eVar.e4();
                    } else {
                        fVarE4 = null;
                    }
                    if ((j2 & 20482) != 0) {
                        j4 = 20736;
                        if (fVarE4 != null) {
                            observableField3 = fVarE4.f45465m;
                        } else {
                            observableField3 = null;
                        }
                        R(1, observableField3);
                        if (observableField3 != null) {
                            jVar = (j) observableField3.e();
                        } else {
                            jVar = null;
                        }
                        if (jVar != null) {
                            doTextInfoV2C2 = g0.c(jVar.f45479a.getData().getText());
                            cVarF0 = jVar.F0();
                            doTextInfoV2C = g0.c(jVar.f45479a.getData().getSubText());
                        }
                        j15 = j2 & 21140;
                        j5 = 557056;
                        if (j15 != 0) {
                            if (fVarE4 != null) {
                                observableField2 = fVarE4.f45463k;
                            } else {
                                observableField2 = null;
                            }
                            R(2, observableField2);
                            if (observableField2 != null) {
                                hVar = (h) observableField2.e();
                            } else {
                                hVar = null;
                            }
                            if ((j2 & 20484) != 0 || hVar == null) {
                                bVarA = null;
                            } else {
                                bVarA = hVar.a();
                            }
                            if (hVar != null) {
                                observableBoolean5 = hVar.f45475j;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z2 = observableBoolean5.b;
                            } else {
                                z2 = false;
                            }
                            if (j15 != 0) {
                                if (z2) {
                                    j2 |= 4194304;
                                } else {
                                    j2 |= 2097152;
                                }
                            }
                        } else {
                            z2 = false;
                            bVarA = null;
                        }
                        if ((j2 & 21504) == 0) {
                            str = null;
                        } else {
                            if (fVarE4 != null) {
                                observableField = fVarE4.s;
                            } else {
                                observableField = null;
                            }
                            R(10, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        j4 = 20736;
                    }
                    doTextInfoV2C = null;
                    doTextInfoV2C2 = null;
                    cVarF0 = null;
                    j15 = j2 & 21140;
                    j5 = 557056;
                    if (j15 != 0) {
                        if (fVarE4 != null) {
                            observableField2 = fVarE4.f45463k;
                        } else {
                            observableField2 = null;
                        }
                        R(2, observableField2);
                        if (observableField2 != null) {
                            hVar = (h) observableField2.e();
                        } else {
                            hVar = null;
                        }
                        if ((j2 & 20484) != 0) {
                            bVarA = null;
                        } else {
                            bVarA = null;
                        }
                        if (hVar != null) {
                            observableBoolean5 = hVar.f45475j;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z2 = observableBoolean5.b;
                        } else {
                            z2 = false;
                        }
                        if (j15 != 0) {
                            if (z2) {
                                j2 |= 4194304;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                    } else {
                        z2 = false;
                        bVarA = null;
                    }
                    if ((j2 & 21504) == 0) {
                        str = null;
                    } else {
                        if (fVarE4 != null) {
                            observableField = fVarE4.s;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j4 = 20736;
                    j5 = 557056;
                    z2 = false;
                    str = null;
                    doTextInfoV2C = null;
                    doTextInfoV2C2 = null;
                    bVarA = null;
                    cVarF0 = null;
                }
                j10 = j2 & 20640;
                if (j10 != 0) {
                    if (eVar != null) {
                        observableBoolean2 = eVar.R;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z = observableBoolean2.b;
                    } else {
                        z = false;
                    }
                    if (j10 != 0) {
                        if (z) {
                            j2 |= 1114112;
                        } else {
                            j2 |= j5;
                        }
                    }
                } else {
                    z = false;
                    observableBoolean2 = null;
                }
                if ((j2 & j4) == 0) {
                    z4 = false;
                } else {
                    if (eVar != null) {
                        observableBoolean4 = eVar.T;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z4 = observableBoolean4.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j3) != 0 || eVar == null) {
                    bVar = null;
                } else {
                    bVar = eVar.S;
                }
                j11 = j2 & 22528;
                j12 = j2;
                if (j11 != 0) {
                    if (eVar != null) {
                        observableBoolean3 = eVar.c1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z9 = observableBoolean3.b;
                    } else {
                        z9 = false;
                    }
                    if (j11 != 0) {
                        if (z9) {
                            j14 = 16777216;
                        } else {
                            j14 = 8388608;
                        }
                        j13 = j12 | j14;
                    } else {
                        j13 = j12;
                    }
                    if (z9) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    cVar = cVarF0;
                    i2 = i3;
                    j6 = j13;
                } else {
                    cVar = cVarF0;
                    j6 = j12;
                    i2 = 0;
                }
            } else {
                j3 = 20480;
                observableBoolean = null;
            }
            if ((j2 & 22166) != 0) {
                if (eVar != null) {
                    fVarE4 = eVar.e4();
                } else {
                    fVarE4 = null;
                }
                if ((j2 & 20482) != 0) {
                    j4 = 20736;
                    if (fVarE4 != null) {
                        observableField3 = fVarE4.f45465m;
                    } else {
                        observableField3 = null;
                    }
                    R(1, observableField3);
                    if (observableField3 != null) {
                        jVar = (j) observableField3.e();
                    } else {
                        jVar = null;
                    }
                    if (jVar != null) {
                        doTextInfoV2C2 = g0.c(jVar.f45479a.getData().getText());
                        cVarF0 = jVar.F0();
                        doTextInfoV2C = g0.c(jVar.f45479a.getData().getSubText());
                    }
                    j15 = j2 & 21140;
                    j5 = 557056;
                    if (j15 != 0) {
                        if (fVarE4 != null) {
                            observableField2 = fVarE4.f45463k;
                        } else {
                            observableField2 = null;
                        }
                        R(2, observableField2);
                        if (observableField2 != null) {
                            hVar = (h) observableField2.e();
                        } else {
                            hVar = null;
                        }
                        if ((j2 & 20484) != 0) {
                            bVarA = null;
                        } else {
                            bVarA = null;
                        }
                        if (hVar != null) {
                            observableBoolean5 = hVar.f45475j;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z2 = observableBoolean5.b;
                        } else {
                            z2 = false;
                        }
                        if (j15 != 0) {
                            if (z2) {
                                j2 |= 4194304;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                    } else {
                        z2 = false;
                        bVarA = null;
                    }
                    if ((j2 & 21504) == 0) {
                        str = null;
                    } else {
                        if (fVarE4 != null) {
                            observableField = fVarE4.s;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j4 = 20736;
                }
                doTextInfoV2C = null;
                doTextInfoV2C2 = null;
                cVarF0 = null;
                j15 = j2 & 21140;
                j5 = 557056;
                if (j15 != 0) {
                    if (fVarE4 != null) {
                        observableField2 = fVarE4.f45463k;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        hVar = (h) observableField2.e();
                    } else {
                        hVar = null;
                    }
                    if ((j2 & 20484) != 0) {
                        bVarA = null;
                    } else {
                        bVarA = null;
                    }
                    if (hVar != null) {
                        observableBoolean5 = hVar.f45475j;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(9, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z2 = observableBoolean5.b;
                    } else {
                        z2 = false;
                    }
                    if (j15 != 0) {
                        if (z2) {
                            j2 |= 4194304;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                } else {
                    z2 = false;
                    bVarA = null;
                }
                if ((j2 & 21504) == 0) {
                    str = null;
                } else {
                    if (fVarE4 != null) {
                        observableField = fVarE4.s;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j4 = 20736;
                j5 = 557056;
                z2 = false;
                str = null;
                doTextInfoV2C = null;
                doTextInfoV2C2 = null;
                bVarA = null;
                cVarF0 = null;
            }
            j10 = j2 & 20640;
            if (j10 != 0) {
                if (eVar != null) {
                    observableBoolean2 = eVar.R;
                } else {
                    observableBoolean2 = null;
                }
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
                if (j10 != 0) {
                    if (z) {
                        j2 |= 1114112;
                    } else {
                        j2 |= j5;
                    }
                }
            } else {
                z = false;
                observableBoolean2 = null;
            }
            if ((j2 & j4) == 0) {
                z4 = false;
            } else {
                if (eVar != null) {
                    observableBoolean4 = eVar.T;
                } else {
                    observableBoolean4 = null;
                }
                R(8, observableBoolean4);
                if (observableBoolean4 != null) {
                    z4 = observableBoolean4.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j3) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            j11 = j2 & 22528;
            j12 = j2;
            if (j11 != 0) {
                if (eVar != null) {
                    observableBoolean3 = eVar.c1;
                } else {
                    observableBoolean3 = null;
                }
                R(11, observableBoolean3);
                if (observableBoolean3 != null) {
                    z9 = observableBoolean3.b;
                } else {
                    z9 = false;
                }
                if (j11 != 0) {
                    if (z9) {
                        j14 = 16777216;
                    } else {
                        j14 = 8388608;
                    }
                    j13 = j12 | j14;
                } else {
                    j13 = j12;
                }
                if (z9) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                cVar = cVarF0;
                i2 = i3;
                j6 = j13;
            } else {
                cVar = cVarF0;
                j6 = j12;
                i2 = 0;
            }
        } else {
            j3 = 20480;
            j4 = 20736;
            j5 = 557056;
            j6 = j2;
            cVar = null;
            i2 = 0;
            bVar = null;
            z = false;
            observableBoolean = null;
            z2 = false;
            observableBoolean2 = null;
            z3 = false;
            str = null;
            doTextInfoV2C = null;
            doTextInfoV2C2 = null;
            z4 = false;
            bVarA = null;
        }
        if ((j6 & 4194304) != 0) {
            if (eVar != null) {
                observableBoolean2 = eVar.R;
            }
            R(7, observableBoolean2);
            if (observableBoolean2 != null) {
                z = observableBoolean2.b;
            }
            if ((j6 & 20640) != 0) {
                j9 = z ? j6 | 1114112 : j6 | j5;
            } else {
                j9 = j6;
            }
            z5 = !z;
            j6 = j9;
        } else {
            z5 = false;
        }
        long j16 = j6 & 21140;
        if (j16 != 0) {
            if (!z2) {
                z5 = false;
            }
            if (j16 != 0) {
                j6 = z5 ? j6 | 262144 : j6 | 131072;
            }
        } else {
            z5 = false;
        }
        if ((j6 & 262144) != 0) {
            if (eVar != null) {
                observableBoolean = eVar.Q;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z3 = observableBoolean.b;
            }
        }
        if ((j6 & 1114112) != 0) {
            bVar2 = eVar != null ? eVar.S : bVar;
            ObservableBoolean observableBoolean6 = bVar2 != null ? bVar2.f47379d : null;
            R(5, observableBoolean6);
            z6 = observableBoolean6 != null ? observableBoolean6.b : false;
            z7 = (j6 & 65536) != 0 ? !z6 : false;
            j7 = j6 & 20640;
            if (j7 != 0) {
                if (!z) {
                    z7 = false;
                }
                if (!z) {
                    z6 = false;
                }
            } else {
                z6 = false;
                z7 = false;
            }
            j8 = j6 & 21140;
            if (j8 == 0 && z5) {
                z8 = z3;
            } else {
                z8 = false;
            }
            if ((j6 & 20496) != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
                com.facebook.appevents.c.z0(this.B, z3);
                com.facebook.appevents.c.z0(this.F, z3);
                com.facebook.appevents.c.z0(this.G, z3);
            }
            if (j7 != 0) {
                com.facebook.appevents.c.z0(this.x.f10142e, z7);
                com.facebook.appevents.c.z0(this.y.f10142e, z6);
            }
            if ((j6 & 24576) != 0) {
                this.x.Z(aVar);
            }
            if ((j6 & j3) != 0) {
                this.y.Z(bVar2);
            }
            if ((j6 & j4) != 0) {
                com.facebook.appevents.c.z0(this.z, z4);
                in.swiggy.android.discovery.b.S(this.z, z4);
            }
            if ((j6 & 16384) != 0) {
                u.g(this.A, false, true);
            }
            if ((j6 & 21504) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.B, str);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.C, z8);
            }
            if ((j6 & 20484) != 0) {
                this.C.setDataModel(bVarA);
            }
            if ((j6 & 22528) != 0) {
                m.d(this.E, i2);
            }
            if ((j6 & 20482) != 0) {
                this.G.setDataModel2(cVar);
                DoCkViewUtilsKt.setDoTextInfoV2(this.H, doTextInfoV2C);
                DoCkViewUtilsKt.setDoTextInfoV2(this.I, doTextInfoV2C2);
            }
            this.D.h();
            this.x.h();
            this.y.h();
        }
        bVar2 = bVar;
        z6 = false;
        j7 = j6 & 20640;
        if (j7 != 0) {
            if (!z) {
                z7 = false;
            }
            if (!z) {
                z6 = false;
            }
        } else {
            z6 = false;
            z7 = false;
        }
        j8 = j6 & 21140;
        if (j8 == 0) {
            z8 = false;
        } else {
            z8 = false;
        }
        if ((j6 & 20496) != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.B, z3);
            com.facebook.appevents.c.z0(this.F, z3);
            com.facebook.appevents.c.z0(this.G, z3);
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z7);
            com.facebook.appevents.c.z0(this.y.f10142e, z6);
        }
        if ((j6 & 24576) != 0) {
            this.x.Z(aVar);
        }
        if ((j6 & j3) != 0) {
            this.y.Z(bVar2);
        }
        if ((j6 & j4) != 0) {
            com.facebook.appevents.c.z0(this.z, z4);
            in.swiggy.android.discovery.b.S(this.z, z4);
        }
        if ((j6 & 16384) != 0) {
            u.g(this.A, false, true);
        }
        if ((j6 & 21504) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.B, str);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.C, z8);
        }
        if ((j6 & 20484) != 0) {
            this.C.setDataModel(bVarA);
        }
        if ((j6 & 22528) != 0) {
            m.d(this.E, i2);
        }
        if ((j6 & 20482) != 0) {
            this.G.setDataModel2(cVar);
            DoCkViewUtilsKt.setDoTextInfoV2(this.H, doTextInfoV2C);
            DoCkViewUtilsKt.setDoTextInfoV2(this.I, doTextInfoV2C2);
        }
        this.D.h();
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.D.p() || this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 16384L;
        }
        this.D.t();
        this.x.t();
        this.y.t();
        C();
    }
}

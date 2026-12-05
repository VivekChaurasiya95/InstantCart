package in.swiggy.android.track.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final DlsTextView A;
    public final DlsTextView B;
    public final SwiggyCommonRecyclerView C;
    public in.swiggy.android.track.v4.viewmodels.openboxdelivery.d D;
    public final CardContainer E;
    public long F;
    public final ComposeView w;
    public final ImageView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.obd_header_barrier, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, G);
        ComposeView composeView = (ComposeView) objArrX[5];
        ImageView imageView = (ImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[8];
        this.w = composeView;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = view2;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = swiggyCommonRecyclerView;
        this.F = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        CardContainer cardContainer = (CardContainer) objArrX[1];
        this.E = cardContainer;
        cardContainer.setTag(null);
        composeView.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 256;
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
        this.D = (in.swiggy.android.track.v4.viewmodels.openboxdelivery.d) obj;
        synchronized (this) {
            this.F |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016b  */
    /* JADX WARN: Code duplicated, block: B:103:0x016e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0173  */
    /* JADX WARN: Code duplicated, block: B:108:0x0179  */
    /* JADX WARN: Code duplicated, block: B:110:0x017f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x0187  */
    /* JADX WARN: Code duplicated, block: B:116:0x0194  */
    /* JADX WARN: Code duplicated, block: B:119:0x019f  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[PHI: r2
  0x0071: PHI (r2v21 long) = (r2v0 long), (r2v53 long) binds: [B:20:0x004e, B:33:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124  */
    /* JADX WARN: Code duplicated, block: B:78:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x015e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0163  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.dls.span.e eVar;
        String str;
        int iQ;
        int i2;
        int i3;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.compose.superbutton.y yVar;
        int i4;
        in.swiggy.android.dls.span.e eVar3;
        in.swiggy.android.dls.cardcontainer.a aVar;
        int iQ2;
        int iQ3;
        int iQ4;
        androidx.databinding.q qVar;
        ThemeColorMode themeColorMode;
        ThemeColorMode themeColorMode2;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        int i5;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        boolean z;
        long j13;
        int i6;
        long j14;
        ObservableBoolean observableBoolean2;
        boolean z2;
        int i7;
        CardContainer cardContainer;
        Resources resources;
        int i8;
        long j15;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableBoolean observableBoolean3;
        boolean z3;
        long j16;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.openboxdelivery.d dVar = this.D;
        long j17 = 2047 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j17 != 0) {
            if ((j2 & 1540) != 0) {
                if (dVar != null) {
                    themeColorMode2 = dVar.f67596k;
                    observableField5 = dVar.v;
                } else {
                    themeColorMode2 = null;
                    observableField5 = null;
                }
                j3 = 1664;
                R(2, observableField5);
                yVar = observableField5 != null ? (in.swiggy.android.dls.compose.superbutton.y) observableField5.e() : null;
                j8 = j2 & 1537;
                if (j8 == 0) {
                    i4 = 0;
                } else {
                    if (dVar != null) {
                        observableBoolean3 = dVar.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(0, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    } else {
                        z3 = false;
                    }
                    if (j8 != 0) {
                        if (z3) {
                            j16 = 4096;
                        } else {
                            j16 = 2048;
                        }
                        j2 |= j16;
                    }
                    if (z3) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                }
                if ((j2 & 1538) == 0) {
                    eVar3 = null;
                } else {
                    if (dVar != null) {
                        observableField4 = dVar.o;
                    } else {
                        observableField4 = null;
                    }
                    R(1, observableField4);
                    if (observableField4 != null) {
                        eVar3 = (in.swiggy.android.dls.span.e) observableField4.e();
                    } else {
                        eVar3 = null;
                    }
                }
                if ((j2 & 1536) != 0 || dVar == null) {
                    j4 = 1600;
                    j5 = 1568;
                    j6 = 1552;
                    iQ = 0;
                    iQ2 = 0;
                    iQ3 = 0;
                    iQ4 = 0;
                    aVar = null;
                } else {
                    j4 = 1600;
                    aVar = dVar.u;
                    in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f67591f;
                    j5 = 1568;
                    Padding paddingC = dVar.f67589d.c();
                    iQ2 = com.google.android.play.core.appupdate.b.Q(paddingC != null ? paddingC.getRight() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f67591f;
                    Padding paddingC2 = dVar.f67589d.c();
                    iQ3 = com.google.android.play.core.appupdate.b.Q(paddingC2 != null ? paddingC2.getTop() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.f67591f;
                    j6 = 1552;
                    Padding paddingC3 = dVar.f67589d.c();
                    iQ4 = com.google.android.play.core.appupdate.b.Q(paddingC3 != null ? paddingC3.getLeft() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                    in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.f67591f;
                    Padding paddingC4 = dVar.f67589d.c();
                    iQ = com.google.android.play.core.appupdate.b.Q(paddingC4 != null ? paddingC4.getBottom() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a);
                }
                if ((j2 & 1544) == 0) {
                    eVar2 = null;
                } else {
                    if (dVar != null) {
                        observableField3 = dVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        eVar2 = (in.swiggy.android.dls.span.e) observableField3.e();
                    } else {
                        eVar2 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        qVar = dVar.f67598m;
                    } else {
                        qVar = null;
                    }
                    T(4, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.r;
                    } else {
                        observableField2 = null;
                    }
                    j9 = j2;
                    R(5, observableField2);
                    str = observableField2 != null ? (String) observableField2.e() : null;
                    j10 = j9 & j4;
                    if (j10 != 0) {
                        if (dVar != null) {
                            observableBoolean2 = dVar.n;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z2 = observableBoolean2.b;
                        } else {
                            z2 = false;
                        }
                        if (j10 != 0) {
                            if (z2) {
                                j15 = 81920;
                            } else {
                                j15 = 40960;
                            }
                            j9 |= j15;
                        }
                        if (z2) {
                            i7 = 0;
                        } else {
                            i7 = 8;
                        }
                        cardContainer = this.E;
                        if (z2) {
                            resources = cardContainer.getResources();
                            i8 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            resources = cardContainer.getResources();
                            i8 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                        }
                        dimension = resources.getDimension(i8);
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    j11 = j9;
                    j12 = j11 & j3;
                    if (j12 != 0) {
                        if (dVar != null) {
                            observableBoolean = dVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (j12 != 0) {
                            if (z) {
                                j14 = 262144;
                            } else {
                                j14 = 131072;
                            }
                            j13 = j11 | j14;
                        } else {
                            j13 = j11;
                        }
                        if (z) {
                            i6 = 0;
                        } else {
                            i6 = 8;
                        }
                        long j18 = j13;
                        i5 = i6;
                        j11 = j18;
                    } else {
                        i5 = 0;
                    }
                    if ((j11 & 1792) != 0) {
                        if (dVar != null) {
                            observableField = dVar.q;
                        } else {
                            observableField = null;
                        }
                        j7 = j11;
                        R(8, observableField);
                        eVar = observableField != null ? (in.swiggy.android.dls.span.e) observableField.e() : null;
                        themeColorMode = themeColorMode2;
                        i3 = i5;
                    } else {
                        j7 = j11;
                    }
                    themeColorMode = themeColorMode2;
                    i3 = i5;
                } else {
                    j9 = j2;
                }
                j10 = j9 & j4;
                if (j10 != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.n;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j10 != 0) {
                        if (z2) {
                            j15 = 81920;
                        } else {
                            j15 = 40960;
                        }
                        j9 |= j15;
                    }
                    if (z2) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    cardContainer = this.E;
                    if (z2) {
                        resources = cardContainer.getResources();
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        resources = cardContainer.getResources();
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                    }
                    dimension = resources.getDimension(i8);
                    i2 = i7;
                } else {
                    i2 = 0;
                }
                j11 = j9;
                j12 = j11 & j3;
                if (j12 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j12 != 0) {
                        if (z) {
                            j14 = 262144;
                        } else {
                            j14 = 131072;
                        }
                        j13 = j11 | j14;
                    } else {
                        j13 = j11;
                    }
                    if (z) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    long j19 = j13;
                    i5 = i6;
                    j11 = j19;
                } else {
                    i5 = 0;
                }
                if ((j11 & 1792) != 0) {
                    if (dVar != null) {
                        observableField = dVar.q;
                    } else {
                        observableField = null;
                    }
                    j7 = j11;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    themeColorMode = themeColorMode2;
                    i3 = i5;
                } else {
                    j7 = j11;
                }
                themeColorMode = themeColorMode2;
                i3 = i5;
            } else {
                j3 = 1664;
                themeColorMode2 = null;
            }
            j8 = j2 & 1537;
            if (j8 == 0) {
                i4 = 0;
            } else {
                if (dVar != null) {
                    observableBoolean3 = dVar.t;
                } else {
                    observableBoolean3 = null;
                }
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
                if (j8 != 0) {
                    if (z3) {
                        j16 = 4096;
                    } else {
                        j16 = 2048;
                    }
                    j2 |= j16;
                }
                if (z3) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
            }
            if ((j2 & 1538) == 0) {
                eVar3 = null;
            } else {
                if (dVar != null) {
                    observableField4 = dVar.o;
                } else {
                    observableField4 = null;
                }
                R(1, observableField4);
                if (observableField4 != null) {
                    eVar3 = (in.swiggy.android.dls.span.e) observableField4.e();
                } else {
                    eVar3 = null;
                }
            }
            if ((j2 & 1536) != 0) {
                j4 = 1600;
                j5 = 1568;
                j6 = 1552;
                iQ = 0;
                iQ2 = 0;
                iQ3 = 0;
                iQ4 = 0;
                aVar = null;
            } else {
                j4 = 1600;
                j5 = 1568;
                j6 = 1552;
                iQ = 0;
                iQ2 = 0;
                iQ3 = 0;
                iQ4 = 0;
                aVar = null;
            }
            if ((j2 & 1544) == 0) {
                eVar2 = null;
            } else {
                if (dVar != null) {
                    observableField3 = dVar.p;
                } else {
                    observableField3 = null;
                }
                R(3, observableField3);
                if (observableField3 != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) observableField3.e();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & j6) != 0) {
                if (dVar != null) {
                    qVar = dVar.f67598m;
                } else {
                    qVar = null;
                }
                T(4, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j5) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.r;
                } else {
                    observableField2 = null;
                }
                j9 = j2;
                R(5, observableField2);
                if (observableField2 != null) {
                }
                j10 = j9 & j4;
                if (j10 != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.n;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j10 != 0) {
                        if (z2) {
                            j15 = 81920;
                        } else {
                            j15 = 40960;
                        }
                        j9 |= j15;
                    }
                    if (z2) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    cardContainer = this.E;
                    if (z2) {
                        resources = cardContainer.getResources();
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        resources = cardContainer.getResources();
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                    }
                    dimension = resources.getDimension(i8);
                    i2 = i7;
                } else {
                    i2 = 0;
                }
                j11 = j9;
                j12 = j11 & j3;
                if (j12 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j12 != 0) {
                        if (z) {
                            j14 = 262144;
                        } else {
                            j14 = 131072;
                        }
                        j13 = j11 | j14;
                    } else {
                        j13 = j11;
                    }
                    if (z) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    long j110 = j13;
                    i5 = i6;
                    j11 = j110;
                } else {
                    i5 = 0;
                }
                if ((j11 & 1792) != 0) {
                    if (dVar != null) {
                        observableField = dVar.q;
                    } else {
                        observableField = null;
                    }
                    j7 = j11;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    themeColorMode = themeColorMode2;
                    i3 = i5;
                } else {
                    j7 = j11;
                }
                themeColorMode = themeColorMode2;
                i3 = i5;
            } else {
                j9 = j2;
            }
            j10 = j9 & j4;
            if (j10 != 0) {
                if (dVar != null) {
                    observableBoolean2 = dVar.n;
                } else {
                    observableBoolean2 = null;
                }
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j10 != 0) {
                    if (z2) {
                        j15 = 81920;
                    } else {
                        j15 = 40960;
                    }
                    j9 |= j15;
                }
                if (z2) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                cardContainer = this.E;
                if (z2) {
                    resources = cardContainer.getResources();
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                } else {
                    resources = cardContainer.getResources();
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                }
                dimension = resources.getDimension(i8);
                i2 = i7;
            } else {
                i2 = 0;
            }
            j11 = j9;
            j12 = j11 & j3;
            if (j12 != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.s;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j12 != 0) {
                    if (z) {
                        j14 = 262144;
                    } else {
                        j14 = 131072;
                    }
                    j13 = j11 | j14;
                } else {
                    j13 = j11;
                }
                if (z) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                long j111 = j13;
                i5 = i6;
                j11 = j111;
            } else {
                i5 = 0;
            }
            if ((j11 & 1792) != 0) {
                if (dVar != null) {
                    observableField = dVar.q;
                } else {
                    observableField = null;
                }
                j7 = j11;
                R(8, observableField);
                if (observableField != null) {
                }
                themeColorMode = themeColorMode2;
                i3 = i5;
            } else {
                j7 = j11;
            }
            themeColorMode = themeColorMode2;
            i3 = i5;
        } else {
            j3 = 1664;
            j4 = 1600;
            j5 = 1568;
            j6 = 1552;
            j7 = j2;
            dimension = 0.0f;
            eVar = null;
            str = null;
            iQ = 0;
            i2 = 0;
            i3 = 0;
            eVar2 = null;
            yVar = null;
            i4 = 0;
            eVar3 = null;
            aVar = null;
            iQ2 = 0;
            iQ3 = 0;
            iQ4 = 0;
            qVar = null;
            themeColorMode = null;
        }
        long j20 = j7 & FileUtils.ONE_KB;
        HashMap map = j20 != 0 ? (HashMap) in.swiggy.android.track.q.f66379i.getF87262a() : null;
        if ((j7 & 1536) != 0) {
            kotlin.jvm.internal.m.i0(this.E, iQ4);
            kotlin.jvm.internal.m.f0(this.E, iQ2);
            kotlin.jvm.internal.m.j0(this.E, iQ3);
            kotlin.jvm.internal.m.e0(this.E, iQ);
            this.E.setDataModel(aVar);
        }
        if ((j7 & j4) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.E, dimension);
            kotlin.jvm.internal.m.d(this.C, i2);
        }
        if ((j7 & 1540) != 0) {
            ComposeView composeView = this.w;
            composeView.getClass();
            composeView.setVisibility(yVar != null ? 0 : 8);
            if (yVar != null) {
                ThemeColorMode themeColorMode3 = themeColorMode == null ? ThemeColorMode.Light : themeColorMode;
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.track.v4.viewmodels.openboxdelivery.a(themeColorMode3, yVar, 0), true, 1508813301));
            }
        }
        if ((j7 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j7 & j5) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str);
        }
        if ((j7 & 1544) != 0) {
            in.swiggy.android.instamart_widgets.di.a.N(this.y, eVar2);
        }
        if ((j7 & 1537) != 0) {
            kotlin.jvm.internal.m.d(this.z, i4);
        }
        if ((j7 & 1792) != 0) {
            in.swiggy.android.instamart_widgets.di.a.N(this.A, eVar);
        }
        if ((j7 & 1538) != 0) {
            in.swiggy.android.instamart_widgets.di.a.N(this.B, eVar3);
        }
        if ((j7 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
        }
        if (j20 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, map, true, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = FileUtils.ONE_KB;
        }
        C();
    }
}

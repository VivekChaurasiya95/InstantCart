package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.n;
import androidx.databinding.q;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray M;
    public final DotIndicator A;
    public final FrameLayout B;
    public final AutoScrollRecyclerView C;
    public final ConstraintLayout D;
    public final IMProductRating E;
    public final ShimmerFrameLayout F;
    public final LinearLayout G;
    public final DlsTextView H;
    public final DlsTextView I;
    public in.swiggy.android.imOverlay.viewmodels.g J;
    public w0 K;
    public long L;
    public final DlsTextView w;
    public final DlsIcon x;
    public final SwiggyCommonRecyclerView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.container, 15);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.nested_scroll_view, 16);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.quick_overlay_container, 17);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.image_container, 18);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.overlay_image_container, 19);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.top_container, 20);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.top_barrier, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = z.x(gVar, view, 22, null, M);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        DlsIcon dlsIcon = (DlsIcon) objArrX[11];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[12];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        DotIndicator dotIndicator = (DotIndicator) objArrX[4];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[3];
        AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        IMProductRating iMProductRating = (IMProductRating) objArrX[8];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[13];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = swiggyCommonRecyclerView;
        this.z = appCompatImageView;
        this.A = dotIndicator;
        this.B = frameLayout2;
        this.C = autoScrollRecyclerView;
        this.D = constraintLayout;
        this.E = iMProductRating;
        this.F = shimmerFrameLayout;
        this.G = linearLayout;
        this.H = dlsTextView2;
        this.I = dlsTextView3;
        this.L = -1L;
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        appCompatImageView.setTag(null);
        dotIndicator.setTag(null);
        frameLayout2.setTag(null);
        autoScrollRecyclerView.setTag(null);
        Object obj = objArrX[14];
        if (obj != null) {
            View view2 = (View) obj;
            int i2 = in.swiggy.android.imOverlay.e.image_shimmer;
            if (com.facebook.appevents.c.u(view2, i2) != null) {
                i2 = in.swiggy.android.imOverlay.e.view1;
                if (com.facebook.appevents.c.u(view2, i2) != null) {
                    i2 = in.swiggy.android.imOverlay.e.view2;
                    if (com.facebook.appevents.c.u(view2, i2) != null) {
                        i2 = in.swiggy.android.imOverlay.e.view3;
                        if (com.facebook.appevents.c.u(view2, i2) != null) {
                            i2 = in.swiggy.android.imOverlay.e.view4;
                            if (com.facebook.appevents.c.u(view2, i2) != null) {
                            }
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i2)));
            throw null;
        }
        constraintLayout.setTag(null);
        iMProductRating.setTag(null);
        shimmerFrameLayout.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16384;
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
        this.J = (in.swiggy.android.imOverlay.viewmodels.g) obj;
        synchronized (this) {
            this.L |= 32768;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0162  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0171  */
    /* JADX WARN: Code duplicated, block: B:106:0x0174  */
    /* JADX WARN: Code duplicated, block: B:109:0x017c  */
    /* JADX WARN: Code duplicated, block: B:110:0x017f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0188  */
    /* JADX WARN: Code duplicated, block: B:116:0x018d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0197  */
    /* JADX WARN: Code duplicated, block: B:120:0x019a  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0201  */
    /* JADX WARN: Code duplicated, block: B:158:0x0206  */
    /* JADX WARN: Code duplicated, block: B:161:0x0210  */
    /* JADX WARN: Code duplicated, block: B:162:0x0217  */
    /* JADX WARN: Code duplicated, block: B:166:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0223  */
    /* JADX WARN: Code duplicated, block: B:169:0x0228  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:172:0x0232  */
    /* JADX WARN: Code duplicated, block: B:173:0x0235  */
    /* JADX WARN: Code duplicated, block: B:177:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0240  */
    /* JADX WARN: Code duplicated, block: B:179:0x0243  */
    /* JADX WARN: Code duplicated, block: B:182:0x0259  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:78:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x012d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0150  */
    /* JADX WARN: Code duplicated, block: B:98:0x015a A[ADDED_TO_REGION] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        q qVar;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar;
        w0 w0Var;
        a0 a0Var;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        HashMap mapB;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zBooleanValue;
        int i2;
        boolean z6;
        boolean z7;
        boolean z8;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar2;
        String str4;
        boolean z9;
        boolean z10;
        String str5;
        q qVar2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableField observableField4;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableInt observableInt;
        dagger.a aVar;
        j0 j0Var;
        n nVar;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.imOverlay.viewmodels.g gVar = this.J;
        if ((131071 & j2) != 0) {
            if ((j2 & 98305) == 0) {
                str2 = null;
            } else {
                ObservableField observableField5 = gVar != null ? gVar.L : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    str2 = (String) observableField5.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 98306) != 0) {
                j4 = 114688;
                ObservableBoolean observableBoolean7 = gVar != null ? gVar.O : null;
                R(1, observableBoolean7);
                if (observableBoolean7 != null) {
                    z5 = observableBoolean7.b;
                }
                if ((j2 & 98340) != 0) {
                    if (gVar != null) {
                        nVar = gVar.G;
                    } else {
                        nVar = null;
                    }
                    j5 = 106496;
                    R(2, nVar);
                } else {
                    j5 = 106496;
                }
                if ((j2 & 98304) != 0) {
                    if (gVar != null) {
                        aVar = gVar.t;
                        if (aVar != null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        zBooleanValue = ((Boolean) gVar.T.getF87262a()).booleanValue();
                        w0Var = this.K;
                        if (w0Var == null) {
                            j6 = 102400;
                            w0Var = new w0(21);
                            this.K = w0Var;
                        } else {
                            j6 = 102400;
                        }
                        w0Var.b = gVar;
                    } else {
                        j6 = 102400;
                        zBooleanValue = false;
                        aVar = null;
                        w0Var = null;
                    }
                    if (aVar != null) {
                        j0Var = (j0) aVar.get();
                    } else {
                        j0Var = null;
                    }
                    if (j0Var != null) {
                        mapB = j0Var.b();
                    } else {
                        mapB = null;
                    }
                } else {
                    j6 = 102400;
                    zBooleanValue = false;
                    mapB = null;
                    w0Var = null;
                }
                if ((j2 & 98312) == 0) {
                    i2 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = gVar.S;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j2 & 98320) != 0) {
                    if (gVar != null) {
                        observableBoolean6 = gVar.I;
                    } else {
                        observableBoolean6 = null;
                    }
                    j7 = 100352;
                    R(4, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z6 = observableBoolean6.b;
                    }
                    if ((98404 & j2) != 0) {
                        if (gVar != null) {
                            observableField4 = gVar.X;
                        } else {
                            observableField4 = null;
                        }
                        R(5, observableField4);
                        if (observableField4 != null) {
                            a0Var = (a0) observableField4.e();
                        } else {
                            a0Var = null;
                        }
                        if ((j2 & 98400) != 0) {
                            if (a0Var != null) {
                                observableBoolean5 = a0Var.f59511h;
                            } else {
                                observableBoolean5 = null;
                            }
                            j8 = 99328;
                            R(6, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z7 = observableBoolean5.b;
                            }
                            if ((j2 & 98336) != 0 || a0Var == null) {
                                fVar = null;
                            } else {
                                fVar = a0Var.f59516m;
                            }
                        } else {
                            j8 = 99328;
                        }
                        z7 = false;
                        if ((j2 & 98336) != 0) {
                            fVar = null;
                        } else {
                            fVar = null;
                        }
                    } else {
                        j8 = 99328;
                        z7 = false;
                        a0Var = null;
                        fVar = null;
                    }
                    if ((j2 & 98432) == 0) {
                        z4 = false;
                    } else {
                        if (gVar != null) {
                            observableBoolean4 = gVar.H;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(7, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z4 = observableBoolean4.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & 98560) != 0) {
                        if (gVar != null) {
                            observableBoolean3 = gVar.K;
                        } else {
                            observableBoolean3 = null;
                        }
                        j3 = j2;
                        R(8, observableBoolean3);
                        z8 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j3 & 98816) == 0) {
                            bVar2 = null;
                        } else {
                            if (gVar != null) {
                                observableField3 = gVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                            } else {
                                bVar2 = null;
                            }
                        }
                        if ((j3 & j8) != 0) {
                            if (gVar != null) {
                                observableField2 = gVar.N;
                            } else {
                                observableField2 = null;
                            }
                            z = z8;
                            R(10, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.e();
                            }
                            if ((j3 & j7) != 0) {
                                if (gVar != null) {
                                    observableBoolean2 = gVar.J;
                                } else {
                                    observableBoolean2 = null;
                                }
                                str = str4;
                                R(11, observableBoolean2);
                                z9 = observableBoolean2 != null ? observableBoolean2.b : false;
                                if ((j3 & j6) != 0) {
                                    if (gVar != null) {
                                        observableField = gVar.M;
                                    } else {
                                        observableField = null;
                                    }
                                    z10 = z9;
                                    R(12, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (gVar != null) {
                                            observableBoolean = gVar.Q;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        str3 = str5;
                                        R(13, observableBoolean);
                                        z2 = observableBoolean != null ? observableBoolean.b : false;
                                        if ((j3 & j4) != 0) {
                                            if (gVar != null) {
                                                qVar2 = gVar.P;
                                            } else {
                                                qVar2 = null;
                                            }
                                            T(14, qVar2);
                                            qVar = qVar2;
                                        } else {
                                            qVar = null;
                                        }
                                        bVar = bVar2;
                                        z3 = z10;
                                    } else {
                                        str3 = str5;
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    z10 = z9;
                                }
                                str5 = null;
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str = str4;
                            }
                            if ((j3 & j6) != 0) {
                                if (gVar != null) {
                                    observableField = gVar.M;
                                } else {
                                    observableField = null;
                                }
                                z10 = z9;
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                }
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                z10 = z9;
                            }
                            str5 = null;
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z = z8;
                        }
                        str4 = null;
                        if ((j3 & j7) != 0) {
                            if (gVar != null) {
                                observableBoolean2 = gVar.J;
                            } else {
                                observableBoolean2 = null;
                            }
                            str = str4;
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (gVar != null) {
                                    observableField = gVar.M;
                                } else {
                                    observableField = null;
                                }
                                z10 = z9;
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                }
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                z10 = z9;
                            }
                            str5 = null;
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str = str4;
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 98816) == 0) {
                        bVar2 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                        } else {
                            bVar2 = null;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.N;
                        } else {
                            observableField2 = null;
                        }
                        z = z8;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        }
                        if ((j3 & j7) != 0) {
                            if (gVar != null) {
                                observableBoolean2 = gVar.J;
                            } else {
                                observableBoolean2 = null;
                            }
                            str = str4;
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (gVar != null) {
                                    observableField = gVar.M;
                                } else {
                                    observableField = null;
                                }
                                z10 = z9;
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                }
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                z10 = z9;
                            }
                            str5 = null;
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str = str4;
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z = z8;
                    }
                    str4 = null;
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    j7 = 100352;
                }
                z6 = false;
                if ((98404 & j2) != 0) {
                    if (gVar != null) {
                        observableField4 = gVar.X;
                    } else {
                        observableField4 = null;
                    }
                    R(5, observableField4);
                    if (observableField4 != null) {
                        a0Var = (a0) observableField4.e();
                    } else {
                        a0Var = null;
                    }
                    if ((j2 & 98400) != 0) {
                        if (a0Var != null) {
                            observableBoolean5 = a0Var.f59511h;
                        } else {
                            observableBoolean5 = null;
                        }
                        j8 = 99328;
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z7 = observableBoolean5.b;
                        }
                        if ((j2 & 98336) != 0) {
                            fVar = null;
                        } else {
                            fVar = null;
                        }
                    } else {
                        j8 = 99328;
                    }
                    z7 = false;
                    if ((j2 & 98336) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                } else {
                    j8 = 99328;
                    z7 = false;
                    a0Var = null;
                    fVar = null;
                }
                if ((j2 & 98432) == 0) {
                    z4 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean4 = gVar.H;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(7, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z4 = observableBoolean4.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 98560) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.K;
                    } else {
                        observableBoolean3 = null;
                    }
                    j3 = j2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j3 & 98816) == 0) {
                        bVar2 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                        } else {
                            bVar2 = null;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.N;
                        } else {
                            observableField2 = null;
                        }
                        z = z8;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        }
                        if ((j3 & j7) != 0) {
                            if (gVar != null) {
                                observableBoolean2 = gVar.J;
                            } else {
                                observableBoolean2 = null;
                            }
                            str = str4;
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (gVar != null) {
                                    observableField = gVar.M;
                                } else {
                                    observableField = null;
                                }
                                z10 = z9;
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                }
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                z10 = z9;
                            }
                            str5 = null;
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str = str4;
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z = z8;
                    }
                    str4 = null;
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    j3 = j2;
                }
                if ((j3 & 98816) == 0) {
                    bVar2 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                    } else {
                        bVar2 = null;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.N;
                    } else {
                        observableField2 = null;
                    }
                    z = z8;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z = z8;
                }
                str4 = null;
                if ((j3 & j7) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.J;
                    } else {
                        observableBoolean2 = null;
                    }
                    str = str4;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str = str4;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableField = gVar.M;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z10 = z9;
                }
                str5 = null;
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                j4 = 114688;
            }
            z5 = false;
            if ((j2 & 98340) != 0) {
                if (gVar != null) {
                    nVar = gVar.G;
                } else {
                    nVar = null;
                }
                j5 = 106496;
                R(2, nVar);
            } else {
                j5 = 106496;
            }
            if ((j2 & 98304) != 0) {
                if (gVar != null) {
                    aVar = gVar.t;
                    if (aVar != null) {
                        Intrinsics.l("searchViewProvider");
                        throw null;
                    }
                    zBooleanValue = ((Boolean) gVar.T.getF87262a()).booleanValue();
                    w0Var = this.K;
                    if (w0Var == null) {
                        j6 = 102400;
                        w0Var = new w0(21);
                        this.K = w0Var;
                    } else {
                        j6 = 102400;
                    }
                    w0Var.b = gVar;
                } else {
                    j6 = 102400;
                    zBooleanValue = false;
                    aVar = null;
                    w0Var = null;
                }
                if (aVar != null) {
                    j0Var = (j0) aVar.get();
                } else {
                    j0Var = null;
                }
                if (j0Var != null) {
                    mapB = j0Var.b();
                } else {
                    mapB = null;
                }
            } else {
                j6 = 102400;
                zBooleanValue = false;
                mapB = null;
                w0Var = null;
            }
            if ((j2 & 98312) == 0) {
                i2 = 0;
            } else {
                if (gVar != null) {
                    observableInt = gVar.S;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 98320) != 0) {
                if (gVar != null) {
                    observableBoolean6 = gVar.I;
                } else {
                    observableBoolean6 = null;
                }
                j7 = 100352;
                R(4, observableBoolean6);
                if (observableBoolean6 != null) {
                    z6 = observableBoolean6.b;
                }
                if ((98404 & j2) != 0) {
                    if (gVar != null) {
                        observableField4 = gVar.X;
                    } else {
                        observableField4 = null;
                    }
                    R(5, observableField4);
                    if (observableField4 != null) {
                        a0Var = (a0) observableField4.e();
                    } else {
                        a0Var = null;
                    }
                    if ((j2 & 98400) != 0) {
                        if (a0Var != null) {
                            observableBoolean5 = a0Var.f59511h;
                        } else {
                            observableBoolean5 = null;
                        }
                        j8 = 99328;
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z7 = observableBoolean5.b;
                        }
                        if ((j2 & 98336) != 0) {
                            fVar = null;
                        } else {
                            fVar = null;
                        }
                    } else {
                        j8 = 99328;
                    }
                    z7 = false;
                    if ((j2 & 98336) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                } else {
                    j8 = 99328;
                    z7 = false;
                    a0Var = null;
                    fVar = null;
                }
                if ((j2 & 98432) == 0) {
                    z4 = false;
                } else {
                    if (gVar != null) {
                        observableBoolean4 = gVar.H;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(7, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z4 = observableBoolean4.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 98560) != 0) {
                    if (gVar != null) {
                        observableBoolean3 = gVar.K;
                    } else {
                        observableBoolean3 = null;
                    }
                    j3 = j2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j3 & 98816) == 0) {
                        bVar2 = null;
                    } else {
                        if (gVar != null) {
                            observableField3 = gVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                        } else {
                            bVar2 = null;
                        }
                    }
                    if ((j3 & j8) != 0) {
                        if (gVar != null) {
                            observableField2 = gVar.N;
                        } else {
                            observableField2 = null;
                        }
                        z = z8;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        }
                        if ((j3 & j7) != 0) {
                            if (gVar != null) {
                                observableBoolean2 = gVar.J;
                            } else {
                                observableBoolean2 = null;
                            }
                            str = str4;
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (gVar != null) {
                                    observableField = gVar.M;
                                } else {
                                    observableField = null;
                                }
                                z10 = z9;
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                }
                                if ((j3 & j5) != 0) {
                                    if (gVar != null) {
                                        observableBoolean = gVar.Q;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str3 = str5;
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (gVar != null) {
                                            qVar2 = gVar.P;
                                        } else {
                                            qVar2 = null;
                                        }
                                        T(14, qVar2);
                                        qVar = qVar2;
                                    } else {
                                        qVar = null;
                                    }
                                    bVar = bVar2;
                                    z3 = z10;
                                } else {
                                    str3 = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                z10 = z9;
                            }
                            str5 = null;
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str = str4;
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z = z8;
                    }
                    str4 = null;
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    j3 = j2;
                }
                if ((j3 & 98816) == 0) {
                    bVar2 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                    } else {
                        bVar2 = null;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.N;
                    } else {
                        observableField2 = null;
                    }
                    z = z8;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z = z8;
                }
                str4 = null;
                if ((j3 & j7) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.J;
                    } else {
                        observableBoolean2 = null;
                    }
                    str = str4;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str = str4;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableField = gVar.M;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z10 = z9;
                }
                str5 = null;
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                j7 = 100352;
            }
            z6 = false;
            if ((98404 & j2) != 0) {
                if (gVar != null) {
                    observableField4 = gVar.X;
                } else {
                    observableField4 = null;
                }
                R(5, observableField4);
                if (observableField4 != null) {
                    a0Var = (a0) observableField4.e();
                } else {
                    a0Var = null;
                }
                if ((j2 & 98400) != 0) {
                    if (a0Var != null) {
                        observableBoolean5 = a0Var.f59511h;
                    } else {
                        observableBoolean5 = null;
                    }
                    j8 = 99328;
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z7 = observableBoolean5.b;
                    }
                    if ((j2 & 98336) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                } else {
                    j8 = 99328;
                }
                z7 = false;
                if ((j2 & 98336) != 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
            } else {
                j8 = 99328;
                z7 = false;
                a0Var = null;
                fVar = null;
            }
            if ((j2 & 98432) == 0) {
                z4 = false;
            } else {
                if (gVar != null) {
                    observableBoolean4 = gVar.H;
                } else {
                    observableBoolean4 = null;
                }
                R(7, observableBoolean4);
                if (observableBoolean4 != null) {
                    z4 = observableBoolean4.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 98560) != 0) {
                if (gVar != null) {
                    observableBoolean3 = gVar.K;
                } else {
                    observableBoolean3 = null;
                }
                j3 = j2;
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j3 & 98816) == 0) {
                    bVar2 = null;
                } else {
                    if (gVar != null) {
                        observableField3 = gVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                    } else {
                        bVar2 = null;
                    }
                }
                if ((j3 & j8) != 0) {
                    if (gVar != null) {
                        observableField2 = gVar.N;
                    } else {
                        observableField2 = null;
                    }
                    z = z8;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j3 & j7) != 0) {
                        if (gVar != null) {
                            observableBoolean2 = gVar.J;
                        } else {
                            observableBoolean2 = null;
                        }
                        str = str4;
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (gVar != null) {
                                observableField = gVar.M;
                            } else {
                                observableField = null;
                            }
                            z10 = z9;
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            }
                            if ((j3 & j5) != 0) {
                                if (gVar != null) {
                                    observableBoolean = gVar.Q;
                                } else {
                                    observableBoolean = null;
                                }
                                str3 = str5;
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (gVar != null) {
                                        qVar2 = gVar.P;
                                    } else {
                                        qVar2 = null;
                                    }
                                    T(14, qVar2);
                                    qVar = qVar2;
                                } else {
                                    qVar = null;
                                }
                                bVar = bVar2;
                                z3 = z10;
                            } else {
                                str3 = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            z10 = z9;
                        }
                        str5 = null;
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str = str4;
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z = z8;
                }
                str4 = null;
                if ((j3 & j7) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.J;
                    } else {
                        observableBoolean2 = null;
                    }
                    str = str4;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str = str4;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableField = gVar.M;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z10 = z9;
                }
                str5 = null;
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                j3 = j2;
            }
            if ((j3 & 98816) == 0) {
                bVar2 = null;
            } else {
                if (gVar != null) {
                    observableField3 = gVar.R;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    bVar2 = (in.swiggy.dls.im.componentkit.items.productRating.b) observableField3.e();
                } else {
                    bVar2 = null;
                }
            }
            if ((j3 & j8) != 0) {
                if (gVar != null) {
                    observableField2 = gVar.N;
                } else {
                    observableField2 = null;
                }
                z = z8;
                R(10, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                }
                if ((j3 & j7) != 0) {
                    if (gVar != null) {
                        observableBoolean2 = gVar.J;
                    } else {
                        observableBoolean2 = null;
                    }
                    str = str4;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (gVar != null) {
                            observableField = gVar.M;
                        } else {
                            observableField = null;
                        }
                        z10 = z9;
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                        if ((j3 & j5) != 0) {
                            if (gVar != null) {
                                observableBoolean = gVar.Q;
                            } else {
                                observableBoolean = null;
                            }
                            str3 = str5;
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (gVar != null) {
                                    qVar2 = gVar.P;
                                } else {
                                    qVar2 = null;
                                }
                                T(14, qVar2);
                                qVar = qVar2;
                            } else {
                                qVar = null;
                            }
                            bVar = bVar2;
                            z3 = z10;
                        } else {
                            str3 = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        z10 = z9;
                    }
                    str5 = null;
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str = str4;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableField = gVar.M;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z10 = z9;
                }
                str5 = null;
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                z = z8;
            }
            str4 = null;
            if ((j3 & j7) != 0) {
                if (gVar != null) {
                    observableBoolean2 = gVar.J;
                } else {
                    observableBoolean2 = null;
                }
                str = str4;
                R(11, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        observableField = gVar.M;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                    if ((j3 & j5) != 0) {
                        if (gVar != null) {
                            observableBoolean = gVar.Q;
                        } else {
                            observableBoolean = null;
                        }
                        str3 = str5;
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (gVar != null) {
                                qVar2 = gVar.P;
                            } else {
                                qVar2 = null;
                            }
                            T(14, qVar2);
                            qVar = qVar2;
                        } else {
                            qVar = null;
                        }
                        bVar = bVar2;
                        z3 = z10;
                    } else {
                        str3 = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    z10 = z9;
                }
                str5 = null;
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                str = str4;
            }
            if ((j3 & j6) != 0) {
                if (gVar != null) {
                    observableField = gVar.M;
                } else {
                    observableField = null;
                }
                z10 = z9;
                R(12, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                }
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.Q;
                    } else {
                        observableBoolean = null;
                    }
                    str3 = str5;
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (gVar != null) {
                            qVar2 = gVar.P;
                        } else {
                            qVar2 = null;
                        }
                        T(14, qVar2);
                        qVar = qVar2;
                    } else {
                        qVar = null;
                    }
                    bVar = bVar2;
                    z3 = z10;
                } else {
                    str3 = str5;
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                z10 = z9;
            }
            str5 = null;
            if ((j3 & j5) != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.Q;
                } else {
                    observableBoolean = null;
                }
                str3 = str5;
                R(13, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j3 & j4) != 0) {
                    if (gVar != null) {
                        qVar2 = gVar.P;
                    } else {
                        qVar2 = null;
                    }
                    T(14, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                bVar = bVar2;
                z3 = z10;
            } else {
                str3 = str5;
            }
            if ((j3 & j4) != 0) {
                if (gVar != null) {
                    qVar2 = gVar.P;
                } else {
                    qVar2 = null;
                }
                T(14, qVar2);
                qVar = qVar2;
            } else {
                qVar = null;
            }
            bVar = bVar2;
            z3 = z10;
        } else {
            j3 = j2;
            j4 = 114688;
            j5 = 106496;
            j6 = 102400;
            j7 = 100352;
            j8 = 99328;
            str = null;
            qVar = null;
            bVar = null;
            w0Var = null;
            a0Var = null;
            fVar = null;
            mapB = null;
            str2 = null;
            str3 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            zBooleanValue = false;
            i2 = 0;
            z6 = false;
            z7 = false;
        }
        if ((j3 & j8) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j3 & 98306) != 0) {
            com.facebook.appevents.c.z0(this.w, z5);
        }
        if ((j3 & 98304) != 0) {
            com.facebook.appevents.c.o0(this.x, w0Var);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, mapB, true, false, null, null, 0, 0, null, false, null);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.F, zBooleanValue);
        }
        if ((j3 & j5) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j3 & 65536) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, true);
        }
        if ((j3 & 98560) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j3 & 98336) != 0) {
            this.A.setDataModel(fVar);
        }
        if ((j3 & 98400) != 0) {
            com.facebook.appevents.c.z0(this.B, z7);
        }
        if ((j3 & 98340) != 0) {
            w.w(this.C, a0Var, this.A);
        }
        if ((j3 & 98320) != 0) {
            com.facebook.appevents.c.z0(this.D, z6);
        }
        if ((j3 & 98312) != 0) {
            m.d(this.E, i2);
        }
        if ((j3 & 98816) != 0) {
            this.E.setDataModel(bVar);
        }
        if ((j3 & j7) != 0) {
            IMProductRating iMProductRating = this.E;
            iMProductRating.getClass();
            ViewGroup.LayoutParams layoutParams = iMProductRating.getLayoutParams();
            layoutParams.getClass();
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            if (z3) {
                eVar.t = -1;
                eVar.v = 0;
            } else {
                eVar.t = 0;
                eVar.v = -1;
            }
            iMProductRating.setLayoutParams(eVar);
            com.facebook.appevents.c.z0(this.G, z3);
        }
        if ((j3 & 98432) != 0) {
            com.facebook.appevents.c.z0(this.F, z4);
        }
        if ((j3 & 98305) != 0) {
            com.bumptech.glide.d.y0(this.H, str2);
        }
        if ((j3 & j6) != 0) {
            com.bumptech.glide.d.y0(this.I, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 65536L;
        }
        C();
    }
}

package in.swiggy.android.track.databinding;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.track.views.BottomAlignedOverflowConstraintLayout;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import kotlin.ranges.r;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.d0 A;
    public long B;
    public final OrderTrackingStatusCardView w;
    public final DLSLottieAnimationView x;
    public final AppCompatImageView y;
    public final BottomAlignedOverflowConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.left_bottom_arc, 4);
        sparseIntArray.put(in.swiggy.android.track.j.right_bottom_arc, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, C);
        OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        BottomAlignedOverflowConstraintLayout bottomAlignedOverflowConstraintLayout = (BottomAlignedOverflowConstraintLayout) objArrX[0];
        this.w = orderTrackingStatusCardView;
        this.x = dLSLottieAnimationView;
        this.y = appCompatImageView;
        this.z = bottomAlignedOverflowConstraintLayout;
        this.B = -1L;
        orderTrackingStatusCardView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        appCompatImageView.setTag(null);
        bottomAlignedOverflowConstraintLayout.setTag(null);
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16384;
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
        this.A = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj;
        synchronized (this) {
            this.B |= 32768;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0186  */
    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x018e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:107:0x019a  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01df  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:138:0x0204  */
    /* JADX WARN: Code duplicated, block: B:139:0x0207  */
    /* JADX WARN: Code duplicated, block: B:142:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0210  */
    /* JADX WARN: Code duplicated, block: B:145:0x0217  */
    /* JADX WARN: Code duplicated, block: B:148:0x021e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0223  */
    /* JADX WARN: Code duplicated, block: B:152:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x022d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0230  */
    /* JADX WARN: Code duplicated, block: B:157:0x0238  */
    /* JADX WARN: Code duplicated, block: B:158:0x0259  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131  */
    /* JADX WARN: Code duplicated, block: B:80:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0140  */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0166  */
    /* JADX WARN: Code duplicated, block: B:91:0x0168  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0178  */
    /* JADX WARN: Code duplicated, block: B:97:0x017d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        String str;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar;
        in.swiggy.android.track.v4.viewmodels.widgetvm.z zVar;
        in.swiggy.android.menu.adapter.g gVar;
        com.airbnb.lottie.f fVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g gVar2;
        boolean z3;
        Drawable drawable;
        String str2;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        int i11;
        in.swiggy.android.menu.adapter.g gVar3;
        boolean z7;
        float f4;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g gVar4;
        long j7;
        boolean z8;
        boolean zG;
        boolean zG2;
        boolean z9;
        String str3;
        long j8;
        String str4;
        long j9;
        boolean z10;
        long j10;
        long j11;
        Drawable drawableQ;
        long j12;
        int i12;
        int i13;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableInt observableInt2;
        ObservableField observableField;
        Boolean bool;
        boolean zG3;
        long j13;
        BottomAlignedOverflowConstraintLayout bottomAlignedOverflowConstraintLayout;
        Context context;
        int i14;
        long j14;
        ObservableBoolean observableBoolean;
        boolean z11;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField3;
        ObservableField observableField4;
        Boolean bool2;
        Boolean bool3;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var = this.A;
        long j15 = 131071 & j2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j15 != 0) {
            if ((j2 & 98304) == 0 || d0Var == null) {
                j5 = 100352;
                j6 = 99328;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                i11 = 0;
                gVar3 = null;
                zVar = null;
                fVar = null;
            } else {
                i9 = d0Var.z;
                gVar3 = d0Var.w;
                j5 = 100352;
                zVar = d0Var.C;
                i10 = d0Var.y;
                j6 = 99328;
                fVar = d0Var.U;
                i11 = d0Var.x;
                i8 = d0Var.A;
            }
            if ((j2 & 98305) == j3) {
                z7 = false;
            } else {
                ObservableBoolean observableBoolean4 = d0Var != null ? d0Var.N : null;
                R(0, observableBoolean4);
                if (observableBoolean4 != null) {
                    z7 = observableBoolean4.b;
                } else {
                    z7 = false;
                }
            }
            if ((j2 & 98306) == j3) {
                f4 = 0.0f;
            } else {
                ObservableFloat observableFloat2 = d0Var != null ? d0Var.K : null;
                R(1, observableFloat2);
                if (observableFloat2 != null) {
                    f4 = observableFloat2.b;
                } else {
                    f4 = 0.0f;
                }
            }
            if ((j2 & 98308) == j3) {
                bVar2 = null;
            } else {
                MutableLiveData mutableLiveData = d0Var != null ? d0Var.D : null;
                O(2, mutableLiveData);
                if (mutableLiveData != null) {
                    bVar2 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.b) mutableLiveData.getValue();
                } else {
                    bVar2 = null;
                }
            }
            if ((j2 & 98312) == j3) {
                gVar4 = null;
            } else {
                MutableLiveData mutableLiveData2 = d0Var != null ? d0Var.W : null;
                O(3, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    gVar4 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g) mutableLiveData2.getValue();
                } else {
                    gVar4 = null;
                }
            }
            if ((j2 & 98320) != j3) {
                ObservableField observableField5 = d0Var != null ? d0Var.R : null;
                j7 = j2;
                R(4, observableField5);
                str2 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j7 & 106656) != j3) {
                    if (d0Var != null) {
                        observableField3 = d0Var.t;
                        observableField4 = d0Var.s;
                        observableBoolean3 = d0Var.u;
                    } else {
                        observableBoolean3 = null;
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(5, observableField3);
                    R(7, observableField4);
                    R(13, observableBoolean3);
                    if (observableField3 != null) {
                        bool2 = (Boolean) observableField3.e();
                    } else {
                        bool2 = null;
                    }
                    if (observableField4 != null) {
                        bool3 = (Boolean) observableField4.e();
                    } else {
                        bool3 = null;
                    }
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    zG = androidx.databinding.z.G(bool2);
                    zG2 = androidx.databinding.z.G(bool3);
                } else {
                    str2 = str2;
                    z8 = false;
                    zG = false;
                    zG2 = false;
                }
                if ((j7 & 114752) != j3) {
                    if (d0Var != null) {
                        observableBoolean2 = d0Var.T;
                        observableField2 = d0Var.S;
                    } else {
                        observableField2 = null;
                        observableBoolean2 = null;
                    }
                    z9 = zG;
                    R(6, observableBoolean2);
                    R(14, observableField2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                } else {
                    z8 = z8;
                    z9 = zG;
                    str3 = null;
                    z6 = false;
                }
                j8 = j7 & 98560;
                str4 = str3;
                if (j8 != j3) {
                    if (d0Var != null) {
                        observableBoolean = d0Var.v;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z11 = observableBoolean.b;
                    } else {
                        z11 = false;
                    }
                    if (j8 != j3) {
                        if (z11) {
                            j7 |= 262144;
                        } else {
                            j7 |= 131072;
                        }
                    }
                    z10 = z11;
                    j9 = j7;
                } else {
                    j9 = j7;
                    z10 = false;
                }
                j10 = j9 & 98816;
                j11 = j9;
                if (j10 != j3) {
                    if (d0Var != null) {
                        observableField = d0Var.Z;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        bool = (Boolean) observableField.e();
                    } else {
                        bool = null;
                    }
                    zG3 = androidx.databinding.z.G(bool);
                    if (j10 != j3) {
                        if (zG3) {
                            j14 = FileUtils.ONE_MB;
                        } else {
                            j14 = 524288;
                        }
                        j13 = j11 | j14;
                    } else {
                        j13 = j11;
                    }
                    bottomAlignedOverflowConstraintLayout = this.z;
                    if (zG3) {
                        context = bottomAlignedOverflowConstraintLayout.getContext();
                        i14 = in.swiggy.android.track.i.bg_track_v4_status_card_gradient;
                    } else {
                        context = bottomAlignedOverflowConstraintLayout.getContext();
                        i14 = in.swiggy.android.track.i.bg_track_v4_status_card_transparent;
                    }
                    long j16 = j13;
                    drawableQ = com.bumptech.glide.e.q(context, i14);
                    j9 = j16;
                } else {
                    drawableQ = null;
                }
                j12 = j9;
                if ((j9 & j6) == j3) {
                    i12 = 0;
                } else {
                    if (d0Var != null) {
                        observableInt2 = d0Var.M;
                    } else {
                        observableInt2 = null;
                    }
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    } else {
                        i12 = 0;
                    }
                }
                if ((j12 & j5) != j3) {
                    if (d0Var != null) {
                        observableFloat = d0Var.J;
                    } else {
                        observableFloat = null;
                    }
                    i13 = i12;
                    R(11, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                } else {
                    i13 = i12;
                }
                if ((j12 & 102400) == j3) {
                    i2 = i11;
                    f3 = f5;
                    drawable = drawableQ;
                    str = str4;
                    z3 = z7;
                    gVar2 = gVar4;
                    f2 = f4;
                    i5 = i10;
                    z2 = zG2;
                    gVar = gVar3;
                    i3 = i13;
                    j4 = j12;
                    i6 = i9;
                    z = z9;
                    z5 = z8;
                    z4 = z10;
                    bVar = bVar2;
                    i4 = i8;
                    i7 = 0;
                } else {
                    if (d0Var != null) {
                        observableInt = d0Var.L;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        f3 = f5;
                        drawable = drawableQ;
                        z3 = z7;
                        gVar2 = gVar4;
                        f2 = f4;
                        i5 = i10;
                        z2 = zG2;
                        gVar = gVar3;
                        i3 = i13;
                        j4 = j12;
                        i6 = i9;
                        z = z9;
                        z5 = z8;
                        z4 = z10;
                        bVar = bVar2;
                        i4 = i8;
                        i7 = observableInt.b;
                        str = str4;
                    } else {
                        i2 = i11;
                        f3 = f5;
                        drawable = drawableQ;
                        str = str4;
                        z3 = z7;
                        gVar2 = gVar4;
                        f2 = f4;
                        i5 = i10;
                        z2 = zG2;
                        gVar = gVar3;
                        i3 = i13;
                        j4 = j12;
                        i6 = i9;
                        z = z9;
                        z5 = z8;
                        z4 = z10;
                        bVar = bVar2;
                        i4 = i8;
                        i7 = 0;
                    }
                }
            } else {
                j7 = j2;
            }
            if ((j7 & 106656) != j3) {
                if (d0Var != null) {
                    observableField3 = d0Var.t;
                    observableField4 = d0Var.s;
                    observableBoolean3 = d0Var.u;
                } else {
                    observableBoolean3 = null;
                    observableField3 = null;
                    observableField4 = null;
                }
                R(5, observableField3);
                R(7, observableField4);
                R(13, observableBoolean3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.e();
                } else {
                    bool2 = null;
                }
                if (observableField4 != null) {
                    bool3 = (Boolean) observableField4.e();
                } else {
                    bool3 = null;
                }
                if (observableBoolean3 != null) {
                    z8 = observableBoolean3.b;
                } else {
                    z8 = false;
                }
                zG = androidx.databinding.z.G(bool2);
                zG2 = androidx.databinding.z.G(bool3);
            } else {
                str2 = str2;
                z8 = false;
                zG = false;
                zG2 = false;
            }
            if ((j7 & 114752) != j3) {
                if (d0Var != null) {
                    observableBoolean2 = d0Var.T;
                    observableField2 = d0Var.S;
                } else {
                    observableField2 = null;
                    observableBoolean2 = null;
                }
                z9 = zG;
                R(6, observableBoolean2);
                R(14, observableField2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = false;
                }
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            } else {
                z8 = z8;
                z9 = zG;
                str3 = null;
                z6 = false;
            }
            j8 = j7 & 98560;
            str4 = str3;
            if (j8 != j3) {
                if (d0Var != null) {
                    observableBoolean = d0Var.v;
                } else {
                    observableBoolean = null;
                }
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z11 = observableBoolean.b;
                } else {
                    z11 = false;
                }
                if (j8 != j3) {
                    if (z11) {
                        j7 |= 262144;
                    } else {
                        j7 |= 131072;
                    }
                }
                z10 = z11;
                j9 = j7;
            } else {
                j9 = j7;
                z10 = false;
            }
            j10 = j9 & 98816;
            j11 = j9;
            if (j10 != j3) {
                if (d0Var != null) {
                    observableField = d0Var.Z;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.e();
                } else {
                    bool = null;
                }
                zG3 = androidx.databinding.z.G(bool);
                if (j10 != j3) {
                    if (zG3) {
                        j14 = FileUtils.ONE_MB;
                    } else {
                        j14 = 524288;
                    }
                    j13 = j11 | j14;
                } else {
                    j13 = j11;
                }
                bottomAlignedOverflowConstraintLayout = this.z;
                if (zG3) {
                    context = bottomAlignedOverflowConstraintLayout.getContext();
                    i14 = in.swiggy.android.track.i.bg_track_v4_status_card_gradient;
                } else {
                    context = bottomAlignedOverflowConstraintLayout.getContext();
                    i14 = in.swiggy.android.track.i.bg_track_v4_status_card_transparent;
                }
                long j17 = j13;
                drawableQ = com.bumptech.glide.e.q(context, i14);
                j9 = j17;
            } else {
                drawableQ = null;
            }
            j12 = j9;
            if ((j9 & j6) == j3) {
                i12 = 0;
            } else {
                if (d0Var != null) {
                    observableInt2 = d0Var.M;
                } else {
                    observableInt2 = null;
                }
                R(10, observableInt2);
                if (observableInt2 != null) {
                    i12 = observableInt2.b;
                } else {
                    i12 = 0;
                }
            }
            if ((j12 & j5) != j3) {
                if (d0Var != null) {
                    observableFloat = d0Var.J;
                } else {
                    observableFloat = null;
                }
                i13 = i12;
                R(11, observableFloat);
                if (observableFloat != null) {
                    f5 = observableFloat.b;
                }
            } else {
                i13 = i12;
            }
            if ((j12 & 102400) == j3) {
                i2 = i11;
                f3 = f5;
                drawable = drawableQ;
                str = str4;
                z3 = z7;
                gVar2 = gVar4;
                f2 = f4;
                i5 = i10;
                z2 = zG2;
                gVar = gVar3;
                i3 = i13;
                j4 = j12;
                i6 = i9;
                z = z9;
                z5 = z8;
                z4 = z10;
                bVar = bVar2;
                i4 = i8;
                i7 = 0;
            } else {
                if (d0Var != null) {
                    observableInt = d0Var.L;
                } else {
                    observableInt = null;
                }
                R(12, observableInt);
                if (observableInt != null) {
                    i2 = i11;
                    f3 = f5;
                    drawable = drawableQ;
                    z3 = z7;
                    gVar2 = gVar4;
                    f2 = f4;
                    i5 = i10;
                    z2 = zG2;
                    gVar = gVar3;
                    i3 = i13;
                    j4 = j12;
                    i6 = i9;
                    z = z9;
                    z5 = z8;
                    z4 = z10;
                    bVar = bVar2;
                    i4 = i8;
                    i7 = observableInt.b;
                    str = str4;
                } else {
                    i2 = i11;
                    f3 = f5;
                    drawable = drawableQ;
                    str = str4;
                    z3 = z7;
                    gVar2 = gVar4;
                    f2 = f4;
                    i5 = i10;
                    z2 = zG2;
                    gVar = gVar3;
                    i3 = i13;
                    j4 = j12;
                    i6 = i9;
                    z = z9;
                    z5 = z8;
                    z4 = z10;
                    bVar = bVar2;
                    i4 = i8;
                    i7 = 0;
                }
            }
        } else {
            j4 = j2;
            j3 = 0;
            j5 = 100352;
            j6 = 99328;
            f2 = 0.0f;
            f3 = 0.0f;
            str = null;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            z2 = false;
            i5 = 0;
            i6 = 0;
            bVar = null;
            zVar = null;
            gVar = null;
            fVar = null;
            gVar2 = null;
            z3 = false;
            drawable = null;
            str2 = null;
            i7 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        int i15 = ((j4 & 262144) == j3 || d0Var == null) ? 0 : d0Var.B;
        long j18 = j4 & 98560;
        if (j18 == j3 || !z4) {
            i15 = 0;
        }
        if ((j4 & 98304) != j3) {
            kotlin.jvm.internal.m.i0(this.w, i2);
            kotlin.jvm.internal.m.j0(this.w, i6);
            kotlin.jvm.internal.m.f0(this.w, i5);
            kotlin.jvm.internal.m.e0(this.w, i4);
            DLSLottieAnimationView dLSLottieAnimationView = this.x;
            dLSLottieAnimationView.getClass();
            if (fVar != null) {
                dLSLottieAnimationView.setFailureListener(fVar);
            }
            in.swiggy.android.commonsui.bindingadapters.u.u(this.x, gVar);
            BottomAlignedOverflowConstraintLayout bottomAlignedOverflowConstraintLayout2 = this.z;
            bottomAlignedOverflowConstraintLayout2.getClass();
            bottomAlignedOverflowConstraintLayout2.addOnLayoutChangeListener(new in.swiggy.android.discovery.fragment.j(2, zVar, bottomAlignedOverflowConstraintLayout2));
        }
        if ((j4 & 98308) != j3) {
            this.w.setDataModel(bVar);
        }
        if ((j4 & 98312) != j3) {
            this.w.z(gVar2);
        }
        if ((j4 & 106656) != j3) {
            final OrderTrackingStatusCardView orderTrackingStatusCardView = this.w;
            orderTrackingStatusCardView.getClass();
            if (z5 && orderTrackingStatusCardView.isMinimized != z2) {
                orderTrackingStatusCardView.setMinimized$dls_component_kit(z2);
                if (z2) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.setDuration(z ? 225L : j3);
                    final int i16 = 0;
                    valueAnimatorOfFloat.addListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.i(orderTrackingStatusCardView, z, 0));
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.e
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i17 = i16;
                            OrderTrackingStatusCardView orderTrackingStatusCardView2 = orderTrackingStatusCardView;
                            switch (i17) {
                                case 0:
                                    valueAnimator.getClass();
                                    float fC = r.c(Math.abs(valueAnimator.getAnimatedFraction() - 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setAlpha(fC);
                                    break;
                                default:
                                    valueAnimator.getClass();
                                    float animatedFraction = valueAnimator.getAnimatedFraction();
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80777c.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().I.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().r.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setAlpha(animatedFraction);
                                    break;
                            }
                        }
                    });
                    valueAnimatorOfFloat.addListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.h(orderTrackingStatusCardView, 0));
                    valueAnimatorOfFloat.start();
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    valueAnimatorOfFloat2.setStartDelay(z ? 200L : j3);
                    valueAnimatorOfFloat2.setDuration(j3);
                    valueAnimatorOfFloat2.addListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.i(orderTrackingStatusCardView, z, 1));
                    valueAnimatorOfFloat2.start();
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    valueAnimatorOfFloat3.setStartDelay(z ? 500L : 0L);
                    valueAnimatorOfFloat3.setDuration(0L);
                    valueAnimatorOfFloat3.addListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.i(orderTrackingStatusCardView, z, 2));
                    valueAnimatorOfFloat3.start();
                    if (!z) {
                        ((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79271k).setVisibility(0);
                        ((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79271k).setAlpha(1.0f);
                        ((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79269i).setVisibility(0);
                        ((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79269i).setAlpha(1.0f);
                        if (orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.getComposition() != null) {
                            orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.setAlpha(1.0f);
                            orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.setVisibility(0);
                        }
                    }
                } else {
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    valueAnimatorOfFloat4.setStartDelay(z ? 400L : 0L);
                    valueAnimatorOfFloat4.setDuration(0L);
                    valueAnimatorOfFloat4.addListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.h(orderTrackingStatusCardView, 1));
                    valueAnimatorOfFloat4.start();
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    valueAnimatorOfFloat5.setStartDelay(z ? 500L : 0L);
                    valueAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat5.setDuration(z ? 300L : 0L);
                    final int i17 = 1;
                    valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.e
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i18 = i17;
                            OrderTrackingStatusCardView orderTrackingStatusCardView2 = orderTrackingStatusCardView;
                            switch (i18) {
                                case 0:
                                    valueAnimator.getClass();
                                    float fC = r.c(Math.abs(valueAnimator.getAnimatedFraction() - 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setAlpha(fC);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setAlpha(fC);
                                    break;
                                default:
                                    valueAnimator.getClass();
                                    float animatedFraction = valueAnimator.getAnimatedFraction();
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80777c.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().I.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().r.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setAlpha(animatedFraction);
                                    orderTrackingStatusCardView2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setAlpha(animatedFraction);
                                    break;
                            }
                        }
                    });
                    valueAnimatorOfFloat5.start();
                }
            }
        }
        if ((j4 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j4 & 98305) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView2 = this.x;
            dLSLottieAnimationView2.getClass();
            if (z3) {
                dLSLottieAnimationView2.m();
            } else {
                dLSLottieAnimationView2.i();
            }
        }
        if ((j4 & 114752) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.t(this.x, str, Boolean.valueOf(z6));
        }
        if ((j4 & 98464) != 0) {
            _COROUTINE.a.g(this.x, z2, z);
            _COROUTINE.a.g(this.y, z2, z);
        }
        if ((j4 & 98306) != 0) {
            this.y.setAlpha(f2);
        }
        if ((j4 & j5) != 0 && androidx.databinding.z.p >= 11) {
            float f6 = f3;
            this.y.setScaleX(f6);
            this.y.setScaleY(f6);
        }
        if ((j4 & 102400) != 0) {
            kotlin.jvm.internal.m.d(this.y, i7);
        }
        if ((j4 & 98320) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str2);
        }
        if ((j4 & 98816) != 0) {
            this.z.setBackground(drawable);
        }
        if (j18 != j3) {
            BottomAlignedOverflowConstraintLayout bottomAlignedOverflowConstraintLayout3 = this.z;
            bottomAlignedOverflowConstraintLayout3.getClass();
            bottomAlignedOverflowConstraintLayout3.setFixedWrapperHeight(i15);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 65536L;
        }
        C();
    }
}

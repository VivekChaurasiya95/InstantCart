package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final ConstraintLayout A;
    public final AppCompatImageView B;
    public final ConstraintLayout C;
    public in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f D;
    public long E;
    public final androidx.compose.runtime.internal.b w;
    public final ConstraintLayout x;
    public final View y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.card_container_stub, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.inline_widget_group, 7);
        sparseIntArray.put(in.swiggy.android.mxn.k.inline_surface_bg_image, 8);
        sparseIntArray.put(in.swiggy.android.mxn.k.inline_widget_content, 9);
        sparseIntArray.put(in.swiggy.android.mxn.k.inline_surface_lottie, 10);
    }

    public i2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, F);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        View view2 = (View) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[2];
        super(11, view, gVar);
        this.w = bVar;
        this.x = constraintLayout;
        this.y = view2;
        this.z = recyclerView;
        this.A = constraintLayout2;
        this.B = appCompatImageView;
        this.C = constraintLayout3;
        this.E = -1L;
        bVar.f6555e = this;
        constraintLayout.setTag(null);
        view2.setTag(null);
        recyclerView.setTag(null);
        constraintLayout2.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout3.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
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
        this.D = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) obj;
        synchronized (this) {
            this.E |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0196  */
    /* JADX WARN: Code duplicated, block: B:103:0x019a  */
    /* JADX WARN: Code duplicated, block: B:104:0x019d  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:63:0x0126  */
    /* JADX WARN: Code duplicated, block: B:66:0x012d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0142  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x015a  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:88:0x016e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0171  */
    /* JADX WARN: Code duplicated, block: B:91:0x0173  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0178  */
    /* JADX WARN: Code duplicated, block: B:97:0x0186  */
    /* JADX WARN: Code duplicated, block: B:98:0x018a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        in.swiggy.android.mxn.feature.container.f fVar;
        int i2;
        int i3;
        ObservableBoolean observableBoolean;
        int i4;
        int i5;
        int i6;
        int i7;
        Drawable drawable;
        in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b bVar;
        String str;
        int i8;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
        boolean z4;
        androidx.recyclerview.widget.b1 b1Var;
        List list;
        boolean z5;
        ConstraintLayout constraintLayout;
        boolean z6;
        int i9;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String str4;
        String str5;
        long j9;
        long j10;
        int i10;
        ObservableBoolean observableBoolean2;
        long j11;
        int i11;
        long j12;
        long j13;
        Drawable drawable2;
        long j14;
        in.swiggy.android.mxn.feature.container.f fVar2;
        in.swiggy.android.mxn.feature.container.f fVar3;
        long j15;
        int i12;
        long j16;
        in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b bVar2;
        long j17;
        int i13;
        int i14;
        int i15;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b bVar3;
        boolean z7;
        long j18;
        ObservableInt observableInt4;
        ObservableField observableField2;
        String str6;
        boolean z8;
        int i16;
        long j19;
        ObservableInt observableInt5;
        ObservableBoolean observableBoolean3;
        ObservableInt observableInt6;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar4 = this.D;
        if ((8191 & j2) != 0) {
            if ((j2 & 6147) != 0) {
                if (fVar4 != null) {
                    observableBoolean3 = fVar4.m3;
                    j4 = 6400;
                    str4 = (String) fVar4.r3.getF87262a();
                    observableInt6 = fVar4.l3;
                    j5 = 6272;
                    zBooleanValue = ((Boolean) fVar4.B2.getF87262a()).booleanValue();
                    zBooleanValue2 = ((Boolean) fVar4.A2.getF87262a()).booleanValue();
                    j6 = 6208;
                    str5 = (String) fVar4.q3.getF87262a();
                } else {
                    j4 = 6400;
                    j5 = 6272;
                    j6 = 6208;
                    zBooleanValue = false;
                    zBooleanValue2 = false;
                    observableBoolean3 = null;
                    str4 = null;
                    observableInt6 = null;
                    str5 = null;
                }
                R(0, observableBoolean3);
                R(1, observableInt6);
                z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                i9 = observableInt6 != null ? observableInt6.b : 0;
            } else {
                j4 = 6400;
                j5 = 6272;
                j6 = 6208;
                z6 = false;
                i9 = 0;
                zBooleanValue = false;
                zBooleanValue2 = false;
                str4 = null;
                str5 = null;
            }
            z3 = z6;
            if ((j2 & 6660) != 0) {
                if (fVar4 != null) {
                    j9 = fVar4.p3;
                    observableInt5 = fVar4.e3;
                    j10 = fVar4.o3;
                    observableBoolean2 = fVar4.n3;
                } else {
                    j9 = 0;
                    j10 = 0;
                    observableBoolean2 = null;
                    observableInt5 = null;
                }
                R(2, observableInt5);
                R(9, observableBoolean2);
                i10 = observableInt5 != null ? observableInt5.b : 0;
            } else {
                j9 = 0;
                j10 = 0;
                i10 = 0;
                observableBoolean2 = null;
            }
            if ((j2 & 6152) != 0) {
                ObservableInt observableInt7 = fVar4 != null ? fVar4.i3 : null;
                j11 = j2;
                R(3, observableInt7);
                i11 = observableInt7 != null ? observableInt7.b : 0;
                j12 = j11 & 6144;
                if (j12 != 0) {
                    if (fVar4 != null) {
                        z8 = fVar4.z2;
                        str6 = (String) fVar4.u3.getF87262a();
                    } else {
                        str6 = null;
                        z8 = false;
                    }
                    if (j12 != 0) {
                        if (z8) {
                            j19 = 16384;
                        } else {
                            j19 = 8192;
                        }
                        j11 |= j19;
                    }
                    Context context = this.y.getContext();
                    if (z8) {
                        i16 = in.swiggy.android.mxn.j.dotted_line_2dp_dineout;
                    } else {
                        i16 = in.swiggy.android.commonsui.ui.h.dotted_line_2dp;
                    }
                    Drawable drawableQ = com.bumptech.glide.e.q(context, i16);
                    str2 = str6;
                    long j20 = j11;
                    drawable2 = drawableQ;
                    j13 = j20;
                } else {
                    i11 = i11;
                    j13 = j11;
                    str2 = null;
                    drawable2 = null;
                }
                j14 = j13;
                if ((j13 & 6160) == 0) {
                    fVar2 = null;
                } else {
                    if (fVar4 != null) {
                        observableField2 = fVar4.b3;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        fVar2 = (in.swiggy.android.mxn.feature.container.f) observableField2.e();
                    } else {
                        fVar2 = null;
                    }
                }
                if ((j14 & 6176) != 0) {
                    if (fVar4 != null) {
                        observableInt4 = fVar4.h3;
                    } else {
                        observableInt4 = null;
                    }
                    fVar3 = fVar2;
                    R(5, observableInt4);
                    int i17 = observableInt4 != null ? observableInt4.b : 0;
                    j15 = j14 & j6;
                    i12 = i17;
                    if (j15 != 0) {
                        if (fVar4 != null) {
                            observableField = fVar4.d3;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            bVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) observableField.e();
                        } else {
                            bVar3 = null;
                        }
                        if (bVar3 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (j15 != 0) {
                            if (z7) {
                                j18 = 1376256;
                            } else {
                                j18 = 688128;
                            }
                            j14 |= j18;
                        }
                        long j21 = j14;
                        bVar2 = bVar3;
                        z4 = z7;
                        j16 = j21;
                    } else {
                        j16 = j14;
                        bVar2 = null;
                        z4 = false;
                    }
                    if ((j16 & j5) != 0) {
                        j17 = j16;
                        if (fVar4 != null) {
                            observableInt3 = fVar4.g3;
                        } else {
                            observableInt3 = null;
                        }
                        R(7, observableInt3);
                        i13 = observableInt3 != null ? observableInt3.b : 0;
                        if ((j17 & j4) != 0) {
                            if (fVar4 != null) {
                                observableInt2 = fVar4.k3;
                            } else {
                                observableInt2 = null;
                            }
                            i14 = i13;
                            R(8, observableInt2);
                            i15 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j17 & 7168) == 0) {
                                int i18 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i18;
                                fVar = fVar3;
                                i3 = i12;
                                long j22 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                long j23 = j10;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                j3 = j17;
                                i6 = 0;
                                j8 = j22;
                                j7 = j23;
                            } else {
                                if (fVar4 != null) {
                                    observableInt = fVar4.f3;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i19 = i9;
                                    str = str4;
                                    bVar = bVar2;
                                    str3 = str5;
                                    z2 = zBooleanValue2;
                                    z = zBooleanValue;
                                    i8 = i19;
                                    i3 = i12;
                                    long j24 = j10;
                                    i6 = observableInt.b;
                                    i7 = i10;
                                    observableBoolean = observableBoolean2;
                                    drawable = drawable2;
                                    fVar = fVar3;
                                    j3 = j17;
                                    j7 = j24;
                                    long j25 = j9;
                                    i5 = i15;
                                    i2 = i11;
                                    i4 = i14;
                                    j8 = j25;
                                } else {
                                    int i110 = i9;
                                    str = str4;
                                    bVar = bVar2;
                                    str3 = str5;
                                    z2 = zBooleanValue2;
                                    z = zBooleanValue;
                                    i8 = i110;
                                    fVar = fVar3;
                                    i3 = i12;
                                    long j26 = j9;
                                    i5 = i15;
                                    i2 = i11;
                                    i4 = i14;
                                    long j27 = j10;
                                    i7 = i10;
                                    observableBoolean = observableBoolean2;
                                    drawable = drawable2;
                                    j3 = j17;
                                    i6 = 0;
                                    j8 = j26;
                                    j7 = j27;
                                }
                            }
                        } else {
                            i14 = i13;
                        }
                        if ((j17 & 7168) == 0) {
                            int i111 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i111;
                            fVar = fVar3;
                            i3 = i12;
                            long j28 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j29 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j28;
                            j7 = j29;
                        } else {
                            if (fVar4 != null) {
                                observableInt = fVar4.f3;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i112 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i112;
                                i3 = i12;
                                long j210 = j10;
                                i6 = observableInt.b;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                fVar = fVar3;
                                j3 = j17;
                                j7 = j210;
                                long j211 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                j8 = j211;
                            } else {
                                int i113 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i113;
                                fVar = fVar3;
                                i3 = i12;
                                long j212 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                long j213 = j10;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                j3 = j17;
                                i6 = 0;
                                j8 = j212;
                                j7 = j213;
                            }
                        }
                    } else {
                        j17 = j16;
                    }
                    if ((j17 & j4) != 0) {
                        if (fVar4 != null) {
                            observableInt2 = fVar4.k3;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j17 & 7168) == 0) {
                            int i114 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i114;
                            fVar = fVar3;
                            i3 = i12;
                            long j214 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j215 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j214;
                            j7 = j215;
                        } else {
                            if (fVar4 != null) {
                                observableInt = fVar4.f3;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i115 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i115;
                                i3 = i12;
                                long j216 = j10;
                                i6 = observableInt.b;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                fVar = fVar3;
                                j3 = j17;
                                j7 = j216;
                                long j217 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                j8 = j217;
                            } else {
                                int i116 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i116;
                                fVar = fVar3;
                                i3 = i12;
                                long j218 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                long j219 = j10;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                j3 = j17;
                                i6 = 0;
                                j8 = j218;
                                j7 = j219;
                            }
                        }
                    } else {
                        i14 = i13;
                    }
                    if ((j17 & 7168) == 0) {
                        int i117 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i117;
                        fVar = fVar3;
                        i3 = i12;
                        long j2110 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j2111 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j2110;
                        j7 = j2111;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i118 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i118;
                            i3 = i12;
                            long j2112 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j2112;
                            long j2113 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j2113;
                        } else {
                            int i119 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i119;
                            fVar = fVar3;
                            i3 = i12;
                            long j2114 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j2115 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j2114;
                            j7 = j2115;
                        }
                    }
                } else {
                    fVar3 = fVar2;
                }
                j15 = j14 & j6;
                i12 = i17;
                if (j15 != 0) {
                    if (fVar4 != null) {
                        observableField = fVar4.d3;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) observableField.e();
                    } else {
                        bVar3 = null;
                    }
                    if (bVar3 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (j15 != 0) {
                        if (z7) {
                            j18 = 1376256;
                        } else {
                            j18 = 688128;
                        }
                        j14 |= j18;
                    }
                    long j220 = j14;
                    bVar2 = bVar3;
                    z4 = z7;
                    j16 = j220;
                } else {
                    j16 = j14;
                    bVar2 = null;
                    z4 = false;
                }
                if ((j16 & j5) != 0) {
                    j17 = j16;
                    if (fVar4 != null) {
                        observableInt3 = fVar4.g3;
                    } else {
                        observableInt3 = null;
                    }
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j17 & j4) != 0) {
                        if (fVar4 != null) {
                            observableInt2 = fVar4.k3;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j17 & 7168) == 0) {
                            int i1110 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i1110;
                            fVar = fVar3;
                            i3 = i12;
                            long j2116 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j2117 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j2116;
                            j7 = j2117;
                        } else {
                            if (fVar4 != null) {
                                observableInt = fVar4.f3;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i1111;
                                i3 = i12;
                                long j2118 = j10;
                                i6 = observableInt.b;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                fVar = fVar3;
                                j3 = j17;
                                j7 = j2118;
                                long j2119 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                j8 = j2119;
                            } else {
                                int i1112 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i1112;
                                fVar = fVar3;
                                i3 = i12;
                                long j21110 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                long j21111 = j10;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                j3 = j17;
                                i6 = 0;
                                j8 = j21110;
                                j7 = j21111;
                            }
                        }
                    } else {
                        i14 = i13;
                    }
                    if ((j17 & 7168) == 0) {
                        int i1113 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i1113;
                        fVar = fVar3;
                        i3 = i12;
                        long j21112 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j21113 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j21112;
                        j7 = j21113;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1114 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i1114;
                            i3 = i12;
                            long j21114 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j21114;
                            long j21115 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j21115;
                        } else {
                            int i1115 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i1115;
                            fVar = fVar3;
                            i3 = i12;
                            long j21116 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j21117 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j21116;
                            j7 = j21117;
                        }
                    }
                } else {
                    j17 = j16;
                }
                if ((j17 & j4) != 0) {
                    if (fVar4 != null) {
                        observableInt2 = fVar4.k3;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j17 & 7168) == 0) {
                        int i1116 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i1116;
                        fVar = fVar3;
                        i3 = i12;
                        long j21118 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j21119 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j21118;
                        j7 = j21119;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1117 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i1117;
                            i3 = i12;
                            long j211110 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j211110;
                            long j211111 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j211111;
                        } else {
                            int i1118 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i1118;
                            fVar = fVar3;
                            i3 = i12;
                            long j211112 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j211113 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j211112;
                            j7 = j211113;
                        }
                    }
                } else {
                    i14 = i13;
                }
                if ((j17 & 7168) == 0) {
                    int i1119 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i1119;
                    fVar = fVar3;
                    i3 = i12;
                    long j211114 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    long j211115 = j10;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    j3 = j17;
                    i6 = 0;
                    j8 = j211114;
                    j7 = j211115;
                } else {
                    if (fVar4 != null) {
                        observableInt = fVar4.f3;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i11110 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i11110;
                        i3 = i12;
                        long j211116 = j10;
                        i6 = observableInt.b;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        fVar = fVar3;
                        j3 = j17;
                        j7 = j211116;
                        long j211117 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        j8 = j211117;
                    } else {
                        int i11111 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i11111;
                        fVar = fVar3;
                        i3 = i12;
                        long j211118 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j211119 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j211118;
                        j7 = j211119;
                    }
                }
            } else {
                j11 = j2;
            }
            j12 = j11 & 6144;
            if (j12 != 0) {
                if (fVar4 != null) {
                    z8 = fVar4.z2;
                    str6 = (String) fVar4.u3.getF87262a();
                } else {
                    str6 = null;
                    z8 = false;
                }
                if (j12 != 0) {
                    if (z8) {
                        j19 = 16384;
                    } else {
                        j19 = 8192;
                    }
                    j11 |= j19;
                }
                Context context2 = this.y.getContext();
                if (z8) {
                    i16 = in.swiggy.android.mxn.j.dotted_line_2dp_dineout;
                } else {
                    i16 = in.swiggy.android.commonsui.ui.h.dotted_line_2dp;
                }
                Drawable drawableQ2 = com.bumptech.glide.e.q(context2, i16);
                str2 = str6;
                long j221 = j11;
                drawable2 = drawableQ2;
                j13 = j221;
            } else {
                i11 = i11;
                j13 = j11;
                str2 = null;
                drawable2 = null;
            }
            j14 = j13;
            if ((j13 & 6160) == 0) {
                fVar2 = null;
            } else {
                if (fVar4 != null) {
                    observableField2 = fVar4.b3;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    fVar2 = (in.swiggy.android.mxn.feature.container.f) observableField2.e();
                } else {
                    fVar2 = null;
                }
            }
            if ((j14 & 6176) != 0) {
                if (fVar4 != null) {
                    observableInt4 = fVar4.h3;
                } else {
                    observableInt4 = null;
                }
                fVar3 = fVar2;
                R(5, observableInt4);
                if (observableInt4 != null) {
                }
                j15 = j14 & j6;
                i12 = i17;
                if (j15 != 0) {
                    if (fVar4 != null) {
                        observableField = fVar4.d3;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) observableField.e();
                    } else {
                        bVar3 = null;
                    }
                    if (bVar3 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (j15 != 0) {
                        if (z7) {
                            j18 = 1376256;
                        } else {
                            j18 = 688128;
                        }
                        j14 |= j18;
                    }
                    long j222 = j14;
                    bVar2 = bVar3;
                    z4 = z7;
                    j16 = j222;
                } else {
                    j16 = j14;
                    bVar2 = null;
                    z4 = false;
                }
                if ((j16 & j5) != 0) {
                    j17 = j16;
                    if (fVar4 != null) {
                        observableInt3 = fVar4.g3;
                    } else {
                        observableInt3 = null;
                    }
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j17 & j4) != 0) {
                        if (fVar4 != null) {
                            observableInt2 = fVar4.k3;
                        } else {
                            observableInt2 = null;
                        }
                        i14 = i13;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j17 & 7168) == 0) {
                            int i11112 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i11112;
                            fVar = fVar3;
                            i3 = i12;
                            long j2111110 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j2111111 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j2111110;
                            j7 = j2111111;
                        } else {
                            if (fVar4 != null) {
                                observableInt = fVar4.f3;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11113 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i11113;
                                i3 = i12;
                                long j2111112 = j10;
                                i6 = observableInt.b;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                fVar = fVar3;
                                j3 = j17;
                                j7 = j2111112;
                                long j2111113 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                j8 = j2111113;
                            } else {
                                int i11114 = i9;
                                str = str4;
                                bVar = bVar2;
                                str3 = str5;
                                z2 = zBooleanValue2;
                                z = zBooleanValue;
                                i8 = i11114;
                                fVar = fVar3;
                                i3 = i12;
                                long j2111114 = j9;
                                i5 = i15;
                                i2 = i11;
                                i4 = i14;
                                long j2111115 = j10;
                                i7 = i10;
                                observableBoolean = observableBoolean2;
                                drawable = drawable2;
                                j3 = j17;
                                i6 = 0;
                                j8 = j2111114;
                                j7 = j2111115;
                            }
                        }
                    } else {
                        i14 = i13;
                    }
                    if ((j17 & 7168) == 0) {
                        int i11115 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i11115;
                        fVar = fVar3;
                        i3 = i12;
                        long j2111116 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j2111117 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j2111116;
                        j7 = j2111117;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11116 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i11116;
                            i3 = i12;
                            long j2111118 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j2111118;
                            long j2111119 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j2111119;
                        } else {
                            int i11117 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i11117;
                            fVar = fVar3;
                            i3 = i12;
                            long j21111110 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j21111111 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j21111110;
                            j7 = j21111111;
                        }
                    }
                } else {
                    j17 = j16;
                }
                if ((j17 & j4) != 0) {
                    if (fVar4 != null) {
                        observableInt2 = fVar4.k3;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j17 & 7168) == 0) {
                        int i11118 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i11118;
                        fVar = fVar3;
                        i3 = i12;
                        long j21111112 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j21111113 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j21111112;
                        j7 = j21111113;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11119 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i11119;
                            i3 = i12;
                            long j21111114 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j21111114;
                            long j21111115 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j21111115;
                        } else {
                            int i111110 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i111110;
                            fVar = fVar3;
                            i3 = i12;
                            long j21111116 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j21111117 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j21111116;
                            j7 = j21111117;
                        }
                    }
                } else {
                    i14 = i13;
                }
                if ((j17 & 7168) == 0) {
                    int i111111 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i111111;
                    fVar = fVar3;
                    i3 = i12;
                    long j21111118 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    long j21111119 = j10;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    j3 = j17;
                    i6 = 0;
                    j8 = j21111118;
                    j7 = j21111119;
                } else {
                    if (fVar4 != null) {
                        observableInt = fVar4.f3;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111112 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i111112;
                        i3 = i12;
                        long j211111110 = j10;
                        i6 = observableInt.b;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        fVar = fVar3;
                        j3 = j17;
                        j7 = j211111110;
                        long j211111111 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        j8 = j211111111;
                    } else {
                        int i111113 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i111113;
                        fVar = fVar3;
                        i3 = i12;
                        long j211111112 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j211111113 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j211111112;
                        j7 = j211111113;
                    }
                }
            } else {
                fVar3 = fVar2;
            }
            j15 = j14 & j6;
            i12 = i17;
            if (j15 != 0) {
                if (fVar4 != null) {
                    observableField = fVar4.d3;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    bVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) observableField.e();
                } else {
                    bVar3 = null;
                }
                if (bVar3 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (j15 != 0) {
                    if (z7) {
                        j18 = 1376256;
                    } else {
                        j18 = 688128;
                    }
                    j14 |= j18;
                }
                long j223 = j14;
                bVar2 = bVar3;
                z4 = z7;
                j16 = j223;
            } else {
                j16 = j14;
                bVar2 = null;
                z4 = false;
            }
            if ((j16 & j5) != 0) {
                j17 = j16;
                if (fVar4 != null) {
                    observableInt3 = fVar4.g3;
                } else {
                    observableInt3 = null;
                }
                R(7, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j17 & j4) != 0) {
                    if (fVar4 != null) {
                        observableInt2 = fVar4.k3;
                    } else {
                        observableInt2 = null;
                    }
                    i14 = i13;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j17 & 7168) == 0) {
                        int i111114 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i111114;
                        fVar = fVar3;
                        i3 = i12;
                        long j211111114 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j211111115 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j211111114;
                        j7 = j211111115;
                    } else {
                        if (fVar4 != null) {
                            observableInt = fVar4.f3;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i111115 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i111115;
                            i3 = i12;
                            long j211111116 = j10;
                            i6 = observableInt.b;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            fVar = fVar3;
                            j3 = j17;
                            j7 = j211111116;
                            long j211111117 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            j8 = j211111117;
                        } else {
                            int i111116 = i9;
                            str = str4;
                            bVar = bVar2;
                            str3 = str5;
                            z2 = zBooleanValue2;
                            z = zBooleanValue;
                            i8 = i111116;
                            fVar = fVar3;
                            i3 = i12;
                            long j211111118 = j9;
                            i5 = i15;
                            i2 = i11;
                            i4 = i14;
                            long j211111119 = j10;
                            i7 = i10;
                            observableBoolean = observableBoolean2;
                            drawable = drawable2;
                            j3 = j17;
                            i6 = 0;
                            j8 = j211111118;
                            j7 = j211111119;
                        }
                    }
                } else {
                    i14 = i13;
                }
                if ((j17 & 7168) == 0) {
                    int i111117 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i111117;
                    fVar = fVar3;
                    i3 = i12;
                    long j2111111110 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    long j2111111111 = j10;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    j3 = j17;
                    i6 = 0;
                    j8 = j2111111110;
                    j7 = j2111111111;
                } else {
                    if (fVar4 != null) {
                        observableInt = fVar4.f3;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111118 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i111118;
                        i3 = i12;
                        long j2111111112 = j10;
                        i6 = observableInt.b;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        fVar = fVar3;
                        j3 = j17;
                        j7 = j2111111112;
                        long j2111111113 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        j8 = j2111111113;
                    } else {
                        int i111119 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i111119;
                        fVar = fVar3;
                        i3 = i12;
                        long j2111111114 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j2111111115 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j2111111114;
                        j7 = j2111111115;
                    }
                }
            } else {
                j17 = j16;
            }
            if ((j17 & j4) != 0) {
                if (fVar4 != null) {
                    observableInt2 = fVar4.k3;
                } else {
                    observableInt2 = null;
                }
                i14 = i13;
                R(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j17 & 7168) == 0) {
                    int i1111110 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i1111110;
                    fVar = fVar3;
                    i3 = i12;
                    long j2111111116 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    long j2111111117 = j10;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    j3 = j17;
                    i6 = 0;
                    j8 = j2111111116;
                    j7 = j2111111117;
                } else {
                    if (fVar4 != null) {
                        observableInt = fVar4.f3;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i1111111 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i1111111;
                        i3 = i12;
                        long j2111111118 = j10;
                        i6 = observableInt.b;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        fVar = fVar3;
                        j3 = j17;
                        j7 = j2111111118;
                        long j2111111119 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        j8 = j2111111119;
                    } else {
                        int i1111112 = i9;
                        str = str4;
                        bVar = bVar2;
                        str3 = str5;
                        z2 = zBooleanValue2;
                        z = zBooleanValue;
                        i8 = i1111112;
                        fVar = fVar3;
                        i3 = i12;
                        long j21111111110 = j9;
                        i5 = i15;
                        i2 = i11;
                        i4 = i14;
                        long j21111111111 = j10;
                        i7 = i10;
                        observableBoolean = observableBoolean2;
                        drawable = drawable2;
                        j3 = j17;
                        i6 = 0;
                        j8 = j21111111110;
                        j7 = j21111111111;
                    }
                }
            } else {
                i14 = i13;
            }
            if ((j17 & 7168) == 0) {
                int i1111113 = i9;
                str = str4;
                bVar = bVar2;
                str3 = str5;
                z2 = zBooleanValue2;
                z = zBooleanValue;
                i8 = i1111113;
                fVar = fVar3;
                i3 = i12;
                long j21111111112 = j9;
                i5 = i15;
                i2 = i11;
                i4 = i14;
                long j21111111113 = j10;
                i7 = i10;
                observableBoolean = observableBoolean2;
                drawable = drawable2;
                j3 = j17;
                i6 = 0;
                j8 = j21111111112;
                j7 = j21111111113;
            } else {
                if (fVar4 != null) {
                    observableInt = fVar4.f3;
                } else {
                    observableInt = null;
                }
                R(10, observableInt);
                if (observableInt != null) {
                    int i1111114 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i1111114;
                    i3 = i12;
                    long j21111111114 = j10;
                    i6 = observableInt.b;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    fVar = fVar3;
                    j3 = j17;
                    j7 = j21111111114;
                    long j21111111115 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    j8 = j21111111115;
                } else {
                    int i1111115 = i9;
                    str = str4;
                    bVar = bVar2;
                    str3 = str5;
                    z2 = zBooleanValue2;
                    z = zBooleanValue;
                    i8 = i1111115;
                    fVar = fVar3;
                    i3 = i12;
                    long j21111111116 = j9;
                    i5 = i15;
                    i2 = i11;
                    i4 = i14;
                    long j21111111117 = j10;
                    i7 = i10;
                    observableBoolean = observableBoolean2;
                    drawable = drawable2;
                    j3 = j17;
                    i6 = 0;
                    j8 = j21111111116;
                    j7 = j21111111117;
                }
            }
        } else {
            j3 = j2;
            j4 = 6400;
            j5 = 6272;
            j6 = 6208;
            j7 = 0;
            j8 = 0;
            fVar = null;
            i2 = 0;
            i3 = 0;
            observableBoolean = null;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            drawable = null;
            bVar = null;
            str = null;
            i8 = 0;
            z = false;
            z2 = false;
            str2 = null;
            z3 = false;
            str3 = null;
            z4 = false;
        }
        long j30 = j3 & j6;
        HashMap map = j30 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59456h.getF87262a() : null;
        androidx.recyclerview.widget.b1 b1Var2 = ((j3 & 65536) == 0 || bVar == null) ? null : (androidx.recyclerview.widget.b1) bVar.n.getF87262a();
        int i20 = ((j3 & FileUtils.ONE_MB) == 0 || bVar == null) ? 0 : bVar.f58693m;
        List list2 = ((j3 & 262144) == 0 || bVar == null) ? null : (List) bVar.o.getF87262a();
        if (j30 != 0) {
            if (!z4) {
                b1Var2 = null;
            }
            if (!z4) {
                list2 = null;
            }
            if (!z4) {
                i20 = 2;
            }
            list = list2;
            b1Var = b1Var2;
        } else {
            b1Var = null;
            i20 = 0;
            list = null;
        }
        if ((j3 & j5) != 0) {
            z5 = z;
            if (!this.w.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
            }
        } else {
            z5 = z;
        }
        if ((j3 & 6160) != 0 && this.w.m()) {
            ((androidx.databinding.z) this.w.b).N(132, fVar);
        }
        if ((j3 & 6176) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j3 & 6152) != 0) {
            com.facebook.appevents.c.k0(this.x, i2);
        }
        if ((j3 & 6144) != 0) {
            this.y.setBackground(drawable);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.B, str2);
        }
        if ((j3 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.y, i5);
        }
        if ((j3 & 7168) != 0) {
            kotlin.jvm.internal.m.d(this.z, i6);
        }
        if (j30 != 0) {
            _COROUTINE.a.E(this.z, b1Var);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, list);
            in.swiggy.android.mvvm.bindingadapters.b.J0(this.z, map, i20, false);
        }
        if ((j3 & 6660) != 0) {
            ConstraintLayout constraintLayout2 = this.A;
            int i21 = in.swiggy.android.mxn.bindingadapters.w.b;
            constraintLayout2.getClass();
            boolean z9 = observableBoolean != null && observableBoolean.b;
            if (i7 != 0) {
                constraintLayout2.setClipChildren(false);
                constraintLayout2.setTag(i21, Boolean.FALSE);
                constraintLayout2.clearAnimation();
                constraintLayout2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams.height = -2;
                constraintLayout2.setLayoutParams(layoutParams);
                View viewFindViewById = constraintLayout2.findViewById(in.swiggy.android.mxn.k.inline_widget_group);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                    if (layoutParams2 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    } else {
                        layoutParams2.height = -2;
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                }
                constraintLayout2.setVisibility(i7);
            } else {
                constraintLayout2.setVisibility(0);
                if (z9) {
                    Object tag = constraintLayout2.getTag(i21);
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        constraintLayout2.setTag(i21, bool);
                        if (observableBoolean != null) {
                            observableBoolean.f(false);
                        }
                        constraintLayout2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        androidx.core.view.z.a(constraintLayout2, new in.swiggy.android.mxn.bindingadapters.o(constraintLayout2, constraintLayout2, j7, j8));
                    }
                } else if (!Intrinsics.e(constraintLayout2.getTag(i21), Boolean.TRUE)) {
                    constraintLayout2.setClipChildren(false);
                    constraintLayout2.setTag(i21, Boolean.FALSE);
                    constraintLayout2.clearAnimation();
                    constraintLayout2.setAlpha(1.0f);
                    ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
                    if (layoutParams3 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    }
                    layoutParams3.height = -2;
                    constraintLayout2.setLayoutParams(layoutParams3);
                    View viewFindViewById2 = constraintLayout2.findViewById(in.swiggy.android.mxn.k.inline_widget_group);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById2.getLayoutParams();
                        if (layoutParams4 == null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        } else {
                            layoutParams4.height = -2;
                            viewFindViewById2.setLayoutParams(layoutParams4);
                        }
                    }
                }
            }
        }
        if ((j3 & 6147) != 0) {
            ConstraintLayout constraintLayout3 = this.C;
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i22 = in.swiggy.android.mxn.bindingadapters.w.f58363c;
            constraintLayout3.getClass();
            AppCompatImageView appCompatImageView = (AppCompatImageView) constraintLayout3.findViewById(in.swiggy.android.mxn.k.inline_surface_bg_image);
            final DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) constraintLayout3.findViewById(in.swiggy.android.mxn.k.inline_surface_lottie);
            boolean zEquals = boolValueOf.equals(Boolean.TRUE);
            if (str3 == 0 || StringsKt.T(str3)) {
                constraintLayout = constraintLayout3;
                if (appCompatImageView != null) {
                    com.bumptech.glide.c.e(appCompatImageView).m(appCompatImageView);
                    appCompatImageView.setVisibility(8);
                }
            } else if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
                if (!constraintLayout3.isLaidOut() || constraintLayout3.isLayoutRequested()) {
                    constraintLayout = constraintLayout3;
                    constraintLayout.addOnLayoutChangeListener(new in.swiggy.android.mxn.bindingadapters.p(constraintLayout3, appCompatImageView, str3, z2, z5));
                } else {
                    int i23 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
                    in.swiggy.android.mxn.bindingadapters.w.a(constraintLayout3, appCompatImageView, str3, z2, z5);
                    constraintLayout = constraintLayout3;
                }
            } else {
                constraintLayout = constraintLayout3;
            }
            if (str == 0 || StringsKt.T(str) || i8 != 0 || zEquals) {
                if (dLSLottieAnimationView != null) {
                    dLSLottieAnimationView.setTag(i22, null);
                    dLSLottieAnimationView.f();
                    dLSLottieAnimationView.setRepeatCount(0);
                    dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    dLSLottieAnimationView.setVisibility(8);
                }
            } else if (dLSLottieAnimationView != null) {
                final String str7 = str;
                if (!Intrinsics.e(dLSLottieAnimationView.getTag(i22), str7) || dLSLottieAnimationView.getVisibility() != 0) {
                    dLSLottieAnimationView.setTag(i22, str7);
                    dLSLottieAnimationView.f();
                    dLSLottieAnimationView.setRepeatCount(-1);
                    dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    final int i24 = 0;
                    dLSLottieAnimationView.setVisibility(0);
                    com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(constraintLayout.getContext(), str7);
                    d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.mxn.bindingadapters.j
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj) {
                            int i25 = i24;
                            String str8 = str7;
                            DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                            switch (i25) {
                                case 0:
                                    com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                                    if (Intrinsics.e(dLSLottieAnimationView2.getTag(w.f58363c), str8)) {
                                        dLSLottieAnimationView2.setComposition(jVar);
                                        dLSLottieAnimationView2.j();
                                    }
                                    break;
                                default:
                                    int i26 = w.f58363c;
                                    if (Intrinsics.e(dLSLottieAnimationView2.getTag(i26), str8)) {
                                        dLSLottieAnimationView2.setTag(i26, null);
                                        dLSLottieAnimationView2.f();
                                        dLSLottieAnimationView2.setVisibility(8);
                                    }
                                    break;
                            }
                        }
                    });
                    final int i25 = 1;
                    d0VarK.a(new com.airbnb.lottie.z() { // from class: in.swiggy.android.mxn.bindingadapters.j
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj) {
                            int i26 = i25;
                            String str8 = str7;
                            DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                            switch (i26) {
                                case 0:
                                    com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                                    if (Intrinsics.e(dLSLottieAnimationView2.getTag(w.f58363c), str8)) {
                                        dLSLottieAnimationView2.setComposition(jVar);
                                        dLSLottieAnimationView2.j();
                                    }
                                    break;
                                default:
                                    int i27 = w.f58363c;
                                    if (Intrinsics.e(dLSLottieAnimationView2.getTag(i27), str8)) {
                                        dLSLottieAnimationView2.setTag(i27, null);
                                        dLSLottieAnimationView2.f();
                                        dLSLottieAnimationView2.setVisibility(8);
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 4096L;
        }
        C();
    }
}

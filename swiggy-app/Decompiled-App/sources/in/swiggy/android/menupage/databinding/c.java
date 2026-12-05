package in.swiggy.android.menupage.databinding;

import android.content.res.Resources;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends androidx.databinding.z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final FrameLayout A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final ImageView D;
    public final ConstraintLayout E;
    public final DlsTextView F;
    public final c1 G;
    public final RecyclerView H;
    public in.swiggy.android.menupage.subpages.couponcard.fragment.b I;
    public final in.swiggy.android.orderdetails.databinding.g J;
    public long K;
    public final AppCompatImageView w;
    public final ImageView x;
    public final LinearLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        L = zVar;
        zVar.Q(0, new String[]{"shimmer_menu_coupon_card"}, new int[]{12}, new int[]{in.swiggy.android.menupage.j.shimmer_menu_coupon_card});
        zVar.Q(1, new String[]{"v2_item_illustration_details"}, new int[]{13}, new int[]{in.swiggy.android.orderdetails.g.v2_item_illustration_details});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.offer_iv_layout, 14);
        sparseIntArray.put(in.swiggy.android.menupage.i.offer_bg_iv, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, L, M);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        ImageView imageView = (ImageView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[10];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        ImageView imageView2 = (ImageView) objArrX[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        c1 c1Var = (c1) objArrX[12];
        RecyclerView recyclerView = (RecyclerView) objArrX[11];
        this.w = appCompatImageView;
        this.x = imageView;
        this.y = linearLayout;
        this.z = view2;
        this.A = frameLayout;
        this.B = dlsTextView;
        this.C = dlsTextView2;
        this.D = imageView2;
        this.E = constraintLayout2;
        this.F = dlsTextView3;
        this.G = c1Var;
        this.H = recyclerView;
        this.K = -1L;
        appCompatImageView.setTag(null);
        imageView.setTag(null);
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        frameLayout.setTag(null);
        in.swiggy.android.orderdetails.databinding.g gVar2 = (in.swiggy.android.orderdetails.databinding.g) objArrX[13];
        this.J = gVar2;
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageView2.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView3.setTag(null);
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        recyclerView.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.menupage.subpages.couponcard.fragment.b) obj;
        synchronized (this) {
            this.K |= 4096;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:103:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x015f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0162  */
    /* JADX WARN: Code duplicated, block: B:109:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0167  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0175  */
    /* JADX WARN: Code duplicated, block: B:116:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0183  */
    /* JADX WARN: Code duplicated, block: B:122:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x0195  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01de  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0200  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:87:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0134  */
    /* JADX WARN: Code duplicated, block: B:96:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        ObservableArrayList observableArrayList;
        String str;
        String str2;
        String str3;
        SpannableString spannableString;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        in.swiggy.android.menupage.subpages.couponcard.fragment.a aVar;
        boolean z;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        boolean zG;
        boolean z6;
        String str4;
        int i4;
        long j7;
        boolean z7;
        String str5;
        float dimension;
        String str6;
        SpannableString spannableString2;
        in.swiggy.android.viewmodelfactoryutils.f fVar2;
        in.swiggy.android.menupage.subpages.couponcard.fragment.a aVar2;
        int iF;
        long j8;
        boolean z8;
        boolean z9;
        boolean z10;
        long j9;
        long j10;
        ObservableArrayList observableArrayList2;
        int size;
        boolean z11;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        long j11;
        boolean z12;
        long j12;
        boolean z13;
        long j13;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        boolean zIsEmpty;
        int i5;
        long j14;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.menupage.subpages.couponcard.fragment.b bVar = this.I;
        long j15 = 12416;
        long j16 = 12288;
        if ((16381 & j2) != 0) {
            if ((j2 & 12289) == 0) {
                str4 = null;
            } else {
                ObservableField observableField5 = bVar != null ? bVar.f56568l : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    str4 = (String) observableField5.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 12292) != 0) {
                ObservableInt observableInt = bVar != null ? bVar.x : null;
                j3 = 524288;
                R(2, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                }
                j7 = j2 & 12296;
                if (j7 != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.f56567k;
                    } else {
                        observableField4 = null;
                    }
                    j4 = 13824;
                    R(3, observableField4);
                    if (observableField4 != null) {
                        str5 = (String) observableField4.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if (j7 != 0) {
                        if (zIsEmpty) {
                            j14 = 131072;
                        } else {
                            j14 = 65536;
                        }
                        j2 |= j14;
                    }
                    Resources resources = this.F.getResources();
                    if (zIsEmpty) {
                        i5 = in.swiggy.android.commonsui.ui.g.dimension_40dp;
                    } else {
                        i5 = in.swiggy.android.dls.h.spacing_x_small;
                    }
                    z7 = !zIsEmpty;
                    dimension = resources.getDimension(i5);
                } else {
                    j4 = 13824;
                    z7 = false;
                    str5 = null;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 12304) == 0) {
                    str6 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.f56565i;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        str6 = (String) observableField3.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 12320) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.u;
                    } else {
                        observableField2 = null;
                    }
                    j5 = 32768;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        spannableString2 = (SpannableString) observableField2.e();
                    }
                    if ((j2 & 12352) != 0) {
                        if (bVar != null) {
                            fVar2 = bVar.v;
                        } else {
                            fVar2 = null;
                        }
                        R(6, fVar2);
                    } else {
                        fVar2 = null;
                    }
                    if ((j2 & 12288) != 0 || bVar == null) {
                        aVar2 = null;
                    } else {
                        aVar2 = bVar.D;
                    }
                    if ((j2 & 12416) != 0) {
                        if (bVar != null) {
                            observableField = bVar.z;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    j8 = j2 & 14592;
                    if (j8 != 0) {
                        if (bVar != null) {
                            observableBoolean2 = bVar.s;
                            observableBoolean = bVar.r;
                        } else {
                            observableBoolean = null;
                            observableBoolean2 = null;
                        }
                        j11 = j2;
                        R(8, observableBoolean2);
                        R(11, observableBoolean);
                        if (observableBoolean2 != null) {
                            z12 = observableBoolean2.b;
                        } else {
                            z12 = false;
                        }
                        if (j8 != 0) {
                            if (z12) {
                                j13 = 2097152;
                            } else {
                                j13 = FileUtils.ONE_MB;
                            }
                            j12 = j11 | j13;
                        } else {
                            j12 = j11;
                        }
                        if (observableBoolean != null) {
                            z13 = observableBoolean.b;
                        } else {
                            z13 = false;
                        }
                        boolean z14 = !z13;
                        if ((j12 & 14592) != 0) {
                            if (z13) {
                                j12 |= 16384;
                            } else {
                                j12 |= j5;
                            }
                        }
                        z8 = z12;
                        long j17 = j12;
                        z9 = z13;
                        z10 = z14;
                        j2 = j17;
                    } else {
                        z8 = false;
                        z9 = false;
                        z10 = false;
                    }
                    j9 = j2 & j4;
                    j10 = j2;
                    if (j9 != 0) {
                        if (bVar != null) {
                            observableArrayList2 = bVar.p;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(9, observableArrayList2);
                        if (observableArrayList2 != null) {
                            size = observableArrayList2.size();
                        } else {
                            size = 0;
                        }
                        z11 = size > 0;
                        if (j9 != 0) {
                            if (z11) {
                                j6 = j10 | j3;
                            } else {
                                j6 = j10 | 262144;
                            }
                            boolean z15 = z8;
                            observableArrayList = observableArrayList2;
                            z = z11;
                            z5 = z10;
                            i3 = iF;
                            fVar = fVar2;
                            z3 = z7;
                            str2 = str6;
                            i2 = i4;
                            z2 = z15;
                            String str7 = str5;
                            str = str4;
                            f2 = dimension;
                            z4 = z9;
                            aVar = aVar2;
                            spannableString = spannableString2;
                            str3 = str7;
                        } else {
                            boolean z16 = z8;
                            observableArrayList = observableArrayList2;
                            z = z11;
                            z5 = z10;
                            i3 = iF;
                            fVar = fVar2;
                            z3 = z7;
                            str2 = str6;
                            i2 = i4;
                            z2 = z16;
                            String str8 = str5;
                            str = str4;
                            f2 = dimension;
                            z4 = z9;
                            aVar = aVar2;
                            spannableString = spannableString2;
                            str3 = str8;
                            j6 = j10;
                        }
                    } else {
                        String str9 = str5;
                        str = str4;
                        f2 = dimension;
                        z4 = z9;
                        aVar = aVar2;
                        spannableString = spannableString2;
                        str3 = str9;
                        z5 = z10;
                        j6 = j10;
                        z = false;
                        i3 = iF;
                        fVar = fVar2;
                        z3 = z7;
                        str2 = str6;
                        i2 = i4;
                        z2 = z8;
                        observableArrayList = null;
                    }
                } else {
                    j5 = 32768;
                }
                spannableString2 = null;
                if ((j2 & 12352) != 0) {
                    if (bVar != null) {
                        fVar2 = bVar.v;
                    } else {
                        fVar2 = null;
                    }
                    R(6, fVar2);
                } else {
                    fVar2 = null;
                }
                if ((j2 & 12288) != 0) {
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
                if ((j2 & 12416) != 0) {
                    if (bVar != null) {
                        observableField = bVar.z;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                j8 = j2 & 14592;
                if (j8 != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.s;
                        observableBoolean = bVar.r;
                    } else {
                        observableBoolean = null;
                        observableBoolean2 = null;
                    }
                    j11 = j2;
                    R(8, observableBoolean2);
                    R(11, observableBoolean);
                    if (observableBoolean2 != null) {
                        z12 = observableBoolean2.b;
                    } else {
                        z12 = false;
                    }
                    if (j8 != 0) {
                        if (z12) {
                            j13 = 2097152;
                        } else {
                            j13 = FileUtils.ONE_MB;
                        }
                        j12 = j11 | j13;
                    } else {
                        j12 = j11;
                    }
                    if (observableBoolean != null) {
                        z13 = observableBoolean.b;
                    } else {
                        z13 = false;
                    }
                    boolean z17 = !z13;
                    if ((j12 & 14592) != 0) {
                        if (z13) {
                            j12 |= j5;
                        } else {
                            j12 |= 16384;
                        }
                    }
                    z8 = z12;
                    long j18 = j12;
                    z9 = z13;
                    z10 = z17;
                    j2 = j18;
                } else {
                    z8 = false;
                    z9 = false;
                    z10 = false;
                }
                j9 = j2 & j4;
                j10 = j2;
                if (j9 != 0) {
                    if (bVar != null) {
                        observableArrayList2 = bVar.p;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(9, observableArrayList2);
                    if (observableArrayList2 != null) {
                        size = observableArrayList2.size();
                    } else {
                        size = 0;
                    }
                    if (size > 0) {
                    }
                    if (j9 != 0) {
                        if (z11) {
                            j6 = j10 | j3;
                        } else {
                            j6 = j10 | 262144;
                        }
                        boolean z18 = z8;
                        observableArrayList = observableArrayList2;
                        z = z11;
                        z5 = z10;
                        i3 = iF;
                        fVar = fVar2;
                        z3 = z7;
                        str2 = str6;
                        i2 = i4;
                        z2 = z18;
                        String str10 = str5;
                        str = str4;
                        f2 = dimension;
                        z4 = z9;
                        aVar = aVar2;
                        spannableString = spannableString2;
                        str3 = str10;
                    } else {
                        boolean z19 = z8;
                        observableArrayList = observableArrayList2;
                        z = z11;
                        z5 = z10;
                        i3 = iF;
                        fVar = fVar2;
                        z3 = z7;
                        str2 = str6;
                        i2 = i4;
                        z2 = z19;
                        String str11 = str5;
                        str = str4;
                        f2 = dimension;
                        z4 = z9;
                        aVar = aVar2;
                        spannableString = spannableString2;
                        str3 = str11;
                        j6 = j10;
                    }
                } else {
                    String str12 = str5;
                    str = str4;
                    f2 = dimension;
                    z4 = z9;
                    aVar = aVar2;
                    spannableString = spannableString2;
                    str3 = str12;
                    z5 = z10;
                    j6 = j10;
                    z = false;
                    i3 = iF;
                    fVar = fVar2;
                    z3 = z7;
                    str2 = str6;
                    i2 = i4;
                    z2 = z8;
                    observableArrayList = null;
                }
            } else {
                j3 = 524288;
            }
            i4 = 0;
            j7 = j2 & 12296;
            if (j7 != 0) {
                if (bVar != null) {
                    observableField4 = bVar.f56567k;
                } else {
                    observableField4 = null;
                }
                j4 = 13824;
                R(3, observableField4);
                if (observableField4 != null) {
                    str5 = (String) observableField4.e();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    zIsEmpty = str5.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (j7 != 0) {
                    if (zIsEmpty) {
                        j14 = 131072;
                    } else {
                        j14 = 65536;
                    }
                    j2 |= j14;
                }
                Resources resources2 = this.F.getResources();
                if (zIsEmpty) {
                    i5 = in.swiggy.android.commonsui.ui.g.dimension_40dp;
                } else {
                    i5 = in.swiggy.android.dls.h.spacing_x_small;
                }
                z7 = !zIsEmpty;
                dimension = resources2.getDimension(i5);
            } else {
                j4 = 13824;
                z7 = false;
                str5 = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 12304) == 0) {
                str6 = null;
            } else {
                if (bVar != null) {
                    observableField3 = bVar.f56565i;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 12320) != 0) {
                if (bVar != null) {
                    observableField2 = bVar.u;
                } else {
                    observableField2 = null;
                }
                j5 = 32768;
                R(5, observableField2);
                if (observableField2 != null) {
                    spannableString2 = (SpannableString) observableField2.e();
                }
                if ((j2 & 12352) != 0) {
                    if (bVar != null) {
                        fVar2 = bVar.v;
                    } else {
                        fVar2 = null;
                    }
                    R(6, fVar2);
                } else {
                    fVar2 = null;
                }
                if ((j2 & 12288) != 0) {
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
                if ((j2 & 12416) != 0) {
                    if (bVar != null) {
                        observableField = bVar.z;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                j8 = j2 & 14592;
                if (j8 != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.s;
                        observableBoolean = bVar.r;
                    } else {
                        observableBoolean = null;
                        observableBoolean2 = null;
                    }
                    j11 = j2;
                    R(8, observableBoolean2);
                    R(11, observableBoolean);
                    if (observableBoolean2 != null) {
                        z12 = observableBoolean2.b;
                    } else {
                        z12 = false;
                    }
                    if (j8 != 0) {
                        if (z12) {
                            j13 = 2097152;
                        } else {
                            j13 = FileUtils.ONE_MB;
                        }
                        j12 = j11 | j13;
                    } else {
                        j12 = j11;
                    }
                    if (observableBoolean != null) {
                        z13 = observableBoolean.b;
                    } else {
                        z13 = false;
                    }
                    boolean z110 = !z13;
                    if ((j12 & 14592) != 0) {
                        if (z13) {
                            j12 |= j5;
                        } else {
                            j12 |= 16384;
                        }
                    }
                    z8 = z12;
                    long j19 = j12;
                    z9 = z13;
                    z10 = z110;
                    j2 = j19;
                } else {
                    z8 = false;
                    z9 = false;
                    z10 = false;
                }
                j9 = j2 & j4;
                j10 = j2;
                if (j9 != 0) {
                    if (bVar != null) {
                        observableArrayList2 = bVar.p;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(9, observableArrayList2);
                    if (observableArrayList2 != null) {
                        size = observableArrayList2.size();
                    } else {
                        size = 0;
                    }
                    if (size > 0) {
                    }
                    if (j9 != 0) {
                        if (z11) {
                            j6 = j10 | j3;
                        } else {
                            j6 = j10 | 262144;
                        }
                        boolean z111 = z8;
                        observableArrayList = observableArrayList2;
                        z = z11;
                        z5 = z10;
                        i3 = iF;
                        fVar = fVar2;
                        z3 = z7;
                        str2 = str6;
                        i2 = i4;
                        z2 = z111;
                        String str13 = str5;
                        str = str4;
                        f2 = dimension;
                        z4 = z9;
                        aVar = aVar2;
                        spannableString = spannableString2;
                        str3 = str13;
                    } else {
                        boolean z112 = z8;
                        observableArrayList = observableArrayList2;
                        z = z11;
                        z5 = z10;
                        i3 = iF;
                        fVar = fVar2;
                        z3 = z7;
                        str2 = str6;
                        i2 = i4;
                        z2 = z112;
                        String str14 = str5;
                        str = str4;
                        f2 = dimension;
                        z4 = z9;
                        aVar = aVar2;
                        spannableString = spannableString2;
                        str3 = str14;
                        j6 = j10;
                    }
                } else {
                    String str15 = str5;
                    str = str4;
                    f2 = dimension;
                    z4 = z9;
                    aVar = aVar2;
                    spannableString = spannableString2;
                    str3 = str15;
                    z5 = z10;
                    j6 = j10;
                    z = false;
                    i3 = iF;
                    fVar = fVar2;
                    z3 = z7;
                    str2 = str6;
                    i2 = i4;
                    z2 = z8;
                    observableArrayList = null;
                }
            } else {
                j5 = 32768;
            }
            spannableString2 = null;
            if ((j2 & 12352) != 0) {
                if (bVar != null) {
                    fVar2 = bVar.v;
                } else {
                    fVar2 = null;
                }
                R(6, fVar2);
            } else {
                fVar2 = null;
            }
            if ((j2 & 12288) != 0) {
                aVar2 = null;
            } else {
                aVar2 = null;
            }
            if ((j2 & 12416) != 0) {
                if (bVar != null) {
                    observableField = bVar.z;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            j8 = j2 & 14592;
            if (j8 != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.s;
                    observableBoolean = bVar.r;
                } else {
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                j11 = j2;
                R(8, observableBoolean2);
                R(11, observableBoolean);
                if (observableBoolean2 != null) {
                    z12 = observableBoolean2.b;
                } else {
                    z12 = false;
                }
                if (j8 != 0) {
                    if (z12) {
                        j13 = 2097152;
                    } else {
                        j13 = FileUtils.ONE_MB;
                    }
                    j12 = j11 | j13;
                } else {
                    j12 = j11;
                }
                if (observableBoolean != null) {
                    z13 = observableBoolean.b;
                } else {
                    z13 = false;
                }
                boolean z113 = !z13;
                if ((j12 & 14592) != 0) {
                    if (z13) {
                        j12 |= j5;
                    } else {
                        j12 |= 16384;
                    }
                }
                z8 = z12;
                long j110 = j12;
                z9 = z13;
                z10 = z113;
                j2 = j110;
            } else {
                z8 = false;
                z9 = false;
                z10 = false;
            }
            j9 = j2 & j4;
            j10 = j2;
            if (j9 != 0) {
                if (bVar != null) {
                    observableArrayList2 = bVar.p;
                } else {
                    observableArrayList2 = null;
                }
                T(9, observableArrayList2);
                if (observableArrayList2 != null) {
                    size = observableArrayList2.size();
                } else {
                    size = 0;
                }
                if (size > 0) {
                }
                if (j9 != 0) {
                    if (z11) {
                        j6 = j10 | j3;
                    } else {
                        j6 = j10 | 262144;
                    }
                    boolean z114 = z8;
                    observableArrayList = observableArrayList2;
                    z = z11;
                    z5 = z10;
                    i3 = iF;
                    fVar = fVar2;
                    z3 = z7;
                    str2 = str6;
                    i2 = i4;
                    z2 = z114;
                    String str16 = str5;
                    str = str4;
                    f2 = dimension;
                    z4 = z9;
                    aVar = aVar2;
                    spannableString = spannableString2;
                    str3 = str16;
                } else {
                    boolean z115 = z8;
                    observableArrayList = observableArrayList2;
                    z = z11;
                    z5 = z10;
                    i3 = iF;
                    fVar = fVar2;
                    z3 = z7;
                    str2 = str6;
                    i2 = i4;
                    z2 = z115;
                    String str17 = str5;
                    str = str4;
                    f2 = dimension;
                    z4 = z9;
                    aVar = aVar2;
                    spannableString = spannableString2;
                    str3 = str17;
                    j6 = j10;
                }
            } else {
                String str18 = str5;
                str = str4;
                f2 = dimension;
                z4 = z9;
                aVar = aVar2;
                spannableString = spannableString2;
                str3 = str18;
                z5 = z10;
                j6 = j10;
                z = false;
                i3 = iF;
                fVar = fVar2;
                z3 = z7;
                str2 = str6;
                i2 = i4;
                z2 = z8;
                observableArrayList = null;
            }
        } else {
            j15 = 12416;
            j16 = 12288;
            j3 = 524288;
            j4 = 13824;
            j5 = 32768;
            j6 = j2;
            observableArrayList = null;
            str = null;
            str2 = null;
            str3 = null;
            spannableString = null;
            fVar = null;
            aVar = null;
            z = false;
            z2 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            z3 = false;
            i3 = 0;
            z4 = false;
            z5 = false;
        }
        long j20 = j6 & 8192;
        HashMap map = j20 != 0 ? (HashMap) in.swiggy.android.menupage.subpages.couponcard.viewprovider.a.f56577a.getF87262a() : null;
        boolean z20 = (j6 & j5) != 0 ? !z2 : false;
        long j21 = j6 & 14592;
        boolean z21 = (j21 == 0 || !z2) ? false : z5;
        if ((j6 & j3) != 0) {
            ObservableField observableField6 = bVar != null ? bVar.y : null;
            R(10, observableField6);
            zG = androidx.databinding.z.G(observableField6 != null ? (Boolean) observableField6.e() : null);
        } else {
            zG = false;
        }
        if (j21 != 0) {
            if (!z5) {
                z20 = false;
            }
            z6 = z20;
        } else {
            z6 = false;
        }
        long j22 = j6 & j4;
        if (j22 == 0 || !z) {
            zG = false;
        }
        if ((j6 & j16) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar);
        }
        if ((j6 & j15) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
        if ((j6 & 12296) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
            com.facebook.appevents.c.z0(this.y, z3);
            com.bumptech.glide.d.y0(this.B, str3);
            kotlin.jvm.internal.m.j0(this.F, f2);
        }
        if (j22 != 0) {
            com.facebook.appevents.c.z0(this.z, zG);
        }
        if (j21 != 0) {
            com.facebook.appevents.c.z0(this.A, z21);
            this.J.Z(Boolean.valueOf(z21));
            com.facebook.appevents.c.z0(this.E, z6);
        }
        if ((j6 & 12352) != 0) {
            this.J.a0(fVar);
        }
        if ((j6 & 12320) != 0) {
            com.bumptech.glide.d.y0(this.C, spannableString);
        }
        if ((j6 & 12289) != 0) {
            ImageView imageView = this.D;
            com.google.android.play.core.splitinstall.l.Q(imageView, str, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.commonsui.ui.h.swiggy_launcher_icon), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j6 & 12292) != 0) {
            this.E.setMaxHeight(i2);
        }
        if ((j6 & 12304) != 0) {
            com.bumptech.glide.d.y0(this.F, str2);
        }
        if ((j6 & 14336) != 0) {
            this.G.Z(Boolean.valueOf(z4));
        }
        if ((j6 & 12800) != 0) {
            com.facebook.appevents.c.z0(this.H, z);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.H, observableArrayList);
        }
        if (j20 != 0) {
            in.swiggy.android.menupage.bindingadapters.e.o0(this.H, false);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.H, map, true, false, null, null, 0, 0, null, false, null);
        }
        this.G.h();
        this.J.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.G.p() || this.J.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 8192L;
        }
        this.G.t();
        this.J.t();
        C();
    }
}

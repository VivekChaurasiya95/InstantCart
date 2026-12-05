package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.commonapp.databinding.c5;
import in.swiggy.android.commonsui.viewpager.InstaDotPageIndicator;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.DiscountRibbon;
import in.swiggy.android.view.SwiggyViewPager;
import java.util.HashMap;
import java.util.List;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z O;
    public static final SparseIntArray P;
    public final DiscountRibbon A;
    public final View B;
    public final SwiggyViewPager C;
    public final DlsTextView D;
    public final View E;
    public final DlsTextView F;
    public final c5 G;
    public final FrameLayout H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final InstaDotPageIndicator K;
    public final View L;
    public in.swiggy.android.feature.search.srp.improductdescription.b M;
    public long N;
    public final AppBarLayout w;
    public final ImageView x;
    public final LinearLayout y;
    public final in.swiggy.android.commonapp_kit.databinding.d z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        O = zVar;
        zVar.Q(0, new String[]{"layout_cart_error_message"}, new int[]{16}, new int[]{in.swiggy.android.commonapp_kit.d.layout_cart_error_message});
        zVar.Q(13, new String[]{"layout_instamart_view_cart"}, new int[]{15}, new int[]{in.swiggy.android.commonapp.i.layout_instamart_view_cart});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.nested_scroll_view, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(androidx.databinding.g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, O, P);
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        ImageView imageView = (ImageView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        in.swiggy.android.commonapp_kit.databinding.d dVar = (in.swiggy.android.commonapp_kit.databinding.d) objArrX[16];
        DiscountRibbon discountRibbon = (DiscountRibbon) objArrX[5];
        View view2 = (View) objArrX[14];
        SwiggyViewPager swiggyViewPager = (SwiggyViewPager) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[12];
        View view3 = (View) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[11];
        c5 c5Var = (c5) objArrX[15];
        FrameLayout frameLayout = (FrameLayout) objArrX[13];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[8];
        InstaDotPageIndicator instaDotPageIndicator = (InstaDotPageIndicator) objArrX[6];
        View view4 = (View) objArrX[7];
        this.w = appBarLayout;
        this.x = imageView;
        this.y = linearLayout;
        this.z = dVar;
        this.A = discountRibbon;
        this.B = view2;
        this.C = swiggyViewPager;
        this.D = dlsTextView;
        this.E = view3;
        this.F = dlsTextView2;
        this.G = c5Var;
        this.H = frameLayout;
        this.I = dlsTextView3;
        this.J = dlsTextView4;
        this.K = instaDotPageIndicator;
        this.L = view4;
        this.N = -1L;
        appBarLayout.setTag(null);
        imageView.setTag(null);
        linearLayout.setTag(null);
        coordinatorLayout.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        discountRibbon.setTag(null);
        view2.setTag(null);
        swiggyViewPager.setTag(null);
        dlsTextView.setTag(null);
        view3.setTag(null);
        dlsTextView2.setTag(null);
        if (c5Var != null) {
            c5Var.f10148k = this;
        }
        frameLayout.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        instaDotPageIndicator.setTag(null);
        view4.setTag(null);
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32768;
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
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.search.srp.improductdescription.b bVar = (in.swiggy.android.feature.search.srp.improductdescription.b) obj;
        R(2, bVar);
        this.M = bVar;
        synchronized (this) {
            this.N |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0137  */
    /* JADX WARN: Code duplicated, block: B:101:0x013a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:114:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:119:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0173  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c  */
    /* JADX WARN: Code duplicated, block: B:126:0x017f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x018a  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0135 A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.commonsui.viewpager.indicatordots.b bVar;
        int i2;
        int i3;
        in.swiggy.android.feature.search.instamart.h hVar;
        String str;
        int i4;
        int i5;
        int i6;
        String str2;
        String str3;
        List list;
        int size;
        int i7;
        boolean z;
        in.swiggy.android.feature.landing.service.a aVar;
        String str4;
        int i8;
        int i9;
        int i10;
        int i11;
        String str5;
        int i12;
        int i13;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableInt observableInt2;
        ObservableField observableField2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt7;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.feature.search.srp.improductdescription.b bVar2 = this.M;
        if ((131062 & j2) != 0) {
            if ((j2 & 65542) == 0) {
                str2 = null;
            } else {
                ObservableField observableField4 = bVar2 != null ? bVar2.p0 : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 65556) != 0) {
                ObservableField observableField5 = bVar2 != null ? bVar2.V : null;
                j4 = 81924;
                R(4, observableField5);
                str3 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & 65572) != 0) {
                    if (bVar2 != null) {
                        observableField3 = bVar2.R;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        list = (List) observableField3.e();
                    } else {
                        list = null;
                    }
                    size = list != null ? list.size() : 0;
                    if ((j2 & 65604) != 0) {
                        j5 = 73732;
                        if (bVar2 != null) {
                            observableInt7 = bVar2.Y;
                        } else {
                            observableInt7 = null;
                        }
                        R(6, observableInt7);
                        i7 = observableInt7 != null ? observableInt7.b : 0;
                        if ((j2 & 65668) != 0) {
                            if (bVar2 != null) {
                                observableBoolean = bVar2.c0;
                            } else {
                                observableBoolean = null;
                            }
                            j6 = 69636;
                            R(7, observableBoolean);
                            z = observableBoolean != null ? observableBoolean.b : false;
                            if ((j2 & 65540) != 0 || bVar2 == null) {
                                j7 = 67588;
                                aVar = null;
                                hVar = null;
                                bVar = null;
                            } else {
                                aVar = bVar2.e1;
                                hVar = bVar2.C0;
                                j7 = 67588;
                                bVar = bVar2.c1;
                            }
                            if ((j2 & 65796) == 0) {
                                i5 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt6 = bVar2.Q;
                                } else {
                                    observableInt6 = null;
                                }
                                R(8, observableInt6);
                                if (observableInt6 != null) {
                                    i5 = observableInt6.b;
                                } else {
                                    i5 = 0;
                                }
                            }
                            if ((j2 & 66052) == 0) {
                                i6 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt5 = bVar2.W;
                                } else {
                                    observableInt5 = null;
                                }
                                R(9, observableInt5);
                                if (observableInt5 != null) {
                                    i6 = observableInt5.b;
                                } else {
                                    i6 = 0;
                                }
                            }
                            if ((j2 & 66564) != 0) {
                                if (bVar2 != null) {
                                    observableInt4 = bVar2.Z;
                                } else {
                                    observableInt4 = null;
                                }
                                j3 = j2;
                                R(10, observableInt4);
                                i9 = observableInt4 != null ? observableInt4.b : 0;
                                if ((j3 & j7) == 0) {
                                    i10 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt3 = bVar2.X;
                                    } else {
                                        observableInt3 = null;
                                    }
                                    R(11, observableInt3);
                                    if (observableInt3 != null) {
                                        i10 = observableInt3.b;
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                if ((j3 & j6) != 0) {
                                    if (bVar2 != null) {
                                        observableField2 = bVar2.U;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i11 = i9;
                                    R(12, observableField2);
                                    str5 = observableField2 != null ? (String) observableField2.e() : null;
                                    if ((j3 & j5) != 0) {
                                        if (bVar2 != null) {
                                            observableInt2 = bVar2.T;
                                        } else {
                                            observableInt2 = null;
                                        }
                                        str = str5;
                                        R(13, observableInt2);
                                        i12 = observableInt2 != null ? observableInt2.b : 0;
                                        if ((j3 & j4) != 0) {
                                            if (bVar2 != null) {
                                                observableField = bVar2.P;
                                            } else {
                                                observableField = null;
                                            }
                                            i13 = i12;
                                            R(14, observableField);
                                            str4 = observableField != null ? (String) observableField.e() : null;
                                            if ((j3 & 98308) == 0) {
                                                i2 = i11;
                                                i8 = 0;
                                            } else {
                                                if (bVar2 != null) {
                                                    observableInt = bVar2.S;
                                                } else {
                                                    observableInt = null;
                                                }
                                                R(15, observableInt);
                                                if (observableInt != null) {
                                                    i2 = i11;
                                                    i8 = observableInt.b;
                                                } else {
                                                    i2 = i11;
                                                    i8 = 0;
                                                }
                                            }
                                            i4 = i10;
                                            i3 = i13;
                                        } else {
                                            i13 = i12;
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        str = str5;
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i11 = i9;
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                j3 = j2;
                            }
                            if ((j3 & j7) == 0) {
                                i10 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt3 = bVar2.X;
                                } else {
                                    observableInt3 = null;
                                }
                                R(11, observableInt3);
                                if (observableInt3 != null) {
                                    i10 = observableInt3.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (bVar2 != null) {
                                    observableField2 = bVar2.U;
                                } else {
                                    observableField2 = null;
                                }
                                i11 = i9;
                                R(12, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i11 = i9;
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            j6 = 69636;
                        }
                        if ((j2 & 65540) != 0) {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        } else {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        }
                        if ((j2 & 65796) == 0) {
                            i5 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt6 = bVar2.Q;
                            } else {
                                observableInt6 = null;
                            }
                            R(8, observableInt6);
                            if (observableInt6 != null) {
                                i5 = observableInt6.b;
                            } else {
                                i5 = 0;
                            }
                        }
                        if ((j2 & 66052) == 0) {
                            i6 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt5 = bVar2.W;
                            } else {
                                observableInt5 = null;
                            }
                            R(9, observableInt5);
                            if (observableInt5 != null) {
                                i6 = observableInt5.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 66564) != 0) {
                            if (bVar2 != null) {
                                observableInt4 = bVar2.Z;
                            } else {
                                observableInt4 = null;
                            }
                            j3 = j2;
                            R(10, observableInt4);
                            if (observableInt4 != null) {
                            }
                            if ((j3 & j7) == 0) {
                                i10 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt3 = bVar2.X;
                                } else {
                                    observableInt3 = null;
                                }
                                R(11, observableInt3);
                                if (observableInt3 != null) {
                                    i10 = observableInt3.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (bVar2 != null) {
                                    observableField2 = bVar2.U;
                                } else {
                                    observableField2 = null;
                                }
                                i11 = i9;
                                R(12, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i11 = i9;
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j5 = 73732;
                    }
                    if ((j2 & 65668) != 0) {
                        if (bVar2 != null) {
                            observableBoolean = bVar2.c0;
                        } else {
                            observableBoolean = null;
                        }
                        j6 = 69636;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 65540) != 0) {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        } else {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        }
                        if ((j2 & 65796) == 0) {
                            i5 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt6 = bVar2.Q;
                            } else {
                                observableInt6 = null;
                            }
                            R(8, observableInt6);
                            if (observableInt6 != null) {
                                i5 = observableInt6.b;
                            } else {
                                i5 = 0;
                            }
                        }
                        if ((j2 & 66052) == 0) {
                            i6 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt5 = bVar2.W;
                            } else {
                                observableInt5 = null;
                            }
                            R(9, observableInt5);
                            if (observableInt5 != null) {
                                i6 = observableInt5.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 66564) != 0) {
                            if (bVar2 != null) {
                                observableInt4 = bVar2.Z;
                            } else {
                                observableInt4 = null;
                            }
                            j3 = j2;
                            R(10, observableInt4);
                            if (observableInt4 != null) {
                            }
                            if ((j3 & j7) == 0) {
                                i10 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt3 = bVar2.X;
                                } else {
                                    observableInt3 = null;
                                }
                                R(11, observableInt3);
                                if (observableInt3 != null) {
                                    i10 = observableInt3.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (bVar2 != null) {
                                    observableField2 = bVar2.U;
                                } else {
                                    observableField2 = null;
                                }
                                i11 = i9;
                                R(12, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i11 = i9;
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j6 = 69636;
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    list = null;
                }
                if ((j2 & 65604) != 0) {
                    j5 = 73732;
                    if (bVar2 != null) {
                        observableInt7 = bVar2.Y;
                    } else {
                        observableInt7 = null;
                    }
                    R(6, observableInt7);
                    if (observableInt7 != null) {
                    }
                    if ((j2 & 65668) != 0) {
                        if (bVar2 != null) {
                            observableBoolean = bVar2.c0;
                        } else {
                            observableBoolean = null;
                        }
                        j6 = 69636;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 65540) != 0) {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        } else {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        }
                        if ((j2 & 65796) == 0) {
                            i5 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt6 = bVar2.Q;
                            } else {
                                observableInt6 = null;
                            }
                            R(8, observableInt6);
                            if (observableInt6 != null) {
                                i5 = observableInt6.b;
                            } else {
                                i5 = 0;
                            }
                        }
                        if ((j2 & 66052) == 0) {
                            i6 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt5 = bVar2.W;
                            } else {
                                observableInt5 = null;
                            }
                            R(9, observableInt5);
                            if (observableInt5 != null) {
                                i6 = observableInt5.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 66564) != 0) {
                            if (bVar2 != null) {
                                observableInt4 = bVar2.Z;
                            } else {
                                observableInt4 = null;
                            }
                            j3 = j2;
                            R(10, observableInt4);
                            if (observableInt4 != null) {
                            }
                            if ((j3 & j7) == 0) {
                                i10 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt3 = bVar2.X;
                                } else {
                                    observableInt3 = null;
                                }
                                R(11, observableInt3);
                                if (observableInt3 != null) {
                                    i10 = observableInt3.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (bVar2 != null) {
                                    observableField2 = bVar2.U;
                                } else {
                                    observableField2 = null;
                                }
                                i11 = i9;
                                R(12, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i11 = i9;
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j6 = 69636;
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j5 = 73732;
                }
                if ((j2 & 65668) != 0) {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.c0;
                    } else {
                        observableBoolean = null;
                    }
                    j6 = 69636;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j6 = 69636;
                }
                if ((j2 & 65540) != 0) {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                } else {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                }
                if ((j2 & 65796) == 0) {
                    i5 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt6 = bVar2.Q;
                    } else {
                        observableInt6 = null;
                    }
                    R(8, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 66052) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt5 = bVar2.W;
                    } else {
                        observableInt5 = null;
                    }
                    R(9, observableInt5);
                    if (observableInt5 != null) {
                        i6 = observableInt5.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 66564) != 0) {
                    if (bVar2 != null) {
                        observableInt4 = bVar2.Z;
                    } else {
                        observableInt4 = null;
                    }
                    j3 = j2;
                    R(10, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    i10 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(11, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.U;
                    } else {
                        observableField2 = null;
                    }
                    i11 = i9;
                    R(12, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i11 = i9;
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                j4 = 81924;
            }
            if ((j2 & 65572) != 0) {
                if (bVar2 != null) {
                    observableField3 = bVar2.R;
                } else {
                    observableField3 = null;
                }
                R(5, observableField3);
                if (observableField3 != null) {
                    list = (List) observableField3.e();
                } else {
                    list = null;
                }
                if (list != null) {
                }
                if ((j2 & 65604) != 0) {
                    j5 = 73732;
                    if (bVar2 != null) {
                        observableInt7 = bVar2.Y;
                    } else {
                        observableInt7 = null;
                    }
                    R(6, observableInt7);
                    if (observableInt7 != null) {
                    }
                    if ((j2 & 65668) != 0) {
                        if (bVar2 != null) {
                            observableBoolean = bVar2.c0;
                        } else {
                            observableBoolean = null;
                        }
                        j6 = 69636;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 65540) != 0) {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        } else {
                            j7 = 67588;
                            aVar = null;
                            hVar = null;
                            bVar = null;
                        }
                        if ((j2 & 65796) == 0) {
                            i5 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt6 = bVar2.Q;
                            } else {
                                observableInt6 = null;
                            }
                            R(8, observableInt6);
                            if (observableInt6 != null) {
                                i5 = observableInt6.b;
                            } else {
                                i5 = 0;
                            }
                        }
                        if ((j2 & 66052) == 0) {
                            i6 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt5 = bVar2.W;
                            } else {
                                observableInt5 = null;
                            }
                            R(9, observableInt5);
                            if (observableInt5 != null) {
                                i6 = observableInt5.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 66564) != 0) {
                            if (bVar2 != null) {
                                observableInt4 = bVar2.Z;
                            } else {
                                observableInt4 = null;
                            }
                            j3 = j2;
                            R(10, observableInt4);
                            if (observableInt4 != null) {
                            }
                            if ((j3 & j7) == 0) {
                                i10 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt3 = bVar2.X;
                                } else {
                                    observableInt3 = null;
                                }
                                R(11, observableInt3);
                                if (observableInt3 != null) {
                                    i10 = observableInt3.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                            if ((j3 & j6) != 0) {
                                if (bVar2 != null) {
                                    observableField2 = bVar2.U;
                                } else {
                                    observableField2 = null;
                                }
                                i11 = i9;
                                R(12, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (bVar2 != null) {
                                        observableInt2 = bVar2.T;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str = str5;
                                    R(13, observableInt2);
                                    if (observableInt2 != null) {
                                    }
                                    if ((j3 & j4) != 0) {
                                        if (bVar2 != null) {
                                            observableField = bVar2.P;
                                        } else {
                                            observableField = null;
                                        }
                                        i13 = i12;
                                        R(14, observableField);
                                        if (observableField != null) {
                                        }
                                        if ((j3 & 98308) == 0) {
                                            i2 = i11;
                                            i8 = 0;
                                        } else {
                                            if (bVar2 != null) {
                                                observableInt = bVar2.S;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(15, observableInt);
                                            if (observableInt != null) {
                                                i2 = i11;
                                                i8 = observableInt.b;
                                            } else {
                                                i2 = i11;
                                                i8 = 0;
                                            }
                                        }
                                        i4 = i10;
                                        i3 = i13;
                                    } else {
                                        i13 = i12;
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    str = str5;
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i11 = i9;
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j6 = 69636;
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j5 = 73732;
                }
                if ((j2 & 65668) != 0) {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.c0;
                    } else {
                        observableBoolean = null;
                    }
                    j6 = 69636;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j6 = 69636;
                }
                if ((j2 & 65540) != 0) {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                } else {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                }
                if ((j2 & 65796) == 0) {
                    i5 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt6 = bVar2.Q;
                    } else {
                        observableInt6 = null;
                    }
                    R(8, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 66052) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt5 = bVar2.W;
                    } else {
                        observableInt5 = null;
                    }
                    R(9, observableInt5);
                    if (observableInt5 != null) {
                        i6 = observableInt5.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 66564) != 0) {
                    if (bVar2 != null) {
                        observableInt4 = bVar2.Z;
                    } else {
                        observableInt4 = null;
                    }
                    j3 = j2;
                    R(10, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    i10 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(11, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.U;
                    } else {
                        observableField2 = null;
                    }
                    i11 = i9;
                    R(12, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i11 = i9;
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                list = null;
            }
            if ((j2 & 65604) != 0) {
                j5 = 73732;
                if (bVar2 != null) {
                    observableInt7 = bVar2.Y;
                } else {
                    observableInt7 = null;
                }
                R(6, observableInt7);
                if (observableInt7 != null) {
                }
                if ((j2 & 65668) != 0) {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.c0;
                    } else {
                        observableBoolean = null;
                    }
                    j6 = 69636;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 65540) != 0) {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    } else {
                        j7 = 67588;
                        aVar = null;
                        hVar = null;
                        bVar = null;
                    }
                    if ((j2 & 65796) == 0) {
                        i5 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt6 = bVar2.Q;
                        } else {
                            observableInt6 = null;
                        }
                        R(8, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 66052) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt5 = bVar2.W;
                        } else {
                            observableInt5 = null;
                        }
                        R(9, observableInt5);
                        if (observableInt5 != null) {
                            i6 = observableInt5.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 66564) != 0) {
                        if (bVar2 != null) {
                            observableInt4 = bVar2.Z;
                        } else {
                            observableInt4 = null;
                        }
                        j3 = j2;
                        R(10, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j3 & j7) == 0) {
                            i10 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt3 = bVar2.X;
                            } else {
                                observableInt3 = null;
                            }
                            R(11, observableInt3);
                            if (observableInt3 != null) {
                                i10 = observableInt3.b;
                            } else {
                                i10 = 0;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (bVar2 != null) {
                                observableField2 = bVar2.U;
                            } else {
                                observableField2 = null;
                            }
                            i11 = i9;
                            R(12, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (bVar2 != null) {
                                    observableInt2 = bVar2.T;
                                } else {
                                    observableInt2 = null;
                                }
                                str = str5;
                                R(13, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j4) != 0) {
                                    if (bVar2 != null) {
                                        observableField = bVar2.P;
                                    } else {
                                        observableField = null;
                                    }
                                    i13 = i12;
                                    R(14, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j3 & 98308) == 0) {
                                        i2 = i11;
                                        i8 = 0;
                                    } else {
                                        if (bVar2 != null) {
                                            observableInt = bVar2.S;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(15, observableInt);
                                        if (observableInt != null) {
                                            i2 = i11;
                                            i8 = observableInt.b;
                                        } else {
                                            i2 = i11;
                                            i8 = 0;
                                        }
                                    }
                                    i4 = i10;
                                    i3 = i13;
                                } else {
                                    i13 = i12;
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                str = str5;
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i11 = i9;
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j6 = 69636;
                }
                if ((j2 & 65540) != 0) {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                } else {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                }
                if ((j2 & 65796) == 0) {
                    i5 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt6 = bVar2.Q;
                    } else {
                        observableInt6 = null;
                    }
                    R(8, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 66052) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt5 = bVar2.W;
                    } else {
                        observableInt5 = null;
                    }
                    R(9, observableInt5);
                    if (observableInt5 != null) {
                        i6 = observableInt5.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 66564) != 0) {
                    if (bVar2 != null) {
                        observableInt4 = bVar2.Z;
                    } else {
                        observableInt4 = null;
                    }
                    j3 = j2;
                    R(10, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    i10 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(11, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.U;
                    } else {
                        observableField2 = null;
                    }
                    i11 = i9;
                    R(12, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i11 = i9;
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                j5 = 73732;
            }
            if ((j2 & 65668) != 0) {
                if (bVar2 != null) {
                    observableBoolean = bVar2.c0;
                } else {
                    observableBoolean = null;
                }
                j6 = 69636;
                R(7, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & 65540) != 0) {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                } else {
                    j7 = 67588;
                    aVar = null;
                    hVar = null;
                    bVar = null;
                }
                if ((j2 & 65796) == 0) {
                    i5 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt6 = bVar2.Q;
                    } else {
                        observableInt6 = null;
                    }
                    R(8, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 66052) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt5 = bVar2.W;
                    } else {
                        observableInt5 = null;
                    }
                    R(9, observableInt5);
                    if (observableInt5 != null) {
                        i6 = observableInt5.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 66564) != 0) {
                    if (bVar2 != null) {
                        observableInt4 = bVar2.Z;
                    } else {
                        observableInt4 = null;
                    }
                    j3 = j2;
                    R(10, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j3 & j7) == 0) {
                        i10 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt3 = bVar2.X;
                        } else {
                            observableInt3 = null;
                        }
                        R(11, observableInt3);
                        if (observableInt3 != null) {
                            i10 = observableInt3.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (bVar2 != null) {
                            observableField2 = bVar2.U;
                        } else {
                            observableField2 = null;
                        }
                        i11 = i9;
                        R(12, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (bVar2 != null) {
                                observableInt2 = bVar2.T;
                            } else {
                                observableInt2 = null;
                            }
                            str = str5;
                            R(13, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j4) != 0) {
                                if (bVar2 != null) {
                                    observableField = bVar2.P;
                                } else {
                                    observableField = null;
                                }
                                i13 = i12;
                                R(14, observableField);
                                if (observableField != null) {
                                }
                                if ((j3 & 98308) == 0) {
                                    i2 = i11;
                                    i8 = 0;
                                } else {
                                    if (bVar2 != null) {
                                        observableInt = bVar2.S;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(15, observableInt);
                                    if (observableInt != null) {
                                        i2 = i11;
                                        i8 = observableInt.b;
                                    } else {
                                        i2 = i11;
                                        i8 = 0;
                                    }
                                }
                                i4 = i10;
                                i3 = i13;
                            } else {
                                i13 = i12;
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            str = str5;
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i11 = i9;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) == 0) {
                    i10 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(11, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.U;
                    } else {
                        observableField2 = null;
                    }
                    i11 = i9;
                    R(12, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i11 = i9;
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                j6 = 69636;
            }
            if ((j2 & 65540) != 0) {
                j7 = 67588;
                aVar = null;
                hVar = null;
                bVar = null;
            } else {
                j7 = 67588;
                aVar = null;
                hVar = null;
                bVar = null;
            }
            if ((j2 & 65796) == 0) {
                i5 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt6 = bVar2.Q;
                } else {
                    observableInt6 = null;
                }
                R(8, observableInt6);
                if (observableInt6 != null) {
                    i5 = observableInt6.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 66052) == 0) {
                i6 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt5 = bVar2.W;
                } else {
                    observableInt5 = null;
                }
                R(9, observableInt5);
                if (observableInt5 != null) {
                    i6 = observableInt5.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 66564) != 0) {
                if (bVar2 != null) {
                    observableInt4 = bVar2.Z;
                } else {
                    observableInt4 = null;
                }
                j3 = j2;
                R(10, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j3 & j7) == 0) {
                    i10 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt3 = bVar2.X;
                    } else {
                        observableInt3 = null;
                    }
                    R(11, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (bVar2 != null) {
                        observableField2 = bVar2.U;
                    } else {
                        observableField2 = null;
                    }
                    i11 = i9;
                    R(12, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar2 != null) {
                            observableInt2 = bVar2.T;
                        } else {
                            observableInt2 = null;
                        }
                        str = str5;
                        R(13, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j4) != 0) {
                            if (bVar2 != null) {
                                observableField = bVar2.P;
                            } else {
                                observableField = null;
                            }
                            i13 = i12;
                            R(14, observableField);
                            if (observableField != null) {
                            }
                            if ((j3 & 98308) == 0) {
                                i2 = i11;
                                i8 = 0;
                            } else {
                                if (bVar2 != null) {
                                    observableInt = bVar2.S;
                                } else {
                                    observableInt = null;
                                }
                                R(15, observableInt);
                                if (observableInt != null) {
                                    i2 = i11;
                                    i8 = observableInt.b;
                                } else {
                                    i2 = i11;
                                    i8 = 0;
                                }
                            }
                            i4 = i10;
                            i3 = i13;
                        } else {
                            i13 = i12;
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        str = str5;
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i11 = i9;
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                j3 = j2;
            }
            if ((j3 & j7) == 0) {
                i10 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt3 = bVar2.X;
                } else {
                    observableInt3 = null;
                }
                R(11, observableInt3);
                if (observableInt3 != null) {
                    i10 = observableInt3.b;
                } else {
                    i10 = 0;
                }
            }
            if ((j3 & j6) != 0) {
                if (bVar2 != null) {
                    observableField2 = bVar2.U;
                } else {
                    observableField2 = null;
                }
                i11 = i9;
                R(12, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableInt2 = bVar2.T;
                    } else {
                        observableInt2 = null;
                    }
                    str = str5;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j4) != 0) {
                        if (bVar2 != null) {
                            observableField = bVar2.P;
                        } else {
                            observableField = null;
                        }
                        i13 = i12;
                        R(14, observableField);
                        if (observableField != null) {
                        }
                        if ((j3 & 98308) == 0) {
                            i2 = i11;
                            i8 = 0;
                        } else {
                            if (bVar2 != null) {
                                observableInt = bVar2.S;
                            } else {
                                observableInt = null;
                            }
                            R(15, observableInt);
                            if (observableInt != null) {
                                i2 = i11;
                                i8 = observableInt.b;
                            } else {
                                i2 = i11;
                                i8 = 0;
                            }
                        }
                        i4 = i10;
                        i3 = i13;
                    } else {
                        i13 = i12;
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    str = str5;
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                i11 = i9;
            }
            if ((j3 & j5) != 0) {
                if (bVar2 != null) {
                    observableInt2 = bVar2.T;
                } else {
                    observableInt2 = null;
                }
                str = str5;
                R(13, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & j4) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.P;
                    } else {
                        observableField = null;
                    }
                    i13 = i12;
                    R(14, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & 98308) == 0) {
                        i2 = i11;
                        i8 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.S;
                        } else {
                            observableInt = null;
                        }
                        R(15, observableInt);
                        if (observableInt != null) {
                            i2 = i11;
                            i8 = observableInt.b;
                        } else {
                            i2 = i11;
                            i8 = 0;
                        }
                    }
                    i4 = i10;
                    i3 = i13;
                } else {
                    i13 = i12;
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                str = str5;
            }
            if ((j3 & j4) != 0) {
                if (bVar2 != null) {
                    observableField = bVar2.P;
                } else {
                    observableField = null;
                }
                i13 = i12;
                R(14, observableField);
                if (observableField != null) {
                }
                if ((j3 & 98308) == 0) {
                    i2 = i11;
                    i8 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.S;
                    } else {
                        observableInt = null;
                    }
                    R(15, observableInt);
                    if (observableInt != null) {
                        i2 = i11;
                        i8 = observableInt.b;
                    } else {
                        i2 = i11;
                        i8 = 0;
                    }
                }
                i4 = i10;
                i3 = i13;
            } else {
                i13 = i12;
            }
            if ((j3 & 98308) == 0) {
                i2 = i11;
                i8 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt = bVar2.S;
                } else {
                    observableInt = null;
                }
                R(15, observableInt);
                if (observableInt != null) {
                    i2 = i11;
                    i8 = observableInt.b;
                } else {
                    i2 = i11;
                    i8 = 0;
                }
            }
            i4 = i10;
            i3 = i13;
        } else {
            j3 = j2;
            j4 = 81924;
            j5 = 73732;
            j6 = 69636;
            j7 = 67588;
            bVar = null;
            i2 = 0;
            i3 = 0;
            hVar = null;
            str = null;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            str2 = null;
            str3 = null;
            list = null;
            size = 0;
            i7 = 0;
            z = false;
            aVar = null;
            str4 = null;
            i8 = 0;
        }
        long j8 = j3 & 65536;
        HashMap map = j8 != 0 ? (HashMap) in.swiggy.android.mvvm.q.f57886d.getF87262a() : null;
        String str6 = str;
        if (j8 != 0) {
            kotlin.jvm.internal.u.g(this.w, true, false);
            com.bumptech.glide.d.v0(this.B);
            in.swiggy.android.dish.dishviewmodels.s.c0(this.C, map);
            SwiggyViewPager swiggyViewPager = this.C;
            swiggyViewPager.getClass();
            swiggyViewPager.setOffscreenPageLimit(5);
        }
        if ((j3 & 65540) != 0) {
            com.facebook.appevents.c.o0(this.x, aVar);
            this.C.b(bVar);
            this.G.Z(hVar);
        }
        if ((j3 & 66564) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.y, i2);
        }
        if ((j3 & 65668) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.m0(this.z.f10142e, z);
        }
        if ((j3 & 65542) != 0) {
            this.z.Z(str2);
        }
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.A, i3);
        }
        if ((j3 & j4) != 0) {
            DiscountRibbon discountRibbon = this.A;
            discountRibbon.getClass();
            str4.getClass();
            if (!StringsKt.T(str4)) {
                List listI = new Regex("\\s+").i(StringsKt.u0(str4).toString());
                String str7 = (String) listI.get(0);
                IntRange intRange = new IntRange(0, Math.min(3, str7.length() - 1), 1);
                discountRibbon.setValue(intRange.isEmpty() ? "" : str7.substring(0, intRange.b + 1));
                String str8 = (String) listI.get(1);
                IntRange intRange2 = new IntRange(0, Math.min(2, str8.length() - 1), 1);
                discountRibbon.setText(intRange2.isEmpty() ? "" : str8.substring(0, intRange2.b + 1));
            }
        }
        if ((j3 & 65796) != 0) {
            DiscountRibbon discountRibbon2 = this.A;
            discountRibbon2.getClass();
            discountRibbon2.setRibbonBackgroundColor(i5);
        }
        if ((j3 & 65572) != 0) {
            in.swiggy.android.dish.dishviewmodels.s.b0(this.C, list);
            InstaDotPageIndicator instaDotPageIndicator = this.K;
            instaDotPageIndicator.getClass();
            instaDotPageIndicator.setNoOfPages(size);
        }
        if ((j3 & 65556) != 0) {
            com.bumptech.glide.d.y0(this.D, str3);
        }
        if ((j3 & j7) != 0) {
            int i14 = i4;
            kotlin.jvm.internal.m.d(this.D, i14);
            kotlin.jvm.internal.m.d(this.E, i14);
            kotlin.jvm.internal.m.d(this.F, i14);
        }
        if ((j3 & 65604) != 0) {
            kotlin.jvm.internal.m.e0(this.G.f10142e, i7);
        }
        if ((j3 & j6) != 0) {
            com.bumptech.glide.d.y0(this.I, str6);
        }
        if ((j3 & 66052) != 0) {
            int i15 = i6;
            kotlin.jvm.internal.m.d(this.I, i15);
            kotlin.jvm.internal.m.d(this.J, i15);
            kotlin.jvm.internal.m.d(this.L, i15);
        }
        if ((j3 & 98308) != 0) {
            InstaDotPageIndicator instaDotPageIndicator2 = this.K;
            instaDotPageIndicator2.getClass();
            instaDotPageIndicator2.c(i8);
        }
        this.G.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.N != 0) {
                    return true;
                }
                return this.G.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = 65536L;
        }
        this.G.t();
        this.z.t();
        C();
    }
}

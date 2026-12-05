package in.swiggy.android.dash.databinding;

import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.maps.MapView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends androidx.databinding.z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final RecyclerView A;
    public final View B;
    public in.swiggy.android.dash.tracking.n C;
    public final View D;
    public final ImageView E;
    public final m0 F;
    public final TextView G;
    public final IconTextView H;
    public com.example.widget_inline_filters.databinding.b I;
    public long J;
    public final LinearLayout w;
    public final n0 x;
    public final MapView y;
    public final AdvancedToolbar z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        K = zVar;
        zVar.Q(0, new String[]{"layout_tracking_header"}, new int[]{10}, new int[]{in.swiggy.android.dash.i.layout_tracking_header});
        zVar.Q(4, new String[]{"layout_track_eta_layout"}, new int[]{11}, new int[]{in.swiggy.android.dash.i.layout_track_eta_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.map, 12);
        sparseIntArray.put(in.swiggy.android.dash.h.generic_tooltip, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, K, L);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        n0 n0Var = (n0) objArrX[10];
        MapView mapView = (MapView) objArrX[12];
        AdvancedToolbar advancedToolbar = (AdvancedToolbar) objArrX[1];
        RecyclerView recyclerView = (RecyclerView) objArrX[5];
        View view2 = (View) objArrX[9];
        this.w = linearLayout;
        this.x = n0Var;
        this.y = mapView;
        this.z = advancedToolbar;
        this.A = recyclerView;
        this.B = view2;
        this.J = -1L;
        coordinatorLayout.setTag(null);
        linearLayout.setTag(null);
        if (n0Var != null) {
            n0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        View view3 = (View) objArrX[2];
        this.D = view3;
        view3.setTag(null);
        ImageView imageView = (ImageView) objArrX[3];
        this.E = imageView;
        imageView.setTag(null);
        m0 m0Var = (m0) objArrX[11];
        this.F = m0Var;
        if (m0Var != null) {
            m0Var.f10148k = this;
        }
        TextView textView = (TextView) objArrX[7];
        this.G = textView;
        textView.setTag(null);
        IconTextView iconTextView = (IconTextView) objArrX[8];
        this.H = iconTextView;
        iconTextView.setTag(null);
        advancedToolbar.setTag(null);
        recyclerView.setTag(null);
        view2.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32768;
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
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.dash.tracking.n) obj;
        synchronized (this) {
            this.J |= 65536;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0172  */
    /* JADX WARN: Code duplicated, block: B:103:0x0175  */
    /* JADX WARN: Code duplicated, block: B:105:0x0178  */
    /* JADX WARN: Code duplicated, block: B:106:0x017b  */
    /* JADX WARN: Code duplicated, block: B:107:0x017d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x018b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0192  */
    /* JADX WARN: Code duplicated, block: B:116:0x0199  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:149:0x0200  */
    /* JADX WARN: Code duplicated, block: B:153:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x020b  */
    /* JADX WARN: Code duplicated, block: B:155:0x020e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0216  */
    /* JADX WARN: Code duplicated, block: B:160:0x023b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:76:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    /* JADX WARN: Code duplicated, block: B:85:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:92:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        int i2;
        String str2;
        int i3;
        int i4;
        int i5;
        boolean z;
        in.swiggy.android.dash.tracking.header.a aVar;
        String str3;
        Drawable drawable;
        String str4;
        ObservableArrayList observableArrayList;
        int i6;
        com.example.widget_inline_filters.databinding.b bVar;
        in.swiggy.android.dash.tracking.header.b bVar2;
        int i7;
        int i8;
        in.swiggy.android.dash.tracking.m mVar;
        int i9;
        boolean z2;
        boolean z3;
        int i10;
        boolean z4;
        Drawable drawable2;
        String str5;
        int i11;
        int iF;
        int i12;
        boolean z5;
        boolean z6;
        int iF2;
        int iF3;
        ObservableArrayList observableArrayList2;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        Integer num2;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num3;
        ObservableField observableField6;
        ObservableField observableField7;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.dash.tracking.n nVar = this.C;
        char c2 = 1;
        if ((262139 & j2) != 0) {
            if ((j2 & 196609) == 0) {
                str3 = null;
            } else {
                ObservableField observableField8 = nVar != null ? nVar.f40957l : null;
                R(0, observableField8);
                if (observableField8 != null) {
                    str3 = (String) observableField8.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 196610) == 0) {
                i10 = 0;
            } else {
                ObservableInt observableInt2 = nVar != null ? nVar.W : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i10 = observableInt2.b;
                } else {
                    i10 = 0;
                }
            }
            if ((j2 & 196608) == 0 || nVar == null) {
                j4 = 204800;
                j5 = 200704;
                j6 = 198656;
                i4 = 0;
                i6 = 0;
                aVar = null;
                bVar = null;
                bVar2 = null;
                mVar = null;
            } else {
                j4 = 204800;
                bVar = this.I;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(25);
                    this.I = bVar;
                }
                bVar.b = nVar;
                bVar2 = nVar.H0;
                j5 = 200704;
                i4 = nVar.Z.b;
                i6 = nVar.e0;
                j6 = 198656;
                mVar = nVar.G0;
                aVar = nVar.I0;
            }
            if ((j2 & 197120) != 0) {
                MapViewModel mapViewModel = nVar != null ? nVar.R : null;
                ObservableBoolean observableBoolean3 = mapViewModel != null ? mapViewModel.f41305k : null;
                R(9, observableBoolean3);
                z4 = !(observableBoolean3 != null ? observableBoolean3.b : false);
            } else {
                z4 = false;
            }
            if ((j2 & 229384) != 0) {
                if (nVar != null) {
                    observableField7 = nVar.a0;
                    observableField6 = nVar.b0;
                } else {
                    observableField6 = null;
                    observableField7 = null;
                }
                R(3, observableField7);
                R(15, observableField6);
                str5 = observableField7 != null ? (String) observableField7.e() : null;
                drawable2 = observableField6 != null ? (Drawable) observableField6.e() : null;
            } else {
                drawable2 = null;
                str5 = null;
            }
            if ((j2 & 196624) != 0) {
                ObservableInt observableInt3 = nVar != null ? nVar.Z : null;
                j3 = j2;
                R(4, observableInt3);
                i11 = observableInt3 != null ? observableInt3.b : 0;
                if ((j3 & 196640) != 0) {
                    if (nVar != null) {
                        observableField5 = nVar.n0;
                    } else {
                        observableField5 = null;
                    }
                    R(5, observableField5);
                    if (observableField5 != null) {
                        num3 = (Integer) observableField5.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    iF = 0;
                }
                if ((j3 & 196672) != 0) {
                    if (nVar != null) {
                        observableField4 = nVar.f40947a;
                    } else {
                        observableField4 = null;
                    }
                    i12 = i11;
                    R(6, observableField4);
                    str2 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j3 & 197760) != 0) {
                        if (nVar != null) {
                            observableBoolean2 = nVar.j0;
                            observableBoolean = nVar.k0;
                        } else {
                            observableBoolean = null;
                            observableBoolean2 = null;
                        }
                        i5 = iF;
                        R(7, observableBoolean2);
                        R(10, observableBoolean);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        } else {
                            z6 = false;
                        }
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    } else {
                        str2 = str2;
                        i5 = iF;
                        z5 = false;
                        z6 = false;
                    }
                    if ((j3 & 196864) != 0) {
                        if (nVar != null) {
                            observableField3 = nVar.m0;
                        } else {
                            observableField3 = null;
                        }
                        R(8, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF2 = androidx.databinding.z.F(num2);
                    } else {
                        iF2 = 0;
                    }
                    if ((j3 & j6) != 0) {
                        if (nVar != null) {
                            observableField2 = nVar.c0;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF3 = androidx.databinding.z.F(num);
                    } else {
                        iF3 = 0;
                    }
                    if ((j3 & j5) != 0) {
                        if (nVar != null) {
                            observableArrayList2 = nVar.F;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(12, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            observableInt = nVar.T;
                        } else {
                            observableInt = null;
                        }
                        z3 = z6;
                        R(13, observableInt);
                        int i13 = observableInt != null ? observableInt.b : 0;
                        if ((j3 & 212992) == 0) {
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                            str = null;
                        } else {
                            if (nVar != null) {
                                observableField = nVar.l0;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                str4 = str5;
                                observableArrayList = observableArrayList2;
                            } else {
                                str4 = str5;
                                observableArrayList = observableArrayList2;
                                str = null;
                            }
                        }
                        i8 = i10;
                        drawable = drawable2;
                        z = z4;
                        i3 = iF2;
                        z2 = z5;
                        i9 = i12;
                        i7 = i13;
                        i2 = iF3;
                    } else {
                        z3 = z6;
                    }
                    if ((j3 & 212992) == 0) {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.l0;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                        } else {
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                            str = null;
                        }
                    }
                    i8 = i10;
                    drawable = drawable2;
                    z = z4;
                    i3 = iF2;
                    z2 = z5;
                    i9 = i12;
                    i7 = i13;
                    i2 = iF3;
                } else {
                    i12 = i11;
                }
                if ((j3 & 197760) != 0) {
                    if (nVar != null) {
                        observableBoolean2 = nVar.j0;
                        observableBoolean = nVar.k0;
                    } else {
                        observableBoolean = null;
                        observableBoolean2 = null;
                    }
                    i5 = iF;
                    R(7, observableBoolean2);
                    R(10, observableBoolean);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                } else {
                    str2 = str2;
                    i5 = iF;
                    z5 = false;
                    z6 = false;
                }
                if ((j3 & 196864) != 0) {
                    if (nVar != null) {
                        observableField3 = nVar.m0;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF2 = androidx.databinding.z.F(num2);
                } else {
                    iF2 = 0;
                }
                if ((j3 & j6) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.c0;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF3 = androidx.databinding.z.F(num);
                } else {
                    iF3 = 0;
                }
                if ((j3 & j5) != 0) {
                    if (nVar != null) {
                        observableArrayList2 = nVar.F;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        observableInt = nVar.T;
                    } else {
                        observableInt = null;
                    }
                    z3 = z6;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 212992) == 0) {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.l0;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                        } else {
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                            str = null;
                        }
                    }
                    i8 = i10;
                    drawable = drawable2;
                    z = z4;
                    i3 = iF2;
                    z2 = z5;
                    i9 = i12;
                    i7 = i13;
                    i2 = iF3;
                } else {
                    z3 = z6;
                }
                if ((j3 & 212992) == 0) {
                    str4 = str5;
                    observableArrayList = observableArrayList2;
                    str = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.l0;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                    } else {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    }
                }
                i8 = i10;
                drawable = drawable2;
                z = z4;
                i3 = iF2;
                z2 = z5;
                i9 = i12;
                i7 = i13;
                i2 = iF3;
            } else {
                j3 = j2;
            }
            if ((j3 & 196640) != 0) {
                if (nVar != null) {
                    observableField5 = nVar.n0;
                } else {
                    observableField5 = null;
                }
                R(5, observableField5);
                if (observableField5 != null) {
                    num3 = (Integer) observableField5.e();
                } else {
                    num3 = null;
                }
                iF = androidx.databinding.z.F(num3);
            } else {
                iF = 0;
            }
            if ((j3 & 196672) != 0) {
                if (nVar != null) {
                    observableField4 = nVar.f40947a;
                } else {
                    observableField4 = null;
                }
                i12 = i11;
                R(6, observableField4);
                if (observableField4 != null) {
                }
                if ((j3 & 197760) != 0) {
                    if (nVar != null) {
                        observableBoolean2 = nVar.j0;
                        observableBoolean = nVar.k0;
                    } else {
                        observableBoolean = null;
                        observableBoolean2 = null;
                    }
                    i5 = iF;
                    R(7, observableBoolean2);
                    R(10, observableBoolean);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                } else {
                    str2 = str2;
                    i5 = iF;
                    z5 = false;
                    z6 = false;
                }
                if ((j3 & 196864) != 0) {
                    if (nVar != null) {
                        observableField3 = nVar.m0;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF2 = androidx.databinding.z.F(num2);
                } else {
                    iF2 = 0;
                }
                if ((j3 & j6) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.c0;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF3 = androidx.databinding.z.F(num);
                } else {
                    iF3 = 0;
                }
                if ((j3 & j5) != 0) {
                    if (nVar != null) {
                        observableArrayList2 = nVar.F;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(12, observableArrayList2);
                } else {
                    observableArrayList2 = null;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        observableInt = nVar.T;
                    } else {
                        observableInt = null;
                    }
                    z3 = z6;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 212992) == 0) {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.l0;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                        } else {
                            str4 = str5;
                            observableArrayList = observableArrayList2;
                            str = null;
                        }
                    }
                    i8 = i10;
                    drawable = drawable2;
                    z = z4;
                    i3 = iF2;
                    z2 = z5;
                    i9 = i12;
                    i7 = i13;
                    i2 = iF3;
                } else {
                    z3 = z6;
                }
                if ((j3 & 212992) == 0) {
                    str4 = str5;
                    observableArrayList = observableArrayList2;
                    str = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.l0;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                    } else {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    }
                }
                i8 = i10;
                drawable = drawable2;
                z = z4;
                i3 = iF2;
                z2 = z5;
                i9 = i12;
                i7 = i13;
                i2 = iF3;
            } else {
                i12 = i11;
            }
            if ((j3 & 197760) != 0) {
                if (nVar != null) {
                    observableBoolean2 = nVar.j0;
                    observableBoolean = nVar.k0;
                } else {
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                i5 = iF;
                R(7, observableBoolean2);
                R(10, observableBoolean);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = false;
                }
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
            } else {
                str2 = str2;
                i5 = iF;
                z5 = false;
                z6 = false;
            }
            if ((j3 & 196864) != 0) {
                if (nVar != null) {
                    observableField3 = nVar.m0;
                } else {
                    observableField3 = null;
                }
                R(8, observableField3);
                if (observableField3 != null) {
                    num2 = (Integer) observableField3.e();
                } else {
                    num2 = null;
                }
                iF2 = androidx.databinding.z.F(num2);
            } else {
                iF2 = 0;
            }
            if ((j3 & j6) != 0) {
                if (nVar != null) {
                    observableField2 = nVar.c0;
                } else {
                    observableField2 = null;
                }
                R(11, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF3 = androidx.databinding.z.F(num);
            } else {
                iF3 = 0;
            }
            if ((j3 & j5) != 0) {
                if (nVar != null) {
                    observableArrayList2 = nVar.F;
                } else {
                    observableArrayList2 = null;
                }
                T(12, observableArrayList2);
            } else {
                observableArrayList2 = null;
            }
            if ((j3 & j4) != 0) {
                if (nVar != null) {
                    observableInt = nVar.T;
                } else {
                    observableInt = null;
                }
                z3 = z6;
                R(13, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & 212992) == 0) {
                    str4 = str5;
                    observableArrayList = observableArrayList2;
                    str = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.l0;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                    } else {
                        str4 = str5;
                        observableArrayList = observableArrayList2;
                        str = null;
                    }
                }
                i8 = i10;
                drawable = drawable2;
                z = z4;
                i3 = iF2;
                z2 = z5;
                i9 = i12;
                i7 = i13;
                i2 = iF3;
            } else {
                z3 = z6;
            }
            if ((j3 & 212992) == 0) {
                str4 = str5;
                observableArrayList = observableArrayList2;
                str = null;
            } else {
                if (nVar != null) {
                    observableField = nVar.l0;
                } else {
                    observableField = null;
                }
                R(14, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    str4 = str5;
                    observableArrayList = observableArrayList2;
                } else {
                    str4 = str5;
                    observableArrayList = observableArrayList2;
                    str = null;
                }
            }
            i8 = i10;
            drawable = drawable2;
            z = z4;
            i3 = iF2;
            z2 = z5;
            i9 = i12;
            i7 = i13;
            i2 = iF3;
        } else {
            j3 = j2;
            c2 = 1;
            j4 = 204800;
            j5 = 200704;
            j6 = 198656;
            str = null;
            i2 = 0;
            str2 = null;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z = false;
            aVar = null;
            str3 = null;
            drawable = null;
            str4 = null;
            observableArrayList = null;
            i6 = 0;
            bVar = null;
            bVar2 = null;
            i7 = 0;
            i8 = 0;
            mVar = null;
            i9 = 0;
            z2 = false;
            z3 = false;
        }
        long j7 = j3 & 131072;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40768d.getF87262a() : null;
        if ((j3 & 196608) != 0) {
            kotlin.jvm.internal.m.e0(this.w, i4);
            com.facebook.appevents.c.o0(this.w, bVar);
            this.x.Z(bVar2);
            in.swiggy.android.network.interceptors.v.A(this.E, i6);
            this.F.Z(aVar);
            RecyclerView recyclerView = this.A;
            recyclerView.getClass();
            mVar.getClass();
            recyclerView.l(new androidx.recyclerview.widget.u(mVar, 3));
        }
        if ((j3 & 196864) != 0) {
            kotlin.jvm.internal.m.Y(this.w, i3);
        }
        if ((j3 & 197760) != 0) {
            LinearLayout linearLayout = this.w;
            linearLayout.getClass();
            if (z2) {
                if (z3) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().alpha(1.0f).setDuration(200L).setListener(new in.swiggy.android.dash.binding.b(2)).start();
                } else {
                    linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(50L).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(linearLayout, 7)).start();
                }
            } else if (z3) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
        }
        if ((j3 & 197120) != 0) {
            com.google.android.gms.common.wrappers.b.e(this.D, z);
        }
        if ((j3 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.E, i2);
        }
        if ((j3 & 229384) != 0) {
            com.google.android.play.core.splitinstall.l.Q(this.E, str4, drawable, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j3 & 212992) != 0) {
            com.bumptech.glide.d.y0(this.G, str);
        }
        if ((j3 & 196640) != 0) {
            this.G.setTextColor(i5);
            this.H.setTextColor(i5);
        }
        if (j7 != 0) {
            IconTextView iconTextView = this.H;
            float dimension = iconTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp);
            Property property = View.TRANSLATION_Y;
            float[] fArr = new float[2];
            fArr[0] = -dimension;
            fArr[c2] = dimension;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(iconTextView, (Property<IconTextView, Float>) property, fArr);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setRepeatMode(2);
            boolean z7 = c2;
            objectAnimatorOfFloat.setAutoCancel(z7);
            objectAnimatorOfFloat.start();
            androidx.camera.core.impl.utils.executor.i.W(this.A, map);
            androidx.camera.core.impl.utils.executor.i.d0(this.A, z7);
            com.facebook.appevents.c.n0(this.A, z7);
        }
        if ((j3 & 196609) != 0) {
            this.z.setSubtitle(str3);
        }
        if ((j3 & 196672) != 0) {
            this.z.setTitle(str2);
        }
        if ((j3 & j5) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.A, observableArrayList);
        }
        if ((j3 & 196624) != 0) {
            RecyclerView recyclerView2 = this.A;
            recyclerView2.getClass();
            BottomSheetBehavior.y(recyclerView2).I(i9);
        }
        if ((j3 & 196610) != 0) {
            RecyclerView recyclerView3 = this.A;
            recyclerView3.getClass();
            if (i8 >= 0) {
                recyclerView3.y0(i8);
            }
        }
        if ((j3 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.B, i7);
        }
        this.x.h();
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.x.p() || this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 131072L;
        }
        this.x.t();
        this.F.t();
        C();
    }
}

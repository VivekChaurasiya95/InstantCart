package in.swiggy.android.orderdetails.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commonapp.search.compose.result.overlays.m;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final SparseIntArray H;
    public final SwiggyTextView A;
    public final SwiggyTextView B;
    public final SwiggyTextView C;
    public final SwiggyTextView D;
    public in.swiggy.android.orderdetails.viewmodel.a E;
    public final ConstraintLayout F;
    public long G;
    public final View w;
    public final View x;
    public final IconTextView y;
    public final SwiggyTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.orderdetails.f.greyView, 9);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.iconTextView, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, H);
        View view2 = (View) objArrX[9];
        View view3 = (View) objArrX[8];
        IconTextView iconTextView = (IconTextView) objArrX[4];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[5];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[6];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[3];
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX[7];
        this.w = view2;
        this.x = view3;
        this.y = iconTextView;
        this.z = swiggyTextView;
        this.A = swiggyTextView2;
        this.B = swiggyTextView3;
        this.C = swiggyTextView4;
        this.D = swiggyTextView5;
        this.G = -1L;
        view3.setTag(null);
        iconTextView.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        swiggyTextView4.setTag(null);
        swiggyTextView5.setTag(null);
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
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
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
        in.swiggy.android.orderdetails.viewmodel.a aVar = (in.swiggy.android.orderdetails.viewmodel.a) obj;
        R(5, aVar);
        this.E = aVar;
        synchronized (this) {
            this.G |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        String str2;
        String str3;
        String str4;
        m mVar;
        boolean z5;
        boolean z6;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.a aVar = this.E;
        if ((1023 & j2) != 0) {
            if ((j2 & 545) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = aVar != null ? aVar.w : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 546) != 0) {
                ObservableBoolean observableBoolean3 = aVar != null ? aVar.C : null;
                R(1, observableBoolean3);
                z5 = observableBoolean3 != null ? observableBoolean3.b : false;
                z3 = !z5;
            } else {
                z5 = false;
                z3 = false;
            }
            if ((j2 & 548) != 0) {
                j4 = 800;
                ObservableInt observableInt = aVar != null ? aVar.G : null;
                R(2, observableInt);
                i2 = observableInt != null ? observableInt.b : 0;
                if ((j2 & 552) != 0) {
                    if (aVar != null) {
                        observableBoolean2 = aVar.B;
                    } else {
                        observableBoolean2 = null;
                    }
                    j5 = 672;
                    R(3, observableBoolean2);
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & 560) == 0) {
                        str2 = null;
                    } else {
                        if (aVar != null) {
                            observableField3 = aVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(4, observableField3);
                        if (observableField3 != null) {
                            str2 = (String) observableField3.e();
                        } else {
                            str2 = null;
                        }
                    }
                    j6 = 544;
                    if ((j2 & 608) == 0) {
                        str3 = null;
                    } else {
                        if (aVar != null) {
                            observableField2 = aVar.x;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j2 & 544) != 0 || aVar == null) {
                        mVar = null;
                    } else {
                        mVar = new m(aVar, 6);
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableBoolean = aVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 608;
                        R(7, observableBoolean);
                        z6 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & j4) == 0) {
                            z = z5;
                            z2 = z6;
                            str4 = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.A;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                boolean z7 = z6;
                                str4 = (String) observableField.e();
                                z = z5;
                                z2 = z7;
                            } else {
                                z = z5;
                                z2 = z6;
                                str4 = null;
                            }
                        }
                    } else {
                        j3 = 608;
                    }
                    if ((j2 & j4) == 0) {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.A;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            boolean z8 = z6;
                            str4 = (String) observableField.e();
                            z = z5;
                            z2 = z8;
                        } else {
                            z = z5;
                            z2 = z6;
                            str4 = null;
                        }
                    }
                } else {
                    j5 = 672;
                }
                if ((j2 & 560) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.e();
                    } else {
                        str2 = null;
                    }
                }
                j6 = 544;
                if ((j2 & 608) == 0) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.x;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 544) != 0) {
                    mVar = null;
                } else {
                    mVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 608;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.A;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            boolean z9 = z6;
                            str4 = (String) observableField.e();
                            z = z5;
                            z2 = z9;
                        } else {
                            z = z5;
                            z2 = z6;
                            str4 = null;
                        }
                    }
                } else {
                    j3 = 608;
                }
                if ((j2 & j4) == 0) {
                    z = z5;
                    z2 = z6;
                    str4 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.A;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        boolean z10 = z6;
                        str4 = (String) observableField.e();
                        z = z5;
                        z2 = z10;
                    } else {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    }
                }
            } else {
                j4 = 800;
            }
            if ((j2 & 552) != 0) {
                if (aVar != null) {
                    observableBoolean2 = aVar.B;
                } else {
                    observableBoolean2 = null;
                }
                j5 = 672;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 560) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.e();
                    } else {
                        str2 = null;
                    }
                }
                j6 = 544;
                if ((j2 & 608) == 0) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.x;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 544) != 0) {
                    mVar = null;
                } else {
                    mVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 608;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.A;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            boolean z11 = z6;
                            str4 = (String) observableField.e();
                            z = z5;
                            z2 = z11;
                        } else {
                            z = z5;
                            z2 = z6;
                            str4 = null;
                        }
                    }
                } else {
                    j3 = 608;
                }
                if ((j2 & j4) == 0) {
                    z = z5;
                    z2 = z6;
                    str4 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.A;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        boolean z12 = z6;
                        str4 = (String) observableField.e();
                        z = z5;
                        z2 = z12;
                    } else {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    }
                }
            } else {
                j5 = 672;
            }
            if ((j2 & 560) == 0) {
                str2 = null;
            } else {
                if (aVar != null) {
                    observableField3 = aVar.z;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            j6 = 544;
            if ((j2 & 608) == 0) {
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.x;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 544) != 0) {
                mVar = null;
            } else {
                mVar = null;
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableBoolean = aVar.F;
                } else {
                    observableBoolean = null;
                }
                j3 = 608;
                R(7, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) == 0) {
                    z = z5;
                    z2 = z6;
                    str4 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.A;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        boolean z13 = z6;
                        str4 = (String) observableField.e();
                        z = z5;
                        z2 = z13;
                    } else {
                        z = z5;
                        z2 = z6;
                        str4 = null;
                    }
                }
            } else {
                j3 = 608;
            }
            if ((j2 & j4) == 0) {
                z = z5;
                z2 = z6;
                str4 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.A;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    boolean z14 = z6;
                    str4 = (String) observableField.e();
                    z = z5;
                    z2 = z14;
                } else {
                    z = z5;
                    z2 = z6;
                    str4 = null;
                }
            }
        } else {
            j3 = 608;
            j4 = 800;
            j5 = 672;
            j6 = 544;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            i2 = 0;
            z4 = false;
            str2 = null;
            str3 = null;
            str4 = null;
            mVar = null;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j2 & 548) != 0) {
            this.y.setTextColor(i2);
        }
        if ((j2 & j6) != 0) {
            kotlin.jvm.internal.m.m0(this.F, mVar);
        }
        if ((j2 & 560) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & 546) != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.B, str3);
        }
        if ((j2 & 545) != 0) {
            com.bumptech.glide.d.y0(this.C, str);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.D, str4);
        }
        if ((j2 & 552) != 0) {
            com.facebook.appevents.c.z0(this.D, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 512L;
        }
        C();
    }
}

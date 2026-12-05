package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonsui.view.plainshimmer.PlainShimmerLayout;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final AdvancedToolbar A;
    public in.swiggy.android.dash.orderdetails.viewmodels.t B;
    public final in.swiggy.android.commonsui.ui.databinding.p C;
    public final View D;
    public final PlainShimmerLayout E;
    public p F;
    public p G;
    public long H;
    public final DlsTextView w;
    public final View x;
    public final View y;
    public final RecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        I = zVar;
        zVar.Q(0, new String[]{"view_illustration_details"}, new int[]{7}, new int[]{in.swiggy.android.commonsui.ui.l.view_illustration_details});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.divider_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, I, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[8];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        AdvancedToolbar advancedToolbar = (AdvancedToolbar) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = view3;
        this.z = recyclerView;
        this.A = advancedToolbar;
        this.H = -1L;
        dlsTextView.setTag(null);
        view2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        in.swiggy.android.commonsui.ui.databinding.p pVar = (in.swiggy.android.commonsui.ui.databinding.p) objArrX[7];
        this.C = pVar;
        if (pVar != null) {
            pVar.f10148k = this;
        }
        View view4 = (View) objArrX[4];
        this.D = view4;
        view4.setTag(null);
        PlainShimmerLayout plainShimmerLayout = (PlainShimmerLayout) objArrX[6];
        this.E = plainShimmerLayout;
        plainShimmerLayout.setTag(null);
        recyclerView.setTag(null);
        advancedToolbar.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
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
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dash.orderdetails.viewmodels.t) obj;
        synchronized (this) {
            this.H |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        String str2;
        String str3;
        ObservableArrayList observableArrayList;
        p pVar;
        p pVar2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.t tVar = this.B;
        int i2 = 1;
        int i3 = 0;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = tVar != null ? tVar.b : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 386) != 0) {
                j4 = 448;
                ObservableBoolean observableBoolean3 = tVar != null ? tVar.f40918f : null;
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                }
                if ((j2 & 388) != 0) {
                    if (tVar != null) {
                        observableField2 = tVar.f40914a;
                    } else {
                        observableField2 = null;
                    }
                    j5 = 416;
                    R(2, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    }
                    if ((j2 & 392) != 0) {
                        if (tVar != null) {
                            observableArrayList = tVar.f40917e;
                        } else {
                            observableArrayList = null;
                        }
                        T(3, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j2 & 384) != 0 || tVar == null) {
                        j6 = 400;
                        pVar = null;
                        pVar2 = null;
                    } else {
                        pVar = this.F;
                        if (pVar == null) {
                            pVar = new p(i2);
                            this.F = pVar;
                        }
                        pVar.b = tVar;
                        j6 = 400;
                        pVar2 = this.G;
                        if (pVar2 == null) {
                            pVar2 = new p(i3);
                            this.G = pVar2;
                        }
                        pVar2.b = tVar;
                    }
                    if ((j2 & j6) == 0) {
                        z4 = false;
                    } else {
                        if (tVar != null) {
                            observableBoolean2 = tVar.f40925m;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z4 = observableBoolean2.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (tVar != null) {
                            observableBoolean = tVar.f40916d;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 384;
                        R(5, observableBoolean);
                        z5 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & j4) == 0) {
                            boolean z6 = z5;
                            z3 = z4;
                            z = z6;
                            str = null;
                        } else {
                            if (tVar != null) {
                                observableField = tVar.f40915c;
                            } else {
                                observableField = null;
                            }
                            R(6, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                                boolean z7 = z5;
                                z3 = z4;
                                z = z7;
                            } else {
                                boolean z8 = z5;
                                z3 = z4;
                                z = z8;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 384;
                    }
                    if ((j2 & j4) == 0) {
                        boolean z9 = z5;
                        z3 = z4;
                        z = z9;
                        str = null;
                    } else {
                        if (tVar != null) {
                            observableField = tVar.f40915c;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            boolean z10 = z5;
                            z3 = z4;
                            z = z10;
                        } else {
                            boolean z11 = z5;
                            z3 = z4;
                            z = z11;
                            str = null;
                        }
                    }
                } else {
                    j5 = 416;
                }
                str3 = null;
                if ((j2 & 392) != 0) {
                    if (tVar != null) {
                        observableArrayList = tVar.f40917e;
                    } else {
                        observableArrayList = null;
                    }
                    T(3, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & 384) != 0) {
                    j6 = 400;
                    pVar = null;
                    pVar2 = null;
                } else {
                    j6 = 400;
                    pVar = null;
                    pVar2 = null;
                }
                if ((j2 & j6) == 0) {
                    z4 = false;
                } else {
                    if (tVar != null) {
                        observableBoolean2 = tVar.f40925m;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (tVar != null) {
                        observableBoolean = tVar.f40916d;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 384;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        boolean z12 = z5;
                        z3 = z4;
                        z = z12;
                        str = null;
                    } else {
                        if (tVar != null) {
                            observableField = tVar.f40915c;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            boolean z13 = z5;
                            z3 = z4;
                            z = z13;
                        } else {
                            boolean z14 = z5;
                            z3 = z4;
                            z = z14;
                            str = null;
                        }
                    }
                } else {
                    j3 = 384;
                }
                if ((j2 & j4) == 0) {
                    boolean z15 = z5;
                    z3 = z4;
                    z = z15;
                    str = null;
                } else {
                    if (tVar != null) {
                        observableField = tVar.f40915c;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        boolean z16 = z5;
                        z3 = z4;
                        z = z16;
                    } else {
                        boolean z17 = z5;
                        z3 = z4;
                        z = z17;
                        str = null;
                    }
                }
            } else {
                j4 = 448;
            }
            z2 = false;
            if ((j2 & 388) != 0) {
                if (tVar != null) {
                    observableField2 = tVar.f40914a;
                } else {
                    observableField2 = null;
                }
                j5 = 416;
                R(2, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                }
                if ((j2 & 392) != 0) {
                    if (tVar != null) {
                        observableArrayList = tVar.f40917e;
                    } else {
                        observableArrayList = null;
                    }
                    T(3, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & 384) != 0) {
                    j6 = 400;
                    pVar = null;
                    pVar2 = null;
                } else {
                    j6 = 400;
                    pVar = null;
                    pVar2 = null;
                }
                if ((j2 & j6) == 0) {
                    z4 = false;
                } else {
                    if (tVar != null) {
                        observableBoolean2 = tVar.f40925m;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (tVar != null) {
                        observableBoolean = tVar.f40916d;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 384;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        boolean z18 = z5;
                        z3 = z4;
                        z = z18;
                        str = null;
                    } else {
                        if (tVar != null) {
                            observableField = tVar.f40915c;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            boolean z19 = z5;
                            z3 = z4;
                            z = z19;
                        } else {
                            boolean z110 = z5;
                            z3 = z4;
                            z = z110;
                            str = null;
                        }
                    }
                } else {
                    j3 = 384;
                }
                if ((j2 & j4) == 0) {
                    boolean z111 = z5;
                    z3 = z4;
                    z = z111;
                    str = null;
                } else {
                    if (tVar != null) {
                        observableField = tVar.f40915c;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        boolean z112 = z5;
                        z3 = z4;
                        z = z112;
                    } else {
                        boolean z113 = z5;
                        z3 = z4;
                        z = z113;
                        str = null;
                    }
                }
            } else {
                j5 = 416;
            }
            str3 = null;
            if ((j2 & 392) != 0) {
                if (tVar != null) {
                    observableArrayList = tVar.f40917e;
                } else {
                    observableArrayList = null;
                }
                T(3, observableArrayList);
            } else {
                observableArrayList = null;
            }
            if ((j2 & 384) != 0) {
                j6 = 400;
                pVar = null;
                pVar2 = null;
            } else {
                j6 = 400;
                pVar = null;
                pVar2 = null;
            }
            if ((j2 & j6) == 0) {
                z4 = false;
            } else {
                if (tVar != null) {
                    observableBoolean2 = tVar.f40925m;
                } else {
                    observableBoolean2 = null;
                }
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (tVar != null) {
                    observableBoolean = tVar.f40916d;
                } else {
                    observableBoolean = null;
                }
                j3 = 384;
                R(5, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) == 0) {
                    boolean z114 = z5;
                    z3 = z4;
                    z = z114;
                    str = null;
                } else {
                    if (tVar != null) {
                        observableField = tVar.f40915c;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        boolean z115 = z5;
                        z3 = z4;
                        z = z115;
                    } else {
                        boolean z116 = z5;
                        z3 = z4;
                        z = z116;
                        str = null;
                    }
                }
            } else {
                j3 = 384;
            }
            if ((j2 & j4) == 0) {
                boolean z117 = z5;
                z3 = z4;
                z = z117;
                str = null;
            } else {
                if (tVar != null) {
                    observableField = tVar.f40915c;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    boolean z118 = z5;
                    z3 = z4;
                    z = z118;
                } else {
                    boolean z119 = z5;
                    z3 = z4;
                    z = z119;
                    str = null;
                }
            }
        } else {
            j3 = 384;
            j4 = 448;
            j5 = 416;
            j6 = 400;
            str = null;
            str2 = null;
            str3 = null;
            observableArrayList = null;
            pVar = null;
            pVar2 = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        long j7 = 256 & j2;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40766a.getF87262a() : null;
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.w, pVar);
            this.C.a0(pVar2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.gms.common.wrappers.b.e(this.w, z);
            com.google.android.gms.common.wrappers.b.e(this.x, z);
            com.google.android.gms.common.wrappers.b.e(this.D, z);
        }
        if ((j2 & j6) != 0) {
            this.C.e0(Boolean.valueOf(z3));
        }
        if (j7 != 0) {
            this.C.d0(this.f10142e.getResources().getString(in.swiggy.android.commonsui.ui.n.misc_error_title));
            this.C.c0(this.f10142e.getResources().getString(in.swiggy.android.commonsui.ui.n.something_not_right_message));
            this.C.Z(this.f10142e.getResources().getString(in.swiggy.android.commonsui.ui.n.action_button_retry));
            androidx.camera.core.impl.utils.executor.i.W(this.z, map);
            androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
        }
        if ((j2 & 386) != 0) {
            com.google.android.gms.common.wrappers.b.e(this.E, z2);
        }
        if ((j2 & 392) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
        }
        if ((j2 & 385) != 0) {
            this.A.setSubtitle(str2);
        }
        if ((j2 & 388) != 0) {
            this.A.setTitle(str3);
        }
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 256L;
        }
        this.C.t();
        C();
    }
}

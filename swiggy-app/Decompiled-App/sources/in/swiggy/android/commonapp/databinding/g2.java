package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.view.SwiggyToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final WebView A;
    public in.swiggy.android.feature.web.viewmodel.c B;
    public final RelativeLayout C;
    public final FrameLayout D;
    public final in.swiggy.android.orderdetails.databinding.g E;
    public final FrameLayout F;
    public final o6 G;
    public long H;
    public final ProgressBar w;
    public final View x;
    public final SwiggyToolbar y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        I = zVar;
        zVar.Q(4, new String[]{"v2_item_illustration_details"}, new int[]{7}, new int[]{in.swiggy.android.orderdetails.g.v2_item_illustration_details});
        zVar.Q(5, new String[]{"security_error_layout"}, new int[]{8}, new int[]{in.swiggy.android.commonapp.i.security_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.webView, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, I, J);
        ProgressBar progressBar = (ProgressBar) objArrX[6];
        View view2 = (View) objArrX[3];
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) objArrX[2];
        View view3 = (View) objArrX[1];
        WebView webView = (WebView) objArrX[9];
        this.w = progressBar;
        this.x = view2;
        this.y = swiggyToolbar;
        this.z = view3;
        this.A = webView;
        this.H = -1L;
        progressBar.setTag(null);
        view2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        this.C = relativeLayout;
        relativeLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        this.D = frameLayout;
        frameLayout.setTag(null);
        in.swiggy.android.orderdetails.databinding.g gVar2 = (in.swiggy.android.orderdetails.databinding.g) objArrX[7];
        this.E = gVar2;
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        this.F = frameLayout2;
        frameLayout2.setTag(null);
        o6 o6Var = (o6) objArrX[8];
        this.G = o6Var;
        if (o6Var != null) {
            o6Var.f10148k = this;
        }
        swiggyToolbar.setTag(null);
        view3.setTag(null);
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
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
        this.E.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.web.viewmodel.c cVar = (in.swiggy.android.feature.web.viewmodel.c) obj;
        R(4, cVar);
        this.B = cVar;
        synchronized (this) {
            this.H |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.feature.web.viewmodel.c cVar = this.B;
        if ((511 & j2) != 0) {
            if ((j2 & 273) != 0) {
                fVar = cVar != null ? cVar.p0 : null;
                R(0, fVar);
            } else {
                fVar = null;
            }
            if ((j2 & 274) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean5 = cVar != null ? cVar.U : null;
                R(1, observableBoolean5);
                if (observableBoolean5 != null) {
                    z2 = observableBoolean5.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 276) != 0) {
                j4 = 400;
                ObservableBoolean observableBoolean6 = cVar != null ? cVar.X : null;
                R(2, observableBoolean6);
                if (observableBoolean6 != null) {
                    z3 = observableBoolean6.b;
                }
                if ((j2 & 280) != 0) {
                    if (cVar != null) {
                        observableBoolean4 = cVar.A0;
                    } else {
                        observableBoolean4 = null;
                    }
                    j5 = 336;
                    R(3, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z4 = observableBoolean4.b;
                    }
                    if ((j2 & 304) == 0) {
                        z5 = false;
                    } else {
                        if (cVar != null) {
                            observableBoolean3 = cVar.V;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(5, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z5 = observableBoolean3.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableBoolean2 = cVar.W;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = 304;
                        R(6, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        }
                        if ((j2 & j4) == 0) {
                            z = false;
                        } else {
                            if (cVar != null) {
                                observableBoolean = cVar.g1;
                            } else {
                                observableBoolean = null;
                            }
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z = observableBoolean.b;
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        j3 = 304;
                    }
                    z6 = false;
                    if ((j2 & j4) == 0) {
                        z = false;
                    } else {
                        if (cVar != null) {
                            observableBoolean = cVar.g1;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    j5 = 336;
                }
                z4 = false;
                if ((j2 & 304) == 0) {
                    z5 = false;
                } else {
                    if (cVar != null) {
                        observableBoolean3 = cVar.V;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z5 = observableBoolean3.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.W;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 304;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    }
                    if ((j2 & j4) == 0) {
                        z = false;
                    } else {
                        if (cVar != null) {
                            observableBoolean = cVar.g1;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    j3 = 304;
                }
                z6 = false;
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (cVar != null) {
                        observableBoolean = cVar.g1;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
            } else {
                j4 = 400;
            }
            z3 = false;
            if ((j2 & 280) != 0) {
                if (cVar != null) {
                    observableBoolean4 = cVar.A0;
                } else {
                    observableBoolean4 = null;
                }
                j5 = 336;
                R(3, observableBoolean4);
                if (observableBoolean4 != null) {
                    z4 = observableBoolean4.b;
                }
                if ((j2 & 304) == 0) {
                    z5 = false;
                } else {
                    if (cVar != null) {
                        observableBoolean3 = cVar.V;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z5 = observableBoolean3.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.W;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 304;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    }
                    if ((j2 & j4) == 0) {
                        z = false;
                    } else {
                        if (cVar != null) {
                            observableBoolean = cVar.g1;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    j3 = 304;
                }
                z6 = false;
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (cVar != null) {
                        observableBoolean = cVar.g1;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
            } else {
                j5 = 336;
            }
            z4 = false;
            if ((j2 & 304) == 0) {
                z5 = false;
            } else {
                if (cVar != null) {
                    observableBoolean3 = cVar.V;
                } else {
                    observableBoolean3 = null;
                }
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                    z5 = observableBoolean3.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableBoolean2 = cVar.W;
                } else {
                    observableBoolean2 = null;
                }
                j3 = 304;
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (cVar != null) {
                        observableBoolean = cVar.g1;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
            } else {
                j3 = 304;
            }
            z6 = false;
            if ((j2 & j4) == 0) {
                z = false;
            } else {
                if (cVar != null) {
                    observableBoolean = cVar.g1;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
        } else {
            j3 = 304;
            j4 = 400;
            j5 = 336;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            fVar = null;
        }
        if ((j2 & 274) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & 276) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((256 & j2) != 0) {
            kotlin.jvm.internal.u.h(this.C, true, true, false);
        }
        if ((j2 & 280) != 0) {
            com.facebook.appevents.c.z0(this.D, z4);
            this.E.Z(Boolean.valueOf(z4));
        }
        if ((j2 & 273) != 0) {
            this.E.a0(fVar);
            this.G.Z(fVar);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.F, z);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.y, z6);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.z, z5);
        }
        this.E.h();
        this.G.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.E.p() || this.G.p();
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
        this.E.t();
        this.G.t();
        C();
    }
}

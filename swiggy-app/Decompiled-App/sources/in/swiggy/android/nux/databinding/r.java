package in.swiggy.android.nux.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends androidx.databinding.z {
    public static final androidx.work.impl.model.z L;
    public final in.swiggy.android.logincommon.databinding.b A;
    public final in.swiggy.android.logincommon.databinding.b B;
    public final ComposeView C;
    public final ComposeView D;
    public final DlsTextView E;
    public in.swiggy.android.nux.loginsignup.sharedlogin.f F;
    public final ImageView G;
    public q H;
    public q I;
    public q J;
    public long K;
    public final ConstraintLayout w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        L = zVar;
        zVar.Q(3, new String[]{"policy_consent_layout_v2"}, new int[]{9}, new int[]{in.swiggy.android.logincommon.c.policy_consent_layout_v2});
        zVar.Q(6, new String[]{"policy_consent_layout_v2"}, new int[]{10}, new int[]{in.swiggy.android.logincommon.c.policy_consent_layout_v2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, L, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        in.swiggy.android.logincommon.databinding.b bVar = (in.swiggy.android.logincommon.databinding.b) objArrX[9];
        in.swiggy.android.logincommon.databinding.b bVar2 = (in.swiggy.android.logincommon.databinding.b) objArrX[10];
        ComposeView composeView = (ComposeView) objArrX[4];
        ComposeView composeView2 = (ComposeView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = constraintLayout2;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = bVar;
        this.B = bVar2;
        this.C = composeView;
        this.D = composeView2;
        this.E = dlsTextView3;
        this.K = -1L;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ImageView imageView = (ImageView) objArrX[1];
        this.G = imageView;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        composeView.setTag(null);
        composeView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.nux.loginsignup.sharedlogin.f) obj;
        synchronized (this) {
            this.K |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x012b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0130  */
    /* JADX WARN: Code duplicated, block: B:88:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x0139  */
    /* JADX WARN: Code duplicated, block: B:93:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x0147  */
    /* JADX WARN: Code duplicated, block: B:98:0x014f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0152  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        Boolean bool;
        kotlinx.coroutines.flow.c0 c0Var;
        ImageView.ScaleType scaleType;
        Drawable drawable;
        q qVar;
        q qVar2;
        q qVar3;
        in.swiggy.android.logincommon.viewmodels.d dVar;
        Drawable drawable2;
        kotlinx.coroutines.flow.c0 c0Var2;
        boolean z;
        int i2;
        long j7;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        boolean zG;
        long j8;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.nux.loginsignup.sharedlogin.f fVar = this.F;
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        if ((1790 & j2) != 0) {
            if ((j2 & 1538) != 0) {
                c0Var = fVar != null ? (kotlinx.coroutines.flow.c0) fVar.J.getF87262a() : null;
                androidx.databinding.b0.a(this, 1, c0Var);
                if (c0Var != null) {
                }
            } else {
                c0Var = null;
            }
            if ((j2 & 1540) != 0) {
                j3 = 1664;
                ObservableField observableField4 = fVar != null ? fVar.D : null;
                R(2, observableField4);
                if (observableField4 != null) {
                    drawable = (Drawable) observableField4.e();
                }
                if ((j2 & 1536) != 0 || fVar == null) {
                    j4 = 1600;
                    j5 = 1568;
                    qVar = null;
                    qVar2 = null;
                    qVar3 = null;
                    dVar = null;
                } else {
                    qVar = this.H;
                    if (qVar == null) {
                        qVar = new q(i3);
                        this.H = qVar;
                    }
                    qVar.b = fVar;
                    j4 = 1600;
                    qVar2 = this.I;
                    if (qVar2 == null) {
                        qVar2 = new q(i5);
                        this.I = qVar2;
                    }
                    qVar2.b = fVar;
                    qVar3 = this.J;
                    if (qVar3 == null) {
                        qVar3 = new q(i4);
                        this.J = qVar3;
                    }
                    qVar3.b = fVar;
                    j5 = 1568;
                    dVar = fVar.H;
                }
                if ((j2 & 1544) != 0) {
                    if (fVar != null) {
                        observableField3 = fVar.F;
                    } else {
                        observableField3 = null;
                    }
                    j6 = 1552;
                    R(3, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (fVar != null) {
                            c0Var2 = (kotlinx.coroutines.flow.c0) fVar.L.getF87262a();
                        } else {
                            c0Var2 = null;
                        }
                        androidx.databinding.b0.a(this, 4, c0Var2);
                        if (c0Var2 != null) {
                        }
                    } else {
                        c0Var2 = null;
                    }
                    if ((j2 & j5) == 0) {
                        scaleType = null;
                    } else {
                        if (fVar != null) {
                            observableField2 = fVar.E;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            scaleType = (ImageView.ScaleType) observableField2.e();
                        } else {
                            scaleType = null;
                        }
                    }
                    j7 = j2 & j4;
                    if (j7 != 0) {
                        if (fVar != null) {
                            observableField = fVar.G;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            bool = (Boolean) observableField.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j7 != 0) {
                            if (zG) {
                                j8 = 2048;
                            } else {
                                j8 = 4096;
                            }
                            j2 |= j8;
                        }
                        if (!zG) {
                            i2 = 8;
                        }
                        if ((j2 & j3) == 0) {
                            z = false;
                        } else {
                            if (fVar != null) {
                                observableBoolean = fVar.I;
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
                        bool = null;
                    }
                    i2 = 0;
                    if ((j2 & j3) == 0) {
                        z = false;
                    } else {
                        if (fVar != null) {
                            observableBoolean = fVar.I;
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
                    j6 = 1552;
                }
                drawable2 = null;
                if ((j2 & j6) != 0) {
                    if (fVar != null) {
                        c0Var2 = (kotlinx.coroutines.flow.c0) fVar.L.getF87262a();
                    } else {
                        c0Var2 = null;
                    }
                    androidx.databinding.b0.a(this, 4, c0Var2);
                    if (c0Var2 != null) {
                    }
                } else {
                    c0Var2 = null;
                }
                if ((j2 & j5) == 0) {
                    scaleType = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.E;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        scaleType = (ImageView.ScaleType) observableField2.e();
                    } else {
                        scaleType = null;
                    }
                }
                j7 = j2 & j4;
                if (j7 != 0) {
                    if (fVar != null) {
                        observableField = fVar.G;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bool = (Boolean) observableField.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j7 != 0) {
                        if (zG) {
                            j8 = 4096;
                        } else {
                            j8 = 2048;
                        }
                        j2 |= j8;
                    }
                    if (!zG) {
                        i2 = 8;
                    }
                    if ((j2 & j3) == 0) {
                        z = false;
                    } else {
                        if (fVar != null) {
                            observableBoolean = fVar.I;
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
                    bool = null;
                }
                i2 = 0;
                if ((j2 & j3) == 0) {
                    z = false;
                } else {
                    if (fVar != null) {
                        observableBoolean = fVar.I;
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
                j3 = 1664;
            }
            drawable = null;
            if ((j2 & 1536) != 0) {
                j4 = 1600;
                j5 = 1568;
                qVar = null;
                qVar2 = null;
                qVar3 = null;
                dVar = null;
            } else {
                j4 = 1600;
                j5 = 1568;
                qVar = null;
                qVar2 = null;
                qVar3 = null;
                dVar = null;
            }
            if ((j2 & 1544) != 0) {
                if (fVar != null) {
                    observableField3 = fVar.F;
                } else {
                    observableField3 = null;
                }
                j6 = 1552;
                R(3, observableField3);
                if (observableField3 != null) {
                    drawable2 = (Drawable) observableField3.e();
                }
                if ((j2 & j6) != 0) {
                    if (fVar != null) {
                        c0Var2 = (kotlinx.coroutines.flow.c0) fVar.L.getF87262a();
                    } else {
                        c0Var2 = null;
                    }
                    androidx.databinding.b0.a(this, 4, c0Var2);
                    if (c0Var2 != null) {
                    }
                } else {
                    c0Var2 = null;
                }
                if ((j2 & j5) == 0) {
                    scaleType = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.E;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        scaleType = (ImageView.ScaleType) observableField2.e();
                    } else {
                        scaleType = null;
                    }
                }
                j7 = j2 & j4;
                if (j7 != 0) {
                    if (fVar != null) {
                        observableField = fVar.G;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bool = (Boolean) observableField.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j7 != 0) {
                        if (zG) {
                            j8 = 4096;
                        } else {
                            j8 = 2048;
                        }
                        j2 |= j8;
                    }
                    if (!zG) {
                        i2 = 8;
                    }
                    if ((j2 & j3) == 0) {
                        z = false;
                    } else {
                        if (fVar != null) {
                            observableBoolean = fVar.I;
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
                    bool = null;
                }
                i2 = 0;
                if ((j2 & j3) == 0) {
                    z = false;
                } else {
                    if (fVar != null) {
                        observableBoolean = fVar.I;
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
                j6 = 1552;
            }
            drawable2 = null;
            if ((j2 & j6) != 0) {
                if (fVar != null) {
                    c0Var2 = (kotlinx.coroutines.flow.c0) fVar.L.getF87262a();
                } else {
                    c0Var2 = null;
                }
                androidx.databinding.b0.a(this, 4, c0Var2);
                if (c0Var2 != null) {
                }
            } else {
                c0Var2 = null;
            }
            if ((j2 & j5) == 0) {
                scaleType = null;
            } else {
                if (fVar != null) {
                    observableField2 = fVar.E;
                } else {
                    observableField2 = null;
                }
                R(5, observableField2);
                if (observableField2 != null) {
                    scaleType = (ImageView.ScaleType) observableField2.e();
                } else {
                    scaleType = null;
                }
            }
            j7 = j2 & j4;
            if (j7 != 0) {
                if (fVar != null) {
                    observableField = fVar.G;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.e();
                } else {
                    bool = null;
                }
                zG = androidx.databinding.z.G(bool);
                if (j7 != 0) {
                    if (zG) {
                        j8 = 4096;
                    } else {
                        j8 = 2048;
                    }
                    j2 |= j8;
                }
                if (!zG) {
                    i2 = 8;
                }
                if ((j2 & j3) == 0) {
                    z = false;
                } else {
                    if (fVar != null) {
                        observableBoolean = fVar.I;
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
                bool = null;
            }
            i2 = 0;
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                if (fVar != null) {
                    observableBoolean = fVar.I;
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
            j3 = 1664;
            j4 = 1600;
            j5 = 1568;
            j6 = 1552;
            bool = null;
            c0Var = null;
            scaleType = null;
            drawable = null;
            qVar = null;
            qVar2 = null;
            qVar3 = null;
            dVar = null;
            drawable2 = null;
            c0Var2 = null;
            z = false;
            i2 = 0;
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.e(this.x, bool);
        }
        if ((FileUtils.ONE_KB & j2) != 0) {
            kotlin.jvm.internal.u.h(this.w, false, true, false);
            kotlin.jvm.internal.u.h(this.x, false, true, false);
            kotlin.jvm.internal.u.g(this.E, true, false);
        }
        if ((j2 & j5) != 0) {
            this.G.setScaleType(scaleType);
        }
        if ((j2 & 1540) != 0) {
            this.G.setImageDrawable(drawable);
        }
        if ((j2 & 1536) != 0) {
            com.facebook.appevents.c.o0(this.y, qVar);
            com.facebook.appevents.c.o0(this.z, qVar2);
            this.A.Z(dVar);
            this.B.Z(dVar);
            com.facebook.appevents.c.o0(this.E, qVar3);
        }
        if ((j2 & 1538) != 0) {
            ComposeView composeView = this.C;
            composeView.getClass();
            c0Var.getClass();
            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dlsutils.d(c0Var, 2), true, -341386688));
        }
        if ((j2 & j6) != 0) {
            ComposeView composeView2 = this.D;
            composeView2.getClass();
            c0Var2.getClass();
            composeView2.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dlsutils.d(c0Var2, 2), true, -341386688));
        }
        if ((j2 & 1544) != 0) {
            this.E.setBackground(drawable2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.E, z);
        }
        this.A.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.A.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = FileUtils.ONE_KB;
        }
        this.A.t();
        this.B.t();
        C();
    }
}

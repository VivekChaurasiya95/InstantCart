package in.swiggy.android.print.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.b0;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.databinding.c1;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z implements in.swiggy.android.print.generated.callback.a {
    public final DlsTextView A;
    public in.swiggy.android.print.e B;
    public final c1 C;
    public long D;
    public final ComposeView w;
    public final SwiggyCommonRecyclerView x;
    public final ComposeView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        ComposeView composeView = (ComposeView) objArrX[2];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[5];
        ComposeView composeView2 = (ComposeView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = composeView;
        this.x = swiggyCommonRecyclerView;
        this.y = composeView2;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.D = -1L;
        composeView.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        composeView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        this.C = new c1(this, 18);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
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
        this.B = (in.swiggy.android.print.e) obj;
        synchronized (this) {
            this.D |= 128;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.print.generated.callback.a
    public final Unit a() {
        in.swiggy.android.print.e eVar = this.B;
        if (eVar == null) {
            return null;
        }
        eVar.S3();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        List list;
        String str;
        String str2;
        Boolean bool;
        q0 q0Var;
        q0 q0Var2;
        Boolean bool2;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.print.e eVar = this.B;
        long j5 = 400;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = eVar != null ? eVar.f62326l : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            j3 = 448;
            if ((j2 & 386) == 0) {
                bool = null;
            } else {
                ObservableField observableField4 = eVar != null ? eVar.f62325k : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    bool = (Boolean) observableField4.e();
                } else {
                    bool = null;
                }
            }
            if ((j2 & 388) != 0) {
                q0Var = eVar != null ? eVar.s : null;
                b0.a(this, 2, q0Var);
                if (q0Var != null) {
                }
            } else {
                q0Var = null;
            }
            if ((j2 & 392) != 0) {
                ObservableField observableField5 = eVar != null ? eVar.f62323i : null;
                j4 = 416;
                R(3, observableField5);
                str = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & 400) != 0) {
                    if (eVar != null) {
                        q0Var2 = eVar.u;
                    } else {
                        q0Var2 = null;
                    }
                    b0.a(this, 4, q0Var2);
                    if (q0Var2 != null) {
                    }
                } else {
                    q0Var2 = null;
                }
                if ((j2 & j4) != 0) {
                    if (eVar != null) {
                        observableField2 = eVar.o;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    z = !z.G(bool2);
                } else {
                    z = false;
                    bool2 = null;
                }
                if ((j2 & 448) == 0) {
                    list = null;
                } else {
                    if (eVar != null) {
                        observableField = eVar.f62324j;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        list = (List) observableField.e();
                    } else {
                        list = null;
                    }
                }
            } else {
                j4 = 416;
            }
            if ((j2 & 400) != 0) {
                if (eVar != null) {
                    q0Var2 = eVar.u;
                } else {
                    q0Var2 = null;
                }
                b0.a(this, 4, q0Var2);
                if (q0Var2 != null) {
                }
            } else {
                q0Var2 = null;
            }
            if ((j2 & j4) != 0) {
                if (eVar != null) {
                    observableField2 = eVar.o;
                } else {
                    observableField2 = null;
                }
                R(5, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.e();
                } else {
                    bool2 = null;
                }
                z = !z.G(bool2);
            } else {
                z = false;
                bool2 = null;
            }
            if ((j2 & 448) == 0) {
                list = null;
            } else {
                if (eVar != null) {
                    observableField = eVar.f62324j;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    list = (List) observableField.e();
                } else {
                    list = null;
                }
            }
        } else {
            j5 = 400;
            j3 = 448;
            j4 = 416;
            z = false;
            list = null;
            str = null;
            str2 = null;
            bool = null;
            q0Var = null;
            q0Var2 = null;
            bool2 = null;
        }
        long j6 = j2 & 256;
        HashMap map = j6 != 0 ? (HashMap) in.swiggy.android.feature.print.g.f49728e.getF87262a() : null;
        if ((j2 & j4) != 0) {
            m.e(this.w, Boolean.valueOf(z));
            m.e(this.y, bool2);
        }
        if ((j2 & 388) != 0) {
            com.facebook.appevents.ml.g.O(this.w, q0Var);
        }
        if (j6 != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.x, false);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            com.facebook.appevents.c.o0(this.z, this.C);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, list);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.ml.g.O(this.y, q0Var2);
        }
        if ((j2 & 385) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & 386) != 0) {
            m.e(this.z, bool);
        }
        if ((j2 & 392) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 256L;
        }
        C();
    }
}

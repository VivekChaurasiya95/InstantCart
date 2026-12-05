package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray J;
    public final View A;
    public final androidx.compose.runtime.internal.b B;
    public final androidx.compose.runtime.internal.b C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final View F;
    public in.swiggy.android.dish.pdp.viewmodels.a G;
    public h1 H;
    public long I;
    public final AppCompatImageView w;
    public final androidx.compose.runtime.internal.b x;
    public final ConstraintLayout y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.restaurant_row, 7);
        sparseIntArray.put(in.swiggy.android.dish.g.combo_crouton, 8);
        sparseIntArray.put(in.swiggy.android.dish.g.price_footer, 9);
        sparseIntArray.put(in.swiggy.android.dish.g.title_layout, 10);
        sparseIntArray.put(in.swiggy.android.dish.g.divider, 11);
        sparseIntArray.put(in.swiggy.android.dish.g.combo_content_scroll, 12);
        sparseIntArray.put(in.swiggy.android.dish.g.combo_scroll_content, 13);
    }

    public j(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, J);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        RecyclerView recyclerView = (RecyclerView) objArrX[6];
        View view2 = (View) objArrX[11];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        View view3 = (View) objArrX[2];
        super(8, view, gVar);
        this.w = appCompatImageView;
        this.x = bVar;
        this.y = constraintLayout2;
        this.z = recyclerView;
        this.A = view2;
        this.B = bVar2;
        this.C = bVar3;
        this.D = dlsTextView;
        this.E = dlsTextView2;
        this.F = view3;
        this.I = -1L;
        appCompatImageView.setTag(null);
        bVar.f6555e = this;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        recyclerView.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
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
        this.G = (in.swiggy.android.dish.pdp.viewmodels.a) obj;
        synchronized (this) {
            this.I |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x0132  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0184  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:151:0x0203  */
    /* JADX WARN: Code duplicated, block: B:154:0x020e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0215  */
    /* JADX WARN: Code duplicated, block: B:164:0x024d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0258  */
    /* JADX WARN: Code duplicated, block: B:170:0x0263  */
    /* JADX WARN: Code duplicated, block: B:173:0x0270  */
    /* JADX WARN: Code duplicated, block: B:176:0x027b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0286  */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        h1 h1Var;
        Restaurant restaurant;
        String str;
        androidx.databinding.n nVar;
        int i3;
        androidx.databinding.q qVar;
        String str2;
        int i4;
        boolean zT3;
        long j7;
        int i5;
        long j8;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        long j9;
        ObservableField observableField;
        ObservableInt observableInt;
        long j10;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.dish.pdp.viewmodels.a aVar = this.G;
        if ((1023 & j2) != 0) {
            if ((j2 & 768) == 0 || aVar == null) {
                j5 = 896;
                h1Var = null;
                restaurant = null;
            } else {
                h1Var = this.H;
                if (h1Var == null) {
                    j5 = 896;
                    h1Var = new h1(17);
                    this.H = h1Var;
                } else {
                    j5 = 896;
                }
                h1Var.b = aVar;
                restaurant = aVar.r;
            }
            if ((j2 & 769) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.w : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            long j11 = j2 & 770;
            int i6 = 8;
            if (j11 != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.y : null;
                j6 = 832;
                R(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j11 != 0) {
                    j2 |= z ? 32768L : 16384L;
                }
                if (!z) {
                    i2 = 8;
                }
                if ((j2 & 804) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        nVar = (in.swiggy.android.dish.pdp.views.b) observableField2.e();
                    } else {
                        nVar = null;
                    }
                    R(5, nVar);
                } else {
                    nVar = null;
                }
                j9 = j2 & 776;
                if (j9 != 0) {
                    if (aVar != null) {
                        zT3 = aVar.T3();
                    } else {
                        zT3 = false;
                    }
                    if (j9 != 0) {
                        if (zT3) {
                            j2 |= 2048;
                        } else {
                            j2 |= FileUtils.ONE_KB;
                        }
                    }
                    if ((j2 & 768) != 0) {
                        if (zT3) {
                            j10 = 8192;
                        } else {
                            j10 = 4096;
                        }
                        j2 |= j10;
                    }
                    if ((j2 & 768) != 0 || zT3) {
                    }
                    if ((j2 & 784) != 0) {
                        if (aVar != null) {
                            observableInt = aVar.v;
                        } else {
                            observableInt = null;
                        }
                        j3 = 784;
                        R(4, observableInt);
                        i3 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & j6) != 0) {
                            if (aVar != null) {
                                qVar = aVar.t;
                            } else {
                                qVar = null;
                            }
                            T(6, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j5) != 0) {
                            if (aVar != null) {
                                observableField = aVar.x;
                            } else {
                                observableField = null;
                            }
                            j4 = 2048;
                            R(7, observableField);
                            if (observableField != null) {
                                str2 = (String) observableField.e();
                                i4 = i6;
                            }
                        } else {
                            j4 = 2048;
                        }
                        i4 = i6;
                        str2 = null;
                    } else {
                        j3 = 784;
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            qVar = aVar.t;
                        } else {
                            qVar = null;
                        }
                        T(6, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField = aVar.x;
                        } else {
                            observableField = null;
                        }
                        j4 = 2048;
                        R(7, observableField);
                        if (observableField != null) {
                            str2 = (String) observableField.e();
                            i4 = i6;
                        }
                    } else {
                        j4 = 2048;
                    }
                    i4 = i6;
                    str2 = null;
                } else {
                    zT3 = false;
                }
                i6 = 0;
                if ((j2 & 784) != 0) {
                    if (aVar != null) {
                        observableInt = aVar.v;
                    } else {
                        observableInt = null;
                    }
                    j3 = 784;
                    R(4, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            qVar = aVar.t;
                        } else {
                            qVar = null;
                        }
                        T(6, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField = aVar.x;
                        } else {
                            observableField = null;
                        }
                        j4 = 2048;
                        R(7, observableField);
                        if (observableField != null) {
                            str2 = (String) observableField.e();
                            i4 = i6;
                        }
                    } else {
                        j4 = 2048;
                    }
                    i4 = i6;
                    str2 = null;
                } else {
                    j3 = 784;
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        qVar = aVar.t;
                    } else {
                        qVar = null;
                    }
                    T(6, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField = aVar.x;
                    } else {
                        observableField = null;
                    }
                    j4 = 2048;
                    R(7, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                        i4 = i6;
                    }
                } else {
                    j4 = 2048;
                }
                i4 = i6;
                str2 = null;
            } else {
                j6 = 832;
            }
            i2 = 0;
            if ((j2 & 804) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.A;
                } else {
                    observableField2 = null;
                }
                R(2, observableField2);
                if (observableField2 != null) {
                    nVar = (in.swiggy.android.dish.pdp.views.b) observableField2.e();
                } else {
                    nVar = null;
                }
                R(5, nVar);
            } else {
                nVar = null;
            }
            j9 = j2 & 776;
            if (j9 != 0) {
                if (aVar != null) {
                    zT3 = aVar.T3();
                } else {
                    zT3 = false;
                }
                if (j9 != 0) {
                    if (zT3) {
                        j2 |= 2048;
                    } else {
                        j2 |= FileUtils.ONE_KB;
                    }
                }
                if ((j2 & 768) != 0) {
                    if (zT3) {
                        j10 = 8192;
                    } else {
                        j10 = 4096;
                    }
                    j2 |= j10;
                }
                if ((j2 & 768) != 0) {
                }
                if ((j2 & 784) != 0) {
                    if (aVar != null) {
                        observableInt = aVar.v;
                    } else {
                        observableInt = null;
                    }
                    j3 = 784;
                    R(4, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            qVar = aVar.t;
                        } else {
                            qVar = null;
                        }
                        T(6, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableField = aVar.x;
                        } else {
                            observableField = null;
                        }
                        j4 = 2048;
                        R(7, observableField);
                        if (observableField != null) {
                            str2 = (String) observableField.e();
                            i4 = i6;
                        }
                    } else {
                        j4 = 2048;
                    }
                    i4 = i6;
                    str2 = null;
                } else {
                    j3 = 784;
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        qVar = aVar.t;
                    } else {
                        qVar = null;
                    }
                    T(6, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField = aVar.x;
                    } else {
                        observableField = null;
                    }
                    j4 = 2048;
                    R(7, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                        i4 = i6;
                    }
                } else {
                    j4 = 2048;
                }
                i4 = i6;
                str2 = null;
            } else {
                zT3 = false;
            }
            i6 = 0;
            if ((j2 & 784) != 0) {
                if (aVar != null) {
                    observableInt = aVar.v;
                } else {
                    observableInt = null;
                }
                j3 = 784;
                R(4, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        qVar = aVar.t;
                    } else {
                        qVar = null;
                    }
                    T(6, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableField = aVar.x;
                    } else {
                        observableField = null;
                    }
                    j4 = 2048;
                    R(7, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                        i4 = i6;
                    }
                } else {
                    j4 = 2048;
                }
                i4 = i6;
                str2 = null;
            } else {
                j3 = 784;
            }
            if ((j2 & j6) != 0) {
                if (aVar != null) {
                    qVar = aVar.t;
                } else {
                    qVar = null;
                }
                T(6, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableField = aVar.x;
                } else {
                    observableField = null;
                }
                j4 = 2048;
                R(7, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                    i4 = i6;
                }
            } else {
                j4 = 2048;
            }
            i4 = i6;
            str2 = null;
        } else {
            j3 = 784;
            j4 = 2048;
            j5 = 896;
            j6 = 832;
            i2 = 0;
            h1Var = null;
            restaurant = null;
            str = null;
            nVar = null;
            i3 = 0;
            qVar = null;
            str2 = null;
            i4 = 0;
            zT3 = false;
        }
        long j12 = j2 & 512;
        HashMap map = j12 != 0 ? (HashMap) in.swiggy.android.dish.viewprovider.a.f43853f.getF87262a() : null;
        if ((j2 & j4) != 0) {
            ObservableInt observableInt2 = aVar != null ? aVar.u : null;
            j7 = 776;
            R(3, observableInt2);
            i5 = observableInt2 != null ? observableInt2.b : 0;
            j8 = j2 & j7;
            if (j8 != 0) {
                i5 = 0;
            } else if (!zT3) {
                i5 = Integer.MAX_VALUE;
            }
            if ((j2 & 768) != 0) {
                com.facebook.appevents.c.o0(this.w, h1Var);
                if (this.x.m()) {
                    ((androidx.databinding.z) this.x.b).N(225, null);
                }
                if (!this.B.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.B.f6552a, i4);
                }
                if (!this.C.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.C.f6552a, i4);
                }
                if (this.C.m()) {
                    ((androidx.databinding.z) this.C.b).N(158, restaurant);
                }
                com.facebook.appevents.c.o0(this.F, h1Var);
            } else {
                j2 = j2;
            }
            if ((j2 & 770) != 0 && !this.x.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
            }
            if (j8 != 0) {
                this.y.setMaxHeight(i5);
            }
            if ((j2 & j6) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
            }
            if (j12 != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j2 & 804) != 0 && this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(66, nVar);
            }
            if ((j2 & j5) != 0) {
                com.bumptech.glide.d.y0(this.D, str2);
            }
            if ((j2 & 769) != 0) {
                com.bumptech.glide.d.y0(this.E, str);
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.d0(this.F, i3);
            }
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.B.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.C.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        j7 = 776;
        j8 = j2 & j7;
        if (j8 != 0) {
            i5 = 0;
        } else if (!zT3) {
            i5 = Integer.MAX_VALUE;
        }
        if ((j2 & 768) != 0) {
            com.facebook.appevents.c.o0(this.w, h1Var);
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, null);
            }
            if (!this.B.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.B.f6552a, i4);
            }
            if (!this.C.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.C.f6552a, i4);
            }
            if (this.C.m()) {
                ((androidx.databinding.z) this.C.b).N(158, restaurant);
            }
            com.facebook.appevents.c.o0(this.F, h1Var);
        } else {
            j2 = j2;
        }
        if ((j2 & 770) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
        }
        if (j8 != 0) {
            this.y.setMaxHeight(i5);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if (j12 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 804) != 0) {
            ((androidx.databinding.z) this.B.b).N(66, nVar);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.D, str2);
        }
        if ((j2 & 769) != 0) {
            com.bumptech.glide.d.y0(this.E, str);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d0(this.F, i3);
        }
        zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.B.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.C.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 512L;
        }
        C();
    }
}

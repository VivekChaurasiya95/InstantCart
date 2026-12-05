package in.swiggy.android.imCart.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.imCart.w;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final RecyclerView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public in.swiggy.android.imCart.customisation.viewModel.b F;
    public long G;
    public final LinearLayout w;
    public final FrameLayout x;
    public final DlsTextView y;
    public final RecyclerView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[7];
        this.w = linearLayout;
        this.x = frameLayout;
        this.y = dlsTextView;
        this.z = recyclerView;
        this.A = recyclerView2;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.G = -1L;
        linearLayout.setTag(null);
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        recyclerView.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        recyclerView2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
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
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_KB;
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
        this.F = (in.swiggy.android.imCart.customisation.viewModel.b) obj;
        synchronized (this) {
            this.G |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0149  */
    /* JADX WARN: Code duplicated, block: B:116:0x014c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0154  */
    /* JADX WARN: Code duplicated, block: B:120:0x0157  */
    /* JADX WARN: Code duplicated, block: B:123:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0160  */
    /* JADX WARN: Code duplicated, block: B:125:0x0163  */
    /* JADX WARN: Code duplicated, block: B:128:0x016b  */
    /* JADX WARN: Code duplicated, block: B:129:0x017e  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        in.swiggy.android.listingkit.rv.b bVar;
        String str2;
        String str3;
        int i2;
        boolean z4;
        q qVar;
        String string;
        int i3;
        int i4;
        q qVar2;
        boolean z5;
        boolean z6;
        long j8;
        int i5;
        int i6;
        boolean z7;
        String str4;
        boolean z8;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean3;
        boolean z9;
        DlsTextView dlsTextView;
        Resources resources;
        int i7;
        long j9;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.imCart.customisation.viewModel.b bVar2 = this.F;
        if ((8191 & j2) != 0) {
            if ((j2 & 6160) != 0) {
                if (bVar2 != null) {
                    bVar = bVar2.o;
                    observableBoolean4 = bVar2.p;
                } else {
                    observableBoolean4 = null;
                    bVar = null;
                }
                j3 = 7168;
                R(4, observableBoolean4);
                z5 = observableBoolean4 != null ? observableBoolean4.b : false;
            } else {
                j3 = 7168;
                z5 = false;
                bVar = null;
            }
            if ((j2 & 6145) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = bVar2 != null ? bVar2.x : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            int i8 = ((j2 & 6144) == 0 || bVar2 == null) ? 0 : bVar2.u;
            if ((j2 & 6146) != 0) {
                j4 = 6656;
                ObservableBoolean observableBoolean5 = bVar2 != null ? bVar2.w : null;
                R(1, observableBoolean5);
                if (observableBoolean5 != null) {
                    z6 = observableBoolean5.b;
                }
                j8 = j2 & 6148;
                j5 = 6400;
                if (j8 != 0) {
                    if (bVar2 != null) {
                        observableBoolean3 = bVar2.n;
                    } else {
                        observableBoolean3 = null;
                    }
                    j6 = 6272;
                    R(2, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z9 = observableBoolean3.b;
                    } else {
                        z9 = false;
                    }
                    if (j8 != 0) {
                        if (z9) {
                            j9 = 81920;
                        } else {
                            j9 = 40960;
                        }
                        j2 |= j9;
                    }
                    if (z9) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    dlsTextView = this.E;
                    if (z9) {
                        resources = dlsTextView.getResources();
                        i7 = p0.prebook_customisation_cart_cta;
                    } else {
                        resources = dlsTextView.getResources();
                        i7 = p0.customisation_cart_cta;
                    }
                    string = resources.getString(i7);
                } else {
                    j6 = 6272;
                    i5 = 0;
                    string = null;
                }
                if ((j2 & 6152) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.v;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 6176) != 0) {
                    if (bVar2 != null) {
                        observableBoolean2 = bVar2.r;
                    } else {
                        observableBoolean2 = null;
                    }
                    j7 = 6208;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    }
                    if ((j2 & j7) == 0) {
                        str4 = null;
                    } else {
                        if (bVar2 != null) {
                            observableField2 = bVar2.s;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (bVar2 != null) {
                            qVar2 = bVar2.f52188m;
                        } else {
                            qVar2 = null;
                        }
                        T(7, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & 6400) != 0) {
                        if (bVar2 != null) {
                            qVar = bVar2.f52187l;
                        } else {
                            qVar = null;
                        }
                        T(8, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j4) == 0) {
                        z8 = false;
                    } else {
                        if (bVar2 != null) {
                            observableBoolean = bVar2.t;
                        } else {
                            observableBoolean = null;
                        }
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z8 = observableBoolean.b;
                        } else {
                            z8 = false;
                        }
                    }
                    if ((j2 & j3) == 0) {
                        z = z8;
                        z2 = z7;
                        i4 = i6;
                        i3 = i5;
                        z4 = z6;
                        i2 = i8;
                        str3 = str4;
                        z3 = z5;
                        str = null;
                    } else {
                        if (bVar2 != null) {
                            observableField = bVar2.q;
                        } else {
                            observableField = null;
                        }
                        R(10, observableField);
                        if (observableField != null) {
                            boolean z10 = z5;
                            str = (String) observableField.e();
                            z = z8;
                            z2 = z7;
                            i4 = i6;
                            i3 = i5;
                            z4 = z6;
                            i2 = i8;
                            str3 = str4;
                            z3 = z10;
                        } else {
                            z = z8;
                            z2 = z7;
                            i4 = i6;
                            i3 = i5;
                            z4 = z6;
                            i2 = i8;
                            str3 = str4;
                            z3 = z5;
                            str = null;
                        }
                    }
                } else {
                    j7 = 6208;
                }
                z7 = false;
                if ((j2 & j7) == 0) {
                    str4 = null;
                } else {
                    if (bVar2 != null) {
                        observableField2 = bVar2.s;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (bVar2 != null) {
                        qVar2 = bVar2.f52188m;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 6400) != 0) {
                    if (bVar2 != null) {
                        qVar = bVar2.f52187l;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j4) == 0) {
                    z8 = false;
                } else {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.t;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z8 = observableBoolean.b;
                    } else {
                        z8 = false;
                    }
                }
                if ((j2 & j3) == 0) {
                    z = z8;
                    z2 = z7;
                    i4 = i6;
                    i3 = i5;
                    z4 = z6;
                    i2 = i8;
                    str3 = str4;
                    z3 = z5;
                    str = null;
                } else {
                    if (bVar2 != null) {
                        observableField = bVar2.q;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        boolean z11 = z5;
                        str = (String) observableField.e();
                        z = z8;
                        z2 = z7;
                        i4 = i6;
                        i3 = i5;
                        z4 = z6;
                        i2 = i8;
                        str3 = str4;
                        z3 = z11;
                    } else {
                        z = z8;
                        z2 = z7;
                        i4 = i6;
                        i3 = i5;
                        z4 = z6;
                        i2 = i8;
                        str3 = str4;
                        z3 = z5;
                        str = null;
                    }
                }
            } else {
                j4 = 6656;
            }
            z6 = false;
            j8 = j2 & 6148;
            j5 = 6400;
            if (j8 != 0) {
                if (bVar2 != null) {
                    observableBoolean3 = bVar2.n;
                } else {
                    observableBoolean3 = null;
                }
                j6 = 6272;
                R(2, observableBoolean3);
                if (observableBoolean3 != null) {
                    z9 = observableBoolean3.b;
                } else {
                    z9 = false;
                }
                if (j8 != 0) {
                    if (z9) {
                        j9 = 81920;
                    } else {
                        j9 = 40960;
                    }
                    j2 |= j9;
                }
                if (z9) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                dlsTextView = this.E;
                if (z9) {
                    resources = dlsTextView.getResources();
                    i7 = p0.prebook_customisation_cart_cta;
                } else {
                    resources = dlsTextView.getResources();
                    i7 = p0.customisation_cart_cta;
                }
                string = resources.getString(i7);
            } else {
                j6 = 6272;
                i5 = 0;
                string = null;
            }
            if ((j2 & 6152) == 0) {
                i6 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt = bVar2.v;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 6176) != 0) {
                if (bVar2 != null) {
                    observableBoolean2 = bVar2.r;
                } else {
                    observableBoolean2 = null;
                }
                j7 = 6208;
                R(5, observableBoolean2);
                if (observableBoolean2 != null) {
                    z7 = observableBoolean2.b;
                }
                if ((j2 & j7) == 0) {
                    str4 = null;
                } else {
                    if (bVar2 != null) {
                        observableField2 = bVar2.s;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (bVar2 != null) {
                        qVar2 = bVar2.f52188m;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 6400) != 0) {
                    if (bVar2 != null) {
                        qVar = bVar2.f52187l;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j4) == 0) {
                    z8 = false;
                } else {
                    if (bVar2 != null) {
                        observableBoolean = bVar2.t;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z8 = observableBoolean.b;
                    } else {
                        z8 = false;
                    }
                }
                if ((j2 & j3) == 0) {
                    z = z8;
                    z2 = z7;
                    i4 = i6;
                    i3 = i5;
                    z4 = z6;
                    i2 = i8;
                    str3 = str4;
                    z3 = z5;
                    str = null;
                } else {
                    if (bVar2 != null) {
                        observableField = bVar2.q;
                    } else {
                        observableField = null;
                    }
                    R(10, observableField);
                    if (observableField != null) {
                        boolean z12 = z5;
                        str = (String) observableField.e();
                        z = z8;
                        z2 = z7;
                        i4 = i6;
                        i3 = i5;
                        z4 = z6;
                        i2 = i8;
                        str3 = str4;
                        z3 = z12;
                    } else {
                        z = z8;
                        z2 = z7;
                        i4 = i6;
                        i3 = i5;
                        z4 = z6;
                        i2 = i8;
                        str3 = str4;
                        z3 = z5;
                        str = null;
                    }
                }
            } else {
                j7 = 6208;
            }
            z7 = false;
            if ((j2 & j7) == 0) {
                str4 = null;
            } else {
                if (bVar2 != null) {
                    observableField2 = bVar2.s;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & j6) != 0) {
                if (bVar2 != null) {
                    qVar2 = bVar2.f52188m;
                } else {
                    qVar2 = null;
                }
                T(7, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & 6400) != 0) {
                if (bVar2 != null) {
                    qVar = bVar2.f52187l;
                } else {
                    qVar = null;
                }
                T(8, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j4) == 0) {
                z8 = false;
            } else {
                if (bVar2 != null) {
                    observableBoolean = bVar2.t;
                } else {
                    observableBoolean = null;
                }
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    z8 = observableBoolean.b;
                } else {
                    z8 = false;
                }
            }
            if ((j2 & j3) == 0) {
                z = z8;
                z2 = z7;
                i4 = i6;
                i3 = i5;
                z4 = z6;
                i2 = i8;
                str3 = str4;
                z3 = z5;
                str = null;
            } else {
                if (bVar2 != null) {
                    observableField = bVar2.q;
                } else {
                    observableField = null;
                }
                R(10, observableField);
                if (observableField != null) {
                    boolean z13 = z5;
                    str = (String) observableField.e();
                    z = z8;
                    z2 = z7;
                    i4 = i6;
                    i3 = i5;
                    z4 = z6;
                    i2 = i8;
                    str3 = str4;
                    z3 = z13;
                } else {
                    z = z8;
                    z2 = z7;
                    i4 = i6;
                    i3 = i5;
                    z4 = z6;
                    i2 = i8;
                    str3 = str4;
                    z3 = z5;
                    str = null;
                }
            }
        } else {
            j3 = 7168;
            j4 = 6656;
            j5 = 6400;
            j6 = 6272;
            j7 = 6208;
            j2 = j2;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            bVar = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            z4 = false;
            qVar = null;
            string = null;
            i3 = 0;
            i4 = 0;
            qVar2 = null;
        }
        if ((j2 & 6144) != 0) {
            m.c0(i2, this.w);
        }
        if ((j2 & 6152) != 0) {
            LinearLayout linearLayout = this.w;
            linearLayout.getClass();
            if (i4 < 0) {
                i4 = 0;
            }
            linearLayout.post(new in.swiggy.android.instamart.b(linearLayout, i4, 0));
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 6146) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if ((j2 & 4096) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, l.x(), true, false, null, null, 0, 0, null, false, null);
            RecyclerView recyclerView = this.A;
            Drawable drawableQ = com.bumptech.glide.e.q(recyclerView.getContext(), in.swiggy.android.commonsui.ui.h.dotted_line_2dp);
            drawableQ.getClass();
            recyclerView.h(new in.swiggy.android.commonsui.view.decorations.a(drawableQ));
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, l.x(), true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 6160) != 0) {
            RecyclerView recyclerView2 = this.z;
            recyclerView2.getClass();
            if (z3) {
                recyclerView2.post(new w(0, recyclerView2, bVar, z3));
            }
        }
        if ((j2 & 6148) != 0) {
            m.d(this.A, i3);
            com.bumptech.glide.d.y0(this.E, string);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, qVar2);
        }
        if ((j2 & 6176) != 0) {
            com.facebook.appevents.c.z0(this.B, z2);
        }
        if ((j2 & 6145) != 0) {
            com.bumptech.glide.d.y0(this.C, str2);
        }
        if ((j2 & j7) != 0) {
            com.bumptech.glide.d.y0(this.D, str3);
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
            this.G = 4096L;
        }
        C();
    }
}

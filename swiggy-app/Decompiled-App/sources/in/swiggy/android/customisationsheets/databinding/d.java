package in.swiggy.android.customisationsheets.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.customisationsheets.sheets.viewmodels.k;
import in.swiggy.android.customisationsheets.utils.l;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.HashMap;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends z {
    public static final SparseIntArray K;
    public final ConstraintLayout A;
    public final View B;
    public final DlsTextView C;
    public final DlsTextView D;
    public k E;
    public final NormalButton F;
    public final NormalButton G;
    public c H;
    public c I;
    public long J;
    public final NormalButton w;
    public final FrameLayout x;
    public final RecyclerView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.root_layout, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, K);
        NormalButton normalButton = (NormalButton) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[10];
        View view2 = (View) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = normalButton;
        this.x = frameLayout;
        this.y = recyclerView;
        this.z = linearLayout;
        this.A = constraintLayout2;
        this.B = view2;
        this.C = dlsTextView;
        this.D = dlsTextView2;
        this.J = -1L;
        normalButton.setTag(null);
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
        linearLayout.setTag(null);
        NormalButton normalButton2 = (NormalButton) objArrX[7];
        this.F = normalButton2;
        normalButton2.setTag(null);
        NormalButton normalButton3 = (NormalButton) objArrX[9];
        this.G = normalButton3;
        normalButton3.setTag(null);
        view2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((k) obj);
        return true;
    }

    public final void Z(k kVar) {
        this.E = kVar;
        synchronized (this) {
            this.J |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x017e A[PHI: r8
  0x017e: PHI (r8v2 boolean) = (r8v1 boolean), (r8v5 boolean) binds: [B:105:0x016d, B:109:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x011c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    /* JADX WARN: Code duplicated, block: B:99:0x013a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        ThemeType themeType;
        in.swiggy.android.dls.button.a aVar;
        String str;
        c cVar;
        c cVar2;
        ButtonType buttonType;
        q qVar;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float dimension;
        Resources resources;
        int i2;
        long j8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        long j9;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        k kVar = this.E;
        if ((1023 & j2) != 0) {
            if ((j2 & 769) == 0) {
                str = null;
            } else {
                MutableLiveData mutableLiveData = kVar != null ? kVar.F : null;
                O(0, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.getValue();
                } else {
                    str = null;
                }
            }
            if ((j2 & 768) == 0 || kVar == null) {
                j4 = 896;
                j5 = 832;
                z = false;
                cVar = null;
                cVar2 = null;
            } else {
                j4 = 896;
                cVar = this.H;
                if (cVar == null) {
                    cVar = new c(1);
                    this.H = cVar;
                }
                cVar.b = kVar;
                z = kVar.s;
                j5 = 832;
                cVar2 = this.I;
                if (cVar2 == null) {
                    cVar2 = new c(0);
                    this.I = cVar2;
                }
                cVar2.b = kVar;
            }
            if ((j2 & 770) == 0) {
                buttonType = null;
            } else {
                ObservableField observableField3 = kVar != null ? kVar.I : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    buttonType = (ButtonType) observableField3.e();
                } else {
                    buttonType = null;
                }
            }
            if ((j2 & 772) != 0) {
                ObservableField observableField4 = kVar != null ? kVar.f39262j : null;
                j6 = 800;
                R(2, observableField4);
                if (observableField4 != null) {
                    aVar = (in.swiggy.android.dls.button.a) observableField4.e();
                }
                j8 = j2 & 776;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.D;
                    } else {
                        observableBoolean2 = null;
                    }
                    j7 = 784;
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j8 != 0) {
                        if (z2) {
                            j9 = 40960;
                        } else {
                            j9 = 20480;
                        }
                        j2 |= j9;
                    }
                } else {
                    j7 = 784;
                    z2 = false;
                }
                if ((j2 & j7) != 0) {
                    if (kVar != null) {
                        qVar = kVar.v;
                    } else {
                        qVar = null;
                    }
                    T(4, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j6) == 0) {
                    z3 = false;
                } else {
                    if (kVar != null) {
                        observableBoolean = kVar.H;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.G;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 772;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.f39263k;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                } else {
                    j3 = 772;
                }
                str2 = null;
                if ((j2 & j4) == 0) {
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.f39263k;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
            } else {
                j6 = 800;
            }
            aVar = null;
            j8 = j2 & 776;
            if (j8 != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.D;
                } else {
                    observableBoolean2 = null;
                }
                j7 = 784;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j9 = 40960;
                    } else {
                        j9 = 20480;
                    }
                    j2 |= j9;
                }
            } else {
                j7 = 784;
                z2 = false;
            }
            if ((j2 & j7) != 0) {
                if (kVar != null) {
                    qVar = kVar.v;
                } else {
                    qVar = null;
                }
                T(4, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j6) == 0) {
                z3 = false;
            } else {
                if (kVar != null) {
                    observableBoolean = kVar.H;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (kVar != null) {
                    observableField2 = kVar.G;
                } else {
                    observableField2 = null;
                }
                j3 = 772;
                R(6, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & j4) == 0) {
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.f39263k;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
            } else {
                j3 = 772;
            }
            str2 = null;
            if ((j2 & j4) == 0) {
                themeType = null;
            } else {
                if (kVar != null) {
                    observableField = kVar.f39263k;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    themeType = (ThemeType) observableField.e();
                } else {
                    themeType = null;
                }
            }
        } else {
            j3 = 772;
            j4 = 896;
            j5 = 832;
            j6 = 800;
            j7 = 784;
            themeType = null;
            aVar = null;
            str = null;
            cVar = null;
            cVar2 = null;
            buttonType = null;
            qVar = null;
            str2 = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        HashMap map = (j2 & 512) != 0 ? (HashMap) l.f39274a.getF87262a() : null;
        if ((j2 & 24576) == 0) {
            z4 = false;
        } else {
            if (kVar != null) {
                z = kVar.s;
            }
            if ((j2 & 8192) != 0) {
                z4 = !z;
            } else {
                z4 = false;
            }
        }
        long j10 = j2 & 776;
        if (j10 != 0) {
            if (!z2) {
                z4 = false;
            }
            boolean z5 = z2 ? true : z;
            if (j10 != 0) {
                j2 |= z5 ? 2048L : FileUtils.ONE_KB;
            }
            RecyclerView recyclerView = this.y;
            if (z5) {
                resources = recyclerView.getResources();
                i2 = h.spacing_medium;
            } else {
                resources = recyclerView.getResources();
                i2 = h.spacing_x_large;
            }
            dimension = resources.getDimension(i2);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z4 = false;
        }
        if ((j2 & 768) != 0) {
            com.facebook.appevents.c.o0(this.w, cVar2);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.o0(this.F, cVar);
            com.facebook.appevents.c.o0(this.G, cVar2);
        }
        if ((j2 & 770) != 0) {
            this.w.setButtonType(buttonType);
            this.G.setButtonType(buttonType);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.e.R(this.w, aVar);
            com.bumptech.glide.e.R(this.G, aVar);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.e.S(this.w, themeType);
            com.bumptech.glide.e.S(this.G, themeType);
        }
        if ((j2 & 776) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
            m.e0(this.y, dimension);
        }
        if ((j2 & 512) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, true);
            com.facebook.appevents.c.n0(this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j7) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.z0(this.G, z3);
            com.facebook.appevents.c.z0(this.B, z3);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.C, str2);
        }
        if ((j2 & 769) != 0) {
            com.bumptech.glide.d.y0(this.D, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 512L;
        }
        C();
    }
}

package in.swiggy.android.imPdp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray I;
    public final View A;
    public final View B;
    public final DlsTextView C;
    public in.swiggy.android.imPdp.viewmodels.j D;
    public final ConstraintLayout E;
    public final LinearLayout F;
    public w0 G;
    public long H;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.thumbnail1, 7);
        sparseIntArray.put(in.swiggy.android.imPdp.m.thumbnail2, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, I);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        View view2 = (View) objArrX[7];
        View view3 = (View) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = dlsTextView;
        this.z = linearLayout;
        this.A = view2;
        this.B = view3;
        this.C = dlsTextView2;
        this.H = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        this.F = linearLayout2;
        linearLayout2.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imPdp.viewmodels.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imPdp.viewmodels.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.H |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x0138  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float dimension;
        float f3;
        boolean z;
        boolean z2;
        boolean z3;
        w0 w0Var;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.span.e eVar3;
        boolean z4;
        w0 w0Var2;
        in.swiggy.android.dls.span.e eVar4;
        boolean z5;
        long j6;
        ObservableBoolean observableBoolean;
        int i2;
        int i3;
        int i4;
        long j7;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.j jVar = this.D;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                eVar3 = null;
            } else {
                ObservableField observableField3 = jVar != null ? jVar.f52893h : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    eVar3 = (in.swiggy.android.dls.span.e) observableField3.e();
                } else {
                    eVar3 = null;
                }
            }
            if ((j2 & 194) != 0) {
                ObservableBoolean observableBoolean3 = jVar != null ? jVar.n : null;
                R(1, observableBoolean3);
                z4 = !(observableBoolean3 != null ? observableBoolean3.b : false);
            } else {
                z4 = false;
            }
            if ((j2 & 192) == 0 || jVar == null) {
                j4 = 224;
                w0Var2 = null;
            } else {
                w0Var2 = this.G;
                if (w0Var2 == null) {
                    j4 = 224;
                    w0Var2 = new w0(24);
                    this.G = w0Var2;
                } else {
                    j4 = 224;
                }
                w0Var2.b = jVar;
            }
            if ((j2 & 196) != 0) {
                if (jVar != null) {
                    gVar = (in.swiggy.android.dls.imageloading.g) jVar.f52897l.getF87262a();
                    hVar = (in.swiggy.android.dls.imageloading.h) jVar.f52896k.getF87262a();
                    j5 = 208;
                    observableField2 = jVar.f52898m;
                } else {
                    j5 = 208;
                    gVar = null;
                    hVar = null;
                    observableField2 = null;
                }
                R(2, observableField2);
                str = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & 200) != 0) {
                    if (jVar != null) {
                        observableField = jVar.f52892g;
                    } else {
                        observableField = null;
                    }
                    j3 = 200;
                    R(3, observableField);
                    eVar4 = observableField != null ? (in.swiggy.android.dls.span.e) observableField.e() : null;
                    if ((j2 & j5) == 0) {
                        z5 = false;
                    } else {
                        if (jVar != null) {
                            observableBoolean2 = jVar.f52895j;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                    }
                    j6 = j2 & j4;
                    if (j6 != 0) {
                        if (jVar != null) {
                            observableBoolean = jVar.f52894i;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (j6 != 0) {
                            if (z) {
                                j7 = 10752;
                            } else {
                                j7 = 5376;
                            }
                            j2 |= j7;
                        }
                        Resources resources = this.E.getResources();
                        if (z) {
                            i2 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                        } else {
                            i2 = in.swiggy.android.searchresults.h.dimen_4dp;
                        }
                        float dimension2 = resources.getDimension(i2);
                        Resources resources2 = this.C.getResources();
                        if (z) {
                            i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                        }
                        float dimension3 = resources2.getDimension(i3);
                        Resources resources3 = this.E.getResources();
                        if (z) {
                            i4 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                        } else {
                            i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                        }
                        dimension = resources3.getDimension(i4);
                        w0 w0Var3 = w0Var2;
                        z3 = z4;
                        z2 = z5;
                        eVar2 = eVar4;
                        eVar = eVar3;
                        w0Var = w0Var3;
                        f3 = dimension3;
                        f2 = dimension2;
                    } else {
                        w0 w0Var4 = w0Var2;
                        z3 = z4;
                        z2 = z5;
                        eVar2 = eVar4;
                        eVar = eVar3;
                        w0Var = w0Var4;
                        f2 = 0.0f;
                        dimension = 0.0f;
                        f3 = 0.0f;
                        z = false;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean2 = jVar.f52895j;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                j6 = j2 & j4;
                if (j6 != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.f52894i;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j7 = 10752;
                        } else {
                            j7 = 5376;
                        }
                        j2 |= j7;
                    }
                    Resources resources4 = this.E.getResources();
                    if (z) {
                        i2 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                    } else {
                        i2 = in.swiggy.android.searchresults.h.dimen_4dp;
                    }
                    float dimension4 = resources4.getDimension(i2);
                    Resources resources5 = this.C.getResources();
                    if (z) {
                        i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    }
                    float dimension5 = resources5.getDimension(i3);
                    Resources resources6 = this.E.getResources();
                    if (z) {
                        i4 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    } else {
                        i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                    }
                    dimension = resources6.getDimension(i4);
                    w0 w0Var5 = w0Var2;
                    z3 = z4;
                    z2 = z5;
                    eVar2 = eVar4;
                    eVar = eVar3;
                    w0Var = w0Var5;
                    f3 = dimension5;
                    f2 = dimension4;
                } else {
                    w0 w0Var6 = w0Var2;
                    z3 = z4;
                    z2 = z5;
                    eVar2 = eVar4;
                    eVar = eVar3;
                    w0Var = w0Var6;
                    f2 = 0.0f;
                    dimension = 0.0f;
                    f3 = 0.0f;
                    z = false;
                }
            } else {
                j5 = 208;
                gVar = null;
                hVar = null;
            }
            if ((j2 & 200) != 0) {
                if (jVar != null) {
                    observableField = jVar.f52892g;
                } else {
                    observableField = null;
                }
                j3 = 200;
                R(3, observableField);
                if (observableField != null) {
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean2 = jVar.f52895j;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                j6 = j2 & j4;
                if (j6 != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.f52894i;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j7 = 10752;
                        } else {
                            j7 = 5376;
                        }
                        j2 |= j7;
                    }
                    Resources resources7 = this.E.getResources();
                    if (z) {
                        i2 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                    } else {
                        i2 = in.swiggy.android.searchresults.h.dimen_4dp;
                    }
                    float dimension6 = resources7.getDimension(i2);
                    Resources resources8 = this.C.getResources();
                    if (z) {
                        i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    }
                    float dimension7 = resources8.getDimension(i3);
                    Resources resources9 = this.E.getResources();
                    if (z) {
                        i4 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    } else {
                        i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                    }
                    dimension = resources9.getDimension(i4);
                    w0 w0Var7 = w0Var2;
                    z3 = z4;
                    z2 = z5;
                    eVar2 = eVar4;
                    eVar = eVar3;
                    w0Var = w0Var7;
                    f3 = dimension7;
                    f2 = dimension6;
                } else {
                    w0 w0Var8 = w0Var2;
                    z3 = z4;
                    z2 = z5;
                    eVar2 = eVar4;
                    eVar = eVar3;
                    w0Var = w0Var8;
                    f2 = 0.0f;
                    dimension = 0.0f;
                    f3 = 0.0f;
                    z = false;
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j5) == 0) {
                z5 = false;
            } else {
                if (jVar != null) {
                    observableBoolean2 = jVar.f52895j;
                } else {
                    observableBoolean2 = null;
                }
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
            }
            j6 = j2 & j4;
            if (j6 != 0) {
                if (jVar != null) {
                    observableBoolean = jVar.f52894i;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j6 != 0) {
                    if (z) {
                        j7 = 10752;
                    } else {
                        j7 = 5376;
                    }
                    j2 |= j7;
                }
                Resources resources10 = this.E.getResources();
                if (z) {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                } else {
                    i2 = in.swiggy.android.searchresults.h.dimen_4dp;
                }
                float dimension8 = resources10.getDimension(i2);
                Resources resources11 = this.C.getResources();
                if (z) {
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                } else {
                    i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                }
                float dimension9 = resources11.getDimension(i3);
                Resources resources12 = this.E.getResources();
                if (z) {
                    i4 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                } else {
                    i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                }
                dimension = resources12.getDimension(i4);
                w0 w0Var9 = w0Var2;
                z3 = z4;
                z2 = z5;
                eVar2 = eVar4;
                eVar = eVar3;
                w0Var = w0Var9;
                f3 = dimension9;
                f2 = dimension8;
            } else {
                w0 w0Var10 = w0Var2;
                z3 = z4;
                z2 = z5;
                eVar2 = eVar4;
                eVar = eVar3;
                w0Var = w0Var10;
                f2 = 0.0f;
                dimension = 0.0f;
                f3 = 0.0f;
                z = false;
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            f2 = 0.0f;
            dimension = 0.0f;
            f3 = 0.0f;
            z = false;
            z2 = false;
            z3 = false;
            w0Var = null;
            gVar = null;
            hVar = null;
            str = null;
            eVar = null;
            eVar2 = null;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.j0(this.E, dimension);
            kotlin.jvm.internal.m.e0(this.E, f2);
            com.facebook.appevents.c.z0(this.F, z);
            com.facebook.appevents.c.z0(this.z, z);
            kotlin.jvm.internal.m.i0(this.C, f3);
        }
        if ((j2 & 196) != 0) {
            androidx.transition.o.B(this.x, str, hVar, gVar);
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.o0(this.E, w0Var);
        }
        if ((j2 & 193) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, eVar);
        }
        if ((j2 & 194) != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.C, eVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 128L;
        }
        C();
    }
}

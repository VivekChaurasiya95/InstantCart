package in.swiggy.android.widgetitem.menufooter.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menucommons.viewmodel.e;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.widgetitem.menufooter.d;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray K;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final ConstraintLayout C;
    public final View D;
    public final SwiggyImageView E;
    public final SwiggyImageView F;
    public final DlsTextView G;
    public in.swiggy.android.widgetitem.menufooter.c H;
    public in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a I;
    public long J;
    public final View w;
    public final RecyclerView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(d.divider_end, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, K);
        View view2 = (View) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        View view3 = (View) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view4 = (View) objArrX[7];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[4];
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        this.w = view2;
        this.x = recyclerView;
        this.y = dlsTextView;
        this.z = view3;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = constraintLayout;
        this.D = view4;
        this.E = swiggyImageView;
        this.F = swiggyImageView2;
        this.G = dlsTextView3;
        this.J = -1L;
        view2.setTag(null);
        recyclerView.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        view4.setTag(null);
        swiggyImageView.setTag(null);
        swiggyImageView2.setTag(null);
        dlsTextView3.setTag(null);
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.H = (in.swiggy.android.widgetitem.menufooter.c) obj;
        synchronized (this) {
            this.J |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:80:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar;
        String str;
        String str2;
        String str3;
        q qVar;
        HashMap map;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        HashMap map2;
        boolean z4;
        long j6;
        ObservableBoolean observableBoolean;
        boolean z5;
        int i2;
        long j7;
        ObservableBoolean observableBoolean2;
        boolean z6;
        ObservableField observableField;
        e eVar;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.widgetitem.menufooter.c cVar = this.H;
        long j8 = 98;
        if ((127 & j2) != 0) {
            j3 = 112;
            int i3 = 3;
            if ((j2 & 96) != 0) {
                if (cVar != null) {
                    aVar = this.I;
                    if (aVar == null) {
                        aVar = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(i3);
                        this.I = aVar;
                    }
                    aVar.b = cVar;
                    str = (String) cVar.p.getF87262a();
                    j4 = 104;
                    map2 = cVar.f79527g;
                    eVar = cVar.f79531k;
                } else {
                    j4 = 104;
                    aVar = null;
                    str = null;
                    map2 = null;
                    eVar = null;
                }
                str2 = eVar != null ? eVar.f56181a : null;
            } else {
                j4 = 104;
                aVar = null;
                str = null;
                map2 = null;
                str2 = null;
            }
            if ((j2 & 97) != 0) {
                j5 = 100;
                ObservableBoolean observableBoolean3 = cVar != null ? cVar.f79533m : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                }
                if ((j2 & 98) == 0) {
                    str3 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f79532l;
                    } else {
                        observableField = null;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.f79528h;
                        if (observableBoolean2 == null) {
                            Intrinsics.l("hideFooter");
                            throw null;
                        }
                    } else {
                        observableBoolean2 = null;
                    }
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    z4 = !z6;
                } else {
                    z4 = false;
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        qVar = cVar.f79530j;
                    } else {
                        qVar = null;
                    }
                    T(3, qVar);
                } else {
                    qVar = null;
                }
                j6 = j2 & 112;
                if (j6 != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.f79529i;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    if (j6 != 0) {
                        if (z5) {
                            j7 = 256;
                        } else {
                            j7 = 128;
                        }
                        j2 |= j7;
                    }
                    Resources resources = this.A.getResources();
                    if (z5) {
                        i2 = h.spacing_medium;
                    } else {
                        i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    float dimension = resources.getDimension(i2);
                    boolean z7 = z4;
                    z2 = z5;
                    z = z7;
                    map = map2;
                    f2 = dimension;
                } else {
                    z = z4;
                    map = map2;
                    f2 = 0.0f;
                    z2 = false;
                }
            } else {
                j5 = 100;
            }
            z3 = false;
            if ((j2 & 98) == 0) {
                str3 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.f79532l;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableBoolean2 = cVar.f79528h;
                    if (observableBoolean2 == null) {
                        Intrinsics.l("hideFooter");
                        throw null;
                    }
                } else {
                    observableBoolean2 = null;
                }
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = false;
                }
                z4 = !z6;
            } else {
                z4 = false;
            }
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    qVar = cVar.f79530j;
                } else {
                    qVar = null;
                }
                T(3, qVar);
            } else {
                qVar = null;
            }
            j6 = j2 & 112;
            if (j6 != 0) {
                if (cVar != null) {
                    observableBoolean = cVar.f79529i;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
                if (j6 != 0) {
                    if (z5) {
                        j7 = 256;
                    } else {
                        j7 = 128;
                    }
                    j2 |= j7;
                }
                Resources resources2 = this.A.getResources();
                if (z5) {
                    i2 = h.spacing_medium;
                } else {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                float dimension2 = resources2.getDimension(i2);
                boolean z8 = z4;
                z2 = z5;
                z = z8;
                map = map2;
                f2 = dimension2;
            } else {
                z = z4;
                map = map2;
                f2 = 0.0f;
                z2 = false;
            }
        } else {
            j8 = 98;
            j3 = 112;
            j4 = 104;
            j5 = 100;
            aVar = null;
            str = null;
            str2 = null;
            str3 = null;
            qVar = null;
            map = null;
            f2 = 0.0f;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((j2 & j3) != 0) {
            m.e(this.w, Boolean.valueOf(z2));
            m.e(this.x, Boolean.valueOf(z2));
            m.e(this.y, Boolean.valueOf(z2));
            m.j0(this.A, f2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((64 & j2) != 0) {
            com.facebook.appevents.c.n0(this.x, true);
        }
        if ((j2 & 96) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            l.K(this.A, str, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0(this.B, str2);
            com.facebook.appevents.c.o0(this.E, aVar);
            com.facebook.appevents.c.o0(this.F, aVar);
            com.facebook.appevents.c.o0(this.G, aVar);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.feature.fingerprint.e.q0(this.C, z);
        }
        if ((j2 & 97) != 0) {
            m.e(this.D, Boolean.valueOf(z3));
            m.e(this.E, Boolean.valueOf(z3));
            m.e(this.F, Boolean.valueOf(z3));
            m.e(this.G, Boolean.valueOf(z3));
        }
        if ((j2 & j8) != 0) {
            com.bumptech.glide.d.y0(this.G, str3);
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
            this.J = 64L;
        }
        C();
    }
}

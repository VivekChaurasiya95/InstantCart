package in.swiggy.android.mndutils.databinding;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mndutils.j;
import in.swiggy.android.mndutils.litemode.e;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray G;
    public final View A;
    public final View B;
    public final View C;
    public final DlsTextView D;
    public e E;
    public long F;
    public final DlsTextView w;
    public final ProgressBar x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(j.lite_switching_content, 6);
        sparseIntArray.put(j.lite_switching_signal, 7);
        sparseIntArray.put(j.lite_switching_signal_bar_3, 8);
        sparseIntArray.put(j.lite_switching_signal_bar_4, 9);
        sparseIntArray.put(j.lite_switching_signal_bar_5, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, G);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ProgressBar progressBar = (ProgressBar) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[8];
        View view5 = (View) objArrX[9];
        View view6 = (View) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = progressBar;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.B = view5;
        this.C = view6;
        this.D = dlsTextView2;
        this.F = -1L;
        dlsTextView.setTag(null);
        progressBar.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 16;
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
            this.F |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((e) obj);
        return true;
    }

    public final void Z(e eVar) {
        this.E = eVar;
        synchronized (this) {
            this.F |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x0114  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125  */
    /* JADX WARN: Code duplicated, block: B:95:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        int i4;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableFloat observableFloat2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        e eVar = this.E;
        long j5 = 255 & j2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            if ((j2 & 193) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = eVar != null ? eVar.f57171i : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 194) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt3 = eVar != null ? eVar.f57169g : null;
                R(1, observableInt3);
                if (observableInt3 != null) {
                    i2 = observableInt3.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 196) != 0) {
                ObservableFloat observableFloat3 = eVar != null ? eVar.f57172j : null;
                j4 = 224;
                R(2, observableFloat3);
                if (observableFloat3 != null) {
                    f3 = observableFloat3.b;
                }
                if ((j2 & 200) == 0) {
                    f4 = 0.0f;
                } else {
                    if (eVar != null) {
                        observableFloat2 = eVar.f57174l;
                    } else {
                        observableFloat2 = null;
                    }
                    R(3, observableFloat2);
                    if (observableFloat2 != null) {
                        f4 = observableFloat2.b;
                    } else {
                        f4 = 0.0f;
                    }
                }
                if ((j2 & 208) != 0) {
                    if (eVar != null) {
                        observableFloat = eVar.f57173k;
                    } else {
                        observableFloat = null;
                    }
                    j3 = 208;
                    R(4, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                } else {
                    j3 = 208;
                }
                if ((j2 & j4) != 0) {
                    if (eVar != null) {
                        observableInt = eVar.f57170h;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                        f2 = f5;
                    }
                    if ((j2 & j3) != 0 && z.p >= 11) {
                        this.w.setScaleX(f2);
                        this.w.setScaleY(f2);
                    }
                    if ((j2 & 200) != 0) {
                        DlsTextView dlsTextView = this.w;
                        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        in.swiggy.android.commons.utils.c.W(dlsTextView, textColor, TextColor.SUB_BRANDS_DINE_CASH_PRIMARY, f4);
                        in.swiggy.android.commons.utils.c.W(this.D, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, textColor, f4);
                    }
                    if ((j2 & 194) != 0) {
                        this.x.setProgress(i2);
                    }
                    if ((j2 & j4) != 0) {
                        View view = this.y;
                        view.getClass();
                        view.setBackgroundTintList(ColorStateList.valueOf(i4));
                    }
                    if ((j2 & 193) != 0) {
                        View view2 = this.z;
                        view2.getClass();
                        view2.setBackgroundTintList(ColorStateList.valueOf(i3));
                    }
                    if ((j2 & 196) != 0 || z.p < 11) {
                    }
                    this.D.setScaleX(f3);
                    this.D.setScaleY(f3);
                    return;
                }
                f2 = f5;
            } else {
                j4 = 224;
            }
            f3 = 0.0f;
            if ((j2 & 200) == 0) {
                f4 = 0.0f;
            } else {
                if (eVar != null) {
                    observableFloat2 = eVar.f57174l;
                } else {
                    observableFloat2 = null;
                }
                R(3, observableFloat2);
                if (observableFloat2 != null) {
                    f4 = observableFloat2.b;
                } else {
                    f4 = 0.0f;
                }
            }
            if ((j2 & 208) != 0) {
                if (eVar != null) {
                    observableFloat = eVar.f57173k;
                } else {
                    observableFloat = null;
                }
                j3 = 208;
                R(4, observableFloat);
                if (observableFloat != null) {
                    f5 = observableFloat.b;
                }
            } else {
                j3 = 208;
            }
            if ((j2 & j4) != 0) {
                if (eVar != null) {
                    observableInt = eVar.f57170h;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                    f2 = f5;
                }
                if ((j2 & j3) != 0) {
                    this.w.setScaleX(f2);
                    this.w.setScaleY(f2);
                }
                if ((j2 & 200) != 0) {
                    DlsTextView dlsTextView2 = this.w;
                    TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    in.swiggy.android.commons.utils.c.W(dlsTextView2, textColor2, TextColor.SUB_BRANDS_DINE_CASH_PRIMARY, f4);
                    in.swiggy.android.commons.utils.c.W(this.D, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, textColor2, f4);
                }
                if ((j2 & 194) != 0) {
                    this.x.setProgress(i2);
                }
                if ((j2 & j4) != 0) {
                    View view3 = this.y;
                    view3.getClass();
                    view3.setBackgroundTintList(ColorStateList.valueOf(i4));
                }
                if ((j2 & 193) != 0) {
                    View view4 = this.z;
                    view4.getClass();
                    view4.setBackgroundTintList(ColorStateList.valueOf(i3));
                }
                if ((j2 & 196) != 0) {
                }
            }
            f2 = f5;
        } else {
            j3 = 208;
            j4 = 224;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            i2 = 0;
            i3 = 0;
        }
        i4 = 0;
        if ((j2 & j3) != 0) {
            this.w.setScaleX(f2);
            this.w.setScaleY(f2);
        }
        if ((j2 & 200) != 0) {
            DlsTextView dlsTextView3 = this.w;
            TextColor textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            in.swiggy.android.commons.utils.c.W(dlsTextView3, textColor3, TextColor.SUB_BRANDS_DINE_CASH_PRIMARY, f4);
            in.swiggy.android.commons.utils.c.W(this.D, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, textColor3, f4);
        }
        if ((j2 & 194) != 0) {
            this.x.setProgress(i2);
        }
        if ((j2 & j4) != 0) {
            View view5 = this.y;
            view5.getClass();
            view5.setBackgroundTintList(ColorStateList.valueOf(i4));
        }
        if ((j2 & 193) != 0) {
            View view6 = this.z;
            view6.getClass();
            view6.setBackgroundTintList(ColorStateList.valueOf(i3));
        }
        if ((j2 & 196) != 0) {
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 128L;
        }
        C();
    }
}

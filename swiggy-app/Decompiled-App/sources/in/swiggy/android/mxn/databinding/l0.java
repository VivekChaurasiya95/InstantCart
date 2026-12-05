package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.LayerDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.view.RemoteLottieOrImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final RemoteLottieOrImageView A;
    public final View B;
    public in.swiggy.android.mxn.grid.viewmodels.remotelottie.e C;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g D;
    public long E;
    public final View w;
    public final ConstraintLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.overlay, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.countdown_timer_stub, 5);
    }

    public l0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, F);
        View view2 = (View) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        RemoteLottieOrImageView remoteLottieOrImageView = (RemoteLottieOrImageView) objArrX[1];
        View view3 = (View) objArrX[2];
        super(4, view, gVar);
        this.w = view2;
        this.x = constraintLayout;
        this.y = bVar;
        this.z = bVar2;
        this.A = remoteLottieOrImageView;
        this.B = view3;
        this.E = -1L;
        view2.setTag(null);
        constraintLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        remoteLottieOrImageView.setTag(null);
        view3.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float f3;
        float f4;
        float f5;
        LayerDrawable layerDrawable;
        int i2;
        int i3;
        boolean z;
        in.swiggy.android.dogallery.ui.a aVar;
        String str;
        ThemeType themeType;
        String str2;
        LayerDrawable layerDrawable2;
        boolean z2;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        String str3;
        float f6;
        float f7;
        float f8;
        int i4;
        LayerDrawable layerDrawable3;
        LayerDrawable layerDrawable4;
        int i5;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = this.C;
        long j8 = 63 & j2;
        long j9 = 48;
        float f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 48) == 0 || eVar == null) {
                j4 = 56;
                j5 = 52;
                j6 = 50;
                j7 = 49;
                f6 = 0.0f;
                f7 = 0.0f;
                f8 = 0.0f;
                z = false;
                aVar = null;
                str = null;
                themeType = null;
                str2 = null;
                z2 = false;
                gVar = null;
                str3 = null;
            } else {
                aVar = eVar.q2;
                z = eVar.y1;
                j4 = 56;
                str = eVar.g1;
                themeType = eVar.C1;
                j5 = 52;
                str2 = eVar.p1;
                float f10 = eVar.F;
                j6 = 50;
                z2 = eVar.A1;
                gVar = this.D;
                if (gVar == null) {
                    j7 = 49;
                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(25);
                    this.D = gVar;
                } else {
                    j7 = 49;
                }
                gVar.b = eVar;
                f7 = eVar.E;
                f8 = eVar.D;
                str3 = eVar.e1;
                f6 = eVar.C;
                f9 = f10;
            }
            if ((j2 & j7) != 0) {
                ObservableInt observableInt2 = eVar != null ? eVar.g2 : null;
                j3 = j2;
                i4 = 0;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                }
                if ((j3 & j6) == 0) {
                    layerDrawable3 = null;
                } else {
                    if (eVar != null) {
                        observableField2 = eVar.i2;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    if (observableField2 != null) {
                        layerDrawable3 = (LayerDrawable) observableField2.e();
                    } else {
                        layerDrawable3 = null;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (eVar != null) {
                        observableInt = eVar.h2;
                    } else {
                        observableInt = null;
                    }
                    layerDrawable4 = layerDrawable3;
                    R(2, observableInt);
                    i5 = observableInt != null ? observableInt.b : 0;
                    if ((j3 & j4) == 0) {
                        f5 = f6;
                        f3 = f7;
                        f4 = f8;
                        i3 = i5;
                        f2 = f9;
                        layerDrawable2 = layerDrawable4;
                        layerDrawable = null;
                    } else {
                        if (eVar != null) {
                            observableField = eVar.j2;
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            layerDrawable = (LayerDrawable) observableField.e();
                            f5 = f6;
                            f3 = f7;
                            f4 = f8;
                            i3 = i5;
                            f2 = f9;
                            layerDrawable2 = layerDrawable4;
                        } else {
                            f5 = f6;
                            f3 = f7;
                            f4 = f8;
                            i3 = i5;
                            f2 = f9;
                            layerDrawable2 = layerDrawable4;
                            layerDrawable = null;
                        }
                    }
                } else {
                    layerDrawable4 = layerDrawable3;
                }
                if ((j3 & j4) == 0) {
                    f5 = f6;
                    f3 = f7;
                    f4 = f8;
                    i3 = i5;
                    f2 = f9;
                    layerDrawable2 = layerDrawable4;
                    layerDrawable = null;
                } else {
                    if (eVar != null) {
                        observableField = eVar.j2;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        layerDrawable = (LayerDrawable) observableField.e();
                        f5 = f6;
                        f3 = f7;
                        f4 = f8;
                        i3 = i5;
                        f2 = f9;
                        layerDrawable2 = layerDrawable4;
                    } else {
                        f5 = f6;
                        f3 = f7;
                        f4 = f8;
                        i3 = i5;
                        f2 = f9;
                        layerDrawable2 = layerDrawable4;
                        layerDrawable = null;
                    }
                }
            } else {
                j3 = j2;
                i4 = 0;
            }
            i2 = i4;
            if ((j3 & j6) == 0) {
                layerDrawable3 = null;
            } else {
                if (eVar != null) {
                    observableField2 = eVar.i2;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                    layerDrawable3 = (LayerDrawable) observableField2.e();
                } else {
                    layerDrawable3 = null;
                }
            }
            if ((j3 & j5) != 0) {
                if (eVar != null) {
                    observableInt = eVar.h2;
                } else {
                    observableInt = null;
                }
                layerDrawable4 = layerDrawable3;
                R(2, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & j4) == 0) {
                    f5 = f6;
                    f3 = f7;
                    f4 = f8;
                    i3 = i5;
                    f2 = f9;
                    layerDrawable2 = layerDrawable4;
                    layerDrawable = null;
                } else {
                    if (eVar != null) {
                        observableField = eVar.j2;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        layerDrawable = (LayerDrawable) observableField.e();
                        f5 = f6;
                        f3 = f7;
                        f4 = f8;
                        i3 = i5;
                        f2 = f9;
                        layerDrawable2 = layerDrawable4;
                    } else {
                        f5 = f6;
                        f3 = f7;
                        f4 = f8;
                        i3 = i5;
                        f2 = f9;
                        layerDrawable2 = layerDrawable4;
                        layerDrawable = null;
                    }
                }
            } else {
                layerDrawable4 = layerDrawable3;
            }
            if ((j3 & j4) == 0) {
                f5 = f6;
                f3 = f7;
                f4 = f8;
                i3 = i5;
                f2 = f9;
                layerDrawable2 = layerDrawable4;
                layerDrawable = null;
            } else {
                if (eVar != null) {
                    observableField = eVar.j2;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    layerDrawable = (LayerDrawable) observableField.e();
                    f5 = f6;
                    f3 = f7;
                    f4 = f8;
                    i3 = i5;
                    f2 = f9;
                    layerDrawable2 = layerDrawable4;
                } else {
                    f5 = f6;
                    f3 = f7;
                    f4 = f8;
                    i3 = i5;
                    f2 = f9;
                    layerDrawable2 = layerDrawable4;
                    layerDrawable = null;
                }
            }
        } else {
            j3 = j2;
            j9 = 48;
            j4 = 56;
            j5 = 52;
            j6 = 50;
            j7 = 49;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
            layerDrawable = null;
            i2 = 0;
            i3 = 0;
            z = false;
            aVar = null;
            str = null;
            themeType = null;
            str2 = null;
            layerDrawable2 = null;
            z2 = false;
            gVar = null;
            str3 = null;
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.mxn.bindingadapters.c0.h(this.w, layerDrawable);
        }
        if ((j3 & j5) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.l(this.w, i3);
        }
        if ((j3 & j9) != 0) {
            com.facebook.appevents.c.o0(this.x, gVar);
            in.swiggy.android.mxn.bindingadapters.c0.d(this.x, eVar);
            androidx.compose.foundation.text.contextmenu.internal.z.N(this.x, f2, f3, f4, f5, 0);
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(38, str2);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(140, aVar);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(141, str);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(195, Boolean.valueOf(z2));
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, themeType);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(142, str3);
            }
            RemoteLottieOrImageView remoteLottieOrImageView = this.A;
            remoteLottieOrImageView.getClass();
            remoteLottieOrImageView.l(eVar);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.mxn.bindingadapters.c0.h(this.B, layerDrawable2);
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.k0(this.B, i2);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        C();
    }
}

package in.swiggy.android.dochatbot.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dochatbot.viewmodels.r;
import in.swiggy.android.dochatbot.viewmodels.x;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z H;
    public final AppCompatImageView A;
    public final ConstraintLayout B;
    public x C;
    public final ConstraintLayout D;
    public c E;
    public final b F;
    public long G;
    public final ConstraintLayout w;
    public final SwiggyEditTextView x;
    public final h y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        H = zVar;
        zVar.Q(0, new String[]{"favorite_toast"}, new int[]{6}, new int[]{in.swiggy.android.dochatbot.e.favorite_toast});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, H, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[3];
        h hVar = (h) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        this.w = constraintLayout;
        this.x = swiggyEditTextView;
        this.y = hVar;
        this.z = appCompatImageView;
        this.A = appCompatImageView2;
        this.B = constraintLayout2;
        this.F = new b(this, 0);
        this.G = -1L;
        constraintLayout.setTag(null);
        swiggyEditTextView.setTag(null);
        if (hVar != null) {
            hVar.f10148k = this;
        }
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        this.D = constraintLayout3;
        constraintLayout3.setTag(null);
        constraintLayout2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((x) obj);
        return true;
    }

    public final void Z(x xVar) {
        this.C = xVar;
        synchronized (this) {
            this.G |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        Drawable drawable;
        c cVar;
        r rVar;
        r rVar2;
        String str;
        boolean z;
        String str2;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        x xVar = this.C;
        int i4 = 0;
        if ((495 & j2) != 0) {
            if ((j2 & 385) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = xVar != null ? xVar.K : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            j4 = 448;
            int i5 = 3;
            if ((j2 & 384) == 0 || xVar == null) {
                j5 = 416;
                cVar = null;
                rVar = null;
                rVar2 = null;
            } else {
                cVar = this.E;
                if (cVar == null) {
                    cVar = new c(i4);
                    this.E = cVar;
                }
                cVar.b = xVar;
                j5 = 416;
                rVar = new r(xVar, i5);
                rVar2 = new r(xVar, i4);
            }
            j6 = 392;
            if ((j2 & 386) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = xVar != null ? xVar.x1 : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 388) != 0) {
                ObservableBoolean observableBoolean = xVar != null ? xVar.R : null;
                j3 = 388;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
                if ((j2 & 392) == 0) {
                    drawable = null;
                } else {
                    if (xVar != null) {
                        observableField2 = xVar.Q;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        drawable = (Drawable) observableField2.e();
                    } else {
                        drawable = null;
                    }
                }
                if ((j2 & j5) == 0) {
                    str2 = null;
                } else {
                    if (xVar != null) {
                        observableField = xVar.W;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 448) == 0) {
                    i2 = 0;
                } else {
                    if (xVar != null) {
                        observableInt = xVar.J;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j3 = 388;
            }
            z = false;
            if ((j2 & 392) == 0) {
                drawable = null;
            } else {
                if (xVar != null) {
                    observableField2 = xVar.Q;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    drawable = (Drawable) observableField2.e();
                } else {
                    drawable = null;
                }
            }
            if ((j2 & j5) == 0) {
                str2 = null;
            } else {
                if (xVar != null) {
                    observableField = xVar.W;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 448) == 0) {
                i2 = 0;
            } else {
                if (xVar != null) {
                    observableInt = xVar.J;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 388;
            j4 = 448;
            j5 = 416;
            j6 = 392;
            i2 = 0;
            i3 = 0;
            drawable = null;
            cVar = null;
            rVar = null;
            rVar2 = null;
            str = null;
            z = false;
            str2 = null;
        }
        long j7 = j2 & 256;
        int i6 = j7 != 0 ? in.swiggy.android.dls.f.textAppearanceBody3Medium : 0;
        if ((j2 & j6) != 0) {
            this.w.setBackground(drawable);
        }
        if ((j2 & 386) != 0) {
            this.x.setHint(str);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if (j7 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.x, i6);
            com.bumptech.glide.d.z0(this.x, null, this.F);
            com.bumptech.glide.d.u(this.D, false, true);
        }
        if ((j2 & j3) != 0) {
            View view = this.y.f10142e;
            view.getClass();
            if (z && view.getVisibility() != 0) {
                view.animate().cancel();
                com.swiggy.gandalf.widgets.v2.h.g(view.animate().alpha(1.0f)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 8)).setDuration(200L);
            } else if (!z && view.getVisibility() == 0) {
                view.animate().cancel();
                com.swiggy.gandalf.widgets.v2.h.g(view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp))).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 9)).setDuration(200L);
            }
        }
        if ((j2 & 384) != 0) {
            this.y.Z(xVar);
            com.facebook.appevents.c.o0(this.z, rVar2);
            com.facebook.appevents.c.o0(this.A, rVar);
            com.facebook.appevents.c.o0(this.B, cVar);
        }
        if ((j2 & j4) != 0) {
            m.d(this.z, i2);
        }
        if ((j2 & 385) != 0) {
            m.d(this.A, i3);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 256L;
        }
        this.y.t();
        C();
    }
}

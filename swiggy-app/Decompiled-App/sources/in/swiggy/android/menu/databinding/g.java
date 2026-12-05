package in.swiggy.android.menu.databinding;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.view.ExcludeSpacingTextView;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final ConstraintLayout A;
    public final ExcludeSpacingTextView B;
    public final DlsTextView C;
    public o0 D;
    public long E;
    public final LinearLayout w;
    public final MaterialCardView x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.orderabilty_card, 7);
        sparseIntArray.put(in.swiggy.android.menu.e.thread, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, F);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        View view2 = (View) objArrX[5];
        View view3 = (View) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ExcludeSpacingTextView excludeSpacingTextView = (ExcludeSpacingTextView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = linearLayout;
        this.x = materialCardView;
        this.y = view2;
        this.z = view3;
        this.A = constraintLayout;
        this.B = excludeSpacingTextView;
        this.C = dlsTextView;
        this.E = -1L;
        linearLayout.setTag(null);
        materialCardView.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        constraintLayout.setTag(null);
        excludeSpacingTextView.setTag(null);
        dlsTextView.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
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
        this.D = (o0) obj;
        synchronized (this) {
            this.E |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:101:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0158  */
    /* JADX WARN: Code duplicated, block: B:107:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0163  */
    /* JADX WARN: Code duplicated, block: B:112:0x0173  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0109  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0114  */
    /* JADX WARN: Code duplicated, block: B:80:0x0117  */
    /* JADX WARN: Code duplicated, block: B:83:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0131  */
    /* JADX WARN: Code duplicated, block: B:94:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        String str2;
        String str3;
        androidx.swiperefreshlayout.widget.i iVar;
        float dimension;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        boolean z4;
        float fD;
        int i7;
        boolean z5;
        int i8;
        int i9;
        int i10;
        int i11;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        o0 o0Var = this.D;
        String str4 = null;
        if ((1023 & j2) != 0) {
            if ((j2 & 769) != 0) {
                if (o0Var != null) {
                    observableBoolean2 = o0Var.u;
                    j3 = 896;
                    iVar = o0Var.B;
                } else {
                    j3 = 896;
                    observableBoolean2 = null;
                    iVar = null;
                }
                R(0, observableBoolean2);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                j3 = 896;
                z2 = false;
                iVar = null;
            }
            long j9 = j2 & 768;
            j4 = 832;
            if (j9 != 0) {
                if (o0Var != null) {
                    str = o0Var.p;
                    j5 = 800;
                    str4 = o0Var.r;
                    str2 = o0Var.s;
                    j6 = 784;
                    str3 = o0Var.q;
                } else {
                    j5 = 800;
                    j6 = 784;
                    str = null;
                    str4 = null;
                    str2 = null;
                    str3 = null;
                }
                boolean zIsEmpty = str != null ? str.isEmpty() : false;
                if (j9 != 0) {
                    j2 |= zIsEmpty ? 2048L : FileUtils.ONE_KB;
                }
                boolean zIsEmpty2 = str3 != null ? str3.isEmpty() : false;
                j7 = 776;
                LinearLayout linearLayout = this.w;
                dimension = zIsEmpty ? linearLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_xxx_small) : linearLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_xx_small);
                z4 = !zIsEmpty;
                z3 = !zIsEmpty2;
            } else {
                j5 = 800;
                j6 = 784;
                j7 = 776;
                str = null;
                str4 = null;
                str2 = null;
                str3 = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z3 = false;
                z4 = false;
            }
            if ((j2 & 770) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt4 = o0Var != null ? o0Var.y : null;
                R(1, observableInt4);
                if (observableInt4 != null) {
                    i6 = observableInt4.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 772) != 0) {
                ObservableField observableField = o0Var != null ? o0Var.f55967m : null;
                R(2, observableField);
                fD = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
            } else {
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j7) != 0) {
                ObservableInt observableInt5 = o0Var != null ? o0Var.w : null;
                j8 = j2;
                R(3, observableInt5);
                i8 = observableInt5 != null ? observableInt5.b : 0;
                if ((j8 & j6) == 0) {
                    i9 = 0;
                } else {
                    if (o0Var != null) {
                        observableInt3 = o0Var.v;
                    } else {
                        observableInt3 = null;
                    }
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                        i9 = observableInt3.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j8 & j5) != 0) {
                    if (o0Var != null) {
                        observableInt2 = o0Var.x;
                    } else {
                        observableInt2 = null;
                    }
                    i10 = i8;
                    R(5, observableInt2);
                    i11 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j8 & 832) != 0) {
                        if (o0Var != null) {
                            observableBoolean = o0Var.z;
                        } else {
                            observableBoolean = null;
                        }
                        i4 = i11;
                        R(6, observableBoolean);
                        z = observableBoolean != null ? observableBoolean.b : false;
                        if ((j8 & j3) == 0) {
                            i2 = 0;
                        } else {
                            if (o0Var != null) {
                                observableInt = o0Var.t;
                            } else {
                                observableInt = null;
                            }
                            R(7, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                        i5 = i9;
                        i3 = i10;
                    } else {
                        i4 = i11;
                    }
                    if ((j8 & j3) == 0) {
                        i2 = 0;
                    } else {
                        if (o0Var != null) {
                            observableInt = o0Var.t;
                        } else {
                            observableInt = null;
                        }
                        R(7, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    i5 = i9;
                    i3 = i10;
                } else {
                    i10 = i8;
                }
                if ((j8 & 832) != 0) {
                    if (o0Var != null) {
                        observableBoolean = o0Var.z;
                    } else {
                        observableBoolean = null;
                    }
                    i4 = i11;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j8 & j3) == 0) {
                        i2 = 0;
                    } else {
                        if (o0Var != null) {
                            observableInt = o0Var.t;
                        } else {
                            observableInt = null;
                        }
                        R(7, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    i5 = i9;
                    i3 = i10;
                } else {
                    i4 = i11;
                }
                if ((j8 & j3) == 0) {
                    i2 = 0;
                } else {
                    if (o0Var != null) {
                        observableInt = o0Var.t;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                i5 = i9;
                i3 = i10;
            } else {
                j8 = j2;
            }
            if ((j8 & j6) == 0) {
                i9 = 0;
            } else {
                if (o0Var != null) {
                    observableInt3 = o0Var.v;
                } else {
                    observableInt3 = null;
                }
                R(4, observableInt3);
                if (observableInt3 != null) {
                    i9 = observableInt3.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j8 & j5) != 0) {
                if (o0Var != null) {
                    observableInt2 = o0Var.x;
                } else {
                    observableInt2 = null;
                }
                i10 = i8;
                R(5, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j8 & 832) != 0) {
                    if (o0Var != null) {
                        observableBoolean = o0Var.z;
                    } else {
                        observableBoolean = null;
                    }
                    i4 = i11;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j8 & j3) == 0) {
                        i2 = 0;
                    } else {
                        if (o0Var != null) {
                            observableInt = o0Var.t;
                        } else {
                            observableInt = null;
                        }
                        R(7, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    i5 = i9;
                    i3 = i10;
                } else {
                    i4 = i11;
                }
                if ((j8 & j3) == 0) {
                    i2 = 0;
                } else {
                    if (o0Var != null) {
                        observableInt = o0Var.t;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                i5 = i9;
                i3 = i10;
            } else {
                i10 = i8;
            }
            if ((j8 & 832) != 0) {
                if (o0Var != null) {
                    observableBoolean = o0Var.z;
                } else {
                    observableBoolean = null;
                }
                i4 = i11;
                R(6, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j8 & j3) == 0) {
                    i2 = 0;
                } else {
                    if (o0Var != null) {
                        observableInt = o0Var.t;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                i5 = i9;
                i3 = i10;
            } else {
                i4 = i11;
            }
            if ((j8 & j3) == 0) {
                i2 = 0;
            } else {
                if (o0Var != null) {
                    observableInt = o0Var.t;
                } else {
                    observableInt = null;
                }
                R(7, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            i5 = i9;
            i3 = i10;
        } else {
            j3 = 896;
            j4 = 832;
            j5 = 800;
            j6 = 784;
            j7 = 776;
            j8 = j2;
            str = null;
            str2 = null;
            str3 = null;
            iVar = null;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            i5 = 0;
            z2 = false;
            z3 = false;
            i6 = 0;
            z4 = false;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j8 & 768) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.w, dimension);
            MaterialCardView materialCardView = this.x;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            materialCardView.getClass();
            try {
                z5 = z2;
                try {
                    i7 = i4;
                    try {
                        materialCardView.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor(str4), Color.parseColor(str2)}));
                    } catch (Exception e2) {
                        e = e2;
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    i7 = i4;
                }
            } catch (Exception e4) {
                e = e4;
                i7 = i4;
                z5 = z2;
            }
            com.bumptech.glide.d.y0(this.B, str3);
            com.facebook.appevents.c.z0(this.B, z3);
            com.bumptech.glide.d.y0(this.C, str);
            com.facebook.appevents.c.z0(this.C, z4);
        } else {
            i7 = i4;
            z5 = z2;
        }
        if ((j8 & j7) != 0) {
            kotlin.jvm.internal.m.Y(this.y, i3);
            kotlin.jvm.internal.m.Y(this.z, i3);
        }
        if ((j8 & 772) != 0) {
            this.A.setAlpha(fD);
        }
        if ((j8 & j4) != 0) {
            this.A.setClickable(z);
            this.A.setFocusable(z);
            this.A.setFocusableInTouchMode(z);
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((j8 & j6) != 0) {
            kotlin.jvm.internal.m.j0(this.A, i5);
        }
        if ((j8 & 769) != 0) {
            ConstraintLayout constraintLayout = this.A;
            PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            if (z5) {
                RotateAnimation rotateAnimation = new RotateAnimation(10.0f, -10.0f, 1, 0.5f, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                rotateAnimation.setRepeatCount(10);
                rotateAnimation.setRepeatMode(2);
                rotateAnimation.setDuration(1000L);
                RotateAnimation rotateAnimation2 = new RotateAnimation(-10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                rotateAnimation2.setDuration(500L);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.f87429a = rotateAnimation;
                in.swiggy.android.menu.adapter.f fVar = new in.swiggy.android.menu.adapter.f(ref$ObjectRef, rotateAnimation, rotateAnimation2, constraintLayout, iVar);
                rotateAnimation.setAnimationListener(fVar);
                rotateAnimation2.setAnimationListener(fVar);
                constraintLayout.startAnimation((Animation) ref$ObjectRef.f87429a);
            }
        }
        if ((j8 & 770) != 0) {
            this.B.setMaxLines(i6);
        }
        if ((j8 & j5) != 0) {
            this.B.setTextSize(0, i7);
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
            this.E = 512L;
        }
        C();
    }
}

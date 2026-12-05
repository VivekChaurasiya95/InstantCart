package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class u2 extends androidx.databinding.z {
    public in.swiggy.android.discovery.viewmodels.i A;
    public long B;
    public final SwiggyImageView w;
    public final RelativeLayout x;
    public final MaterialTextView y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        RelativeLayout relativeLayout2 = (RelativeLayout) objArrX[1];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[4];
        View view2 = (View) objArrX[3];
        this.w = swiggyImageView;
        this.x = relativeLayout2;
        this.y = materialTextView;
        this.z = view2;
        this.B = -1L;
        swiggyImageView.setTag(null);
        relativeLayout.setTag(null);
        relativeLayout2.setTag(null);
        materialTextView.setTag(null);
        view2.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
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
            this.B |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.i) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.viewmodels.i iVar) {
        this.A = iVar;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        int i2;
        int i3;
        int iF;
        boolean z;
        int i4;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = this.A;
        long j5 = 128 & j2;
        int i5 = j5 != 0 ? in.swiggy.android.dls.f.textAppearanceDiscountSubheader2 : 0;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = iVar != null ? iVar.h0 : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 194) != 0) {
                j3 = 0;
                ObservableField observableField3 = iVar != null ? iVar.j0 : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                }
                if ((j2 & 196) == j3) {
                    i3 = 0;
                } else {
                    if (iVar != null) {
                        observableInt2 = iVar.l0;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i3 = observableInt2.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & 200) != j3) {
                    if (iVar != null) {
                        observableInt = iVar.i0;
                    } else {
                        observableInt = null;
                    }
                    j4 = 224;
                    R(3, observableInt);
                    i4 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & 208) == j3) {
                        z = false;
                    } else {
                        if (iVar != null) {
                            observableBoolean = iVar.f0;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & j4) != j3) {
                        if (iVar != null) {
                            observableField = iVar.k0;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        int i6 = i4;
                        iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
                        i2 = i6;
                    } else {
                        i2 = i4;
                        iF = 0;
                    }
                } else {
                    j4 = 224;
                }
                if ((j2 & 208) == j3) {
                    z = false;
                } else {
                    if (iVar != null) {
                        observableBoolean = iVar.f0;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (iVar != null) {
                        observableField = iVar.k0;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    int i7 = i4;
                    iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
                    i2 = i7;
                } else {
                    i2 = i4;
                    iF = 0;
                }
            } else {
                j3 = 0;
            }
            str = null;
            if ((j2 & 196) == j3) {
                i3 = 0;
            } else {
                if (iVar != null) {
                    observableInt2 = iVar.l0;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 200) != j3) {
                if (iVar != null) {
                    observableInt = iVar.i0;
                } else {
                    observableInt = null;
                }
                j4 = 224;
                R(3, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 208) == j3) {
                    z = false;
                } else {
                    if (iVar != null) {
                        observableBoolean = iVar.f0;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (iVar != null) {
                        observableField = iVar.k0;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    int i8 = i4;
                    iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
                    i2 = i8;
                } else {
                    i2 = i4;
                    iF = 0;
                }
            } else {
                j4 = 224;
            }
            if ((j2 & 208) == j3) {
                z = false;
            } else {
                if (iVar != null) {
                    observableBoolean = iVar.f0;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j4) != j3) {
                if (iVar != null) {
                    observableField = iVar.k0;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                int i9 = i4;
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
                i2 = i9;
            } else {
                i2 = i4;
                iF = 0;
            }
        } else {
            j3 = 0;
            j4 = 224;
            str = null;
            str2 = null;
            i2 = 0;
            i3 = 0;
            iF = 0;
            z = false;
        }
        if ((j2 & 194) != j3) {
            com.google.android.play.core.splitinstall.l.K(this.w, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & j4) != j3) {
            float f2 = iF;
            kotlin.jvm.internal.m.j0(this.x, f2);
            kotlin.jvm.internal.m.j0(this.z, f2);
        }
        if ((j2 & 196) != j3) {
            kotlin.jvm.internal.m.X(this.x, i3);
        }
        if ((j2 & 193) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if (j5 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i5);
        }
        if ((j2 & 200) != j3) {
            this.y.setTextColor(i2);
        }
        if ((j2 & 208) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.z0(this.z, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 128L;
        }
        C();
    }
}

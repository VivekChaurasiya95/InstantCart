package in.swiggy.android.itemcollection.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.addbutton.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.itemcollection.quicks.viewmodel.c;
import in.swiggy.android.itemcollection.quicks.viewmodel.d;
import in.swiggy.dls.componentkit.menuitem.CustomAddItemButton;
import in.swiggy.dls.componentkit.menuitem.i0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {
    public final ConstraintLayout C;
    public long D;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        super(gVar, view, (CustomAddItemButton) objArrX[5], (AppCompatImageView) objArrX[1], (DlsTextView) objArrX[2], (DlsTextView) objArrX[3], (DlsStrikethroughTextView) objArrX[4]);
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        this.A.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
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
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (d) obj;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        int i2;
        i0 i0Var;
        TextColor textColor;
        f fVar;
        Drawable drawable;
        String str2;
        String str3;
        TextColor textColor2;
        TextColor textColor3;
        String str4;
        c cVar;
        boolean z4;
        String str5;
        boolean z5;
        CustomAddItemButton customAddItemButton;
        boolean z6;
        String str6;
        Drawable drawable2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        d dVar = this.B;
        long j7 = 48;
        long j8 = 49;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField3 = dVar != null ? dVar.H : null;
                R(0, observableField3);
                str6 = observableField3 != null ? (String) observableField3.e() : null;
                z6 = (str6 != null ? str6.length() : 0) > 0;
            } else {
                z6 = false;
                str6 = null;
            }
            if ((j2 & 48) != 0) {
                if (dVar != null) {
                    str = (String) dVar.E.getF87262a();
                    j4 = 56;
                    textColor = (TextColor) dVar.M.getF87262a();
                    fVar = (f) dVar.J.getF87262a();
                    j5 = 52;
                    str5 = (String) dVar.F.getF87262a();
                    str2 = (String) dVar.D.getF87262a();
                    j6 = 50;
                    z3 = dVar.n;
                    textColor2 = (TextColor) dVar.L.getF87262a();
                    textColor3 = (TextColor) dVar.K.getF87262a();
                    str4 = (String) dVar.I.getF87262a();
                    cVar = dVar.N;
                    i2 = dVar.A;
                } else {
                    j4 = 56;
                    j5 = 52;
                    j6 = 50;
                    str = null;
                    i2 = 0;
                    textColor = null;
                    fVar = null;
                    str5 = null;
                    str2 = null;
                    z3 = false;
                    textColor2 = null;
                    textColor3 = null;
                    str4 = null;
                    cVar = null;
                }
                z = (str4 != null ? str4.length() : 0) > 0;
                if ((j2 & j6) != 0) {
                    j3 = j2;
                    if (dVar != null) {
                        observableField2 = dVar.z;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    drawable2 = observableField2 != null ? (Drawable) observableField2.e() : null;
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField = dVar.x;
                        } else {
                            observableField = null;
                        }
                        drawable = drawable2;
                        R(2, observableField);
                        i0 i0Var2 = observableField != null ? (i0) observableField.e() : null;
                        if ((j3 & j4) == 0) {
                            z4 = false;
                        } else {
                            if (dVar != null) {
                                observableBoolean = dVar.y;
                            } else {
                                observableBoolean = null;
                            }
                            R(3, observableBoolean);
                            if (observableBoolean != null) {
                                z4 = observableBoolean.b;
                            } else {
                                z4 = false;
                            }
                        }
                        str3 = str6;
                        i0Var = i0Var2;
                        z2 = z6;
                    } else {
                        drawable = drawable2;
                    }
                    if ((j3 & j4) == 0) {
                        z4 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.y;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                    }
                    str3 = str6;
                    i0Var = i0Var2;
                    z2 = z6;
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField = dVar.x;
                    } else {
                        observableField = null;
                    }
                    drawable = drawable2;
                    R(2, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & j4) == 0) {
                        z4 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.y;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                    }
                    str3 = str6;
                    i0Var = i0Var2;
                    z2 = z6;
                } else {
                    drawable = drawable2;
                }
                if ((j3 & j4) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                str3 = str6;
                i0Var = i0Var2;
                z2 = z6;
            } else {
                j7 = 48;
                j8 = 49;
                j4 = 56;
                j5 = 52;
                j6 = 50;
                str = null;
                i2 = 0;
                textColor = null;
                fVar = null;
                str5 = null;
                str2 = null;
                z3 = false;
                textColor2 = null;
                textColor3 = null;
                str4 = null;
                cVar = null;
            }
            if ((j2 & j6) != 0) {
                j3 = j2;
                if (dVar != null) {
                    observableField2 = dVar.z;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField = dVar.x;
                    } else {
                        observableField = null;
                    }
                    drawable = drawable2;
                    R(2, observableField);
                    if (observableField != null) {
                    }
                    if ((j3 & j4) == 0) {
                        z4 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.y;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                    }
                    str3 = str6;
                    i0Var = i0Var2;
                    z2 = z6;
                } else {
                    drawable = drawable2;
                }
                if ((j3 & j4) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                str3 = str6;
                i0Var = i0Var2;
                z2 = z6;
            } else {
                j3 = j2;
            }
            if ((j3 & j5) != 0) {
                if (dVar != null) {
                    observableField = dVar.x;
                } else {
                    observableField = null;
                }
                drawable = drawable2;
                R(2, observableField);
                if (observableField != null) {
                }
                if ((j3 & j4) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                str3 = str6;
                i0Var = i0Var2;
                z2 = z6;
            } else {
                drawable = drawable2;
            }
            if ((j3 & j4) == 0) {
                z4 = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.y;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            str3 = str6;
            i0Var = i0Var2;
            z2 = z6;
        } else {
            j3 = j2;
            j7 = 48;
            j8 = 49;
            j4 = 56;
            j5 = 52;
            j6 = 50;
            z = false;
            z2 = false;
            str = null;
            z3 = false;
            i2 = 0;
            i0Var = null;
            textColor = null;
            fVar = null;
            drawable = null;
            str2 = null;
            str3 = null;
            textColor2 = null;
            textColor3 = null;
            str4 = null;
            cVar = null;
            z4 = false;
            str5 = null;
        }
        if ((j3 & j7) != 0) {
            z5 = z2;
            com.facebook.appevents.c.z0(this.w, z3);
            this.w.setDataModel(fVar);
            this.y.setMaxLines(i2);
            com.bumptech.glide.d.y0(this.y, str2);
            com.facebook.appevents.c.e0(this.y, textColor3);
            com.bumptech.glide.d.y0(this.z, str4);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.e0(this.z, textColor2);
            com.facebook.appevents.c.o0(this.C, cVar);
            com.facebook.appevents.c.W(this.C, str5, null, null, null, null);
            com.facebook.appevents.c.e0(this.A, textColor);
            if (z.p >= 4) {
                this.C.setContentDescription(str);
            }
        } else {
            z5 = z2;
        }
        if ((j3 & 32) != 0) {
            this.w.setLargeVariantButtonSize(CustomAddItemButton.CustomItemButtonSize.MediumSMALL);
        }
        if ((j3 & j5) != 0) {
            this.w.l(i0Var);
        }
        if ((j3 & j4) != 0 && (customAddItemButton = this.w) != null) {
            customAddItemButton.f80913a.b.setElevation(z4 ? customAddItemButton.getResources().getDimension(h.spacing_xx_small) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if ((j3 & j6) != 0) {
            this.x.setImageDrawable(drawable);
        }
        if ((j3 & j8) != 0) {
            com.bumptech.glide.d.y0(this.A, str3);
            com.facebook.appevents.c.z0(this.A, z5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 32L;
        }
        C();
    }
}

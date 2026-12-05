package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 extends androidx.databinding.z {
    public final DlsTextView A;
    public in.swiggy.android.mxn.menu.d B;
    public c1 C;
    public long D;
    public final ImageView w;
    public final ImageView x;
    public final ImageView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        ImageView imageView = (ImageView) objArrX[2];
        ImageView imageView2 = (ImageView) objArrX[4];
        ImageView imageView3 = (ImageView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = imageView;
        this.x = imageView2;
        this.y = imageView3;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.D = -1L;
        imageView.setTag(null);
        imageView2.setTag(null);
        imageView3.setTag(null);
        constraintLayout.setTag(null);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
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
        Z((in.swiggy.android.mxn.menu.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.menu.d dVar) {
        this.B = dVar;
        synchronized (this) {
            this.D |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        ThemeType themeType;
        String str;
        c1 c1Var;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        boolean z3;
        c1 c1Var2;
        int i5;
        int i6;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.mxn.menu.d dVar = this.B;
        if ((1023 & j2) != 0) {
            if ((j2 & 768) == 0 || dVar == null) {
                c1Var2 = null;
            } else {
                c1Var2 = this.C;
                if (c1Var2 == null) {
                    c1Var2 = new c1(6);
                    this.C = c1Var2;
                }
                c1Var2.b = dVar;
            }
            if ((j2 & 769) != 0) {
                j4 = 832;
                ObservableBoolean observableBoolean3 = dVar != null ? dVar.f60019k : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                }
                if ((j2 & 770) == 0) {
                    str = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.f60015g;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    if (observableField2 != null) {
                        str = (String) observableField2.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 772) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.f60020l;
                    } else {
                        observableBoolean2 = null;
                    }
                    j5 = 800;
                    R(2, observableBoolean2);
                    z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & 776) == 0) {
                        i4 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt3 = dVar.f60018j;
                        } else {
                            observableInt3 = null;
                        }
                        R(3, observableInt3);
                        if (observableInt3 != null) {
                            i4 = observableInt3.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & 784) == 0) {
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt2 = dVar.f60016h;
                        } else {
                            observableInt2 = null;
                        }
                        R(4, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 784;
                        if (dVar != null) {
                            observableBoolean = dVar.f60021m;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        z3 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & j4) == 0) {
                            i6 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f60017i;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i6 = observableInt.b;
                            } else {
                                i6 = 0;
                            }
                        }
                        if ((j2 & 896) == 0) {
                            themeType = null;
                        } else {
                            if (dVar != null) {
                                observableField = dVar.n;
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
                        i2 = i5;
                        c1Var = c1Var2;
                        i3 = i6;
                    } else {
                        j3 = 784;
                    }
                    if ((j2 & j4) == 0) {
                        i6 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f60017i;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i6 = observableInt.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 896) == 0) {
                        themeType = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.n;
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
                    i2 = i5;
                    c1Var = c1Var2;
                    i3 = i6;
                } else {
                    j5 = 800;
                }
                if ((j2 & 776) == 0) {
                    i4 = 0;
                } else {
                    if (dVar != null) {
                        observableInt3 = dVar.f60018j;
                    } else {
                        observableInt3 = null;
                    }
                    R(3, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & 784) == 0) {
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt2 = dVar.f60016h;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    j3 = 784;
                    if (dVar != null) {
                        observableBoolean = dVar.f60021m;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        i6 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f60017i;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i6 = observableInt.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 896) == 0) {
                        themeType = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.n;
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
                    i2 = i5;
                    c1Var = c1Var2;
                    i3 = i6;
                } else {
                    j3 = 784;
                }
                if ((j2 & j4) == 0) {
                    i6 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f60017i;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 896) == 0) {
                    themeType = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.n;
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
                i2 = i5;
                c1Var = c1Var2;
                i3 = i6;
            } else {
                j4 = 832;
            }
            z = false;
            if ((j2 & 770) == 0) {
                str = null;
            } else {
                if (dVar != null) {
                    observableField2 = dVar.f60015g;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 772) != 0) {
                if (dVar != null) {
                    observableBoolean2 = dVar.f60020l;
                } else {
                    observableBoolean2 = null;
                }
                j5 = 800;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 776) == 0) {
                    i4 = 0;
                } else {
                    if (dVar != null) {
                        observableInt3 = dVar.f60018j;
                    } else {
                        observableInt3 = null;
                    }
                    R(3, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & 784) == 0) {
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt2 = dVar.f60016h;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    j3 = 784;
                    if (dVar != null) {
                        observableBoolean = dVar.f60021m;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) == 0) {
                        i6 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f60017i;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i6 = observableInt.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 896) == 0) {
                        themeType = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.n;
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
                    i2 = i5;
                    c1Var = c1Var2;
                    i3 = i6;
                } else {
                    j3 = 784;
                }
                if ((j2 & j4) == 0) {
                    i6 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f60017i;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 896) == 0) {
                    themeType = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.n;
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
                i2 = i5;
                c1Var = c1Var2;
                i3 = i6;
            } else {
                j5 = 800;
            }
            if ((j2 & 776) == 0) {
                i4 = 0;
            } else {
                if (dVar != null) {
                    observableInt3 = dVar.f60018j;
                } else {
                    observableInt3 = null;
                }
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 784) == 0) {
                i5 = 0;
            } else {
                if (dVar != null) {
                    observableInt2 = dVar.f60016h;
                } else {
                    observableInt2 = null;
                }
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                j3 = 784;
                if (dVar != null) {
                    observableBoolean = dVar.f60021m;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) == 0) {
                    i6 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f60017i;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 896) == 0) {
                    themeType = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.n;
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
                i2 = i5;
                c1Var = c1Var2;
                i3 = i6;
            } else {
                j3 = 784;
            }
            if ((j2 & j4) == 0) {
                i6 = 0;
            } else {
                if (dVar != null) {
                    observableInt = dVar.f60017i;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 896) == 0) {
                themeType = null;
            } else {
                if (dVar != null) {
                    observableField = dVar.n;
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
            i2 = i5;
            c1Var = c1Var2;
            i3 = i6;
        } else {
            j3 = 784;
            j4 = 832;
            j5 = 800;
            themeType = null;
            str = null;
            c1Var = null;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            z3 = false;
        }
        if ((j2 & j3) != 0) {
            this.w.setImageResource(i2);
        }
        if ((j2 & 769) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 512) != 0 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(null);
            this.x.setContentDescription(null);
            this.y.setContentDescription(null);
        }
        if ((j2 & 776) != 0) {
            this.x.setImageResource(i4);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((j2 & j4) != 0) {
            this.y.setImageResource(i3);
        }
        if ((j2 & 772) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & 768) != 0) {
            com.facebook.appevents.c.o0(this.z, c1Var);
        }
        if ((j2 & 770) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str);
            }
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & 896) != 0) {
            com.facebook.appevents.cloudbridge.c.b0(this.A, themeType);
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
            this.D = 512L;
        }
        C();
    }
}

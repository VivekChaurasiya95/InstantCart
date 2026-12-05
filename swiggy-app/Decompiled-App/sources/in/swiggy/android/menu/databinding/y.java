package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final DLSLottieAnimationView A;
    public final RestaurantRatingComponent B;
    public final DlsTextView C;
    public final ConstraintLayout D;
    public in.swiggy.android.menu.header.a0 E;
    public long F;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.second_dot_view, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, G);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[8];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = appCompatImageView;
        this.A = dLSLottieAnimationView;
        this.B = restaurantRatingComponent;
        this.C = dlsTextView4;
        this.D = constraintLayout2;
        this.F = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        restaurantRatingComponent.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView4.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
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
        Z((in.swiggy.android.menu.header.a0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.a0 a0Var) {
        this.E = a0Var;
        synchronized (this) {
            this.F |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0125  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.menu.header.w wVar;
        in.swiggy.dls.componentkit.rating.b bVar;
        String str;
        String string;
        String str2;
        in.swiggy.android.menu.header.w wVar2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        int i3;
        boolean z;
        String str7;
        in.swiggy.android.menu.header.w wVar3;
        in.swiggy.dls.componentkit.rating.b bVarB;
        int i4;
        String string2;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.menu.header.a0 a0Var = this.E;
        long j6 = 392;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                str7 = null;
            } else {
                ObservableField observableField3 = a0Var != null ? a0Var.D : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 384) == 0 || a0Var == null) {
                wVar3 = null;
                bVarB = null;
            } else {
                wVar3 = a0Var.c0;
                bVarB = a0Var.b();
            }
            if ((j2 & 386) != 0) {
                j3 = 448;
                ObservableField observableField4 = a0Var != null ? a0Var.u : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                }
                if ((j2 & 388) != 0) {
                    if (a0Var != null) {
                        observableInt2 = a0Var.G;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 416;
                    R(2, observableInt2);
                    i4 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & 392) != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.V;
                            wVar2 = a0Var.d0;
                            j5 = 400;
                            str3 = a0Var.W;
                        } else {
                            j5 = 400;
                            observableBoolean = null;
                            wVar2 = null;
                            str3 = null;
                        }
                        R(3, observableBoolean);
                        z = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & j5) != 0) {
                            if (a0Var != null) {
                                observableField2 = a0Var.p;
                            } else {
                                observableField2 = null;
                            }
                            R(4, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.e();
                            } else {
                                str4 = null;
                            }
                            string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                        } else {
                            string = null;
                            str4 = null;
                        }
                        if ((j2 & j4) != 0) {
                            if (a0Var != null) {
                                observableField = a0Var.q;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                            string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                        } else {
                            string2 = null;
                            str5 = null;
                        }
                        if ((j2 & j3) == 0) {
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                            i2 = 0;
                        } else {
                            if (a0Var != null) {
                                observableInt = a0Var.F;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                str = string2;
                                wVar = wVar3;
                                str6 = str7;
                                i3 = i4;
                                bVar = bVarB;
                            } else {
                                str = string2;
                                wVar = wVar3;
                                str6 = str7;
                                i3 = i4;
                                bVar = bVarB;
                                i2 = 0;
                            }
                        }
                    } else {
                        j5 = 400;
                        wVar2 = null;
                        str3 = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableField2 = a0Var.p;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        } else {
                            str4 = null;
                        }
                        string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                    } else {
                        string = null;
                        str4 = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.q;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                        string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                    } else {
                        string2 = null;
                        str5 = null;
                    }
                    if ((j2 & j3) == 0) {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    } else {
                        if (a0Var != null) {
                            observableInt = a0Var.F;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                        } else {
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                            i2 = 0;
                        }
                    }
                } else {
                    j4 = 416;
                }
                if ((j2 & 392) != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.V;
                        wVar2 = a0Var.d0;
                        j5 = 400;
                        str3 = a0Var.W;
                    } else {
                        j5 = 400;
                        observableBoolean = null;
                        wVar2 = null;
                        str3 = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableField2 = a0Var.p;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        } else {
                            str4 = null;
                        }
                        string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                    } else {
                        string = null;
                        str4 = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.q;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                        string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                    } else {
                        string2 = null;
                        str5 = null;
                    }
                    if ((j2 & j3) == 0) {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    } else {
                        if (a0Var != null) {
                            observableInt = a0Var.F;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                        } else {
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 400;
                    wVar2 = null;
                    str3 = null;
                }
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.p;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                    string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                } else {
                    string = null;
                    str4 = null;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.q;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                    string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                } else {
                    string2 = null;
                    str5 = null;
                }
                if ((j2 & j3) == 0) {
                    str = string2;
                    wVar = wVar3;
                    str6 = str7;
                    i3 = i4;
                    bVar = bVarB;
                    i2 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt = a0Var.F;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                    } else {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 448;
            }
            str2 = null;
            if ((j2 & 388) != 0) {
                if (a0Var != null) {
                    observableInt2 = a0Var.G;
                } else {
                    observableInt2 = null;
                }
                j4 = 416;
                R(2, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & 392) != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.V;
                        wVar2 = a0Var.d0;
                        j5 = 400;
                        str3 = a0Var.W;
                    } else {
                        j5 = 400;
                        observableBoolean = null;
                        wVar2 = null;
                        str3 = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableField2 = a0Var.p;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        } else {
                            str4 = null;
                        }
                        string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                    } else {
                        string = null;
                        str4 = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.q;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                        string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                    } else {
                        string2 = null;
                        str5 = null;
                    }
                    if ((j2 & j3) == 0) {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    } else {
                        if (a0Var != null) {
                            observableInt = a0Var.F;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                        } else {
                            str = string2;
                            wVar = wVar3;
                            str6 = str7;
                            i3 = i4;
                            bVar = bVarB;
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 400;
                    wVar2 = null;
                    str3 = null;
                }
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.p;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                    string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                } else {
                    string = null;
                    str4 = null;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.q;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                    string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                } else {
                    string2 = null;
                    str5 = null;
                }
                if ((j2 & j3) == 0) {
                    str = string2;
                    wVar = wVar3;
                    str6 = str7;
                    i3 = i4;
                    bVar = bVarB;
                    i2 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt = a0Var.F;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                    } else {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 416;
            }
            if ((j2 & 392) != 0) {
                if (a0Var != null) {
                    observableBoolean = a0Var.V;
                    wVar2 = a0Var.d0;
                    j5 = 400;
                    str3 = a0Var.W;
                } else {
                    j5 = 400;
                    observableBoolean = null;
                    wVar2 = null;
                    str3 = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.p;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                    string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                } else {
                    string = null;
                    str4 = null;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.q;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                    string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
                } else {
                    string2 = null;
                    str5 = null;
                }
                if ((j2 & j3) == 0) {
                    str = string2;
                    wVar = wVar3;
                    str6 = str7;
                    i3 = i4;
                    bVar = bVarB;
                    i2 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt = a0Var.F;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                    } else {
                        str = string2;
                        wVar = wVar3;
                        str6 = str7;
                        i3 = i4;
                        bVar = bVarB;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 400;
                wVar2 = null;
                str3 = null;
            }
            if ((j2 & j5) != 0) {
                if (a0Var != null) {
                    observableField2 = a0Var.p;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
                string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
            } else {
                string = null;
                str4 = null;
            }
            if ((j2 & j4) != 0) {
                if (a0Var != null) {
                    observableField = a0Var.q;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
                string2 = this.C.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str5);
            } else {
                string2 = null;
                str5 = null;
            }
            if ((j2 & j3) == 0) {
                str = string2;
                wVar = wVar3;
                str6 = str7;
                i3 = i4;
                bVar = bVarB;
                i2 = 0;
            } else {
                if (a0Var != null) {
                    observableInt = a0Var.F;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    str = string2;
                    wVar = wVar3;
                    str6 = str7;
                    i3 = i4;
                    bVar = bVarB;
                } else {
                    str = string2;
                    wVar = wVar3;
                    str6 = str7;
                    i3 = i4;
                    bVar = bVarB;
                    i2 = 0;
                }
            }
        } else {
            j2 = j2;
            j6 = 392;
            j3 = 448;
            j4 = 416;
            j5 = 400;
            wVar = null;
            bVar = null;
            str = null;
            string = null;
            str2 = null;
            wVar2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            i2 = 0;
            i3 = 0;
            z = false;
        }
        if ((j2 & 386) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & j5) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.x, str4);
        }
        if ((j2 & 388) != 0) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
            ConstraintLayout constraintLayout = this.D;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            str3.getClass();
            if (z) {
                constraintLayout.setOnClickListener(new in.swiggy.android.dodigitalmenu.bindings.a(constraintLayout, str3, wVar2, 1));
            }
        }
        if ((j2 & 384) != 0) {
            com.facebook.appevents.c.o0(this.A, wVar);
            this.B.setDataModel(bVar);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((j2 & 385) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.A, str6, 0, 0, null, null, null, null, null, null, null, null);
        }
        if ((j2 & 256) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.A;
            com.facebook.appevents.c.W(dLSLottieAnimationView, dLSLottieAnimationView.getResources().getString(in.swiggy.android.menu.h.reviews_cta), null, null, null, null);
        }
        if ((j2 & j4) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.C.setContentDescription(str);
            }
            com.bumptech.glide.d.y0(this.C, str5);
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
            this.F = 256L;
        }
        C();
    }
}

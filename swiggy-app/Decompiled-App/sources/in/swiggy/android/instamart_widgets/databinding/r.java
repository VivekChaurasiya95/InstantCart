package in.swiggy.android.instamart_widgets.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends z {
    public static final SparseIntArray J;
    public final LinearLayout A;
    public final View B;
    public in.swiggy.android.instamart_widgets.pdp.productdetailscta.a C;
    public final FrameLayout D;
    public final LinearLayout E;
    public final ShimmerFrameLayout F;
    public final LinearLayout G;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g H;
    public long I;
    public final DlsIcon w;
    public final DLSLottieAnimationView x;
    public final DlsIcon y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.view2, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, null, J);
        DlsIcon dlsIcon = (DlsIcon) objArrX[7];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[3];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        View view2 = (View) objArrX[12];
        this.w = dlsIcon;
        this.x = dLSLottieAnimationView;
        this.y = dlsIcon2;
        this.z = dlsTextView;
        this.A = linearLayout;
        this.B = view2;
        this.I = -1L;
        dlsIcon.setTag(null);
        dLSLottieAnimationView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.D = frameLayout;
        frameLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        this.E = linearLayout2;
        linearLayout2.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        this.F = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[4];
        this.G = linearLayout3;
        linearLayout3.setTag(null);
        Object obj = objArrX[9];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.g((View) obj);
        }
        Object obj2 = objArrX[10];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.g((View) obj2);
        }
        Object obj3 = objArrX[11];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.g((View) obj3);
        }
        dlsIcon2.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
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
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 8;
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
            this.I |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.instamart_widgets.pdp.productdetailscta.a) obj;
        synchronized (this) {
            this.I |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0127  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133  */
    /* JADX WARN: Code duplicated, block: B:111:0x0137  */
    /* JADX WARN: Code duplicated, block: B:115:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0152  */
    /* JADX WARN: Code duplicated, block: B:123:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0157  */
    /* JADX WARN: Code duplicated, block: B:125:0x015a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0164  */
    /* JADX WARN: Code duplicated, block: B:130:0x0167  */
    /* JADX WARN: Code duplicated, block: B:132:0x016b  */
    /* JADX WARN: Code duplicated, block: B:133:0x016e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9 A[PHI: r2
  0x00f9: PHI (r2v41 long) = (r2v40 long), (r2v54 long) binds: [B:72:0x00d4, B:85:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        ObservableBoolean observableBoolean;
        boolean z2;
        int i8;
        int i9;
        int i10;
        Drawable drawableQ;
        String string;
        long j7;
        long j8;
        long j9;
        long j10;
        boolean z3;
        boolean z4;
        long j11;
        ObservableBoolean observableBoolean2;
        boolean z5;
        long j12;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar = this.C;
        if ((127 & j2) != 0) {
            long j13 = j2 & 97;
            int i11 = 8;
            j3 = 2097152;
            if (j13 != 0) {
                ObservableBoolean observableBoolean3 = aVar != null ? aVar.f54832g : null;
                R(0, observableBoolean3);
                boolean z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j13 != 0) {
                    j2 |= z6 ? 335544320L : 167772160L;
                }
                i3 = z6 ? 8 : 0;
                i4 = z6 ? 0 : 8;
            } else {
                i3 = 0;
                i4 = 0;
            }
            if ((j2 & 114) != 0) {
                ObservableBoolean observableBoolean4 = aVar != null ? aVar.f54831f : null;
                R(1, observableBoolean4);
                z = observableBoolean4 != null ? observableBoolean4.b : false;
                if ((j2 & 98) != 0) {
                    j2 |= z ? 1073746176L : 536873088L;
                }
                if ((j2 & 114) != 0) {
                    j2 = z ? j2 | 262144 : j2 | 131072;
                }
                if ((j2 & 98) != 0) {
                    i9 = z ? 8 : 0;
                    if (!z) {
                        i10 = 8;
                    }
                    if ((j2 & 100) != 0) {
                        j4 = 4194304;
                        if (aVar != null) {
                            observableInt = aVar.f54835j;
                        } else {
                            observableInt = null;
                        }
                        R(2, observableInt);
                        i5 = observableInt != null ? observableInt.b : 0;
                        j8 = j2 & 104;
                        j5 = 32768;
                        if (j8 == 0) {
                            i6 = 0;
                        } else {
                            if (aVar != null) {
                                observableBoolean2 = aVar.f54833h;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(3, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                            if (j8 != 0) {
                                if (z5) {
                                    j12 = FileUtils.ONE_MB;
                                } else {
                                    j12 = 524288;
                                }
                                j2 |= j12;
                            }
                            if (z5) {
                                i6 = 0;
                            } else {
                                i6 = 4;
                            }
                        }
                        j9 = j2 & 96;
                        if (j9 != 0) {
                            if (aVar != null) {
                                gVar = this.H;
                                if (gVar == null) {
                                    j6 = 65536;
                                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                                    this.H = gVar;
                                } else {
                                    j6 = 65536;
                                }
                                gVar.b = aVar;
                                z3 = aVar.f54828c;
                            } else {
                                j6 = 65536;
                                gVar = null;
                                z3 = false;
                            }
                            z4 = z3;
                            if (j9 != 0) {
                                if (z4) {
                                    j11 = 17408;
                                } else {
                                    j11 = 8704;
                                }
                                j2 |= j11;
                            }
                            if (z4) {
                                i7 = 8;
                            } else {
                                i7 = 0;
                            }
                            if (z4) {
                            }
                            j10 = j2 & 112;
                            if (j10 != 0) {
                                if (aVar != null) {
                                    observableBoolean = aVar.f54830e;
                                } else {
                                    observableBoolean = null;
                                }
                                R(4, observableBoolean);
                                if (observableBoolean != null) {
                                    z2 = observableBoolean.b;
                                } else {
                                    z2 = false;
                                }
                                if (j10 != 0) {
                                    if (z2) {
                                        j2 |= j6;
                                    } else {
                                        j2 |= 32768;
                                    }
                                }
                                if ((j2 & 131072) != 0) {
                                    if (z2) {
                                        j2 |= j4;
                                    } else {
                                        j2 |= 2097152;
                                    }
                                }
                                if (z2) {
                                    i2 = 180;
                                } else {
                                    i2 = 0;
                                }
                            } else {
                                i2 = 0;
                                observableBoolean = null;
                                z2 = false;
                            }
                            i8 = i11;
                        } else {
                            j6 = 65536;
                            i7 = 0;
                            gVar = null;
                        }
                        i11 = 0;
                        j10 = j2 & 112;
                        if (j10 != 0) {
                            if (aVar != null) {
                                observableBoolean = aVar.f54830e;
                            } else {
                                observableBoolean = null;
                            }
                            R(4, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                            } else {
                                z2 = false;
                            }
                            if (j10 != 0) {
                                if (z2) {
                                    j2 |= j6;
                                } else {
                                    j2 |= 32768;
                                }
                            }
                            if ((j2 & 131072) != 0) {
                                if (z2) {
                                    j2 |= j4;
                                } else {
                                    j2 |= 2097152;
                                }
                            }
                            if (z2) {
                                i2 = 180;
                            } else {
                                i2 = 0;
                            }
                        } else {
                            i2 = 0;
                            observableBoolean = null;
                            z2 = false;
                        }
                        i8 = i11;
                    } else {
                        j4 = 4194304;
                    }
                    j8 = j2 & 104;
                    j5 = 32768;
                    if (j8 == 0) {
                        i6 = 0;
                    } else {
                        if (aVar != null) {
                            observableBoolean2 = aVar.f54833h;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(3, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (j8 != 0) {
                            if (z5) {
                                j12 = FileUtils.ONE_MB;
                            } else {
                                j12 = 524288;
                            }
                            j2 |= j12;
                        }
                        if (z5) {
                            i6 = 0;
                        } else {
                            i6 = 4;
                        }
                    }
                    j9 = j2 & 96;
                    if (j9 != 0) {
                        if (aVar != null) {
                            gVar = this.H;
                            if (gVar == null) {
                                j6 = 65536;
                                gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                                this.H = gVar;
                            } else {
                                j6 = 65536;
                            }
                            gVar.b = aVar;
                            z3 = aVar.f54828c;
                        } else {
                            j6 = 65536;
                            gVar = null;
                            z3 = false;
                        }
                        if (z3) {
                        }
                        if (j9 != 0) {
                            if (z4) {
                                j11 = 17408;
                            } else {
                                j11 = 8704;
                            }
                            j2 |= j11;
                        }
                        if (z4) {
                            i7 = 8;
                        } else {
                            i7 = 0;
                        }
                        if (z4) {
                        }
                        j10 = j2 & 112;
                        if (j10 != 0) {
                            if (aVar != null) {
                                observableBoolean = aVar.f54830e;
                            } else {
                                observableBoolean = null;
                            }
                            R(4, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                            } else {
                                z2 = false;
                            }
                            if (j10 != 0) {
                                if (z2) {
                                    j2 |= j6;
                                } else {
                                    j2 |= 32768;
                                }
                            }
                            if ((j2 & 131072) != 0) {
                                if (z2) {
                                    j2 |= j4;
                                } else {
                                    j2 |= 2097152;
                                }
                            }
                            if (z2) {
                                i2 = 180;
                            } else {
                                i2 = 0;
                            }
                        } else {
                            i2 = 0;
                            observableBoolean = null;
                            z2 = false;
                        }
                        i8 = i11;
                    } else {
                        j6 = 65536;
                        i7 = 0;
                        gVar = null;
                    }
                    i11 = 0;
                    j10 = j2 & 112;
                    if (j10 != 0) {
                        if (aVar != null) {
                            observableBoolean = aVar.f54830e;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j10 != 0) {
                            if (z2) {
                                j2 |= j6;
                            } else {
                                j2 |= 32768;
                            }
                        }
                        if ((j2 & 131072) != 0) {
                            if (z2) {
                                j2 |= j4;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                        if (z2) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        observableBoolean = null;
                        z2 = false;
                    }
                    i8 = i11;
                }
                i10 = 0;
                if ((j2 & 100) != 0) {
                    j4 = 4194304;
                    if (aVar != null) {
                        observableInt = aVar.f54835j;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                    }
                    j8 = j2 & 104;
                    j5 = 32768;
                    if (j8 == 0) {
                        i6 = 0;
                    } else {
                        if (aVar != null) {
                            observableBoolean2 = aVar.f54833h;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(3, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (j8 != 0) {
                            if (z5) {
                                j12 = FileUtils.ONE_MB;
                            } else {
                                j12 = 524288;
                            }
                            j2 |= j12;
                        }
                        if (z5) {
                            i6 = 0;
                        } else {
                            i6 = 4;
                        }
                    }
                    j9 = j2 & 96;
                    if (j9 != 0) {
                        if (aVar != null) {
                            gVar = this.H;
                            if (gVar == null) {
                                j6 = 65536;
                                gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                                this.H = gVar;
                            } else {
                                j6 = 65536;
                            }
                            gVar.b = aVar;
                            z3 = aVar.f54828c;
                        } else {
                            j6 = 65536;
                            gVar = null;
                            z3 = false;
                        }
                        if (z3) {
                        }
                        if (j9 != 0) {
                            if (z4) {
                                j11 = 17408;
                            } else {
                                j11 = 8704;
                            }
                            j2 |= j11;
                        }
                        if (z4) {
                            i7 = 8;
                        } else {
                            i7 = 0;
                        }
                        if (z4) {
                        }
                        j10 = j2 & 112;
                        if (j10 != 0) {
                            if (aVar != null) {
                                observableBoolean = aVar.f54830e;
                            } else {
                                observableBoolean = null;
                            }
                            R(4, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                            } else {
                                z2 = false;
                            }
                            if (j10 != 0) {
                                if (z2) {
                                    j2 |= j6;
                                } else {
                                    j2 |= 32768;
                                }
                            }
                            if ((j2 & 131072) != 0) {
                                if (z2) {
                                    j2 |= j4;
                                } else {
                                    j2 |= 2097152;
                                }
                            }
                            if (z2) {
                                i2 = 180;
                            } else {
                                i2 = 0;
                            }
                        } else {
                            i2 = 0;
                            observableBoolean = null;
                            z2 = false;
                        }
                        i8 = i11;
                    } else {
                        j6 = 65536;
                        i7 = 0;
                        gVar = null;
                    }
                    i11 = 0;
                    j10 = j2 & 112;
                    if (j10 != 0) {
                        if (aVar != null) {
                            observableBoolean = aVar.f54830e;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j10 != 0) {
                            if (z2) {
                                j2 |= j6;
                            } else {
                                j2 |= 32768;
                            }
                        }
                        if ((j2 & 131072) != 0) {
                            if (z2) {
                                j2 |= j4;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                        if (z2) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        observableBoolean = null;
                        z2 = false;
                    }
                    i8 = i11;
                } else {
                    j4 = 4194304;
                }
                j8 = j2 & 104;
                j5 = 32768;
                if (j8 == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableBoolean2 = aVar.f54833h;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (j8 != 0) {
                        if (z5) {
                            j12 = FileUtils.ONE_MB;
                        } else {
                            j12 = 524288;
                        }
                        j2 |= j12;
                    }
                    if (z5) {
                        i6 = 0;
                    } else {
                        i6 = 4;
                    }
                }
                j9 = j2 & 96;
                if (j9 != 0) {
                    if (aVar != null) {
                        gVar = this.H;
                        if (gVar == null) {
                            j6 = 65536;
                            gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                            this.H = gVar;
                        } else {
                            j6 = 65536;
                        }
                        gVar.b = aVar;
                        z3 = aVar.f54828c;
                    } else {
                        j6 = 65536;
                        gVar = null;
                        z3 = false;
                    }
                    if (z3) {
                    }
                    if (j9 != 0) {
                        if (z4) {
                            j11 = 17408;
                        } else {
                            j11 = 8704;
                        }
                        j2 |= j11;
                    }
                    if (z4) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    if (z4) {
                    }
                    j10 = j2 & 112;
                    if (j10 != 0) {
                        if (aVar != null) {
                            observableBoolean = aVar.f54830e;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j10 != 0) {
                            if (z2) {
                                j2 |= j6;
                            } else {
                                j2 |= 32768;
                            }
                        }
                        if ((j2 & 131072) != 0) {
                            if (z2) {
                                j2 |= j4;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                        if (z2) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        observableBoolean = null;
                        z2 = false;
                    }
                    i8 = i11;
                } else {
                    j6 = 65536;
                    i7 = 0;
                    gVar = null;
                }
                i11 = 0;
                j10 = j2 & 112;
                if (j10 != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.f54830e;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j10 != 0) {
                        if (z2) {
                            j2 |= j6;
                        } else {
                            j2 |= 32768;
                        }
                    }
                    if ((j2 & 131072) != 0) {
                        if (z2) {
                            j2 |= j4;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                    if (z2) {
                        i2 = 180;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                    observableBoolean = null;
                    z2 = false;
                }
                i8 = i11;
            } else {
                z = false;
            }
            i9 = 0;
            i10 = 0;
            if ((j2 & 100) != 0) {
                j4 = 4194304;
                if (aVar != null) {
                    observableInt = aVar.f54835j;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                }
                j8 = j2 & 104;
                j5 = 32768;
                if (j8 == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableBoolean2 = aVar.f54833h;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (j8 != 0) {
                        if (z5) {
                            j12 = FileUtils.ONE_MB;
                        } else {
                            j12 = 524288;
                        }
                        j2 |= j12;
                    }
                    if (z5) {
                        i6 = 0;
                    } else {
                        i6 = 4;
                    }
                }
                j9 = j2 & 96;
                if (j9 != 0) {
                    if (aVar != null) {
                        gVar = this.H;
                        if (gVar == null) {
                            j6 = 65536;
                            gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                            this.H = gVar;
                        } else {
                            j6 = 65536;
                        }
                        gVar.b = aVar;
                        z3 = aVar.f54828c;
                    } else {
                        j6 = 65536;
                        gVar = null;
                        z3 = false;
                    }
                    if (z3) {
                    }
                    if (j9 != 0) {
                        if (z4) {
                            j11 = 17408;
                        } else {
                            j11 = 8704;
                        }
                        j2 |= j11;
                    }
                    if (z4) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    if (z4) {
                    }
                    j10 = j2 & 112;
                    if (j10 != 0) {
                        if (aVar != null) {
                            observableBoolean = aVar.f54830e;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j10 != 0) {
                            if (z2) {
                                j2 |= j6;
                            } else {
                                j2 |= 32768;
                            }
                        }
                        if ((j2 & 131072) != 0) {
                            if (z2) {
                                j2 |= j4;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                        if (z2) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        observableBoolean = null;
                        z2 = false;
                    }
                    i8 = i11;
                } else {
                    j6 = 65536;
                    i7 = 0;
                    gVar = null;
                }
                i11 = 0;
                j10 = j2 & 112;
                if (j10 != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.f54830e;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j10 != 0) {
                        if (z2) {
                            j2 |= j6;
                        } else {
                            j2 |= 32768;
                        }
                    }
                    if ((j2 & 131072) != 0) {
                        if (z2) {
                            j2 |= j4;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                    if (z2) {
                        i2 = 180;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                    observableBoolean = null;
                    z2 = false;
                }
                i8 = i11;
            } else {
                j4 = 4194304;
            }
            j8 = j2 & 104;
            j5 = 32768;
            if (j8 == 0) {
                i6 = 0;
            } else {
                if (aVar != null) {
                    observableBoolean2 = aVar.f54833h;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
                if (j8 != 0) {
                    if (z5) {
                        j12 = FileUtils.ONE_MB;
                    } else {
                        j12 = 524288;
                    }
                    j2 |= j12;
                }
                if (z5) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
            }
            j9 = j2 & 96;
            if (j9 != 0) {
                if (aVar != null) {
                    gVar = this.H;
                    if (gVar == null) {
                        j6 = 65536;
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(5);
                        this.H = gVar;
                    } else {
                        j6 = 65536;
                    }
                    gVar.b = aVar;
                    z3 = aVar.f54828c;
                } else {
                    j6 = 65536;
                    gVar = null;
                    z3 = false;
                }
                if (z3) {
                }
                if (j9 != 0) {
                    if (z4) {
                        j11 = 17408;
                    } else {
                        j11 = 8704;
                    }
                    j2 |= j11;
                }
                if (z4) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
                if (z4) {
                }
                j10 = j2 & 112;
                if (j10 != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.f54830e;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j10 != 0) {
                        if (z2) {
                            j2 |= j6;
                        } else {
                            j2 |= 32768;
                        }
                    }
                    if ((j2 & 131072) != 0) {
                        if (z2) {
                            j2 |= j4;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                    if (z2) {
                        i2 = 180;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                    observableBoolean = null;
                    z2 = false;
                }
                i8 = i11;
            } else {
                j6 = 65536;
                i7 = 0;
                gVar = null;
            }
            i11 = 0;
            j10 = j2 & 112;
            if (j10 != 0) {
                if (aVar != null) {
                    observableBoolean = aVar.f54830e;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j10 != 0) {
                    if (z2) {
                        j2 |= j6;
                    } else {
                        j2 |= 32768;
                    }
                }
                if ((j2 & 131072) != 0) {
                    if (z2) {
                        j2 |= j4;
                    } else {
                        j2 |= 2097152;
                    }
                }
                if (z2) {
                    i2 = 180;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
                observableBoolean = null;
                z2 = false;
            }
            i8 = i11;
        } else {
            j3 = 2097152;
            j4 = 4194304;
            j5 = 32768;
            j6 = 65536;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            gVar = null;
            observableBoolean = null;
            z2 = false;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        long j14 = j2 & 128;
        if (j14 != 0) {
            boolean z7 = aVar != null ? aVar.b : false;
            if (j14 != 0) {
                j2 |= z7 ? 16777216L : 8388608L;
            }
            long j15 = j2;
            drawableQ = com.bumptech.glide.e.q(this.A.getContext(), z7 ? in.swiggy.android.instamart_widgets.d.more_details_background_gifting : in.swiggy.android.instamart_widgets_kit.b.more_details_background);
            j2 = j15;
        } else {
            drawableQ = null;
        }
        if ((j2 & 131072) != 0) {
            if (aVar != null) {
                observableBoolean = aVar.f54830e;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            if ((j2 & 112) != 0) {
                j2 = z2 ? j2 | j6 : j2 | j5;
            }
            if ((j2 & 131072) != 0) {
                j2 = z2 ? j2 | j4 : j2 | j3;
            }
            string = this.z.getResources().getString(z2 ? in.swiggy.android.instamart_widgets.h.hide_product_details : in.swiggy.android.instamart_widgets.h.show_product_details);
        } else {
            string = null;
        }
        long j16 = j2 & 98;
        if (j16 == 0 || z) {
            drawableQ = null;
        }
        long j17 = j2 & 114;
        if (j17 == 0) {
            string = null;
        } else if (z) {
            string = this.z.getResources().getString(in.swiggy.android.instamart_widgets.h.refresh_page);
        }
        if ((j2 & 112) != 0) {
            j7 = j2;
            if (z.p >= 11) {
                this.w.setRotation(i2);
            }
        } else {
            j7 = j2;
        }
        if (j16 != 0) {
            kotlin.jvm.internal.m.d(this.w, i9);
            kotlin.jvm.internal.m.d(this.y, i10);
            this.A.setBackground(drawableQ);
        }
        if ((j7 & 96) != 0) {
            kotlin.jvm.internal.m.d(this.x, i7);
            kotlin.jvm.internal.m.d(this.F, i8);
            kotlin.jvm.internal.m.d(this.G, i8);
            com.facebook.appevents.c.o0(this.A, gVar);
        }
        if ((j7 & 100) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.x;
            dLSLottieAnimationView.getClass();
            if (i5 > 0) {
                dLSLottieAnimationView.setAnimation(i5);
            }
        }
        if ((j7 & 104) != 0) {
            kotlin.jvm.internal.m.d(this.D, i6);
        }
        if ((j7 & 97) != 0) {
            kotlin.jvm.internal.m.d(this.E, i4);
            kotlin.jvm.internal.m.d(this.A, i3);
        }
        if (j17 != 0) {
            com.bumptech.glide.d.y0(this.z, string);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 64L;
        }
        C();
    }
}

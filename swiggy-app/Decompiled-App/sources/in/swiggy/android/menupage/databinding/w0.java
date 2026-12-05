package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 extends v0 {
    public static final SparseIntArray E;
    public final FrameLayout B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g C;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.error_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        super(view, constraintLayout, gVar, dlsTextView, dlsTextView2);
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.B = frameLayout;
        frameLayout.setTag(null);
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
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 256;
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
        Z((in.swiggy.android.feature.menuv2.viewmodel.d) obj);
        return true;
    }

    @Override // in.swiggy.android.menupage.databinding.v0
    public final void Z(in.swiggy.android.feature.menuv2.viewmodel.d dVar) {
        R(3, dVar);
        this.z = dVar;
        synchronized (this) {
            this.D |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        TextColor textColor;
        boolean z;
        boolean z2;
        boolean z3;
        TextColor textColor2;
        String str2;
        boolean z4;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.feature.menuv2.viewmodel.d dVar = this.z;
        long j5 = 520;
        if ((1023 & j2) != 0) {
            if ((j2 & 521) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean3 = dVar != null ? dVar.H : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 522) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean4 = dVar != null ? dVar.I : null;
                R(1, observableBoolean4);
                if (observableBoolean4 != null) {
                    z3 = observableBoolean4.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 524) != 0) {
                j3 = 648;
                ObservableField observableField4 = dVar != null ? dVar.D : null;
                R(2, observableField4);
                textColor2 = observableField4 != null ? (TextColor) observableField4.e() : null;
                if ((j2 & 536) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.E;
                    } else {
                        observableField3 = null;
                    }
                    j4 = 584;
                    R(4, observableField3);
                    str2 = observableField3 != null ? (String) observableField3.e() : null;
                    if ((j2 & 552) == 0) {
                        z4 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean2 = dVar.A;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z4 = observableBoolean2.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & 520) != 0 || dVar == null) {
                        j5 = 520;
                        gVar = null;
                    } else {
                        gVar = this.C;
                        if (gVar == null) {
                            gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(17);
                            this.C = gVar;
                        }
                        gVar.b = dVar;
                    }
                    if ((j2 & j4) == 0) {
                        textColor = null;
                    } else {
                        if (dVar != null) {
                            observableField2 = dVar.F;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            textColor = (TextColor) observableField2.e();
                        } else {
                            textColor = null;
                        }
                    }
                    if ((j2 & j3) == 0) {
                        z = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.G;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & 776) == 0) {
                        str = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.C;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j4 = 584;
                }
                if ((j2 & 552) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean2 = dVar.A;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 520) != 0) {
                    j5 = 520;
                    gVar = null;
                } else {
                    j5 = 520;
                    gVar = null;
                }
                if ((j2 & j4) == 0) {
                    textColor = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.F;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        textColor = (TextColor) observableField2.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j3) == 0) {
                    z = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.G;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 776) == 0) {
                    str = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.C;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j3 = 648;
            }
            if ((j2 & 536) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.E;
                } else {
                    observableField3 = null;
                }
                j4 = 584;
                R(4, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & 552) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean2 = dVar.A;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 520) != 0) {
                    j5 = 520;
                    gVar = null;
                } else {
                    j5 = 520;
                    gVar = null;
                }
                if ((j2 & j4) == 0) {
                    textColor = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.F;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        textColor = (TextColor) observableField2.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j3) == 0) {
                    z = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.G;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 776) == 0) {
                    str = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.C;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j4 = 584;
            }
            if ((j2 & 552) == 0) {
                z4 = false;
            } else {
                if (dVar != null) {
                    observableBoolean2 = dVar.A;
                } else {
                    observableBoolean2 = null;
                }
                R(5, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 520) != 0) {
                j5 = 520;
                gVar = null;
            } else {
                j5 = 520;
                gVar = null;
            }
            if ((j2 & j4) == 0) {
                textColor = null;
            } else {
                if (dVar != null) {
                    observableField2 = dVar.F;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    textColor = (TextColor) observableField2.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.G;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 776) == 0) {
                str = null;
            } else {
                if (dVar != null) {
                    observableField = dVar.C;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            j5 = 520;
            j3 = 648;
            j4 = 584;
            str = null;
            textColor = null;
            z = false;
            z2 = false;
            z3 = false;
            textColor2 = null;
            str2 = null;
            z4 = false;
            gVar = null;
        }
        if ((j2 & 552) != 0) {
            ConstraintLayout constraintLayout = this.w;
            WeakHashMap weakHashMap = in.swiggy.android.menupage.bindingadapters.e.f56197a;
            constraintLayout.getClass();
            if (z4 && constraintLayout.getVisibility() == 8) {
                constraintLayout.animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(1100L).setInterpolator(new androidx.customview.widget.d(2)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(constraintLayout, 18));
            } else if (constraintLayout.getVisibility() == 0 && !z4) {
                constraintLayout.animate().alpha(1.0f).translationY(constraintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_64dp)).setDuration(240L).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(constraintLayout, 19));
            }
            com.facebook.appevents.c.z0(this.B, z4);
        }
        if ((j2 & 522) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.p0(this.w, z3);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.o0(this.w, gVar);
        }
        if ((j2 & 521) != 0) {
            ConstraintLayout constraintLayout2 = this.w;
            constraintLayout2.getClass();
            if (z2) {
                constraintLayout2.postDelayed(new in.swiggy.android.utils.a(constraintLayout2), 300L);
            }
        }
        if ((j2 & 524) != 0) {
            com.facebook.appevents.c.e0(this.x, textColor2);
        }
        if ((j2 & 776) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.e0(this.y, textColor);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.y, z);
        }
        if ((j2 & 536) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 512) != 0) {
            in.swiggy.android.feature.egregiouscart.d.o0(this.B, null);
            kotlin.jvm.internal.u.g(this.B, false, true);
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

package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.dls.componentkit.progressbutton.FloatingProgressView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final d2 A;
    public final View B;
    public final SwiggyCommonRecyclerView C;
    public in.swiggy.android.fragments.scenesOnboarding.d D;
    public final ConstraintLayout E;
    public final LinearLayout F;
    public long G;
    public final View w;
    public final in.swiggy.android.mndutils.databinding.c x;
    public final FloatingProgressView y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        H = zVar;
        zVar.Q(0, new String[]{"scenes_onboarding_shimmer"}, new int[]{7}, new int[]{in.swiggy.android.t.scenes_onboarding_shimmer});
        zVar.Q(2, new String[]{"dineout_scenes_error_layout"}, new int[]{8}, new int[]{in.swiggy.android.mndutils.k.dineout_scenes_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.header_stub, 5);
        sparseIntArray.put(in.swiggy.android.s.bottom_gradient_overlay, 9);
    }

    public n0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, H, I);
        View view2 = (View) objArrX[9];
        in.swiggy.android.mndutils.databinding.c cVar = (in.swiggy.android.mndutils.databinding.c) objArrX[8];
        FloatingProgressView floatingProgressView = (FloatingProgressView) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        d2 d2Var = (d2) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view3 = (View) objArrX[4];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        super(12, view, gVar);
        this.w = view2;
        this.x = cVar;
        this.y = floatingProgressView;
        this.z = bVar;
        this.A = d2Var;
        this.B = view3;
        this.C = swiggyCommonRecyclerView;
        this.G = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        floatingProgressView.setTag(null);
        bVar.f6555e = this;
        if (d2Var != null) {
            d2Var.f10148k = this;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        this.E = constraintLayout2;
        constraintLayout2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.F = linearLayout;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        view3.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2048;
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
        this.A.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.fragments.scenesOnboarding.d) obj;
        synchronized (this) {
            this.G |= 4096;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017a  */
    /* JADX WARN: Code duplicated, block: B:102:0x017f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0186  */
    /* JADX WARN: Code duplicated, block: B:107:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0191  */
    /* JADX WARN: Code duplicated, block: B:110:0x0196  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:125:0x01be  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x0148  */
    /* JADX WARN: Code duplicated, block: B:89:0x0150  */
    /* JADX WARN: Code duplicated, block: B:91:0x0155  */
    /* JADX WARN: Code duplicated, block: B:94:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x016e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0178 A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        float f2;
        boolean z5;
        in.swiggy.android.doutils.viewmodels.a aVarS3;
        androidx.databinding.q qVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        int i3;
        int i4;
        in.swiggy.dls.componentkit.progressbutton.a aVar;
        int i5;
        boolean z6;
        boolean z7;
        HashMap map;
        int i6;
        int i7;
        int i8;
        HashMap map2;
        androidx.databinding.q qVar2;
        androidx.databinding.q qVar3;
        boolean z8;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        BackgroundDetailsV2 backgroundDetailsV2A;
        BackgroundDetailsV2 backgroundDetailsV2B;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.fragments.scenesOnboarding.d dVar = this.D;
        if ((16374 & j2) != 0) {
            if ((j2 & 14338) != 0) {
                ObservableField observableField = dVar != null ? dVar.f51529h : null;
                R(1, observableField);
                in.swiggy.android.widget_item_floating_progress_button.b bVar = observableField != null ? (in.swiggy.android.widget_item_floating_progress_button.b) observableField.e() : null;
                if ((j2 & 12290) == 0 || bVar == null) {
                    j3 = 12800;
                    j4 = 12544;
                    j5 = 12416;
                    i2 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    aVar = null;
                } else {
                    i2 = bVar.f79379e;
                    j3 = 12800;
                    i6 = bVar.f79380f;
                    i7 = bVar.f79382h;
                    j4 = 12544;
                    i8 = bVar.f79381g;
                    in.swiggy.android.tejas.feature.floatingprogressbutton.model.b bVarA = bVar.f79376a.a();
                    in.swiggy.android.tejas.feature.floatingprogressbutton.model.e eVarJ = bVarA.j();
                    String strA = eVarJ != null ? eVarJ.a() : null;
                    j5 = 12416;
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(strA, "text_color_high_emphasis");
                    in.swiggy.android.tejas.feature.floatingprogressbutton.model.e eVarJ2 = bVarA.j();
                    TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(eVarJ2 != null ? eVarJ2.b() : null, "text_color_high_emphasis");
                    in.swiggy.android.tejas.feature.floatingprogressbutton.model.d dVarF = bVarA.f();
                    TextColor textColorC3 = in.swiggy.android.dlsutils.e.c((dVarF == null || (backgroundDetailsV2B = dVarF.b()) == null) ? null : backgroundDetailsV2B.getBackgroundColor(), "text_color_high_emphasis");
                    in.swiggy.android.tejas.feature.floatingprogressbutton.model.d dVarF2 = bVarA.f();
                    TextColor textColorC4 = in.swiggy.android.dlsutils.e.c((dVarF2 == null || (backgroundDetailsV2A = dVarF2.a()) == null) ? null : backgroundDetailsV2A.getBackgroundColor(), "text_color_high_emphasis");
                    bVar.n();
                    aVar = bVar.f79377c;
                    if (aVar == null) {
                        aVar = new in.swiggy.dls.componentkit.progressbutton.a(bVarA.i(), bVarA.h(), textColorC, textColorC2, textColorC3, textColorC4, in.swiggy.dls.componentkit.f.ic_floating_arrow_right);
                        bVar.f79377c = aVar;
                    }
                }
                ObservableFloat observableFloat = bVar != null ? bVar.f79378d : null;
                R(11, observableFloat);
                f2 = observableFloat != null ? observableFloat.b : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                j3 = 12800;
                j4 = 12544;
                j5 = 12416;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i2 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                aVar = null;
            }
            if ((j2 & 12292) == 0) {
                z6 = false;
            } else {
                ObservableBoolean observableBoolean6 = dVar != null ? dVar.t : null;
                R(2, observableBoolean6);
                if (observableBoolean6 != null) {
                    z6 = observableBoolean6.b;
                } else {
                    z6 = false;
                }
            }
            if ((j2 & 12304) != 0) {
                ObservableBoolean observableBoolean7 = dVar != null ? dVar.u : null;
                j6 = 12288;
                R(4, observableBoolean7);
                z = observableBoolean7 != null ? observableBoolean7.b : false;
                if ((j2 & 12320) == 0) {
                    z5 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean5 = dVar.y;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(5, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z5 = observableBoolean5.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & 12352) != 0) {
                    if (dVar != null) {
                        observableBoolean4 = dVar.v;
                        fVar = dVar.D;
                    } else {
                        fVar = null;
                        observableBoolean4 = null;
                    }
                    R(6, observableBoolean4);
                    z4 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & j6) != 0 || dVar == null) {
                        map2 = null;
                        aVarS3 = null;
                    } else {
                        aVarS3 = dVar.S3();
                        map2 = (HashMap) dVar.E.getF87262a();
                    }
                    if ((j2 & j5) != 0) {
                        if (dVar != null) {
                            qVar2 = dVar.w;
                        } else {
                            qVar2 = null;
                        }
                        T(7, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            observableBoolean3 = dVar.C;
                        } else {
                            observableBoolean3 = null;
                        }
                        qVar3 = qVar2;
                        R(8, observableBoolean3);
                        z8 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j2 & j3) != 0) {
                            if (dVar != null) {
                                observableBoolean2 = dVar.s;
                            } else {
                                observableBoolean2 = null;
                            }
                            z2 = z8;
                            R(9, observableBoolean2);
                            z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j2 & 13312) == 0) {
                                i4 = i7;
                                z7 = false;
                            } else {
                                if (dVar != null) {
                                    observableBoolean = dVar.B;
                                } else {
                                    observableBoolean = null;
                                }
                                R(10, observableBoolean);
                                if (observableBoolean != null) {
                                    i4 = i7;
                                    z7 = observableBoolean.b;
                                } else {
                                    i4 = i7;
                                    z7 = false;
                                }
                            }
                            i5 = i8;
                            i3 = i6;
                            qVar = qVar3;
                            map = map2;
                        } else {
                            z2 = z8;
                        }
                        if ((j2 & 13312) == 0) {
                            i4 = i7;
                            z7 = false;
                        } else {
                            if (dVar != null) {
                                observableBoolean = dVar.B;
                            } else {
                                observableBoolean = null;
                            }
                            R(10, observableBoolean);
                            if (observableBoolean != null) {
                                i4 = i7;
                                z7 = observableBoolean.b;
                            } else {
                                i4 = i7;
                                z7 = false;
                            }
                        }
                        i5 = i8;
                        i3 = i6;
                        qVar = qVar3;
                        map = map2;
                    } else {
                        qVar3 = qVar2;
                    }
                    if ((j2 & j3) != 0) {
                        if (dVar != null) {
                            observableBoolean2 = dVar.s;
                        } else {
                            observableBoolean2 = null;
                        }
                        z2 = z8;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 13312) == 0) {
                            i4 = i7;
                            z7 = false;
                        } else {
                            if (dVar != null) {
                                observableBoolean = dVar.B;
                            } else {
                                observableBoolean = null;
                            }
                            R(10, observableBoolean);
                            if (observableBoolean != null) {
                                i4 = i7;
                                z7 = observableBoolean.b;
                            } else {
                                i4 = i7;
                                z7 = false;
                            }
                        }
                        i5 = i8;
                        i3 = i6;
                        qVar = qVar3;
                        map = map2;
                    } else {
                        z2 = z8;
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    fVar = null;
                }
                if ((j2 & j6) != 0) {
                    map2 = null;
                    aVarS3 = null;
                } else {
                    map2 = null;
                    aVarS3 = null;
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        qVar2 = dVar.w;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableBoolean3 = dVar.C;
                    } else {
                        observableBoolean3 = null;
                    }
                    qVar3 = qVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (dVar != null) {
                            observableBoolean2 = dVar.s;
                        } else {
                            observableBoolean2 = null;
                        }
                        z2 = z8;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 13312) == 0) {
                            i4 = i7;
                            z7 = false;
                        } else {
                            if (dVar != null) {
                                observableBoolean = dVar.B;
                            } else {
                                observableBoolean = null;
                            }
                            R(10, observableBoolean);
                            if (observableBoolean != null) {
                                i4 = i7;
                                z7 = observableBoolean.b;
                            } else {
                                i4 = i7;
                                z7 = false;
                            }
                        }
                        i5 = i8;
                        i3 = i6;
                        qVar = qVar3;
                        map = map2;
                    } else {
                        z2 = z8;
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    qVar3 = qVar2;
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.s;
                    } else {
                        observableBoolean2 = null;
                    }
                    z2 = z8;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    z2 = z8;
                }
                if ((j2 & 13312) == 0) {
                    i4 = i7;
                    z7 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.B;
                    } else {
                        observableBoolean = null;
                    }
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                        i4 = i7;
                        z7 = observableBoolean.b;
                    } else {
                        i4 = i7;
                        z7 = false;
                    }
                }
                i5 = i8;
                i3 = i6;
                qVar = qVar3;
                map = map2;
            } else {
                j6 = 12288;
            }
            if ((j2 & 12320) == 0) {
                z5 = false;
            } else {
                if (dVar != null) {
                    observableBoolean5 = dVar.y;
                } else {
                    observableBoolean5 = null;
                }
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                    z5 = observableBoolean5.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & 12352) != 0) {
                if (dVar != null) {
                    observableBoolean4 = dVar.v;
                    fVar = dVar.D;
                } else {
                    fVar = null;
                    observableBoolean4 = null;
                }
                R(6, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & j6) != 0) {
                    map2 = null;
                    aVarS3 = null;
                } else {
                    map2 = null;
                    aVarS3 = null;
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        qVar2 = dVar.w;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableBoolean3 = dVar.C;
                    } else {
                        observableBoolean3 = null;
                    }
                    qVar3 = qVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (dVar != null) {
                            observableBoolean2 = dVar.s;
                        } else {
                            observableBoolean2 = null;
                        }
                        z2 = z8;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 13312) == 0) {
                            i4 = i7;
                            z7 = false;
                        } else {
                            if (dVar != null) {
                                observableBoolean = dVar.B;
                            } else {
                                observableBoolean = null;
                            }
                            R(10, observableBoolean);
                            if (observableBoolean != null) {
                                i4 = i7;
                                z7 = observableBoolean.b;
                            } else {
                                i4 = i7;
                                z7 = false;
                            }
                        }
                        i5 = i8;
                        i3 = i6;
                        qVar = qVar3;
                        map = map2;
                    } else {
                        z2 = z8;
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    qVar3 = qVar2;
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.s;
                    } else {
                        observableBoolean2 = null;
                    }
                    z2 = z8;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    z2 = z8;
                }
                if ((j2 & 13312) == 0) {
                    i4 = i7;
                    z7 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.B;
                    } else {
                        observableBoolean = null;
                    }
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                        i4 = i7;
                        z7 = observableBoolean.b;
                    } else {
                        i4 = i7;
                        z7 = false;
                    }
                }
                i5 = i8;
                i3 = i6;
                qVar = qVar3;
                map = map2;
            } else {
                fVar = null;
            }
            if ((j2 & j6) != 0) {
                map2 = null;
                aVarS3 = null;
            } else {
                map2 = null;
                aVarS3 = null;
            }
            if ((j2 & j5) != 0) {
                if (dVar != null) {
                    qVar2 = dVar.w;
                } else {
                    qVar2 = null;
                }
                T(7, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & j4) != 0) {
                if (dVar != null) {
                    observableBoolean3 = dVar.C;
                } else {
                    observableBoolean3 = null;
                }
                qVar3 = qVar2;
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.s;
                    } else {
                        observableBoolean2 = null;
                    }
                    z2 = z8;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 13312) == 0) {
                        i4 = i7;
                        z7 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.B;
                        } else {
                            observableBoolean = null;
                        }
                        R(10, observableBoolean);
                        if (observableBoolean != null) {
                            i4 = i7;
                            z7 = observableBoolean.b;
                        } else {
                            i4 = i7;
                            z7 = false;
                        }
                    }
                    i5 = i8;
                    i3 = i6;
                    qVar = qVar3;
                    map = map2;
                } else {
                    z2 = z8;
                }
                if ((j2 & 13312) == 0) {
                    i4 = i7;
                    z7 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.B;
                    } else {
                        observableBoolean = null;
                    }
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                        i4 = i7;
                        z7 = observableBoolean.b;
                    } else {
                        i4 = i7;
                        z7 = false;
                    }
                }
                i5 = i8;
                i3 = i6;
                qVar = qVar3;
                map = map2;
            } else {
                qVar3 = qVar2;
            }
            if ((j2 & j3) != 0) {
                if (dVar != null) {
                    observableBoolean2 = dVar.s;
                } else {
                    observableBoolean2 = null;
                }
                z2 = z8;
                R(9, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 13312) == 0) {
                    i4 = i7;
                    z7 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.B;
                    } else {
                        observableBoolean = null;
                    }
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                        i4 = i7;
                        z7 = observableBoolean.b;
                    } else {
                        i4 = i7;
                        z7 = false;
                    }
                }
                i5 = i8;
                i3 = i6;
                qVar = qVar3;
                map = map2;
            } else {
                z2 = z8;
            }
            if ((j2 & 13312) == 0) {
                i4 = i7;
                z7 = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.B;
                } else {
                    observableBoolean = null;
                }
                R(10, observableBoolean);
                if (observableBoolean != null) {
                    i4 = i7;
                    z7 = observableBoolean.b;
                } else {
                    i4 = i7;
                    z7 = false;
                }
            }
            i5 = i8;
            i3 = i6;
            qVar = qVar3;
            map = map2;
        } else {
            j2 = j2;
            j3 = 12800;
            j4 = 12544;
            j5 = 12416;
            j6 = 12288;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z5 = false;
            aVarS3 = null;
            qVar = null;
            fVar = null;
            i3 = 0;
            i4 = 0;
            aVar = null;
            i5 = 0;
            z6 = false;
            z7 = false;
            map = null;
        }
        if ((j2 & 12292) != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z6);
            this.x.Z(Boolean.valueOf(z6));
            com.facebook.appevents.c.z0(this.F, z6);
        }
        if ((j2 & j6) != 0) {
            this.x.a0(aVarS3);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 12290) != 0) {
            kotlin.jvm.internal.m.i0(this.y, i2);
            kotlin.jvm.internal.m.j0(this.y, i3);
            kotlin.jvm.internal.m.f0(this.y, i5);
            kotlin.jvm.internal.m.e0(this.y, i4);
            this.y.setDataModel2(aVar);
        }
        if ((j2 & 13312) != 0) {
            FloatingProgressView floatingProgressView = this.y;
            floatingProgressView.getClass();
            if (z7) {
                floatingProgressView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                floatingProgressView.setTranslationY(floatingProgressView.getResources().getDisplayMetrics().heightPixels);
                floatingProgressView.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.widget.commons.bindingadapters.d(floatingProgressView, 1));
            }
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & 14338) != 0) {
            this.y.setProgress(f2);
        }
        if ((j2 & 12320) != 0 && !this.z.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z5);
        }
        if ((j2 & 12304) != 0) {
            com.facebook.appevents.c.z0(this.A.f10142e, z);
        }
        if ((j2 & 8192) != 0) {
            kotlin.jvm.internal.u.h(this.E, false, true, false);
            com.facebook.appevents.c.z0(this.B, true);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.C, z3);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
        }
        if ((j2 & 12352) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.C, fVar, z4);
        }
        this.A.h();
        this.x.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.z.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.A.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 8192L;
        }
        this.A.t();
        this.x.t();
        C();
    }
}

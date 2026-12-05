package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends z {
    public static final androidx.work.impl.model.z D;
    public final RecyclerView A;
    public in.swiggy.android.widget.rxcards.viewmodels.rig.w B;
    public long C;
    public final MaterialCardView w;
    public final in.swiggy.android.widget.restaurant.commons.databinding.b x;
    public final n y;
    public final in.swiggy.android.widget.restaurant.commons.databinding.p z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(1, new String[]{"layout_dish_markers", "restaurant_thumbnail_view", "menu_item_title_layout"}, new int[]{3, 4, 5}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_markers, in.swiggy.android.widget.restaurant.commons.f.restaurant_thumbnail_view, in.swiggy.android.widget.rxcards.f.menu_item_title_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, D, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.b bVar = (in.swiggy.android.widget.restaurant.commons.databinding.b) objArrX[3];
        n nVar = (n) objArrX[5];
        in.swiggy.android.widget.restaurant.commons.databinding.p pVar = (in.swiggy.android.widget.restaurant.commons.databinding.p) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = materialCardView;
        this.x = bVar;
        this.y = nVar;
        this.z = pVar;
        this.A = recyclerView;
        this.C = -1L;
        materialCardView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (nVar != null) {
            nVar.f10148k = this;
        }
        if (pVar != null) {
            pVar.f10148k = this;
        }
        recyclerView.setTag(null);
        linearLayout.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 512;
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
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.widget.rxcards.viewmodels.rig.w) obj;
        synchronized (this) {
            this.C |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x011c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        int i2;
        com.google.android.material.shape.o oVar;
        ObservableField observableField;
        int iF;
        TextStyleV2 textStyleV2G;
        String str;
        in.swiggy.android.dash.tracking.m mVar;
        int i3;
        int i4;
        in.swiggy.android.widget.restaurant.commons.k kVarI;
        ArrayList arrayList;
        TextColor textColorF;
        boolean z;
        boolean z2;
        int i5;
        ObservableField observableField2;
        Integer num;
        ObservableFloat observableFloat;
        ObservableField observableField3;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.w wVar = this.B;
        long j9 = 3559 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 3073) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = wVar != null ? wVar.p1 : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 3074) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = wVar != null ? wVar.O : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 3072) != 0) {
                if (wVar != null) {
                    textStyleV2G = wVar.g();
                    j5 = 3328;
                    mVar = wVar.V;
                    i3 = wVar.H;
                    j6 = 3200;
                    i4 = wVar.G;
                    kVarI = wVar.i();
                    j7 = 3136;
                    arrayList = wVar.E;
                    textColorF = wVar.f();
                } else {
                    j5 = 3328;
                    j6 = 3200;
                    j7 = 3136;
                    textStyleV2G = null;
                    mVar = null;
                    i3 = 0;
                    i4 = 0;
                    kVarI = null;
                    arrayList = null;
                    textColorF = null;
                }
                j8 = 3104;
                z = kVarI != null ? kVarI.g0 : false;
                if ((j2 & 3076) != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.x1;
                    } else {
                        observableBoolean = null;
                    }
                    j4 = 3076;
                    R(2, observableBoolean);
                    z2 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & j8) != 0) {
                        if (wVar != null) {
                            observableField3 = wVar.e1;
                        } else {
                            observableField3 = null;
                        }
                        j3 = j2;
                        R(5, observableField3);
                        oVar = observableField3 != null ? (com.google.android.material.shape.o) observableField3.e() : null;
                        if ((j3 & j7) != 0) {
                            if (wVar != null) {
                                observableFloat = wVar.I;
                            } else {
                                observableFloat = null;
                            }
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                f3 = observableFloat.b;
                            }
                        }
                        if ((j3 & j6) != 0) {
                            if (wVar != null) {
                                observableField = wVar.T;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                            }
                        } else {
                            observableField = null;
                        }
                        if ((j3 & j5) != 0) {
                            if (wVar != null) {
                                observableField2 = wVar.g1;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                num = (Integer) observableField2.e();
                            } else {
                                num = null;
                            }
                            int i6 = i5;
                            iF = z.F(num);
                            i2 = i6;
                            f2 = f3;
                        } else {
                            i2 = i5;
                            f2 = f3;
                            iF = 0;
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.I;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (wVar != null) {
                            observableField = wVar.T;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                        }
                    } else {
                        observableField = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (wVar != null) {
                            observableField2 = wVar.g1;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        int i7 = i5;
                        iF = z.F(num);
                        i2 = i7;
                        f2 = f3;
                    } else {
                        i2 = i5;
                        f2 = f3;
                        iF = 0;
                    }
                } else {
                    j4 = 3076;
                }
                if ((j2 & j8) != 0) {
                    if (wVar != null) {
                        observableField3 = wVar.e1;
                    } else {
                        observableField3 = null;
                    }
                    j3 = j2;
                    R(5, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.I;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (wVar != null) {
                            observableField = wVar.T;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                        }
                    } else {
                        observableField = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (wVar != null) {
                            observableField2 = wVar.g1;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        int i8 = i5;
                        iF = z.F(num);
                        i2 = i8;
                        f2 = f3;
                    } else {
                        i2 = i5;
                        f2 = f3;
                        iF = 0;
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (wVar != null) {
                        observableField = wVar.T;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                    }
                } else {
                    observableField = null;
                }
                if ((j3 & j5) != 0) {
                    if (wVar != null) {
                        observableField2 = wVar.g1;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    int i9 = i5;
                    iF = z.F(num);
                    i2 = i9;
                    f2 = f3;
                } else {
                    i2 = i5;
                    f2 = f3;
                    iF = 0;
                }
            } else {
                j5 = 3328;
                j6 = 3200;
                j7 = 3136;
                j8 = 3104;
                textStyleV2G = null;
                mVar = null;
                i3 = 0;
                i4 = 0;
                kVarI = null;
                arrayList = null;
                textColorF = null;
            }
            if ((j2 & 3076) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.x1;
                } else {
                    observableBoolean = null;
                }
                j4 = 3076;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j8) != 0) {
                    if (wVar != null) {
                        observableField3 = wVar.e1;
                    } else {
                        observableField3 = null;
                    }
                    j3 = j2;
                    R(5, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.I;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                    }
                    if ((j3 & j6) != 0) {
                        if (wVar != null) {
                            observableField = wVar.T;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                        }
                    } else {
                        observableField = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (wVar != null) {
                            observableField2 = wVar.g1;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        int i10 = i5;
                        iF = z.F(num);
                        i2 = i10;
                        f2 = f3;
                    } else {
                        i2 = i5;
                        f2 = f3;
                        iF = 0;
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (wVar != null) {
                        observableField = wVar.T;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                    }
                } else {
                    observableField = null;
                }
                if ((j3 & j5) != 0) {
                    if (wVar != null) {
                        observableField2 = wVar.g1;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    int i11 = i5;
                    iF = z.F(num);
                    i2 = i11;
                    f2 = f3;
                } else {
                    i2 = i5;
                    f2 = f3;
                    iF = 0;
                }
            } else {
                j4 = 3076;
            }
            if ((j2 & j8) != 0) {
                if (wVar != null) {
                    observableField3 = wVar.e1;
                } else {
                    observableField3 = null;
                }
                j3 = j2;
                R(5, observableField3);
                if (observableField3 != null) {
                }
                if ((j3 & j7) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.I;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                }
                if ((j3 & j6) != 0) {
                    if (wVar != null) {
                        observableField = wVar.T;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                    }
                } else {
                    observableField = null;
                }
                if ((j3 & j5) != 0) {
                    if (wVar != null) {
                        observableField2 = wVar.g1;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    int i12 = i5;
                    iF = z.F(num);
                    i2 = i12;
                    f2 = f3;
                } else {
                    i2 = i5;
                    f2 = f3;
                    iF = 0;
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j7) != 0) {
                if (wVar != null) {
                    observableFloat = wVar.I;
                } else {
                    observableFloat = null;
                }
                R(6, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            if ((j3 & j6) != 0) {
                if (wVar != null) {
                    observableField = wVar.T;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                }
            } else {
                observableField = null;
            }
            if ((j3 & j5) != 0) {
                if (wVar != null) {
                    observableField2 = wVar.g1;
                } else {
                    observableField2 = null;
                }
                R(8, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                int i13 = i5;
                iF = z.F(num);
                i2 = i13;
                f2 = f3;
            } else {
                i2 = i5;
                f2 = f3;
                iF = 0;
            }
        } else {
            j3 = j2;
            j4 = 3076;
            j5 = 3328;
            j6 = 3200;
            j7 = 3136;
            j8 = 3104;
            f2 = 0.0f;
            i2 = 0;
            oVar = null;
            observableField = null;
            iF = 0;
            textStyleV2G = null;
            str = null;
            mVar = null;
            i3 = 0;
            i4 = 0;
            kVarI = null;
            arrayList = null;
            textColorF = null;
            z = false;
            z2 = false;
        }
        long j10 = j3 & 2048;
        HashMap mapA = j10 != 0 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.e0(this.w, iF);
        }
        if ((j3 & j7) != 0) {
            this.w.setCardElevation(f2);
        }
        if ((j3 & j8) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.f0(this.w, oVar);
        }
        if ((j3 & 3072) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i4, i3);
            com.facebook.appevents.c.z0(this.x.f10142e, z);
            this.x.Z(kVarI);
            this.y.c0(textStyleV2G);
            this.y.a0(textColorF);
            this.z.Z(kVarI);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, arrayList);
            com.facebook.appevents.c.q0(this.A, mVar);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z2);
        }
        if ((j3 & 3073) != 0) {
            this.y.Z(str);
        }
        if (j10 != 0) {
            coil3.svg.internal.a.M(this.A);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, mapA, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & 3074) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.A, i2);
        }
        if ((j3 & j6) != 0) {
            coil3.svg.internal.a.O(this.A, observableField);
        }
        this.x.h();
        this.z.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.z.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2048L;
        }
        this.x.t();
        this.z.t();
        this.y.t();
        C();
    }
}

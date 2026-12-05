package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.z {
    public static final SparseIntArray F;
    public in.swiggy.android.dish.crouton.b A;
    public final NormalButton B;
    public final NormalButton C;
    public h1 D;
    public long E;
    public final androidx.compose.runtime.internal.b w;
    public final AddItemButtonV2 x;
    public final AddItemButtonV2ToingVariant y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.add_combo_super_button, 4);
        sparseIntArray.put(in.swiggy.android.dish.g.barrier, 6);
    }

    public a(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[1];
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        super(8, view, gVar);
        this.w = bVar;
        this.x = addItemButtonV2;
        this.y = addItemButtonV2ToingVariant;
        this.z = constraintLayout;
        this.E = -1L;
        bVar.f6555e = this;
        addItemButtonV2.setTag(null);
        addItemButtonV2ToingVariant.setTag(null);
        constraintLayout.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[3];
        this.B = normalButton;
        normalButton.setTag(null);
        NormalButton normalButton2 = (NormalButton) objArrX[5];
        this.C = normalButton2;
        normalButton2.setTag(null);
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
        Z((in.swiggy.android.dish.crouton.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.crouton.b bVar) {
        this.A = bVar;
        synchronized (this) {
            this.E |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:103:0x0179  */
    /* JADX WARN: Code duplicated, block: B:104:0x017c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0183  */
    /* JADX WARN: Code duplicated, block: B:109:0x0187  */
    /* JADX WARN: Code duplicated, block: B:112:0x0199  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:132:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0204  */
    /* JADX WARN: Code duplicated, block: B:134:0x0207  */
    /* JADX WARN: Code duplicated, block: B:138:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0216  */
    /* JADX WARN: Code duplicated, block: B:140:0x021b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:0x022c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0235 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0238  */
    /* JADX WARN: Code duplicated, block: B:152:0x023c  */
    /* JADX WARN: Code duplicated, block: B:153:0x023f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0248  */
    /* JADX WARN: Code duplicated, block: B:158:0x0250  */
    /* JADX WARN: Code duplicated, block: B:160:0x0258  */
    /* JADX WARN: Code duplicated, block: B:164:0x0276  */
    /* JADX WARN: Code duplicated, block: B:166:0x027e  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:193:0x030d  */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:83:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x013e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0147  */
    /* JADX WARN: Code duplicated, block: B:88:0x014f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0152  */
    /* JADX WARN: Code duplicated, block: B:92:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x015d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        h1 h1Var;
        ButtonType buttonType;
        in.swiggy.android.dls.addbutton.g gVar;
        in.swiggy.android.dish.customisation.utils.a aVar;
        ThemeType themeType;
        String str;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        int iF;
        int i2;
        boolean z4;
        in.swiggy.android.dish.crouton.b bVar;
        boolean z5;
        long j9;
        long j10;
        boolean zR3;
        boolean z6;
        long j11;
        boolean z7;
        boolean z8;
        boolean z9;
        androidx.databinding.z zVar;
        boolean z10;
        boolean z11;
        ObservableBoolean observableBoolean;
        ButtonType buttonType2;
        h1 h1Var2;
        long j12;
        long j13;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        boolean z12;
        ObservableBoolean observableBoolean4;
        Resources resources;
        int i3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dish.crouton.b bVar2 = this.A;
        long j14 = 1023 & j2;
        ObservableBoolean observableBoolean5 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j14 != 0) {
            long j15 = j2 & 769;
            j4 = 896;
            if (j15 != 0) {
                observableBoolean = bVar2 != null ? (ObservableBoolean) bVar2.s.getF87262a() : null;
                R(0, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
                if (j15 != 0) {
                    j2 = z3 ? j2 | 43008 : j2 | 21504;
                }
                ConstraintLayout constraintLayout = this.z;
                if (z3) {
                    resources = constraintLayout.getResources();
                    j5 = 65536;
                    i3 = in.swiggy.android.dls.h.spacing_x_small;
                } else {
                    j5 = 65536;
                    resources = constraintLayout.getResources();
                    i3 = in.swiggy.android.dls.h.spacing_small;
                }
                dimension = resources.getDimension(i3);
            } else {
                j5 = 65536;
                z3 = false;
                observableBoolean = null;
            }
            if ((j2 & 770) == 0) {
                buttonType2 = null;
            } else {
                ObservableField observableField = bVar2 != null ? bVar2.u : null;
                R(1, observableField);
                if (observableField != null) {
                    buttonType2 = (ButtonType) observableField.e();
                } else {
                    buttonType2 = null;
                }
            }
            if ((j2 & 768) == 0 || bVar2 == null) {
                j6 = 833;
                h1Var2 = null;
                gVar = null;
                aVar = null;
                themeType = null;
            } else {
                gVar = (in.swiggy.android.dls.addbutton.g) bVar2.x.getF87262a();
                aVar = bVar2.R3() ? (in.swiggy.android.dish.customisation.utils.a) bVar2.w.getF87262a() : null;
                h1Var2 = this.D;
                if (h1Var2 == null) {
                    j6 = 833;
                    h1Var2 = new h1(13);
                    this.D = h1Var2;
                } else {
                    j6 = 833;
                }
                h1Var2.b = bVar2;
                themeType = (ThemeType) bVar2.v.getF87262a();
            }
            if ((j2 & 772) != 0) {
                ObservableField observableField2 = bVar2 != null ? bVar2.p : null;
                j7 = 800;
                R(2, observableField2);
                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                j7 = 800;
                iF = 0;
            }
            if ((j2 & 776) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = bVar2 != null ? bVar2.f43388m : null;
                R(3, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 784) != 0) {
                ObservableField observableField3 = bVar2 != null ? bVar2.n : null;
                j3 = 784;
                R(4, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                }
                if ((j2 & j7) == 0) {
                    z2 = false;
                } else {
                    if (bVar2 != null) {
                        observableBoolean4 = (ObservableBoolean) bVar2.r.getF87262a();
                    } else {
                        observableBoolean4 = null;
                    }
                    R(5, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z2 = observableBoolean4.b;
                    } else {
                        z2 = false;
                    }
                }
                j12 = j2 & j6;
                j13 = j2;
                if (j12 != 0) {
                    if (bVar2 != null) {
                        observableBoolean3 = bVar2.o;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(6, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z12 = observableBoolean3.b;
                    } else {
                        z12 = false;
                    }
                    if (j12 != 0) {
                        if (z12) {
                            j13 |= 131072;
                        } else {
                            j13 |= j5;
                        }
                    }
                    z4 = z12;
                    j2 = j13;
                } else {
                    z4 = false;
                }
                if ((j2 & 896) != 0) {
                    j8 = j2;
                    observableBoolean2 = bVar2 != null ? (ObservableBoolean) bVar2.q.getF87262a() : null;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        observableBoolean5 = observableBoolean;
                        buttonType = buttonType2;
                        h1Var = h1Var2;
                        z = observableBoolean2.b;
                        f2 = dimension;
                    }
                } else {
                    j8 = j2;
                }
                observableBoolean5 = observableBoolean;
                f2 = dimension;
                buttonType = buttonType2;
                h1Var = h1Var2;
                z = false;
            } else {
                j3 = 784;
            }
            str = null;
            if ((j2 & j7) == 0) {
                z2 = false;
            } else {
                if (bVar2 != null) {
                    observableBoolean4 = (ObservableBoolean) bVar2.r.getF87262a();
                } else {
                    observableBoolean4 = null;
                }
                R(5, observableBoolean4);
                if (observableBoolean4 != null) {
                    z2 = observableBoolean4.b;
                } else {
                    z2 = false;
                }
            }
            j12 = j2 & j6;
            j13 = j2;
            if (j12 != 0) {
                if (bVar2 != null) {
                    observableBoolean3 = bVar2.o;
                } else {
                    observableBoolean3 = null;
                }
                R(6, observableBoolean3);
                if (observableBoolean3 != null) {
                    z12 = observableBoolean3.b;
                } else {
                    z12 = false;
                }
                if (j12 != 0) {
                    if (z12) {
                        j13 |= 131072;
                    } else {
                        j13 |= j5;
                    }
                }
                z4 = z12;
                j2 = j13;
            } else {
                z4 = false;
            }
            if ((j2 & 896) != 0) {
                j8 = j2;
                observableBoolean2 = bVar2 != null ? (ObservableBoolean) bVar2.q.getF87262a() : null;
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    observableBoolean5 = observableBoolean;
                    buttonType = buttonType2;
                    h1Var = h1Var2;
                    z = observableBoolean2.b;
                    f2 = dimension;
                }
            } else {
                j8 = j2;
            }
            observableBoolean5 = observableBoolean;
            f2 = dimension;
            buttonType = buttonType2;
            h1Var = h1Var2;
            z = false;
        } else {
            j3 = 784;
            j4 = 896;
            j5 = 65536;
            j6 = 833;
            j7 = 800;
            j8 = j2;
            h1Var = null;
            buttonType = null;
            gVar = null;
            aVar = null;
            themeType = null;
            str = null;
            f2 = 0.0f;
            z = false;
            z2 = false;
            z3 = false;
            iF = 0;
            i2 = 0;
            z4 = false;
        }
        if ((j8 & j5) != 0) {
            if (bVar2 != null) {
                observableBoolean5 = (ObservableBoolean) bVar2.s.getF87262a();
            }
            bVar = bVar2;
            ObservableBoolean observableBoolean6 = observableBoolean5;
            z5 = false;
            R(0, observableBoolean6);
            if (observableBoolean6 != null) {
                z3 = observableBoolean6.b;
            }
            if ((j8 & 769) != 0) {
                j9 = z3 ? j8 | 43008 : j8 | 21504;
            }
            j10 = j9 & j6;
            if (j10 != 0) {
                if (z4) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                z5 = z11;
            }
            if ((j9 & 40960) != 0) {
                if (bVar != null) {
                    zR3 = bVar.R3();
                } else {
                    zR3 = false;
                }
                z6 = (j9 & 32768) != 0 ? !zR3 : false;
                j11 = j9 & 769;
                if (j11 != 0) {
                    if (!z3) {
                        zR3 = false;
                    }
                    if (z3) {
                        z10 = z6;
                    } else {
                        z10 = false;
                    }
                    z8 = zR3;
                    z7 = z10;
                } else {
                    z7 = false;
                    z8 = false;
                }
                z9 = z4;
                if (j11 != 0) {
                    if (!this.w.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z8);
                    }
                    in.swiggy.android.network.interceptors.v.F(this.z, f2);
                    in.swiggy.android.network.interceptors.v.A(this.z, f2);
                    com.facebook.appevents.c.z0(this.B, z7);
                }
                if ((j9 & 768) != 0) {
                    if (this.w.m()) {
                        ((androidx.databinding.z) this.w.b).N(35, aVar);
                    }
                    this.x.setDataModel(gVar);
                    this.y.setDataModel(gVar);
                    com.facebook.appevents.c.o0(this.B, h1Var);
                    com.facebook.appevents.c.o0(this.C, h1Var);
                    com.bumptech.glide.e.S(this.C, themeType);
                }
                if ((j9 & 776) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i2);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.y, i2);
                }
                if ((j9 & j4) != 0) {
                    com.facebook.appevents.c.z0(this.x, z);
                }
                if ((j9 & j7) != 0) {
                    com.facebook.appevents.c.z0(this.y, z2);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.z, z5);
                }
                if ((j9 & 772) != 0) {
                    in.swiggy.android.network.interceptors.v.E(this.z, iF);
                }
                if ((j9 & j3) != 0) {
                    com.bumptech.glide.d.y0(this.B, str);
                }
                if ((j9 & 770) != 0) {
                    this.B.setButtonType(buttonType);
                    this.C.setButtonType(buttonType);
                }
                if ((j9 & 832) != 0) {
                    com.facebook.appevents.c.z0(this.C, z9);
                }
                zVar = (androidx.databinding.z) this.w.b;
                if (zVar != null) {
                    zVar.h();
                }
            }
            zR3 = false;
            j11 = j9 & 769;
            if (j11 != 0) {
                if (!z3) {
                    zR3 = false;
                }
                if (z3) {
                    z10 = z6;
                } else {
                    z10 = false;
                }
                z8 = zR3;
                z7 = z10;
            } else {
                z7 = false;
                z8 = false;
            }
            z9 = z4;
            if (j11 != 0) {
                if (!this.w.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z8);
                }
                in.swiggy.android.network.interceptors.v.F(this.z, f2);
                in.swiggy.android.network.interceptors.v.A(this.z, f2);
                com.facebook.appevents.c.z0(this.B, z7);
            }
            if ((j9 & 768) != 0) {
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(35, aVar);
                }
                this.x.setDataModel(gVar);
                this.y.setDataModel(gVar);
                com.facebook.appevents.c.o0(this.B, h1Var);
                com.facebook.appevents.c.o0(this.C, h1Var);
                com.bumptech.glide.e.S(this.C, themeType);
            }
            if ((j9 & 776) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i2);
                in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.y, i2);
            }
            if ((j9 & j4) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j9 & j7) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.z, z5);
            }
            if ((j9 & 772) != 0) {
                in.swiggy.android.network.interceptors.v.E(this.z, iF);
            }
            if ((j9 & j3) != 0) {
                com.bumptech.glide.d.y0(this.B, str);
            }
            if ((j9 & 770) != 0) {
                this.B.setButtonType(buttonType);
                this.C.setButtonType(buttonType);
            }
            if ((j9 & 832) != 0) {
                com.facebook.appevents.c.z0(this.C, z9);
            }
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        bVar = bVar2;
        z5 = false;
        j9 = j8;
        j10 = j9 & j6;
        if (j10 != 0) {
            if (z4) {
                z11 = true;
            } else {
                z11 = z3;
            }
            z5 = z11;
        }
        if ((j9 & 40960) != 0) {
            if (bVar != null) {
                zR3 = bVar.R3();
            } else {
                zR3 = false;
            }
            if ((j9 & 32768) != 0) {
            }
            j11 = j9 & 769;
            if (j11 != 0) {
                if (!z3) {
                    zR3 = false;
                }
                if (z3) {
                    z10 = z6;
                } else {
                    z10 = false;
                }
                z8 = zR3;
                z7 = z10;
            } else {
                z7 = false;
                z8 = false;
            }
            z9 = z4;
            if (j11 != 0) {
                if (!this.w.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z8);
                }
                in.swiggy.android.network.interceptors.v.F(this.z, f2);
                in.swiggy.android.network.interceptors.v.A(this.z, f2);
                com.facebook.appevents.c.z0(this.B, z7);
            }
            if ((j9 & 768) != 0) {
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(35, aVar);
                }
                this.x.setDataModel(gVar);
                this.y.setDataModel(gVar);
                com.facebook.appevents.c.o0(this.B, h1Var);
                com.facebook.appevents.c.o0(this.C, h1Var);
                com.bumptech.glide.e.S(this.C, themeType);
            }
            if ((j9 & 776) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i2);
                in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.y, i2);
            }
            if ((j9 & j4) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j9 & j7) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.z, z5);
            }
            if ((j9 & 772) != 0) {
                in.swiggy.android.network.interceptors.v.E(this.z, iF);
            }
            if ((j9 & j3) != 0) {
                com.bumptech.glide.d.y0(this.B, str);
            }
            if ((j9 & 770) != 0) {
                this.B.setButtonType(buttonType);
                this.C.setButtonType(buttonType);
            }
            if ((j9 & 832) != 0) {
                com.facebook.appevents.c.z0(this.C, z9);
            }
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        zR3 = false;
        j11 = j9 & 769;
        if (j11 != 0) {
            if (!z3) {
                zR3 = false;
            }
            if (z3) {
                z10 = z6;
            } else {
                z10 = false;
            }
            z8 = zR3;
            z7 = z10;
        } else {
            z7 = false;
            z8 = false;
        }
        z9 = z4;
        if (j11 != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z8);
            }
            in.swiggy.android.network.interceptors.v.F(this.z, f2);
            in.swiggy.android.network.interceptors.v.A(this.z, f2);
            com.facebook.appevents.c.z0(this.B, z7);
        }
        if ((j9 & 768) != 0) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(35, aVar);
            }
            this.x.setDataModel(gVar);
            this.y.setDataModel(gVar);
            com.facebook.appevents.c.o0(this.B, h1Var);
            com.facebook.appevents.c.o0(this.C, h1Var);
            com.bumptech.glide.e.S(this.C, themeType);
        }
        if ((j9 & 776) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i2);
            in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.y, i2);
        }
        if ((j9 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j9 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.z, z5);
        }
        if ((j9 & 772) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.z, iF);
        }
        if ((j9 & j3) != 0) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j9 & 770) != 0) {
            this.B.setButtonType(buttonType);
            this.C.setButtonType(buttonType);
        }
        if ((j9 & 832) != 0) {
            com.facebook.appevents.c.z0(this.C, z9);
        }
        zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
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

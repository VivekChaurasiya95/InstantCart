package in.swiggy.android.food.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public y A;
    public in.swiggy.android.pageconfigs.d B;
    public boolean C;
    public long D;
    public final ConstraintLayout w;
    public final SearchBarItem x;
    public final VegModeView y;
    public in.swiggy.android.discovery.viewmodels.n z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SearchBarItem searchBarItem = (SearchBarItem) objArrX[1];
        VegModeView vegModeView = (VegModeView) objArrX[2];
        this.w = constraintLayout;
        this.x = searchBarItem;
        this.y = vegModeView;
        this.D = -1L;
        constraintLayout.setTag(null);
        searchBarItem.setTag(null);
        vegModeView.setTag(null);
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
        if (225 == i2) {
            d0((in.swiggy.android.discovery.viewmodels.n) obj);
            return true;
        }
        if (65 == i2) {
            Z((y) obj);
            return true;
        }
        if (220 == i2) {
            c0((in.swiggy.android.pageconfigs.d) obj);
            return true;
        }
        if (99 != i2) {
            return false;
        }
        a0(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(y yVar) {
        this.A = yVar;
        synchronized (this) {
            this.D |= 512;
        }
        c(65);
        C();
    }

    public final void a0(boolean z) {
        this.C = z;
        synchronized (this) {
            this.D |= 2048;
        }
        c(99);
        C();
    }

    public final void c0(in.swiggy.android.pageconfigs.d dVar) {
        this.B = dVar;
        synchronized (this) {
            this.D |= FileUtils.ONE_KB;
        }
        c(220);
        C();
    }

    public final void d0(in.swiggy.android.discovery.viewmodels.n nVar) {
        this.z = nVar;
        synchronized (this) {
            this.D |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0149  */
    /* JADX WARN: Code duplicated, block: B:101:0x0150  */
    /* JADX WARN: Code duplicated, block: B:102:0x0156  */
    /* JADX WARN: Code duplicated, block: B:104:0x015f  */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:108:0x016e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0177  */
    /* JADX WARN: Code duplicated, block: B:114:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x017c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0180  */
    /* JADX WARN: Code duplicated, block: B:118:0x0183  */
    /* JADX WARN: Code duplicated, block: B:121:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x018c  */
    /* JADX WARN: Code duplicated, block: B:123:0x018e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0193  */
    /* JADX WARN: Code duplicated, block: B:128:0x0198  */
    /* JADX WARN: Code duplicated, block: B:130:0x019e  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x0204  */
    /* JADX WARN: Code duplicated, block: B:157:0x0214  */
    /* JADX WARN: Code duplicated, block: B:160:0x021f  */
    /* JADX WARN: Code duplicated, block: B:163:0x022b  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0140  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int iF;
        int iF2;
        boolean z;
        int i2;
        boolean z2;
        in.swiggy.android.discovery.viewmodels.j jVar;
        in.swiggy.dls.componentkit.searchbar.a aVarY3;
        long j6;
        boolean z3;
        long j7;
        boolean z4;
        in.swiggy.dls.componentkit.vegmode.a aVar;
        in.swiggy.android.pageconfigs.b bVar;
        boolean z5;
        boolean z6;
        long j8;
        long j9;
        int i3;
        boolean z7;
        int i4;
        long j10;
        long j11;
        ObservableBoolean observableBoolean;
        boolean z8;
        in.swiggy.android.pageconfigs.b bVar2;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.discovery.viewmodels.n nVar = this.z;
        y yVar = this.A;
        in.swiggy.android.pageconfigs.d dVar = this.B;
        boolean z9 = this.C;
        if ((4586 & j2) != 0) {
            if ((j2 & 4354) != 0) {
                ObservableField observableField3 = nVar != null ? nVar.L : null;
                R(1, observableField3);
                iF2 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 4360) != 0) {
                if (nVar != null) {
                    jVar = nVar.Q;
                    j4 = 4480;
                    observableBoolean3 = nVar.H;
                } else {
                    j4 = 4480;
                    jVar = null;
                    observableBoolean3 = null;
                }
                R(3, observableBoolean3);
                z = observableBoolean3 != null ? observableBoolean3.b : false;
            } else {
                j4 = 4480;
                z = false;
                jVar = null;
            }
            aVarY3 = ((j2 & 4352) == 0 || nVar == null) ? null : nVar.Y3();
            if ((j2 & 4384) != 0) {
                j5 = 4416;
                ObservableInt observableInt = nVar != null ? nVar.G : null;
                R(5, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
                if ((j2 & j5) != 0) {
                    if (nVar != null) {
                        observableBoolean2 = (ObservableBoolean) nVar.M.getF87262a();
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 4384;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (nVar != null) {
                            observableField2 = nVar.I;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                } else {
                    j3 = 4384;
                }
                z2 = false;
                if ((j2 & j4) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.I;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
            } else {
                j5 = 4416;
            }
            i2 = 0;
            if ((j2 & j5) != 0) {
                if (nVar != null) {
                    observableBoolean2 = (ObservableBoolean) nVar.M.getF87262a();
                } else {
                    observableBoolean2 = null;
                }
                j3 = 4384;
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & j4) != 0) {
                    if (nVar != null) {
                        observableField2 = nVar.I;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
            } else {
                j3 = 4384;
            }
            z2 = false;
            if ((j2 & j4) != 0) {
                if (nVar != null) {
                    observableField2 = nVar.I;
                } else {
                    observableField2 = null;
                }
                R(7, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                iF = 0;
            }
        } else {
            j3 = 4384;
            j4 = 4480;
            j5 = 4416;
            iF = 0;
            iF2 = 0;
            z = false;
            i2 = 0;
            z2 = false;
            jVar = null;
            aVarY3 = null;
        }
        long j12 = j2 & 5652;
        if (j12 != 0) {
            ObservableBoolean observableBoolean4 = yVar != null ? yVar.e1 : null;
            j6 = 5652;
            R(2, observableBoolean4);
            if (observableBoolean4 != null) {
                z3 = observableBoolean4.b;
            }
            if ((5653 & j2) != 0) {
                if ((j2 & 5121) == 0) {
                    aVar = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.v;
                    } else {
                        observableField = null;
                    }
                    R(0, observableField);
                    if (observableField != null) {
                        aVar = (in.swiggy.dls.componentkit.vegmode.a) observableField.e();
                    } else {
                        aVar = null;
                    }
                }
                if (j12 != 0) {
                    if (dVar != null) {
                        boolean z10 = dVar.n;
                        j7 = 32768;
                        ObservableBoolean observableBoolean5 = dVar.o;
                        bVar2 = dVar.u;
                        z8 = z10;
                        observableBoolean = observableBoolean5;
                    } else {
                        j7 = 32768;
                        observableBoolean = null;
                        z8 = false;
                        bVar2 = null;
                    }
                    R(4, observableBoolean);
                    if (j12 != 0) {
                        if (z8) {
                            j2 |= 65536;
                        } else {
                            j2 |= j7;
                        }
                    }
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                        z5 = z8;
                        bVar = bVar2;
                    } else {
                        z5 = z8;
                        bVar = bVar2;
                        z4 = false;
                    }
                } else {
                    j7 = 32768;
                    z4 = false;
                }
                if ((j2 & j7) != 0) {
                    z6 = !z3;
                } else {
                    z6 = false;
                }
                j8 = j2 & j6;
                if (j8 != 0) {
                    if (z5) {
                        z6 = true;
                    }
                    if (j8 != 0) {
                        if (z6) {
                            j11 = 16384;
                        } else {
                            j11 = 8192;
                        }
                        j2 |= j11;
                    }
                } else {
                    z6 = false;
                }
                j9 = j2 & j6;
                if (j9 != 0) {
                    if (z6) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    if (j9 != 0) {
                        if (z7) {
                            j10 = 262144;
                        } else {
                            j10 = 131072;
                        }
                        j2 |= j10;
                    }
                    if (z7) {
                        i4 = 0;
                    } else {
                        i4 = -1;
                    }
                    i3 = i4;
                } else {
                    i3 = 0;
                }
                if ((j2 & j4) != 0) {
                    v.A(this.w, iF);
                }
                if ((j2 & j6) != 0) {
                    coil3.network.g.w(this.w, z4, in.swiggy.android.food.d.search_bar, in.swiggy.android.food.d.veg_mode_view, bVar, z5, z3);
                    com.facebook.appevents.c.l0(this.x, i3);
                }
                if ((j2 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.x, i2);
                }
                if ((j2 & 4352) != 0) {
                    this.x.setDataModel(aVarY3);
                }
                if ((j2 & j5) != 0) {
                    this.x.o(z2);
                }
                if ((j2 & 4354) != 0) {
                    com.facebook.appevents.c.k0(this.x, iF2);
                    com.facebook.appevents.c.k0(this.y, iF2);
                }
                if ((6144 & j2) != 0) {
                    this.x.setGourmetDarkMode(z9);
                    this.y.setGourmetDarkMode(z9);
                }
                if ((j2 & 4360) != 0) {
                    in.swiggy.android.apputils.animation.b.c(this.x, z, jVar);
                }
                if ((j2 & 5121) != 0) {
                    this.y.setDataModel(aVar);
                }
                if ((j2 & 5136) != 0) {
                    com.facebook.appevents.c.z0(this.y, z4);
                }
            }
            j7 = 32768;
            z4 = false;
            aVar = null;
            bVar = null;
            z5 = false;
            if ((j2 & j7) != 0) {
                z6 = !z3;
            } else {
                z6 = false;
            }
            j8 = j2 & j6;
            if (j8 != 0) {
                if (z5) {
                    z6 = true;
                }
                if (j8 != 0) {
                    if (z6) {
                        j11 = 16384;
                    } else {
                        j11 = 8192;
                    }
                    j2 |= j11;
                }
            } else {
                z6 = false;
            }
            j9 = j2 & j6;
            if (j9 != 0) {
                if (z6) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                if (j9 != 0) {
                    if (z7) {
                        j10 = 262144;
                    } else {
                        j10 = 131072;
                    }
                    j2 |= j10;
                }
                if (z7) {
                    i4 = 0;
                } else {
                    i4 = -1;
                }
                i3 = i4;
            } else {
                i3 = 0;
            }
            if ((j2 & j4) != 0) {
                v.A(this.w, iF);
            }
            if ((j2 & j6) != 0) {
                coil3.network.g.w(this.w, z4, in.swiggy.android.food.d.search_bar, in.swiggy.android.food.d.veg_mode_view, bVar, z5, z3);
                com.facebook.appevents.c.l0(this.x, i3);
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.x, i2);
            }
            if ((j2 & 4352) != 0) {
                this.x.setDataModel(aVarY3);
            }
            if ((j2 & j5) != 0) {
                this.x.o(z2);
            }
            if ((j2 & 4354) != 0) {
                com.facebook.appevents.c.k0(this.x, iF2);
                com.facebook.appevents.c.k0(this.y, iF2);
            }
            if ((6144 & j2) != 0) {
                this.x.setGourmetDarkMode(z9);
                this.y.setGourmetDarkMode(z9);
            }
            if ((j2 & 4360) != 0) {
                in.swiggy.android.apputils.animation.b.c(this.x, z, jVar);
            }
            if ((j2 & 5121) != 0) {
                this.y.setDataModel(aVar);
            }
            if ((j2 & 5136) != 0) {
                com.facebook.appevents.c.z0(this.y, z4);
            }
        }
        j6 = 5652;
        z3 = false;
        if ((5653 & j2) != 0) {
            if ((j2 & 5121) == 0) {
                aVar = null;
            } else {
                if (dVar != null) {
                    observableField = dVar.v;
                } else {
                    observableField = null;
                }
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.dls.componentkit.vegmode.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            if (j12 != 0) {
                if (dVar != null) {
                    boolean z11 = dVar.n;
                    j7 = 32768;
                    ObservableBoolean observableBoolean6 = dVar.o;
                    bVar2 = dVar.u;
                    z8 = z11;
                    observableBoolean = observableBoolean6;
                } else {
                    j7 = 32768;
                    observableBoolean = null;
                    z8 = false;
                    bVar2 = null;
                }
                R(4, observableBoolean);
                if (j12 != 0) {
                    if (z8) {
                        j2 |= 65536;
                    } else {
                        j2 |= j7;
                    }
                }
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                    z5 = z8;
                    bVar = bVar2;
                } else {
                    z5 = z8;
                    bVar = bVar2;
                    z4 = false;
                }
            } else {
                j7 = 32768;
                z4 = false;
            }
            if ((j2 & j7) != 0) {
                z6 = !z3;
            } else {
                z6 = false;
            }
            j8 = j2 & j6;
            if (j8 != 0) {
                if (z5) {
                    z6 = true;
                }
                if (j8 != 0) {
                    if (z6) {
                        j11 = 16384;
                    } else {
                        j11 = 8192;
                    }
                    j2 |= j11;
                }
            } else {
                z6 = false;
            }
            j9 = j2 & j6;
            if (j9 != 0) {
                if (z6) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                if (j9 != 0) {
                    if (z7) {
                        j10 = 262144;
                    } else {
                        j10 = 131072;
                    }
                    j2 |= j10;
                }
                if (z7) {
                    i4 = 0;
                } else {
                    i4 = -1;
                }
                i3 = i4;
            } else {
                i3 = 0;
            }
            if ((j2 & j4) != 0) {
                v.A(this.w, iF);
            }
            if ((j2 & j6) != 0) {
                coil3.network.g.w(this.w, z4, in.swiggy.android.food.d.search_bar, in.swiggy.android.food.d.veg_mode_view, bVar, z5, z3);
                com.facebook.appevents.c.l0(this.x, i3);
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.x, i2);
            }
            if ((j2 & 4352) != 0) {
                this.x.setDataModel(aVarY3);
            }
            if ((j2 & j5) != 0) {
                this.x.o(z2);
            }
            if ((j2 & 4354) != 0) {
                com.facebook.appevents.c.k0(this.x, iF2);
                com.facebook.appevents.c.k0(this.y, iF2);
            }
            if ((6144 & j2) != 0) {
                this.x.setGourmetDarkMode(z9);
                this.y.setGourmetDarkMode(z9);
            }
            if ((j2 & 4360) != 0) {
                in.swiggy.android.apputils.animation.b.c(this.x, z, jVar);
            }
            if ((j2 & 5121) != 0) {
                this.y.setDataModel(aVar);
            }
            if ((j2 & 5136) != 0) {
                com.facebook.appevents.c.z0(this.y, z4);
            }
        }
        j7 = 32768;
        z4 = false;
        aVar = null;
        bVar = null;
        z5 = false;
        if ((j2 & j7) != 0) {
            z6 = !z3;
        } else {
            z6 = false;
        }
        j8 = j2 & j6;
        if (j8 != 0) {
            if (z5) {
                z6 = true;
            }
            if (j8 != 0) {
                if (z6) {
                    j11 = 16384;
                } else {
                    j11 = 8192;
                }
                j2 |= j11;
            }
        } else {
            z6 = false;
        }
        j9 = j2 & j6;
        if (j9 != 0) {
            if (z6) {
                z7 = z4;
            } else {
                z7 = false;
            }
            if (j9 != 0) {
                if (z7) {
                    j10 = 262144;
                } else {
                    j10 = 131072;
                }
                j2 |= j10;
            }
            if (z7) {
                i4 = 0;
            } else {
                i4 = -1;
            }
            i3 = i4;
        } else {
            i3 = 0;
        }
        if ((j2 & j4) != 0) {
            v.A(this.w, iF);
        }
        if ((j2 & j6) != 0) {
            coil3.network.g.w(this.w, z4, in.swiggy.android.food.d.search_bar, in.swiggy.android.food.d.veg_mode_view, bVar, z5, z3);
            com.facebook.appevents.c.l0(this.x, i3);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.X(this.x, i2);
        }
        if ((j2 & 4352) != 0) {
            this.x.setDataModel(aVarY3);
        }
        if ((j2 & j5) != 0) {
            this.x.o(z2);
        }
        if ((j2 & 4354) != 0) {
            com.facebook.appevents.c.k0(this.x, iF2);
            com.facebook.appevents.c.k0(this.y, iF2);
        }
        if ((6144 & j2) != 0) {
            this.x.setGourmetDarkMode(z9);
            this.y.setGourmetDarkMode(z9);
        }
        if ((j2 & 4360) != 0) {
            in.swiggy.android.apputils.animation.b.c(this.x, z, jVar);
        }
        if ((j2 & 5121) != 0) {
            this.y.setDataModel(aVar);
        }
        if ((j2 & 5136) != 0) {
            com.facebook.appevents.c.z0(this.y, z4);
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
            this.D = 4096L;
        }
        C();
    }
}

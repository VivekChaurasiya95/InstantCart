package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends z {
    public final RestaurantListItem w;
    public in.swiggy.android.widget.rxcards.viewmodels.p x;
    public t y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        RestaurantListItem restaurantListItem = (RestaurantListItem) z.x(gVar, view, 1, null, null)[0];
        this.w = restaurantListItem;
        this.z = -1L;
        restaurantListItem.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 16;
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
            this.z |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.rxcards.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.rxcards.viewmodels.p pVar) {
        this.x = pVar;
        synchronized (this) {
            this.z |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        boolean z2;
        g0 g0Var;
        boolean z3;
        RestoNetworkState restoNetworkState;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVarF0;
        t tVar;
        ObservableBoolean observableBoolean;
        boolean z4;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.p pVar = this.x;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                g0Var = null;
            } else {
                ObservableField observableField = pVar != null ? pVar.g2 : null;
                R(0, observableField);
                if (observableField != null) {
                    g0Var = (g0) observableField.e();
                } else {
                    g0Var = null;
                }
            }
            if ((j2 & 198) != 0) {
                in.swiggy.android.widget.rxcards.explicitsignals.helper.c cVarP0 = pVar != null ? pVar.P0() : null;
                j4 = 224;
                if ((j2 & 194) == 0) {
                    restoNetworkState = null;
                } else {
                    ObservableField observableField2 = cVarP0 != null ? cVarP0.u : null;
                    R(1, observableField2);
                    if (observableField2 != null) {
                        restoNetworkState = (RestoNetworkState) observableField2.e();
                    } else {
                        restoNetworkState = null;
                    }
                }
                if ((j2 & 196) != 0) {
                    ObservableBoolean observableBoolean2 = cVarP0 != null ? cVarP0.v : null;
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                }
                z2 = false;
            } else {
                j4 = 224;
                z2 = false;
                restoNetworkState = null;
            }
            if ((j2 & 200) != 0) {
                ObservableBoolean observableBoolean3 = pVar != null ? pVar.f2 : null;
                j5 = 208;
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                }
                if ((j2 & 192) != 0 || pVar == null) {
                    mVarF0 = null;
                    tVar = null;
                } else {
                    mVarF0 = pVar.F0();
                    tVar = this.y;
                    if (tVar == null) {
                        tVar = new t(0);
                        this.y = tVar;
                    }
                    tVar.b = pVar;
                }
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    j3 = 192;
                    R(4, observableInt);
                    i2 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.c0;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        z = !z4;
                    } else {
                        z = false;
                    }
                } else {
                    j3 = 192;
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.c0;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    z = !z4;
                } else {
                    z = false;
                }
            } else {
                j5 = 208;
            }
            z3 = false;
            if ((j2 & 192) != 0) {
                mVarF0 = null;
                tVar = null;
            } else {
                mVarF0 = null;
                tVar = null;
            }
            if ((j2 & j5) != 0) {
                if (pVar != null) {
                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                } else {
                    observableInt = null;
                }
                j3 = 192;
                R(4, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.c0;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    z = !z4;
                } else {
                    z = false;
                }
            } else {
                j3 = 192;
            }
            if ((j2 & j4) != 0) {
                if (pVar != null) {
                    observableBoolean = pVar.c0;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                z = !z4;
            } else {
                z = false;
            }
        } else {
            j3 = 192;
            j4 = 224;
            j5 = 208;
            z = false;
            i2 = 0;
            z2 = false;
            g0Var = null;
            z3 = false;
            restoNetworkState = null;
            mVarF0 = null;
            tVar = null;
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.X(this.w, i2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & j3) != 0) {
            this.w.setDataModel(mVarF0);
            androidx.transition.h.S(this.w, Haptic.Weak, tVar);
        }
        if ((j2 & 200) != 0) {
            this.w.setFavorite(z3);
        }
        if ((j2 & 193) != 0) {
            this.w.K(g0Var);
        }
        if ((j2 & 196) != 0) {
            this.w.setCrossIcon(z2);
        }
        if ((j2 & 194) != 0) {
            this.w.setRestoLoadingState(restoNetworkState);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 128L;
        }
        C();
    }
}

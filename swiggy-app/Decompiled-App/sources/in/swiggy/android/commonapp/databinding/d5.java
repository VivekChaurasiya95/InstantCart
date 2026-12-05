package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;

/* JADX INFO: loaded from: classes4.dex */
public final class d5 extends androidx.databinding.z {
    public final SearchBarItem w;
    public in.swiggy.android.discovery.viewmodels.n x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        SearchBarItem searchBarItem = (SearchBarItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = searchBarItem;
        this.y = -1L;
        searchBarItem.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 16;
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
            this.y |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.n) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.viewmodels.n nVar) {
        this.x = nVar;
        synchronized (this) {
            this.y |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        in.swiggy.dls.componentkit.searchbar.a aVar;
        boolean z3;
        in.swiggy.android.discovery.viewmodels.j jVar;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar;
        boolean z4;
        in.swiggy.android.discovery.viewmodels.j jVar2;
        int iF;
        int i4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.discovery.viewmodels.n nVar = this.x;
        if ((255 & j2) != 0) {
            in.swiggy.dls.componentkit.searchbar.a aVarY3 = ((j2 & 192) == 0 || nVar == null) ? null : nVar.Y3();
            if ((j2 & 194) != 0) {
                if (nVar != null) {
                    observableBoolean2 = nVar.H;
                    j4 = 224;
                    jVar2 = nVar.Q;
                } else {
                    j4 = 224;
                    observableBoolean2 = null;
                    jVar2 = null;
                }
                R(1, observableBoolean2);
                z4 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                j4 = 224;
                z4 = false;
                jVar2 = null;
            }
            if ((j2 & 193) == 0) {
                z3 = false;
            } else {
                in.swiggy.android.discovery.usecases.b2 b2Var = nVar != null ? nVar.r : null;
                ObservableBoolean observableBoolean3 = b2Var != null ? b2Var.f42790k : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField = nVar != null ? nVar.L : null;
                j5 = 208;
                R(2, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                j5 = 208;
                iF = 0;
            }
            if ((j2 & 200) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = nVar != null ? nVar.G : null;
                R(3, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                ObservableField observableField2 = nVar != null ? nVar.J : null;
                j3 = 200;
                R(4, observableField2);
                bVar = observableField2 != null ? (in.swiggy.dls.componentkit.searchbar.hint.b) observableField2.e() : null;
                if ((j2 & j4) == 0) {
                    boolean z5 = z4;
                    i3 = iF;
                    i2 = i4;
                    jVar = jVar2;
                    aVar = aVarY3;
                    z2 = z5;
                    z = false;
                } else {
                    if (nVar != null) {
                        observableBoolean = (ObservableBoolean) nVar.M.getF87262a();
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        boolean z6 = z4;
                        i3 = iF;
                        i2 = i4;
                        jVar = jVar2;
                        aVar = aVarY3;
                        z2 = z6;
                    } else {
                        boolean z7 = z4;
                        i3 = iF;
                        i2 = i4;
                        jVar = jVar2;
                        aVar = aVarY3;
                        z2 = z7;
                        z = false;
                    }
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j4) == 0) {
                boolean z8 = z4;
                i3 = iF;
                i2 = i4;
                jVar = jVar2;
                aVar = aVarY3;
                z2 = z8;
                z = false;
            } else {
                if (nVar != null) {
                    observableBoolean = (ObservableBoolean) nVar.M.getF87262a();
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                    boolean z9 = z4;
                    i3 = iF;
                    i2 = i4;
                    jVar = jVar2;
                    aVar = aVarY3;
                    z2 = z9;
                } else {
                    boolean z10 = z4;
                    i3 = iF;
                    i2 = i4;
                    jVar = jVar2;
                    aVar = aVarY3;
                    z2 = z10;
                    z = false;
                }
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
            aVar = null;
            z3 = false;
            jVar = null;
            bVar = null;
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.X(this.w, i2);
        }
        if ((j2 & j4) != 0) {
            this.w.o(z);
        }
        if ((j2 & 196) != 0) {
            com.facebook.appevents.c.k0(this.w, i3);
        }
        if ((j2 & j5) != 0) {
            SearchBarItem searchBarItem = this.w;
            if (bVar == null) {
                searchBarItem.getClass();
            } else {
                searchBarItem.f81980a.f80492e.setDataModel(bVar);
            }
        }
        if ((j2 & 192) != 0) {
            this.w.setDataModel(aVar);
        }
        if ((j2 & 193) != 0) {
            this.w.setToggleWishlist(Boolean.valueOf(z3));
        }
        if ((j2 & 194) != 0) {
            in.swiggy.android.apputils.animation.b.c(this.w, z2, jVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 128L;
        }
        C();
    }
}

package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 extends androidx.databinding.z {
    public com.example.widget_inline_filters.databinding.b A;
    public long B;
    public final AddressSelectorItem w;
    public final ImAddressSelectorItem x;
    public final AppCompatImageView y;
    public in.swiggy.android.discovery.pageviewmodels.k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        AddressSelectorItem addressSelectorItem = (AddressSelectorItem) objArrX[3];
        ImAddressSelectorItem imAddressSelectorItem = (ImAddressSelectorItem) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = addressSelectorItem;
        this.x = imAddressSelectorItem;
        this.y = appCompatImageView;
        this.B = -1L;
        addressSelectorItem.setTag(null);
        imAddressSelectorItem.setTag(null);
        appCompatImageView.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.pageviewmodels.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.pageviewmodels.k kVar) {
        this.z = kVar;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean zO;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar;
        com.example.widget_inline_filters.databinding.b bVar;
        in.swiggy.dls.componentkit.addressSelector.datamodel.h hVar;
        boolean z2;
        ObservableField observableField;
        in.swiggy.android.discovery.viewmodels.i iVar;
        ObservableField observableField2;
        ObservableField observableField3;
        in.swiggy.android.discovery.usecases.q qVar;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.z;
        boolean z3 = false;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar2 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 52) != 0) {
                in.swiggy.android.discovery.usecases.y yVarS4 = kVar != null ? kVar.s4() : null;
                j3 = 0;
                ObservableBoolean observableBoolean = yVarS4 != null ? yVarS4.c2 : null;
                R(2, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 48) == 0 || yVarS4 == null) {
                    j4 = 58;
                } else {
                    bVar = this.A;
                    if (bVar == null) {
                        j4 = 58;
                        bVar = new com.example.widget_inline_filters.databinding.b(7);
                        this.A = bVar;
                    } else {
                        j4 = 58;
                    }
                    bVar.b = yVarS4;
                }
                if ((j2 & 48) != j3) {
                    if (kVar != null) {
                        qVar = kVar.f42242d;
                    } else {
                        qVar = null;
                    }
                    if (qVar != null) {
                        zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
                    } else {
                        zO = false;
                    }
                    z2 = !zO;
                } else {
                    zO = false;
                    z2 = false;
                }
                if ((j2 & 59) != j3) {
                    if (kVar != null) {
                        observableField = kVar.M2;
                    } else {
                        observableField = null;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                    } else {
                        iVar = null;
                    }
                    if ((j2 & 51) == j3) {
                        hVar = null;
                    } else {
                        if (iVar != null) {
                            observableField3 = iVar.n0;
                        } else {
                            observableField3 = null;
                        }
                        R(0, observableField3);
                        if (observableField3 != null) {
                            hVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.h) observableField3.e();
                        } else {
                            hVar = null;
                        }
                    }
                    if ((j2 & j4) != j3) {
                        if (iVar != null) {
                            observableField2 = iVar.m0;
                        } else {
                            observableField2 = null;
                        }
                        R(3, observableField2);
                        if (observableField2 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.addressSelector.datamodel.a) observableField2.e();
                        }
                    }
                    z3 = z2;
                    aVar = aVar2;
                } else {
                    z3 = z2;
                    aVar = null;
                    hVar = null;
                }
            } else {
                j3 = 0;
                j4 = 58;
                z = false;
            }
            bVar = null;
            if ((j2 & 48) != j3) {
                if (kVar != null) {
                    qVar = kVar.f42242d;
                } else {
                    qVar = null;
                }
                if (qVar != null) {
                    zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
                } else {
                    zO = false;
                }
                z2 = !zO;
            } else {
                zO = false;
                z2 = false;
            }
            if ((j2 & 59) != j3) {
                if (kVar != null) {
                    observableField = kVar.M2;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                } else {
                    iVar = null;
                }
                if ((j2 & 51) == j3) {
                    hVar = null;
                } else {
                    if (iVar != null) {
                        observableField3 = iVar.n0;
                    } else {
                        observableField3 = null;
                    }
                    R(0, observableField3);
                    if (observableField3 != null) {
                        hVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.h) observableField3.e();
                    } else {
                        hVar = null;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (iVar != null) {
                        observableField2 = iVar.m0;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        aVar2 = (in.swiggy.dls.componentkit.addressSelector.datamodel.a) observableField2.e();
                    }
                }
                z3 = z2;
                aVar = aVar2;
            } else {
                z3 = z2;
                aVar = null;
                hVar = null;
            }
        } else {
            j3 = 0;
            j4 = 58;
            z = false;
            zO = false;
            aVar = null;
            bVar = null;
            hVar = null;
        }
        if ((48 & j2) != j3) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, zO);
            com.facebook.appevents.c.o0(this.y, bVar);
        }
        if ((j2 & j4) != j3) {
            this.w.setDataModel(aVar);
            this.x.setDataModel(aVar);
        }
        if ((j2 & 51) != j3) {
            AddressSelectorItem addressSelectorItem = this.w;
            addressSelectorItem.getClass();
            if (hVar != null) {
                addressSelectorItem.q(hVar);
            }
            ImAddressSelectorItem imAddressSelectorItem = this.x;
            imAddressSelectorItem.getClass();
            if (hVar != null) {
                imAddressSelectorItem.q(hVar);
            }
        }
        if ((32 & j2) != j3) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.W(this.w);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.W(this.x);
            AppCompatImageView appCompatImageView = this.y;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.doutils.m.home_back_button_content_description), this.y.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
        }
        if ((j2 & 52) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 32L;
        }
        C();
    }
}

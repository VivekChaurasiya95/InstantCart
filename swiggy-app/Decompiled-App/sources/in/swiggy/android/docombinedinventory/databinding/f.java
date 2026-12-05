package in.swiggy.android.docombinedinventory.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.BuyDealOfferWidgetV2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final /* synthetic */ int w;
    public final BuyDealOfferWidgetV2 x;
    public in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view, int i2) {
        super(3, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                BuyDealOfferWidgetV2 buyDealOfferWidgetV2 = (BuyDealOfferWidgetV2) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.x = buyDealOfferWidgetV2;
                this.z = -1L;
                buyDealOfferWidgetV2.setTag(null);
                K(view);
                t();
                break;
            default:
                BuyDealOfferWidgetV2 buyDealOfferWidgetV3 = (BuyDealOfferWidgetV2) z.x(gVar, view, 1, null, null)[0];
                this.x = buyDealOfferWidgetV3;
                this.z = -1L;
                buyDealOfferWidgetV3.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (128 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g) obj;
                synchronized (this) {
                    this.z |= 8;
                    break;
                }
                c(128);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g) obj;
                synchronized (this) {
                    this.z |= 8;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e eVar;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e eVarQ0;
        boolean z2;
        long j3;
        long j4;
        boolean z3;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e eVarQ1;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e eVar2;
        boolean z4 = false;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g gVar = this.y;
                if ((j2 & 31) != 0) {
                    if ((j2 & 24) == 0 || gVar == null) {
                        eVarQ0 = null;
                    } else {
                        ArrayList arrayListR0 = gVar.R0(gVar.f45784d.getTicketListings());
                        gVar.f45789i = arrayListR0;
                        eVarQ0 = gVar.Q0(arrayListR0);
                    }
                    if ((j2 & 25) == 0) {
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean = gVar != null ? gVar.f45791k : null;
                        R(0, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                    }
                    if ((j2 & 26) != 0) {
                        ObservableBoolean observableBoolean2 = gVar != null ? gVar.f45790j : null;
                        R(1, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z4 = observableBoolean2.b;
                        }
                    }
                    if ((j2 & 28) == 0) {
                        z = z4;
                        z4 = z2;
                        eVar = null;
                    } else {
                        ObservableField observableField = gVar != null ? gVar.f45792l : null;
                        R(2, observableField);
                        if (observableField != null) {
                            eVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e) observableField.e();
                            z = z4;
                            z4 = z2;
                        } else {
                            z = z4;
                            z4 = z2;
                            eVar = null;
                        }
                    }
                } else {
                    z = false;
                    eVar = null;
                    eVarQ0 = null;
                }
                if ((j2 & 24) != 0) {
                    this.x.setDataModel(eVarQ0);
                }
                if ((j2 & 25) != 0) {
                    this.x.l(z4);
                }
                if ((j2 & 28) != 0) {
                    this.x.m(eVar);
                }
                if ((j2 & 26) != 0) {
                    com.facebook.appevents.c.z0(this.x, z);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g gVar2 = this.y;
                if ((j3 & 31) != 0) {
                    if ((j3 & 24) == 0 || gVar2 == null) {
                        eVarQ1 = null;
                    } else {
                        ArrayList arrayListR1 = gVar2.R0(gVar2.f45784d.getTicketListings());
                        gVar2.f45789i = arrayListR1;
                        eVarQ1 = gVar2.Q0(arrayListR1);
                    }
                    j4 = 24;
                    if ((j3 & 25) == 0) {
                        eVar2 = null;
                    } else {
                        ObservableField observableField2 = gVar2 != null ? gVar2.f45792l : null;
                        R(0, observableField2);
                        if (observableField2 != null) {
                            eVar2 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e) observableField2.e();
                        } else {
                            eVar2 = null;
                        }
                    }
                    if ((j3 & 26) == 0) {
                        z3 = false;
                    } else {
                        ObservableBoolean observableBoolean3 = gVar2 != null ? gVar2.f45790j : null;
                        R(1, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z3 = observableBoolean3.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j3 & 28) != 0) {
                        ObservableBoolean observableBoolean4 = gVar2 != null ? gVar2.f45791k : null;
                        R(2, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z4 = observableBoolean4.b;
                        }
                    }
                } else {
                    j4 = 24;
                    z3 = false;
                    eVarQ1 = null;
                    eVar2 = null;
                }
                if ((j3 & j4) != 0) {
                    this.x.setDataModel(eVarQ1);
                }
                if ((j3 & 28) != 0) {
                    this.x.l(z4);
                }
                if ((j3 & 25) != 0) {
                    this.x.m(eVar2);
                }
                if ((j3 & 26) != 0) {
                    com.facebook.appevents.c.z0(this.x, z3);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.z = 16L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.z = 16L;
                    break;
                }
                C();
                return;
        }
    }
}

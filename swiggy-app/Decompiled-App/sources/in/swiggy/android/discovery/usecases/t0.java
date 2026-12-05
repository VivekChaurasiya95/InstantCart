package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableInt;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends androidx.databinding.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42966a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t0(Object obj, int i2) {
        this.f42966a = i2;
        this.b = obj;
    }

    @Override // androidx.databinding.p
    public final void f(androidx.databinding.q qVar, int i2, int i3) throws JSONException {
        i(qVar);
    }

    @Override // androidx.databinding.p
    public final void h(androidx.databinding.q qVar, int i2, int i3) throws JSONException {
        i(qVar);
    }

    public final void i(androidx.databinding.q qVar) throws JSONException {
        int i2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        int i3 = this.f42966a;
        Integer numValueOf = null;
        Object obj = this.b;
        int i4 = 0;
        switch (i3) {
            case 0:
                o0 o0Var = ((v0) obj).f42989h;
                if (qVar != null) {
                    Iterator it = qVar.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                        } else if (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            i4++;
                        }
                    }
                } else {
                    i4 = -1;
                }
                if (i4 != -1) {
                    o0Var.Q3 = i4;
                } else if (o0Var.o4().H != -1) {
                    o0Var.Q3 = o0Var.o4().H;
                }
                break;
            case 1:
                in.swiggy.android.feature.collection.k0 k0Var = (in.swiggy.android.feature.collection.k0) obj;
                if (!k0Var.e7 && Intrinsics.e(k0Var.P.getValue(), Boolean.FALSE) && !k0Var.e2.b) {
                    if (qVar != null) {
                        Iterator it2 = qVar.iterator();
                        int i5 = 0;
                        while (true) {
                            if (it2.hasNext()) {
                                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it2.next();
                                if (k0Var.U6 && !(aVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) && !(aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g)) {
                                    i5++;
                                }
                            } else {
                                i5 = -1;
                            }
                        }
                        numValueOf = Integer.valueOf(i5);
                    }
                    in.swiggy.android.discovery.models.d dVar = k0Var.p4().f42004a;
                    dVar.getClass();
                    boolean z = dVar instanceof in.swiggy.android.discovery.models.b;
                    if (numValueOf != null && numValueOf.intValue() == -1 && (k0Var.U6 || !z)) {
                        in.swiggy.koordinates.core.e eVar = k0Var.U;
                        if (eVar != null) {
                            k0Var.s5(eVar, ApiSource.Others);
                        }
                    } else {
                        k0Var.X6.f(false);
                        boolean zC = Intrinsics.c((Float) k0Var.S2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        ObservableInt observableInt = k0Var.d6;
                        if (zC) {
                            observableInt.f(k0Var.D3 ? 8 : 0);
                        } else {
                            observableInt.f(8);
                        }
                        if (!k0Var.D3) {
                            k0Var.U2.f(0);
                        }
                    }
                }
                if (qVar != null) {
                    Iterator it3 = qVar.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            i4 = -1;
                        } else if (!(((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            i4++;
                        }
                    }
                } else {
                    i4 = -1;
                }
                if (i4 != -1) {
                    k0Var.Q5 = i4;
                    k0Var.P5 = i4;
                } else {
                    int i6 = k0Var.Q5;
                    if (i6 != -1) {
                        k0Var.P5 = i6;
                    }
                }
                break;
            default:
                in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) obj;
                in.swiggy.android.smart_filters.j jVarI5 = yVar.i5();
                if (jVarI5 != null) {
                    int size = qVar != null ? qVar.size() : yVar.t3.size();
                    in.swiggy.android.smart_filters.i iVar = jVarI5.f64476m;
                    iVar.w = 0;
                    iVar.x = 0;
                    iVar.y = size;
                }
                if (qVar != null) {
                    Iterator it4 = qVar.iterator();
                    i2 = 0;
                    while (true) {
                        if (!it4.hasNext()) {
                            i2 = -1;
                        } else if (!(((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            i2++;
                        }
                    }
                } else {
                    i2 = -1;
                }
                if (i2 == -1) {
                    int i7 = yVar.A;
                    if (i7 != -1) {
                        yVar.S4 = i7;
                    }
                } else {
                    yVar.S4 = i2;
                }
                if (qVar != null) {
                    Iterator it5 = qVar.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it5.next();
                            if (aVar2 instanceof in.swiggy.android.discovery.viewmodels.e) {
                                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = ((in.swiggy.android.discovery.viewmodels.e) aVar2).l2;
                                if (((bVar == null || (aVarA = bVar.a()) == null) ? null : aVarA.o()) == UIType.SWIGGY_AI) {
                                }
                            }
                            i4++;
                        } else {
                            i4 = -1;
                        }
                    }
                } else {
                    i4 = -1;
                }
                if (i4 != -1) {
                    yVar.T4 = i4;
                } else {
                    int i8 = yVar.B;
                    if (i8 != -1) {
                        yVar.T4 = i8;
                    }
                }
                break;
        }
    }

    @Override // androidx.databinding.p
    public final void d(androidx.databinding.q qVar) {
    }

    @Override // androidx.databinding.p
    public final void g(int i2, androidx.databinding.q qVar) {
    }

    @Override // androidx.databinding.p
    public final void e(androidx.databinding.q qVar, int i2, int i3) {
    }
}

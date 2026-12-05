package in.swiggy.android.mxn.instamart.pdp;

import android.os.Handler;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.f;
import in.swiggy.android.imPdp.views.g;
import in.swiggy.android.mxn.grid.basevm.d;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.widget.instamart.item.kit.pdp.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f59921a;
    public ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableInt f59922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f59923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f59925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f59926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.interfaces.a f59927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f59928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObservableInt f59929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f59930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.pdp.a f59931l;

    public a(List list) {
        list.getClass();
        this.f59921a = list;
        this.f59925f = new ArrayList();
        this.f59926g = new ArrayList();
    }

    public static /* synthetic */ void i(a aVar, ObservableInt observableInt, ObservableInt observableInt2, int[] iArr, int i2, in.swiggy.android.mvvm.base.a aVar2, ObservableInt observableInt3, int i3) {
        if ((i3 & 64) != 0) {
            observableInt3 = null;
        }
        aVar.h(observableInt, observableInt2, iArr, i2, aVar2, observableInt3, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void a(int i2) {
        in.swiggy.android.mxn.instamart.pdp.data.a aVar;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = i2;
        if (i2 >= 0) {
            ArrayList arrayList = this.f59926g;
            if (i2 < arrayList.size()) {
                aVar = (in.swiggy.android.mxn.instamart.pdp.data.a) arrayList.get(i2);
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        long j2 = 10;
        if (aVar != null) {
            int i3 = aVar.f59936a;
            boolean z = this.f59928i;
            List list = this.f59921a;
            if (z) {
                int i4 = aVar.b;
                ObservableInt observableInt = this.b;
                if (observableInt == null) {
                    Intrinsics.l("scrollToPosition");
                    throw null;
                }
                if (observableInt.b != i4) {
                    observableInt.f(i4 >= 0 ? i4 : 0);
                    ObservableInt observableInt2 = this.f59922c;
                    if (observableInt2 == null) {
                        Intrinsics.l("scrollOffset");
                        throw null;
                    }
                    observableInt2.f(240);
                    j2 = 200;
                }
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i4, list);
                if (aVar2 instanceof d) {
                    in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i3, ((d) aVar2).I);
                    if (aVar3 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                        this.f59927h = (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar3;
                    }
                }
                ref$IntRef.f87427a = i3;
            } else {
                boolean z2 = this.f59930k;
                ObservableInt observableInt3 = this.b;
                if (z2) {
                    if (observableInt3 == null) {
                        Intrinsics.l("scrollToPosition");
                        throw null;
                    }
                    if (observableInt3.b == i3) {
                        observableInt3.b();
                    } else {
                        observableInt3.f(i3);
                    }
                    in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i3, list);
                    if (aVar4 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                        in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar5 = (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar4;
                        this.f59927h = aVar5;
                        int iR = aVar5.R();
                        Integer numValueOf = iR >= 0 ? Integer.valueOf(iR) : null;
                        ref$IntRef.f87427a = numValueOf != null ? numValueOf.intValue() : i2;
                    }
                } else {
                    if (observableInt3 == null) {
                        Intrinsics.l("scrollToPosition");
                        throw null;
                    }
                    int i5 = i2 - 1;
                    observableInt3.f(i5 >= 0 ? i5 : 0);
                    in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, list);
                    if (aVar6 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                        this.f59927h = (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar6;
                    }
                }
            }
        }
        new Handler().postDelayed(new g(23, this, ref$IntRef), j2);
        this.f59924e = i2;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void b() {
        f.n(500L, new in.swiggy.android.accounts.help.a(this.f59929j, 1));
        in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = this.f59931l;
        if (aVar == null) {
            Intrinsics.l("imPdpCallbacksObservable");
            throw null;
        }
        if (equals(aVar.f74444a)) {
            aVar.f74444a = null;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final int[] c() {
        int[] iArr = this.f59923d;
        if (iArr != null) {
            return iArr;
        }
        Intrinsics.l("viewInfo");
        throw null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void d(Integer num, Integer num2) {
        int iIntValue = num.intValue();
        int[] iArr = this.f59923d;
        if (iArr == null) {
            Intrinsics.l("viewInfo");
            throw null;
        }
        iArr[0] = iIntValue;
        int iIntValue2 = num2.intValue();
        int[] iArr2 = this.f59923d;
        if (iArr2 != null) {
            iArr2[1] = iIntValue2;
        } else {
            Intrinsics.l("viewInfo");
            throw null;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final int e() {
        return this.f59924e;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final in.swiggy.android.mvvm.base.a f() {
        in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar = this.f59927h;
        if (aVar != null) {
            return (in.swiggy.android.mvvm.base.a) aVar;
        }
        Intrinsics.l("currentViewMode");
        throw null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final List g() {
        return this.f59925f;
    }

    public final void h(ObservableInt observableInt, ObservableInt observableInt2, int[] iArr, int i2, in.swiggy.android.mvvm.base.a aVar, ObservableInt observableInt3, boolean z) {
        observableInt.getClass();
        observableInt2.getClass();
        aVar.getClass();
        this.f59927h = (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar;
        this.b = observableInt;
        this.f59922c = observableInt2;
        this.f59923d = iArr;
        this.f59929j = observableInt3;
        this.f59930k = z;
        this.f59924e = i2;
        ArrayList arrayList = this.f59925f;
        arrayList.clear();
        List list = this.f59921a;
        list.size();
        int i3 = 0;
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj;
            boolean z2 = aVar2 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a;
            ArrayList arrayList2 = this.f59926g;
            if (z2) {
                arrayList.add(((in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar2).getEntity());
                arrayList2.add(new in.swiggy.android.mxn.instamart.pdp.data.a(i3, 0, i4));
                this.f59928i = false;
                i4++;
            } else if (aVar2 instanceof d) {
                GridEntity gridEntity = ((d) aVar2).f59351a;
                if (gridEntity.getData().getLayout().getHorizontalScrollEnabled()) {
                    continue;
                } else {
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    if (widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                        int i6 = 0;
                        for (Object obj2 : ((in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem).getItems()) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                a0.p();
                                throw null;
                            }
                            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj2;
                            arrayList.add(iMProductWithAnalytics);
                            int i8 = i4 + 1;
                            arrayList2.add(new in.swiggy.android.mxn.instamart.pdp.data.a(i6, i3, i4));
                            this.f59928i = true;
                            in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar3 = this.f59927h;
                            if (aVar3 == null) {
                                Intrinsics.l("currentViewMode");
                                throw null;
                            }
                            if (Intrinsics.e(iMProductWithAnalytics, aVar3.getEntity())) {
                                this.f59924e = i4;
                            }
                            i6 = i7;
                            i4 = i8;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                continue;
            }
            i3 = i5;
        }
        in.swiggy.android.widget.instamart.item.kit.pdp.a aVar4 = this.f59931l;
        if (aVar4 == null) {
            Intrinsics.l("imPdpCallbacksObservable");
            throw null;
        }
        if (Intrinsics.e(this, aVar4.f74444a)) {
            return;
        }
        aVar4.f74444a = this;
    }

    public final void j() {
        this.f59925f.clear();
        this.f59926g.clear();
        this.f59928i = false;
        in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = this.f59931l;
        if (aVar == null) {
            Intrinsics.l("imPdpCallbacksObservable");
            throw null;
        }
        if (equals(aVar.f74444a)) {
            aVar.f74444a = null;
        }
    }
}

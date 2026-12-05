package in.swiggy.android.discovery.usecases;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f43022a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.i f43024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f43025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageviewmodels.f0 f43026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f43027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f43028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f43029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f43030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f43031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f43032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f43033m;
    public final ObservableBoolean n;

    public y1(q qVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.clusterwidget.masthead.i iVar, dagger.a aVar, in.swiggy.android.discovery.pageviewmodels.f0 f0Var) {
        qVar.getClass();
        kVar.getClass();
        cVar.getClass();
        this.f43022a = qVar;
        this.b = kVar;
        this.f43023c = cVar;
        this.f43024d = iVar;
        this.f43025e = aVar;
        this.f43026f = f0Var;
        final int i2 = 0;
        this.f43027g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.x1
            public final /* synthetic */ y1 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x005c  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int offset;
                int i3 = i2;
                y1 y1Var = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = y1Var.f43025e;
                        if (aVar2 != null) {
                            return (in.swiggy.android.clusterwidget.masthead.b) aVar2.get();
                        }
                        return null;
                    default:
                        q qVar2 = y1Var.f43022a;
                        in.swiggy.android.mvvm.services.k kVar2 = y1Var.b;
                        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) y1Var.f43023c).u().z();
                        numZ.getClass();
                        int iIntValue = numZ.intValue();
                        qVar2.getClass();
                        kVar2.getClass();
                        if (p.f42919a[qVar2.k().ordinal()] != 2) {
                            offset = 0;
                        } else if (qVar2.o() == LayoutType.DINEOUT) {
                            offset = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + iIntValue;
                        } else {
                            int i4 = p.b[qVar2.g().ordinal()];
                            if (i4 == 1 || i4 == 2) {
                                offset = DiscoveryFacetFiltersFacetOffset.QUICKS.getOffset();
                            } else {
                                offset = 0;
                            }
                        }
                        return Integer.valueOf(offset);
                }
            }
        });
        final int i3 = 1;
        this.f43028h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.x1
            public final /* synthetic */ y1 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x005c  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int offset;
                int i4 = i3;
                y1 y1Var = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = y1Var.f43025e;
                        if (aVar2 != null) {
                            return (in.swiggy.android.clusterwidget.masthead.b) aVar2.get();
                        }
                        return null;
                    default:
                        q qVar2 = y1Var.f43022a;
                        in.swiggy.android.mvvm.services.k kVar2 = y1Var.b;
                        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) y1Var.f43023c).u().z();
                        numZ.getClass();
                        int iIntValue = numZ.intValue();
                        qVar2.getClass();
                        kVar2.getClass();
                        if (p.f42919a[qVar2.k().ordinal()] != 2) {
                            offset = 0;
                        } else if (qVar2.o() == LayoutType.DINEOUT) {
                            offset = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + iIntValue;
                        } else {
                            int i5 = p.b[qVar2.g().ordinal()];
                            if (i5 == 1 || i5 == 2) {
                                offset = DiscoveryFacetFiltersFacetOffset.QUICKS.getOffset();
                            } else {
                                offset = 0;
                            }
                        }
                        return Integer.valueOf(offset);
                }
            }
        });
        this.f43029i = new ObservableField();
        this.f43030j = new ObservableField();
        this.f43031k = new ObservableInt(8);
        this.f43032l = -1;
        this.f43033m = new ObservableField(8);
        this.n = new ObservableBoolean(false);
    }

    public final boolean a() {
        Integer num = (Integer) this.f43033m.b;
        return num != null && num.intValue() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    public final void b(LinearLayoutManager linearLayoutManager) {
        int iA;
        in.swiggy.android.discovery.viewmodels.e eVar;
        int i2;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        in.swiggy.android.discovery.viewmodels.e eVar3;
        in.swiggy.android.discovery.viewmodels.e eVar4;
        ObservableBoolean observableBoolean;
        View viewC;
        q qVar = this.f43022a;
        boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
        ObservableBoolean observableBoolean2 = this.n;
        if (zO) {
            if (observableBoolean2.b) {
                observableBoolean2.f(false);
                return;
            }
            return;
        }
        boolean zT = in.swiggy.android.dish.dishviewmodels.s.T(qVar);
        ObservableField observableField = this.f43033m;
        if (zT && qVar.v() != WidgetVariant.VARIANT_DISCOVERY_COLLECTION) {
            observableField.f(8);
            return;
        }
        int top = (linearLayoutManager == null || (viewC = linearLayoutManager.C(this.f43032l)) == null) ? -1 : viewC.getTop();
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : -1;
        int iIntValue = ((Number) this.f43028h.getF87262a()).intValue();
        in.swiggy.android.clusterwidget.masthead.i iVar = this.f43024d;
        if (iVar == null || (observableBoolean = iVar.w) == null || !observableBoolean.b) {
            iA = 0;
        } else {
            Lazy lazy = this.f43027g;
            in.swiggy.android.discovery.pageviewmodels.f0 f0Var = this.f43026f;
            if (f0Var == null || !f0Var.c()) {
                in.swiggy.android.clusterwidget.masthead.b bVar = (in.swiggy.android.clusterwidget.masthead.b) lazy.getF87262a();
                if (bVar != null) {
                    iA = bVar.a();
                } else {
                    iA = 0;
                }
            } else {
                in.swiggy.android.clusterwidget.masthead.b bVar2 = (in.swiggy.android.clusterwidget.masthead.b) lazy.getF87262a();
                if (bVar2 != null) {
                    in.swiggy.android.mvvm.services.k kVar = bVar2.b;
                    in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) bVar2.f31233a;
                    int iN = kVar.n(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.C(bVar2.f31236e)) + kVar.n(in.swiggy.android.dls.h.spacing_medium) + com.google.android.play.core.appupdate.b.Q(bVar2.c(), bVar3.f31949a);
                    Integer numZ = bVar3.u().z();
                    numZ.getClass();
                    iA = numZ.intValue() + iN;
                } else {
                    iA = 0;
                }
            }
        }
        int i3 = iIntValue + iA;
        observableBoolean2.f(iB1 > this.f43032l);
        ObservableField observableField2 = this.f43029i;
        if (iB1 == -1 || ((i2 = this.f43032l) <= 0 && iY0 == 0)) {
            Integer num = (Integer) observableField.b;
            if (num != null && num.intValue() == 0 && (eVar = (in.swiggy.android.discovery.viewmodels.e) observableField2.b) != null) {
                eVar.E1(true);
            }
            observableField.f(8);
            return;
        }
        if (i2 <= iB1) {
            if (i2 != -1) {
                Integer num2 = (Integer) observableField.b;
                if (num2 != null && num2.intValue() == 8 && (eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b) != null) {
                    eVar2.E1(true);
                }
                observableField.f(0);
                return;
            }
            return;
        }
        if (top > i3 || top == -1) {
            Integer num3 = (Integer) observableField.b;
            if (num3 != null && num3.intValue() == 0 && (eVar3 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b) != null) {
                eVar3.E1(true);
            }
            observableField.f(8);
            return;
        }
        Integer num4 = (Integer) observableField.b;
        if (num4 != null && num4.intValue() == 8 && (eVar4 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b) != null) {
            eVar4.E1(true);
        }
        observableField.f(0);
    }
}

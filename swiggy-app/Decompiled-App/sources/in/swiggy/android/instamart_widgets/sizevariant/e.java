package in.swiggy.android.instamart_widgets.sizevariant;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.g;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f54921a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.food.feature.offers.bottomsheet.a f54922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f54923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f54924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f54925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f54926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f54927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f54928i;

    public e(g gVar, in.swiggy.android.instamart_widgets_kit.multivariant.c cVar, k kVar, in.swiggy.android.food.feature.offers.bottomsheet.a aVar) {
        gVar.getClass();
        this.f54921a = gVar;
        this.b = kVar;
        this.f54922c = aVar;
        this.f54923d = new ObservableBoolean(false);
        this.f54924e = new ObservableField("");
        this.f54925f = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.f54926g = new ObservableField(Float.valueOf(gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_IN_STOCK ? 1.0f : 0.5f));
        this.f54927h = new ObservableField(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_unselected));
        this.f54928i = new ObservableField(8);
    }

    public final void a() {
        List spinIds = this.f54921a.getSpinIds();
        int iS = in.swiggy.android.commonapp.navigator.a.s(this.b, spinIds != null ? CollectionsKt.I0(spinIds) : null);
        this.f54924e.f(iS < 1 ? "" : String.valueOf(iS));
    }

    public final void b() {
        boolean z = this.f54923d.b;
        ObservableField observableField = this.f54926g;
        ObservableField observableField2 = this.f54925f;
        ObservableField observableField3 = this.f54927h;
        if (z) {
            observableField3.f(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_selected));
            observableField2.f(TextColor.COLOR_PRIMARY);
            observableField.f(Float.valueOf(1.0f));
        } else {
            g gVar = this.f54921a;
            observableField3.f(Integer.valueOf(d.f54920a[gVar.getInventoryStatus().ordinal()] == 1 ? in.swiggy.android.instamart_widgets.d.multivariant_oos_dash_background : in.swiggy.android.instamart_widgets.d.multivariant_unselected));
            this.f54928i.f(Integer.valueOf(gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_NOT_IN_ASSORTMENT ? 0 : 8));
            observableField2.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField.f(Float.valueOf(gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_IN_STOCK ? 0.5f : 1.0f));
        }
        a();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        b();
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        a();
    }
}

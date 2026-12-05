package in.swiggy.android.instamart_widgets.colorvariant;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.g;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f54496a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.food.feature.offers.bottomsheet.a f54498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f54499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f54500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f54501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f54502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f54503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f54504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f54505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f54506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f54507m;

    public e(g gVar, k kVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.food.feature.offers.bottomsheet.a aVar) {
        gVar.getClass();
        kVar2.getClass();
        this.f54496a = gVar;
        this.b = kVar;
        this.f54497c = kVar2;
        this.f54498d = aVar;
        final int i2 = 0;
        this.f54499e = new ObservableBoolean(false);
        this.f54500f = new ObservableField("");
        this.f54501g = new ObservableInt();
        this.f54502h = new ObservableInt();
        this.f54503i = new ObservableInt();
        this.f54504j = gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_IN_STOCK ? 1.0f : 0.5f;
        this.f54505k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_59E0D3DA);
                        break;
                    case 1:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_0050FF);
                        break;
                    default:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_E6E6E7);
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
        final int i3 = 1;
        this.f54506l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_59E0D3DA);
                        break;
                    case 1:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_0050FF);
                        break;
                    default:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_E6E6E7);
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
        final int i4 = 2;
        this.f54507m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_59E0D3DA);
                        break;
                    case 1:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_0050FF);
                        break;
                    default:
                        iA = eVar.f54497c.a(in.swiggy.android.instamart_widgets.b.color_E6E6E7);
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
    }

    public final void a() {
        List spinIds = this.f54496a.getSpinIds();
        int iS = in.swiggy.android.commonapp.navigator.a.s(this.b, spinIds != null ? CollectionsKt.I0(spinIds) : null);
        this.f54500f.f(iS < 1 ? "" : String.valueOf(iS));
    }

    public final void b() {
        String hexColor = this.f54496a.getHexColor();
        ObservableInt observableInt = this.f54503i;
        Lazy lazy = this.f54505k;
        if (hexColor != null) {
            int iIntValue = ((Number) lazy.getF87262a()).intValue();
            try {
                iIntValue = Color.parseColor(hexColor);
            } catch (Exception unused) {
            }
            observableInt.f(iIntValue);
        } else {
            observableInt.f(((Number) lazy.getF87262a()).intValue());
        }
        boolean z = this.f54499e.b;
        in.swiggy.android.mvvm.services.k kVar = this.f54497c;
        ObservableInt observableInt2 = this.f54502h;
        ObservableInt observableInt3 = this.f54501g;
        if (z) {
            observableInt3.f(((Number) this.f54506l.getF87262a()).intValue());
            observableInt2.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
        } else {
            observableInt3.f(((Number) this.f54507m.getF87262a()).intValue());
            observableInt2.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        b();
        a();
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        a();
    }
}

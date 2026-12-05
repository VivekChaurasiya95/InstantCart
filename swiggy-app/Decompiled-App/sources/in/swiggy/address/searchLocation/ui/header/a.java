package in.swiggy.address.searchLocation.ui.header;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.q;
import in.swiggy.address.v5.ui.map.c;
import in.swiggy.android.dls.compose.superbutton.f;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.notificationkit.processors.b;
import in.swiggy.android.widget.cart.crouton.compose.kit.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28776a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28780f;

    public /* synthetic */ a(in.swiggy.android.dls.filterchip.a aVar, boolean z, FilterUiSize filterUiSize, boolean z2, int i2) {
        this.f28776a = 2;
        this.f28779e = aVar;
        this.b = z;
        this.f28780f = filterUiSize;
        this.f28777c = z2;
        this.f28778d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28776a;
        int i3 = this.f28778d;
        Object obj3 = this.f28780f;
        Object obj4 = this.f28779e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                b.c((q) obj4, this.b, this.f28777c, (String) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT = j.t(i3 | 1);
                boolean z = this.b;
                c.a(z, (f) obj4, this.f28777c, (Function0) obj3, (m) obj, iT);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT2 = j.t(i3 | 1);
                boolean z2 = this.b;
                in.swiggy.android.widget.instamart.grid.di.a.a((in.swiggy.android.dls.filterchip.a) obj4, z2, (FilterUiSize) obj3, this.f28777c, (m) obj, iT2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT3 = j.t(i3 | 1);
                boolean z3 = this.b;
                boolean z4 = this.f28777c;
                d0.i(z3, z4, (y2) obj3, (q) obj4, (m) obj, iT3);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT4 = j.t(i3 | 1);
                boolean z5 = this.b;
                boolean z6 = this.f28777c;
                in.swiggy.android.widget.cart.crouton.compose.j.a((i) obj3, z5, z6, (q) obj4, (m) obj, iT4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT5 = j.t(i3 | 1);
                boolean z7 = this.b;
                boolean z8 = this.f28777c;
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.b((List) obj4, z7, z8, (ThemeType) obj3, (m) obj, iT5);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(i iVar, boolean z, boolean z2, q qVar, int i2) {
        this.f28776a = 4;
        this.f28780f = iVar;
        this.b = z;
        this.f28777c = z2;
        this.f28779e = qVar;
        this.f28778d = i2;
    }

    public /* synthetic */ a(Object obj, boolean z, boolean z2, Object obj2, int i2, int i3) {
        this.f28776a = i3;
        this.f28779e = obj;
        this.b = z;
        this.f28777c = z2;
        this.f28780f = obj2;
        this.f28778d = i2;
    }

    public /* synthetic */ a(boolean z, f fVar, boolean z2, Function0 function0, int i2) {
        this.f28776a = 1;
        this.b = z;
        this.f28779e = fVar;
        this.f28777c = z2;
        this.f28780f = function0;
        this.f28778d = i2;
    }

    public /* synthetic */ a(boolean z, boolean z2, y2 y2Var, q qVar, int i2) {
        this.f28776a = 3;
        this.b = z;
        this.f28777c = z2;
        this.f28780f = y2Var;
        this.f28779e = qVar;
        this.f28778d = i2;
    }
}

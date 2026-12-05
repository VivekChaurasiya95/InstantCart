package in.swiggy.android.widget.menu.filter.badge.compose;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements in.swiggy.android.dls.compose.filterchip.dropdown.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f75295a;
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f75296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f75297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f75298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f75299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f75300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f75301h;

    public n(boolean z, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, androidx.compose.foundation.interaction.l lVar2, Function0 function0, String str, float f2, long j2, Function1 function1) {
        this.f75295a = z;
        this.b = lVar;
        this.f75296c = lVar2;
        this.f75297d = function0;
        this.f75298e = str;
        this.f75299f = f2;
        this.f75300g = j2;
        this.f75301h = function1;
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public final void b() {
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public final void d(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        Integer num;
        in.swiggy.android.dls.compose.filterchip.dropdown.e eVar = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e ? (in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar : null;
        if (eVar == null || (num = eVar.b.b) == null) {
            return;
        }
        String str = num.intValue() == 1 ? MenuItem.EGG : MenuItem.VEG;
        if (this.b.f75269a.equalsIgnoreCase(str)) {
            return;
        }
        this.f75301h.invoke(str);
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public final in.swiggy.android.widget.instamart.item.kit.marker.c f(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        return cVar;
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public final in.swiggy.android.dls.compose.filterchip.dropdown.c g(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        return p.l(this.f75295a, this.b, this.f75296c, this.f75297d, this.f75298e, this.f75299f, this.f75300g);
    }
}

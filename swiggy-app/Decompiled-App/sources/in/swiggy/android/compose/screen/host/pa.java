package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pa implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35366a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f35367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35369e;

    public /* synthetic */ pa(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, int i2, boolean z, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        this.f35368d = hVar;
        this.b = i2;
        this.f35367c = z;
        this.f35369e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.foundation.lazy.grid.q qVar;
        int i2 = this.f35366a;
        Object obj = null;
        boolean z = true;
        boolean z2 = this.f35367c;
        Object obj2 = this.f35369e;
        int i3 = this.b;
        Object obj3 = this.f35368d;
        switch (i2) {
            case 0:
                androidx.compose.foundation.lazy.grid.y yVar = ((in.swiggy.android.widget.list.paging.j) obj3).b;
                Integer num = (Integer) obj2;
                if (!z2 || i3 < 0) {
                    z = false;
                } else {
                    androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                    if (num != null && i3 >= num.intValue()) {
                        i3++;
                    }
                    for (Object obj4 : pVarH.f3849m) {
                        if (((androidx.compose.foundation.lazy.grid.q) obj4).f3850a == i3) {
                            obj = obj4;
                            qVar = (androidx.compose.foundation.lazy.grid.q) obj;
                            if (qVar != null ? yVar.f3882d.a() <= i3 : ((int) (qVar.t & 4294967295L)) + pVarH.n > 0) {
                                z = false;
                            }
                        }
                    }
                    qVar = (androidx.compose.foundation.lazy.grid.q) obj;
                    if (qVar != null) {
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj2;
                in.swiggy.android.dls.compose.filterchip.dropdown.d dVar = (in.swiggy.android.dls.compose.filterchip.dropdown.d) ((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj3).f44228a;
                ArrayList arrayList = new ArrayList(dVar.f44224c);
                in.swiggy.android.dls.compose.filterchip.dropdown.b bVar = (in.swiggy.android.dls.compose.filterchip.dropdown.b) arrayList.get(i3);
                boolean z3 = true ^ z2;
                String str = bVar.f44220a;
                boolean z4 = bVar.b;
                str.getClass();
                arrayList.set(i3, new in.swiggy.android.dls.compose.filterchip.dropdown.b(str, z4, z3));
                in.swiggy.android.dls.compose.filterchip.dropdown.d dVarK = in.swiggy.android.dls.compose.filterchip.dropdown.d.K(dVar, null, arrayList, 5);
                in.swiggy.android.dls.compose.filterchip.dropdown.h hVar = (in.swiggy.android.dls.compose.filterchip.dropdown.h) aVar.f73254a;
                in.swiggy.android.widget.instamart.item.kit.marker.c cVarF = hVar.f44229c.f(dVarK);
                if (cVarF != null) {
                    ((androidx.compose.runtime.h1) aVar.b).setValue(in.swiggy.android.dls.compose.filterchip.dropdown.h.a(hVar, cVarF, null, 6));
                }
                return Unit.f87273a;
            default:
                return Http2Connection.pushHeadersLater$lambda$0((Http2Connection) obj3, i3, (List) obj2, z2);
        }
    }

    public /* synthetic */ pa(Http2Connection http2Connection, int i2, List list, boolean z) {
        this.f35368d = http2Connection;
        this.b = i2;
        this.f35369e = list;
        this.f35367c = z;
    }

    public /* synthetic */ pa(boolean z, int i2, in.swiggy.android.widget.list.paging.j jVar, Integer num) {
        this.f35367c = z;
        this.b = i2;
        this.f35368d = jVar;
        this.f35369e = num;
    }
}

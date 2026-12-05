package in.swiggy.android.widget.discovery.facets.compose;

import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70538a;
    public final /* synthetic */ y b;

    public /* synthetic */ a(y yVar, int i2) {
        this.f70538a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70538a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                in.swiggy.android.widget.discovery.facets.compose.kit.i iVar = (in.swiggy.android.widget.discovery.facets.compose.kit.i) obj2;
                discoveryFacetsRowType.getClass();
                iVar.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.discovery.facets.compose.kit.h(discoveryFacetsRowType, iVar.f70680a, iVar.b, iVar.f70681c));
                break;
            case 1:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.d(str, zBooleanValue, null));
                break;
            case 2:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.d(str2, true, str3));
                break;
            case 3:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.f(str4, str5));
                break;
            case 4:
                String str6 = (String) obj;
                str6.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.menu.reorder.compose.h(str6, (in.swiggy.android.widget.compose.kit.c) obj2));
                break;
            default:
                in.swiggy.android.widget.presearchquery.compose.n nVar = (in.swiggy.android.widget.presearchquery.compose.n) obj;
                ((Integer) obj2).getClass();
                nVar.getClass();
                yVar.f69998a.invoke(new in.swiggy.android.widget.presearchquery.compose.r(nVar.f76223a));
                break;
        }
        return Unit.f87273a;
    }
}

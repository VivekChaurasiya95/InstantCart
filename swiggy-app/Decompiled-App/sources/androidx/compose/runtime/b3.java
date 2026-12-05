package androidx.compose.runtime;

import android.os.Bundle;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b3 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6288a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b3(int i2, Function1 function1) {
        this.f6288a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6288a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            case 1:
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                String string = bundle.getString("veg_selection_deeplink");
                if (string != null) {
                    function1.invoke(string);
                }
                break;
            case 2:
                in.swiggy.android.widget.discovery.facets.compose.kit.i iVar = (in.swiggy.android.widget.discovery.facets.compose.kit.i) obj2;
                ((DiscoveryFacetsRowType) obj).getClass();
                iVar.getClass();
                function1.invoke(iVar);
                break;
            default:
                Bundle bundle2 = (Bundle) obj2;
                ((String) obj).getClass();
                bundle2.getClass();
                String string2 = bundle2.getString("veg_selection_deeplink");
                if (string2 != null) {
                    function1.invoke(string2);
                }
                break;
        }
        return Unit.f87273a;
    }
}

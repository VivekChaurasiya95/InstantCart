package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import androidx.camera.camera2.internal.f2;
import in.swiggy.android.instamart_base.product.OfferCallout;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72499a;
    public final /* synthetic */ i b;

    public /* synthetic */ b(i iVar, int i2) {
        this.f72499a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72499a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                f2 f2Var = iVar.u;
                if (f2Var == null) {
                    c0 c0Var = iVar.f72524c;
                    a aVar = new a(iVar, 2);
                    a aVar2 = new a(iVar, 3);
                    f2Var = new f2();
                    f2Var.f1067a = c0Var;
                    f2Var.b = aVar;
                    f2Var.f1068c = aVar2;
                    f2Var.f1069d = new LinkedHashMap();
                    f2Var.f1070e = new LinkedHashSet();
                    in.swiggy.android.analytics.interfaces.a aVar3 = c0Var.f72504d;
                    aVar3.getClass();
                    f2Var.f1071f = new in.swiggy.android.widget.instamart.item.kit.analytics.b(aVar3);
                    iVar.u = f2Var;
                }
                c0 c0Var2 = (c0) f2Var.f1067a;
                ((LinkedHashSet) f2Var.f1070e).add(str);
                LinkedHashMap linkedHashMap = (LinkedHashMap) f2Var.f1069d;
                Object obj3 = linkedHashMap.get(str);
                if (obj3 == null) {
                    y yVar = new y(str2, c0Var2.f72513m, c0Var2.f72511k, new OpenItemV4ListingVideoProvider$session$1$1(0, c0Var2.f72510j, t.class, "canStartAutomaticPlayback", "canStartAutomaticPlayback()Z", 0), new u(f2Var, 0), new u(f2Var, 1), new in.swiggy.android.widget.grid.dish.first.compose.e0(9, f2Var, str2));
                    linkedHashMap.put(str, yVar);
                    obj3 = yVar;
                }
                return (y) obj3;
            default:
                OfferCallout offerCallout = (OfferCallout) obj;
                String str3 = (String) obj2;
                offerCallout.getClass();
                str3.getClass();
                iVar.z(offerCallout, str3);
                return Unit.f87273a;
        }
    }
}

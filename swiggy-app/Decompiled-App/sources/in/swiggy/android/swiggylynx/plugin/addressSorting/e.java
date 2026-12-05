package in.swiggy.android.swiggylynx.plugin.addressSorting;

import android.content.Intent;
import com.facebook.appevents.j;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.koordinates.compass.core.dataModels.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final d Companion = d.f64945a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        ?? arrayList;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, d.b)) {
            f fVar = cVar.f26938c;
            String str = cVar.b;
            a aVar = (a) this;
            fVar.getClass();
            str.getClass();
            String value = aVar.b.getValue("unified_customer_address_sorting_logic");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (j.O(value, false)) {
                c cVar3 = aVar.f64941c;
                in.swiggy.android.analytics.interfaces.a aVar2 = cVar3.f64944d;
                aVar2.getClass();
                aVar2.a(aVar2.f(9999, "address_sorting", "address_sorting_xp", "enabled", "native_bridge"));
                g gVar = cVar3.f64942a;
                q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) cVar3.f64943c).f85010f;
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a;
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) cVar3.b).p();
                listP.getClass();
                ArrayList<String> arrayListP = gVar.p(eVar, s.n(listP));
                arrayList = new ArrayList();
                for (String str2 : arrayListP) {
                    if (!(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b instanceof l)) {
                        arrayList.add(new SortedAddress(str2));
                    } else if (Intrinsics.e(((l) ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b).f84868a, str2)) {
                        arrayList.add(0, new SortedAddress(str2));
                    } else {
                        arrayList.add(new SortedAddress(str2));
                    }
                }
            } else {
                arrayList = EmptyList.f87280a;
            }
            swiggyLynxWebView.b(str, 0, null, new AddressSortingPluginResponsePayload(value, arrayList), AddressSortingPluginResponsePayload.INSTANCE.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}

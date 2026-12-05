package in.swiggy.android.feature.collection;

import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionTabViewModel$populateData$1$tabVM$1 extends FunctionReferenceImpl implements Function2<Tab, in.swiggy.android.searchcommons.tabs.k, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Tab tab = (Tab) obj;
        in.swiggy.android.searchcommons.tabs.k kVar = (in.swiggy.android.searchcommons.tabs.k) obj2;
        tab.getClass();
        kVar.getClass();
        n0 n0Var = (n0) this.receiver;
        Tab tab2 = n0Var.q;
        in.swiggy.android.searchcommons.tabs.k kVar2 = n0Var.o;
        if (!Intrinsics.e(tab2 != null ? tab2.getId() : null, tab.getId())) {
            n0Var.p = tab2;
            n0Var.Z3(tab, kVar);
            kVar.b(true);
            if (kVar2 != null) {
                kVar2.b(false);
            }
            n0Var.f48086k.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.discovery.pager.a(com.facebook.appevents.j.S(0, tab.getId()))));
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.feature.search;

import in.swiggy.android.dagger.z2;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchLandingViewModel$6 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SearchQueryHintLayout searchQueryHintLayout;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e0 e0Var = (e0) this.receiver;
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a;
        lVar.R(zBooleanValue);
        boolean z = e0Var.i2;
        if (zBooleanValue || e0Var.f50242j) {
            z2 z2Var = lVar.f51575f;
            if (z2Var != null && (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) != null) {
                searchQueryHintLayout.o();
            }
        } else {
            in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVar = e0Var.l3;
            if (bVar != null) {
                dagger.a aVar = e0Var.g1;
                if (aVar == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                ((in.swiggy.android.differentialapps.c) ((in.swiggy.android.differentialapps.b) aVar.get())).getClass();
                List<in.swiggy.android.tejas.feature.listing.searchbarhint.model.a> listA = bVar.a();
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listA, 10));
                for (in.swiggy.android.tejas.feature.listing.searchbarhint.model.a aVar2 : listA) {
                    arrayList.add(z ? defpackage.w.D("'", aVar2.a(), "'") : e0Var.H().d(in.swiggy.android.w.try_string, aVar2.a()));
                }
                lVar.N(z ? e0Var.H().getString(in.swiggy.android.commonapp.m.search_for_string) : null, arrayList);
            }
        }
        return Unit.f87273a;
    }
}

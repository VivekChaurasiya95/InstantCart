package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.g0;
import com.facebook.appevents.iap.t;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.result.k0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchCategoriesBridge$viewModel$1 extends FunctionReferenceImpl implements Function1<List<? extends in.swiggy.android.tejas.feature.listing.navigation.model.b>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        list.getClass();
        f fVar = (f) this.receiver;
        in.swiggy.android.mvvm.services.k kVar = fVar.b;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = fVar.f31622g;
        if (eVar != null) {
            k0 k0Var = (k0) eVar.f29598c;
            in.swiggy.android.commonapp.search.compose.result.r rVar = (in.swiggy.android.commonapp.search.compose.result.r) eVar.b;
            if (!fVar.f31621f && ((Boolean) rVar.invoke()).booleanValue()) {
                Object objInvoke = k0Var.invoke();
                c1 c1Var = c1.f36085a;
                if (Intrinsics.e(objInvoke, c1Var) && list.size() > 1 && !((Boolean) ((in.swiggy.android.compose.search.navigation.a) eVar.f29599d).invoke()).booleanValue()) {
                    fVar.a(true);
                    in.swiggy.android.searchresults.categories.a aVar = new in.swiggy.android.searchresults.categories.a(list, fVar.f31625j, new in.swiggy.android.accounts.components.ui.header.c(fVar, 18), new g0(fVar, 29));
                    in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f31617a;
                    aVar2.getClass();
                    aVar.f63963e = aVar2;
                    kVar.getClass();
                    e eVar2 = fVar.f31626k;
                    eVar2.getClass();
                    aVar.f63965g = eVar2;
                    in.swiggy.android.feature.search.modular.provider.a aVar3 = fVar.f31620e;
                    aVar3.getClass();
                    aVar.f63966h = aVar3;
                    aVar.f63964f = new b(fVar, 0);
                    aVar.init();
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ArrayList<in.swiggy.android.searchresults.categories.d> arrayList = new ArrayList();
                    for (Object obj2 : aVar.f63968j) {
                        if (obj2 instanceof in.swiggy.android.searchresults.categories.d) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    for (in.swiggy.android.searchresults.categories.d dVar : arrayList) {
                        String str = (String) dVar.f63994m.b;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = (String) dVar.n.b;
                        String str3 = str2 == null ? "" : str2;
                        boolean z = dVar.o.b;
                        boolean zBooleanValue = ((Boolean) dVar.f63991j.getF87262a()).booleanValue();
                        boolean z2 = dVar.f63984c;
                        String str4 = (String) dVar.p.b;
                        String str5 = str4 == null ? "" : str4;
                        in.swiggy.android.dls.imageloading.a aVar4 = fVar.f31628m;
                        k0 k0Var2 = k0Var;
                        Drawable drawable = dVar.q;
                        if (drawable == null) {
                            Intrinsics.l("placeHolderImageRes");
                            throw null;
                        }
                        arrayList2.add(new in.swiggy.android.compose.search.result.overlays.p(str, str3, z, zBooleanValue, z2, str5, aVar4, new androidx.compose.ui.graphics.i(t.S(drawable, 0, 0, 7)), new in.swiggy.android.accounts.components.ui.header.m(10, fVar, ref$ObjectRef, dVar)));
                        k0Var = k0Var2;
                        rVar = rVar;
                    }
                    k0 k0Var3 = k0Var;
                    in.swiggy.android.commonapp.search.compose.result.r rVar2 = rVar;
                    ref$ObjectRef.f87429a = new in.swiggy.android.compose.search.result.overlays.m(kVar.getString(in.swiggy.android.searchresults.m.showing_results_in), kVar.getString(in.swiggy.android.searchresults.m.search_selector_close_content_desc), arrayList2, kVar.a(in.swiggy.android.commonapp.e.search_facet_unselected_border), ((ColorStateList) ((in.swiggy.android.searchresults.categories.d) CollectionsKt.U(arrayList)).f63992k.getF87262a()).getColorForState(new int[]{-16842912}, ((ColorStateList) ((in.swiggy.android.searchresults.categories.d) CollectionsKt.U(arrayList)).f63992k.getF87262a()).getDefaultColor()), new in.swiggy.android.commonapp.search.compose.result.r(1, fVar, ref$ObjectRef), new in.swiggy.android.accounts.components.ui.header.m(11, fVar, ref$ObjectRef, aVar));
                    if (!fVar.f31621f && fVar.f31622g == eVar && ((Boolean) rVar2.invoke()).booleanValue() && Intrinsics.e(k0Var3.invoke(), c1Var)) {
                        q0 q0Var = fVar.f31623h;
                        in.swiggy.android.compose.search.result.overlays.n nVar = (in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue();
                        Object obj3 = ref$ObjectRef.f87429a;
                        if (obj3 == null) {
                            Intrinsics.l("popup");
                            throw null;
                        }
                        q0Var.l(null, in.swiggy.android.compose.search.result.overlays.n.a(nVar, null, (in.swiggy.android.compose.search.result.overlays.m) obj3, true, 1));
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}

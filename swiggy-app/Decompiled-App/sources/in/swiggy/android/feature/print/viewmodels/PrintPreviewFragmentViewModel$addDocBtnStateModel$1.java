package in.swiggy.android.feature.print.viewmodels;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.print.PrintDocumentActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PrintPreviewFragmentViewModel$addDocBtnStateModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        z zVar = (z) this.receiver;
        Set setKeySet = zVar.f49859f.f49719f.keySet();
        setKeySet.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("screenName", "store-menu-print-customize-instamart");
        dagger.a aVar = zVar.f49866m;
        if (aVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        bundle.putString("storeId", ((in.swiggy.android.instamart.repository.k) aVar.get()).d());
        dagger.a aVar2 = zVar.o;
        if (aVar2 == null) {
            Intrinsics.l("printActionImpl");
            throw null;
        }
        in.swiggy.android.feature.print.b bVar = (in.swiggy.android.feature.print.b) aVar2.get();
        FragmentActivity activity = bVar.f49711a.getActivity();
        if (activity != null) {
            int i2 = PrintDocumentActivity.E;
            in.swiggy.android.widget.rxcards.viewmodels.rig.h.A(activity, bundle);
        }
        in.swiggy.android.feature.print.b.d(bVar, EventType.CLICK, "store-menu-print-customize-instamart", "click-add-documents", p0.g(new Pair("existingDocs", String.valueOf(setKeySet.size())), new Pair("existingDocIds", setKeySet.toString())), 8);
        return Unit.f87273a;
    }
}

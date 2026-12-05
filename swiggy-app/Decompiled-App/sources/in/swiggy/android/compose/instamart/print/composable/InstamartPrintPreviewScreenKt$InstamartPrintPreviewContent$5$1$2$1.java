package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.analytics.utils.EventType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.j0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        Set setKeySet = kVar.f33694d.f49719f.keySet();
        setKeySet.getClass();
        in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar, EventType.CLICK, "click-add-documents", p0.g(new Pair("existingDocs", String.valueOf(setKeySet.size())), new Pair("existingDocIds", setKeySet.toString())), 8);
        j0 j0Var = kVar.E;
        Unit unit = Unit.f87273a;
        j0Var.a(unit);
        return unit;
    }
}

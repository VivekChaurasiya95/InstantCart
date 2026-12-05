package in.swiggy.android.print;

import in.swiggy.android.analytics.utils.EventType;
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
final /* synthetic */ class DocumentUploadStatusBottomSheetViewModel$_continueButtonStateModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = (e) this.receiver;
        if (!eVar.R3().isEmpty()) {
            eVar.f62327m.setValue(new in.swiggy.android.commons.utils.l(Unit.f87273a));
        }
        in.swiggy.android.feature.print.b bVar = eVar.f62319e;
        if (bVar == null) {
            Intrinsics.l("fileUploadActionsImpl");
            throw null;
        }
        EventType eventType = EventType.CLICK;
        String str = eVar.f62320f;
        if (str != null) {
            in.swiggy.android.feature.print.b.d(bVar, eventType, str, "click-continue-print", p0.g(new Pair("total_no_of_docs", String.valueOf(eVar.r)), new Pair("successful_docs_uploaded", String.valueOf(eVar.p)), new Pair("failed_docs_upload", String.valueOf(eVar.q)), new Pair("upload_result", q.a(eVar.v))), 8);
            return Unit.f87273a;
        }
        Intrinsics.l("screenName");
        throw null;
    }
}

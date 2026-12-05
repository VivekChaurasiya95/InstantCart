package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.compose.screen.host.DocUploadStatusRouteItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        q0 q0Var = kVar.C;
        List list = (List) q0Var.getValue();
        if (list != null) {
            q0Var.k(null);
            for (String str : a0.j("cross", "outside")) {
                EventType eventType = EventType.CLICK;
                Pair pair = new Pair("action", str);
                List list2 = list;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String str2 = ((DocUploadStatusRouteItem) it.next()).f33918e;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                Pair pair2 = new Pair("doc_type", in.swiggy.android.print.q.d(arrayList));
                Pair pair3 = new Pair("total_no_of_docs", String.valueOf(list.size()));
                int i2 = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((DocUploadStatusRouteItem) it2.next()).b && (i2 = i2 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar, eventType, "click-cta", p0.g(pair, pair2, pair3, new Pair("no_of_docs_processed", String.valueOf(i2))), 8);
            }
        }
        return Unit.f87273a;
    }
}

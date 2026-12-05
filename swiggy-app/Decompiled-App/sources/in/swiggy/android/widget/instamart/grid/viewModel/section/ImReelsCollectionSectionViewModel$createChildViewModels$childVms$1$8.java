package in.swiggy.android.widget.instamart.grid.viewModel.section;

import android.content.Context;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$8 extends FunctionReferenceImpl implements Function2<Integer, Context, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Context context = (Context) obj2;
        context.getClass();
        g gVar = (g) this.receiver;
        List list = gVar.f73667a;
        if (gVar.a().f61922c) {
            try {
                kotlin.k kVar = Result.b;
                if (!list.isEmpty() && iIntValue >= 0 && iIntValue < list.size() && gVar.o > 0 && gVar.p > 0) {
                    int i2 = iIntValue + 2;
                    int size = list.size() - 1;
                    int i3 = i2 > size ? size : i2;
                    if (iIntValue <= i3) {
                        ArrayList arrayList = new ArrayList((i3 - iIntValue) + 1);
                        if (iIntValue <= i3) {
                            while (true) {
                                String strB = ((in.swiggy.android.tejas.im.analytics.a) list.get(iIntValue)).d().b();
                                String string = strB != null ? StringsKt.u0(strB).toString() : null;
                                if (string == null) {
                                    string = "";
                                }
                                if (string.length() != 0) {
                                    arrayList.add(in.swiggy.android.commons.utils.imageutil.g.s(string, context, gVar.p, gVar.o, false, BusinessLine.Instamart, false, 80));
                                }
                                if (iIntValue == i3) {
                                    break;
                                }
                                iIntValue++;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            in.swiggy.android.widget.instamart.item.component.reels.e eVar = gVar.t;
                            Context applicationContext = context.getApplicationContext();
                            applicationContext.getClass();
                            eVar.b(applicationContext, arrayList);
                        }
                        kotlin.k kVar2 = Result.b;
                    }
                }
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                new Result.Failure(th);
            }
        }
        return Unit.f87273a;
    }
}

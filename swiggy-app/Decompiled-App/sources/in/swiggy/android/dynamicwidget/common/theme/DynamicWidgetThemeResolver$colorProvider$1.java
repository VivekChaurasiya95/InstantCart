package in.swiggy.android.dynamicwidget.common.theme;

import in.swiggy.android.mvvm.services.k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicWidgetThemeResolver$colorProvider$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, String> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k) this.receiver).l(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}

package in.swiggy.android.widget.reminder.nudge.v2.compose;

import in.swiggy.android.mvvm.services.k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ReminderNudgeV2ComposeViewModel$asDataModel$backgroundColor$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(((k) this.receiver).t(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}

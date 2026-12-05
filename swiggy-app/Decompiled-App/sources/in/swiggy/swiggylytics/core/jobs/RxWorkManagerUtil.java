package in.swiggy.swiggylytics.core.jobs;

import android.content.Context;
import androidx.work.impl.q;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.c;
import in.swiggy.dls.do_component_kit.offerwidget.v1.b;
import io.reactivex.j;
import java.util.UUID;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/RxWorkManagerUtil;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RxWorkManagerUtil {
    public static final j a(Context context, UUID uuid) {
        uuid.getClass();
        try {
            q qVarE = q.e(context);
            qVarE.getClass();
            j jVarCreate = j.create(new c(qVarE.f(uuid), 20));
            jVarCreate.getClass();
            j jVarTake = jVarCreate.filter(new c(new b(14), 19)).take(1L);
            jVarTake.getClass();
            return jVarTake;
        } catch (Exception unused) {
            j jVarEmpty = j.empty();
            jVarEmpty.getClass();
            return jVarEmpty;
        }
    }
}

package in.swiggy.android.utils.crosspollination;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.tejas.feature.crosspollination.usecase.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final long a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        long jU = j.U(1L, sharedPreferences.getString("engagement_api_retry_count", "1"));
        if (jU > 0) {
            return jU;
        }
        return 1L;
    }

    public static final void b(d0 d0Var, String str, c cVar, b bVar, EngagementStatus engagementStatus, long j2, Function0 function0) {
        d0Var.getClass();
        str.getClass();
        cVar.getClass();
        engagementStatus.getClass();
        n.w(d0Var, null, null, new EngagementUtilsKt$updateEngagement$1(cVar, str, bVar, engagementStatus, j2, function0, null), 3);
    }
}

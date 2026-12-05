package in.swiggy.android.dodigitalmenu.lda;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.commons.utils.w;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f45917a = new c();

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Throwable thA = Result.a(((Result) obj).f87264a);
        if (thA != null) {
            d.Companion.getClass();
            w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, thA);
        }
        return Unit.f87273a;
    }
}

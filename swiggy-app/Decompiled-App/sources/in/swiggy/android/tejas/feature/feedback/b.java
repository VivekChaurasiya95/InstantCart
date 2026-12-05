package in.swiggy.android.tejas.feature.feedback;

import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.tejas.c;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final c dashAPI;

    public b(c cVar) {
        this.dashAPI = cVar;
    }

    public final io.reactivex.internal.operators.single.b a(FeedbackRequestBody feedbackRequestBody) {
        feedbackRequestBody.getClass();
        d<Response<in.swiggy.android.tejas.commons.api.models.a>> dVarB = this.dashAPI.b(feedbackRequestBody);
        int i2 = 2;
        l lVar = new l(new in.swiggy.android.tejas.feature.dishfirst.b(i2), 20);
        dVarB.getClass();
        return new io.reactivex.internal.operators.single.b(new k0(new c0(new c0(dVarB, lVar, i2), new l(new in.swiggy.android.tejas.feature.dishfirst.b(3), 21), i2)), new l(new in.swiggy.android.tejas.feature.dishfirst.b(4), 22), i2);
    }
}

package in.swiggy.android.tejas.feature.feedback;

import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.tejas.c;
import io.reactivex.t;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final c dashAPI;

    public a(c cVar) {
        this.dashAPI = cVar;
    }

    public final io.reactivex.internal.operators.single.b a(HashMap map) {
        t<Response<in.swiggy.android.tejas.commons.api.models.a>> tVarE = this.dashAPI.e(map);
        l lVar = new l(new in.swiggy.android.tejas.feature.dishfirst.b(1), 19);
        tVarE.getClass();
        return new io.reactivex.internal.operators.single.b(tVarE, lVar, 2);
    }
}

package in.swiggy.android.tejas.feature.locationbased;

import in.swiggy.android.searchpagecommons.l;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final ILocationBasedFeatureAPI api;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public f(ILocationBasedFeatureAPI iLocationBasedFeatureAPI, g gVar) {
        this.api = iLocationBasedFeatureAPI;
        this.transformer = gVar;
    }

    public static Map a(f fVar, h hVar) {
        hVar.getClass();
        return (Map) fVar.transformer.transform(hVar);
    }

    public final io.reactivex.internal.operators.single.b b(double d2, double d3, List list) {
        list.getClass();
        io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a<h>>> locationBasedFeatures = this.api.getLocationBasedFeatures(d2, d3, list);
        l lVar = new l(new in.swiggy.android.tejas.feature.dishfirst.b(12), 23);
        locationBasedFeatures.getClass();
        return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(new k0(new c0(locationBasedFeatures, lVar, 2)), new l(new in.swiggy.android.tejas.feature.dishfirst.b(13), 24), 2), new l(new in.swiggy.android.tejas.feature.dishfirst.b(14), 25), 2), new l(new in.swiggy.android.swiggylynx.webchromeclient.a(this, 1), 26), 2);
    }
}

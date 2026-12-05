package in.swiggy.android.feature.print;

import androidx.camera.core.imagecapture.k;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.feature.print.api.IPrintApi;
import in.swiggy.android.tejas.r;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.tejas.coroutineUtils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f49721a;

    public e(k kVar) {
        super(0);
        this.f49721a = kVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        in.swiggy.android.tejas.feature.print.d dVar = (in.swiggy.android.tejas.feature.print.d) obj;
        dVar.getClass();
        k kVar = this.f49721a;
        kVar.getClass();
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarRequestPreviewDocData = ((IPrintApi) kVar.f1365c).requestPreviewDocData(dVar.a(), String.valueOf(dVar.b()), String.valueOf(dVar.c()), dVar.e(), dVar.d());
        in.swiggy.android.instamart.transformers.b bVar = (in.swiggy.android.instamart.transformers.b) kVar.f1366d;
        bVar.c("im_print", dVar.d(), in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(dVar.b())), new Pair("lng", String.valueOf(dVar.c())), new Pair("pod_id", dVar.e()), new Pair("page_name", dVar.d())}, null));
        return r.d(r.INSTANCE, gVarRequestPreviewDocData, (in.swiggy.android.tejas.api.c) kVar.f1367e, bVar, (in.swiggy.android.instamart.transformers.a) kVar.b, (in.swiggy.android.dodigitalmenu.transformers.c) kVar.f1368f, null, 66);
    }
}

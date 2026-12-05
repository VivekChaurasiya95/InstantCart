package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.transformer.DineoutDigitalMenuConfigTransformer;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46078a = 1;
    public final in.swiggy.android.tejas.commons.transformers.c b;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.b = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        switch (this.f46078a) {
            case 0:
                DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
                digitalMenuConfigResponse.getClass();
                return new f0(new DineoutDigitalMenuConfigModelTransformer$execute$1(this, digitalMenuConfigResponse, null));
            default:
                Response response = (Response) obj;
                response.getClass();
                return new f0(new DineoutDigitalMenuModelTransformer$execute$1(this, response, null));
        }
    }

    public b(DineoutDigitalMenuConfigTransformer dineoutDigitalMenuConfigTransformer) {
        this.b = dineoutDigitalMenuConfigTransformer;
    }
}

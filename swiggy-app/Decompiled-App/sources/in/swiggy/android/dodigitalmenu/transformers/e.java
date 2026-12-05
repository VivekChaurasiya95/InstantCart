package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.tejas.coroutineUtils.b {

    @NotNull
    public static final d Companion = new d();

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        return new f0(new DineoutDigitalMenuTransformer$execute$1(this, response, null));
    }
}

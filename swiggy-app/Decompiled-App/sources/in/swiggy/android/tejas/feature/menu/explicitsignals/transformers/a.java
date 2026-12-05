package in.swiggy.android.tejas.feature.menu.explicitsignals.transformers;

import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.coroutineUtils.d;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        b bVar = (b) obj;
        bVar.getClass();
        return new f0(new SwiggyBaseResponseTransformer$execute$1(bVar, null));
    }
}

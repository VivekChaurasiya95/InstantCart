package in.swiggy.android.tejas.feature.menu.swiggydirect.error;

import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.b {

    @NotNull
    public static final a Companion = new a(0);
    public static final int INVALID_LINK = 2;
    public static final int OK_STATUS_CODE = 0;
    public static final int SYSTEM_FAILURE = 1;

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) obj;
        bVar.getClass();
        return new f0(new BrandErrorTransformer$execute$1(this, bVar, null));
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}

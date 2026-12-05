package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36362a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e0(Object obj, int i2) {
        this.f36362a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36362a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(((i0) obj).a());
            case 1:
                return Boolean.valueOf(((i0) obj).a());
            default:
                Boolean bool = (Boolean) ((y2) obj).getValue();
                bool.booleanValue();
                return androidx.compose.runtime.t.p(bool);
        }
    }
}

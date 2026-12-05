package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class fc implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34926a;
    public final /* synthetic */ List b;

    public /* synthetic */ fc(List list, int i2) {
        this.f34926a = i2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34926a) {
            case 0:
                this.b.get(((Number) obj).intValue());
                return null;
            default:
                return ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) this.b.get(((Number) obj).intValue())).f69889a.getValue()).i();
        }
    }
}

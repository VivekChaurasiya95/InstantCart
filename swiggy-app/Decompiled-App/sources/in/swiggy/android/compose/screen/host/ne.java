package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class ne implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35313a;
    public final /* synthetic */ kotlin.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f35314c;

    public ne(List list) {
        this.f35313a = 0;
        this.b = MenuPreSearchContentKt$MenuPreSearchBody$2$1$1.b;
        this.f35314c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35313a;
        List list = this.f35314c;
        kotlin.f fVar = this.b;
        switch (i2) {
            case 0:
                return ((Function1) fVar).invoke(list.get(((Number) obj).intValue()));
            case 1:
                int iIntValue = ((Number) obj).intValue();
                return ((in.swiggy.android.accounts.components.ui.header.f) fVar).invoke(Integer.valueOf(iIntValue), ((kotlinx.collections.immutable.b) list).get(iIntValue));
            case 2:
                return ((a8) fVar).invoke(list.get(((Number) obj).intValue()));
            case 3:
                return ((le) fVar).invoke(list.get(((Number) obj).intValue()));
            default:
                int iIntValue2 = ((Number) obj).intValue();
                return ((in.swiggy.android.accounts.components.ui.header.f) fVar).invoke(Integer.valueOf(iIntValue2), list.get(iIntValue2));
        }
    }

    public /* synthetic */ ne(kotlin.f fVar, List list, int i2) {
        this.f35313a = i2;
        this.b = fVar;
        this.f35314c = list;
    }
}

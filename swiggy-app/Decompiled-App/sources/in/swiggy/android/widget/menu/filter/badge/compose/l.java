package in.swiggy.android.widget.menu.filter.badge.compose;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f75285a = MenuFilterBadgeRendererKt$MenuFilterBadge$8$3$1$1.b;
    public final /* synthetic */ List b;

    public l(List list) {
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return MenuFilterBadgeRendererKt$MenuFilterBadge$8$3$1$1.b.invoke(this.b.get(((Number) obj).intValue()));
    }
}

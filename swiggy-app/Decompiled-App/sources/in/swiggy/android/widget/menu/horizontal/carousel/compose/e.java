package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f75679a = MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$3$3$1$1.b;
    public final /* synthetic */ List b;

    public e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f75679a.invoke(this.b.get(((Number) obj).intValue()));
    }
}

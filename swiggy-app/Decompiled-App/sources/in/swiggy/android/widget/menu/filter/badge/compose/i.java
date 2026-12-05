package in.swiggy.android.widget.menu.filter.badge.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.snapshots.s f75238a;
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f75239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f75240d;

    public i(androidx.compose.runtime.snapshots.s sVar, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, kotlin.jvm.functions.c cVar, boolean z) {
        this.f75238a = sVar;
        this.b = lVar;
        this.f75239c = cVar;
        this.f75240d = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.a) obj;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar = this.b;
        androidx.compose.runtime.snapshots.s sVar = this.f75238a;
        if (aVar == null) {
            sVar.remove(lVar.f75269a);
        } else {
            sVar.put(lVar.f75269a, aVar);
        }
        this.f75239c.invoke(lVar.f75269a, Boolean.valueOf(this.f75240d), aVar);
        return Unit.f87273a;
    }
}

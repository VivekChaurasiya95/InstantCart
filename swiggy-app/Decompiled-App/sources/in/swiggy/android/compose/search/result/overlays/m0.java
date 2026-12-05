package in.swiggy.android.compose.search.result.overlays;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37088a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.c f37089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f37090d;

    public /* synthetic */ m0(String str, in.swiggy.android.dls.imageloading.c cVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f37088a = i3;
        this.b = str;
        this.f37089c = cVar;
        this.f37090d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37088a;
        androidx.compose.ui.q qVar = this.f37090d;
        in.swiggy.android.dls.imageloading.c cVar = this.f37089c;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                p0.b(str, cVar, qVar, mVar, androidx.compose.runtime.j.t(385));
                break;
            default:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.k(str, cVar, qVar, mVar, androidx.compose.runtime.j.t(385));
                break;
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.composer.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37639a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f37640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37641d;

    public /* synthetic */ b(String str, int i2, androidx.compose.ui.q qVar, int i3) {
        this.f37639a = 4;
        this.b = str;
        this.f37641d = i2;
        this.f37640c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37639a;
        androidx.compose.ui.q qVar = this.f37640c;
        int i3 = this.f37641d;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.instamart_widgets.di.a.b(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str);
                break;
            case 1:
                in.swiggy.android.widget.searchlanding.loading.compose.j.a(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str);
                break;
            case 2:
                in.swiggy.android.widget.grid.rxcards.view.di.b.r(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str);
                break;
            case 3:
                androidx.transition.h.b(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str);
                break;
            default:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.d(i3, androidx.compose.runtime.j.t(1), mVar, qVar, str);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(String str, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f37639a = i3;
        this.b = str;
        this.f37640c = qVar;
        this.f37641d = i2;
    }
}

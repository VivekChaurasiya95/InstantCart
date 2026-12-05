package in.swiggy.android.search.navigation.tabs.compose;

import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63403a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f63405d;

    public /* synthetic */ h(int i2, String str, String str2, Function0 function0) {
        this.f63403a = i2;
        this.b = str;
        this.f63404c = str2;
        this.f63405d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f63403a;
        Function0 function0 = this.f63405d;
        String str = this.f63404c;
        String str2 = this.b;
        b0 b0Var = (b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                y.h(b0Var, str2);
                y.e(b0Var, str, new in.swiggy.android.composer.feature.voiceSearch.ui.f(25, function0));
                break;
            case 1:
                b0Var.getClass();
                y.h(b0Var, str2);
                y.l(b0Var, 0);
                y.e(b0Var, str, new in.swiggy.android.composer.feature.voiceSearch.ui.f(26, function0));
                break;
            case 2:
                b0Var.getClass();
                y.h(b0Var, str2);
                y.l(b0Var, 0);
                y.e(b0Var, str, new in.swiggy.android.composer.feature.voiceSearch.ui.f(27, function0));
                break;
            case 3:
                b0Var.getClass();
                y.h(b0Var, str2);
                y.l(b0Var, 0);
                y.e(b0Var, str, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(9, function0));
                break;
            default:
                b0Var.getClass();
                y.h(b0Var, str2);
                y.l(b0Var, 0);
                y.e(b0Var, str, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(10, function0));
                break;
        }
        return Unit.f87273a;
    }
}

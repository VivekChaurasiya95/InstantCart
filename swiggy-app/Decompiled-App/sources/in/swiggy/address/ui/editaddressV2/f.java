package in.swiggy.address.ui.editaddressV2;

import android.os.Bundle;
import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28893a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ f(int i2, Function0 function0) {
        this.f28893a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28893a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                n.c(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.h(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.c(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.g(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.f(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                if (bundle.getBoolean("menu_refresh_request")) {
                    function0.invoke();
                }
                break;
            case 6:
                Bundle bundle2 = (Bundle) obj2;
                ((String) obj).getClass();
                bundle2.getClass();
                if (bundle2.getBoolean("menu_refresh_request")) {
                    function0.invoke();
                }
                break;
            case 7:
                Bundle bundle3 = (Bundle) obj2;
                ((String) obj).getClass();
                bundle3.getClass();
                if (bundle3.getBoolean("menu_refresh_request")) {
                    function0.invoke();
                }
                break;
            case 8:
                Bundle bundle4 = (Bundle) obj2;
                ((String) obj).getClass();
                bundle4.getClass();
                if (bundle4.getBoolean("menu_refresh_request")) {
                    function0.invoke();
                }
                break;
            case 9:
                Bundle bundle5 = (Bundle) obj2;
                ((String) obj).getClass();
                bundle5.getClass();
                if (bundle5.getBoolean("menu_refresh_request")) {
                    function0.invoke();
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                h0.n(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.clustercard.di.a.b(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.l.b(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.label.di.a.c(function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(Function0 function0, int i2, int i3) {
        this.f28893a = i3;
        this.b = function0;
    }
}

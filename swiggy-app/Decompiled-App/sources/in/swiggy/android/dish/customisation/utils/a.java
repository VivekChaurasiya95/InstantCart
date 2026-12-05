package in.swiggy.android.dish.customisation.utils;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dish.j;
import in.swiggy.android.dls.compose.superbutton.b;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f43395a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f43396c;

    public a(k kVar, AppType appType, boolean z, Function0 function0) {
        kVar.getClass();
        appType.getClass();
        this.f43395a = kVar;
        this.b = z;
        this.f43396c = i.a(new in.swiggy.android.dlsutils.state.a("", "", function0, new o(null), in.swiggy.android.dls.compose.superbutton.k.b, b.f44479c, null, null, null, null, ThemeColorMode.AIP, appType, null, 106368));
    }

    public final void a(int i2, double d2) {
        String strQ = s.q(d2 * ((double) i2));
        b(this.f43395a.d(this.b ? j.update_item_text : j.add_item_text, strQ));
    }

    public final void b(String str) {
        while (true) {
            q0 q0Var = this.f43396c;
            Object value = q0Var.getValue();
            String str2 = str;
            if (q0Var.j(value, in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) value, str2, str, null, null, null, 131068))) {
                return;
            } else {
                str = str2;
            }
        }
    }
}

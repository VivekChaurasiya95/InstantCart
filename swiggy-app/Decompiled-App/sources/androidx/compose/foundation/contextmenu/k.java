package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.compose.screen.host.e9;
import in.swiggy.android.compose.screen.host.j9;
import in.swiggy.android.widget.cart.crouton.compose.u;
import in.swiggy.android.widget.grid.dish.first.compose.p;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3006a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f3009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3012h;

    public /* synthetic */ k(q qVar, String str, String str2, boolean z, in.swiggy.android.dls.icon.compose.b bVar, Function0 function0, int i2) {
        this.f3006a = 1;
        this.b = qVar;
        this.f3007c = str;
        this.f3011g = str2;
        this.f3008d = z;
        this.f3012h = bVar;
        this.f3009e = function0;
        this.f3010f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3006a;
        int i3 = this.f3010f;
        Object obj3 = this.f3012h;
        Object obj4 = this.b;
        Object obj5 = this.f3011g;
        Object obj6 = this.f3007c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                l.c((String) obj6, this.f3008d, (d) obj5, (q) obj4, (kotlin.jvm.functions.c) obj3, this.f3009e, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.discovery.viewmodels.l.h((q) obj4, (String) obj6, (String) obj5, this.f3008d, (in.swiggy.android.dls.icon.compose.b) obj3, this.f3009e, (m) obj, iT2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                e9.l((j9) obj6, this.f3009e, (Function0) obj5, (Function1) obj3, this.f3008d, (q) obj4, (m) obj, iT3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(i3 | 1);
                ((in.swiggy.android.dodigitalmenu.ui.compose.g) obj6).a((in.swiggy.android.dodigitalmenu.model.l) obj5, this.f3008d, (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) obj4, this.f3009e, (Function0) obj3, (m) obj, iT4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.track.v4.ui.orderinfo.c.c((in.swiggy.android.track.v4.data.trackactions.m) obj6, this.f3009e, (Function1) obj5, (Function1) obj4, (Function0) obj3, this.f3008d, (m) obj, iT5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT6 = androidx.compose.runtime.j.t(i3 | 1);
                u.b((in.swiggy.android.widget.cart.crouton.compose.kit.k) obj6, (androidx.compose.ui.text.h) obj5, this.f3009e, (Function0) obj3, (q) obj4, this.f3008d, (m) obj, iT6);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT7 = androidx.compose.runtime.j.t(i3 | 1);
                p.f((String) obj6, (in.swiggy.android.dls.imageloading.a) obj5, this.f3008d, (Map) obj4, this.f3009e, (String) obj3, (m) obj, iT7);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(j9 j9Var, Function0 function0, Function0 function1, Function1 function2, boolean z, q qVar, int i2) {
        this.f3006a = 2;
        this.f3007c = j9Var;
        this.f3009e = function0;
        this.f3011g = function1;
        this.f3012h = function2;
        this.f3008d = z;
        this.b = qVar;
        this.f3010f = i2;
    }

    public /* synthetic */ k(in.swiggy.android.track.v4.data.trackactions.m mVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, boolean z, int i2) {
        this.f3006a = 4;
        this.f3007c = mVar;
        this.f3009e = function0;
        this.f3011g = function1;
        this.b = function2;
        this.f3012h = function3;
        this.f3008d = z;
        this.f3010f = i2;
    }

    public /* synthetic */ k(in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, androidx.compose.ui.text.h hVar, Function0 function0, Function0 function1, q qVar, boolean z, int i2) {
        this.f3006a = 5;
        this.f3007c = kVar;
        this.f3011g = hVar;
        this.f3009e = function0;
        this.f3012h = function1;
        this.b = qVar;
        this.f3008d = z;
        this.f3010f = i2;
    }

    public /* synthetic */ k(Object obj, Object obj2, boolean z, Object obj3, Function0 function0, Object obj4, int i2, int i3) {
        this.f3006a = i3;
        this.f3007c = obj;
        this.f3011g = obj2;
        this.f3008d = z;
        this.b = obj3;
        this.f3009e = function0;
        this.f3012h = obj4;
        this.f3010f = i2;
    }

    public /* synthetic */ k(String str, boolean z, d dVar, q qVar, kotlin.jvm.functions.c cVar, Function0 function0, int i2) {
        this.f3006a = 0;
        this.f3007c = str;
        this.f3008d = z;
        this.f3011g = dVar;
        this.b = qVar;
        this.f3012h = cVar;
        this.f3009e = function0;
        this.f3010f = i2;
    }
}

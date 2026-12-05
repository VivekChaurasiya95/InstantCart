package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r3 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35491a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f35495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f35496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f35497h;

    public /* synthetic */ r3(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, int i2, androidx.compose.ui.text.style.j jVar, int i3) {
        this.f35491a = 3;
        this.b = qVar;
        this.f35494e = hVar;
        this.f35495f = textStyleV2;
        this.f35496g = textColor;
        this.f35492c = i2;
        this.f35497h = jVar;
        this.f35493d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35491a;
        int i3 = this.f35493d;
        int i4 = this.f35492c;
        Object obj3 = this.f35497h;
        Object obj4 = this.f35496g;
        Object obj5 = this.f35495f;
        Object obj6 = this.f35494e;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).intValue();
                g4.d((List) obj7, (androidx.compose.foundation.lazy.grid.y) obj6, this.f35492c, (Map) obj5, (Map) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.viewmodels.l.i((List) obj7, (in.swiggy.android.widget.compose.factory.a) obj6, (Function0) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), this.f35493d);
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.perfmetrics.i.a((String) obj7, (Map) obj5, (String) obj6, (String) obj3, (Map) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), this.f35493d);
                break;
            case 3:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj7;
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) obj6;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj5;
                TextColor textColor = (TextColor) obj4;
                androidx.compose.ui.text.style.j jVar = (androidx.compose.ui.text.style.j) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.internal.x.d(qVar, hVar, textStyleV2, textColor, this.f35492c, jVar, this.f35493d, false, null, null, false, i0Var, 0, 1920);
                } else {
                    i0Var.c0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.restaurant.card.compose.u0) obj7).k((in.swiggy.android.widget.restaurant.card.compose.v0) obj6, (in.swiggy.android.widget.compose.kit.y) obj5, this.f35492c, (androidx.compose.ui.q) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.f((String) obj7, (Integer) obj6, (androidx.compose.ui.layout.p) obj5, (androidx.compose.ui.q) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), this.f35493d);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.slot.list.compose.b.b((in.swiggy.android.widget.compose.kit.h0) obj7, (in.swiggy.android.widget.compose.factory.a) obj6, (in.swiggy.android.widget.compose.kit.k0) obj5, (androidx.compose.ui.q) obj4, (in.swiggy.android.widget.compose.kit.v) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), this.f35493d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r3(in.swiggy.android.widget.restaurant.card.compose.u0 u0Var, in.swiggy.android.widget.restaurant.card.compose.v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, int i2, androidx.compose.ui.q qVar, Function0 function0, int i3) {
        this.f35491a = 4;
        this.b = u0Var;
        this.f35494e = v0Var;
        this.f35495f = yVar;
        this.f35492c = i2;
        this.f35496g = qVar;
        this.f35497h = function0;
        this.f35493d = i3;
    }

    public /* synthetic */ r3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3, int i4) {
        this.f35491a = i4;
        this.b = obj;
        this.f35494e = obj2;
        this.f35495f = obj3;
        this.f35496g = obj4;
        this.f35497h = obj5;
        this.f35492c = i2;
        this.f35493d = i3;
    }

    public /* synthetic */ r3(String str, Map map, String str2, String str3, Map map2, int i2, int i3) {
        this.f35491a = 2;
        this.b = str;
        this.f35495f = map;
        this.f35494e = str2;
        this.f35497h = str3;
        this.f35496g = map2;
        this.f35492c = i2;
        this.f35493d = i3;
    }

    public /* synthetic */ r3(List list, androidx.compose.foundation.lazy.grid.y yVar, int i2, Map map, Map map2, Function1 function1, int i3) {
        this.f35491a = 0;
        this.b = list;
        this.f35494e = yVar;
        this.f35492c = i2;
        this.f35495f = map;
        this.f35496g = map2;
        this.f35497h = function1;
        this.f35493d = i3;
    }
}

package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.lazy.d0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4144a = 0;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f4146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f4148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4153k;

    public /* synthetic */ b(x xVar, androidx.compose.ui.q qVar, w wVar, c2 c2Var, androidx.compose.foundation.layout.j jVar, float f2, c0 c0Var, boolean z, androidx.compose.foundation.e eVar, Function1 function1, int i2) {
        this.f4147e = xVar;
        this.b = qVar;
        this.f4148f = wVar;
        this.f4149g = c2Var;
        this.f4150h = jVar;
        this.f4146d = f2;
        this.f4151i = c0Var;
        this.f4145c = z;
        this.f4152j = eVar;
        this.f4153k = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4144a;
        Object obj3 = this.f4153k;
        Object obj4 = this.f4152j;
        Object obj5 = this.f4151i;
        Object obj6 = this.f4150h;
        Object obj7 = this.f4149g;
        f1 f1Var = this.f4148f;
        Object obj8 = this.f4147e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1772545);
                in.swiggy.android.widget.list.label.di.a.d((x) obj8, this.b, (w) f1Var, (c2) obj7, (androidx.compose.foundation.layout.j) obj6, this.f4146d, (c0) obj5, this.f4145c, (androidx.compose.foundation.e) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                in.swiggy.address.searchLocation.ui.n.c(this.b, (in.swiggy.koordinates.core.e) obj8, (d0) f1Var, (List) obj7, (in.swiggy.address.searchLocation.actionHandler.a) obj6, (in.swiggy.address.ui.addAddress.b) obj5, (String) obj4, (in.swiggy.address.searchLocation.sources.data.c) obj3, this.f4145c, this.f4146d, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(androidx.compose.ui.q qVar, in.swiggy.koordinates.core.e eVar, d0 d0Var, List list, in.swiggy.address.searchLocation.actionHandler.a aVar, in.swiggy.address.ui.addAddress.b bVar, String str, in.swiggy.address.searchLocation.sources.data.c cVar, boolean z, float f2, int i2) {
        this.b = qVar;
        this.f4147e = eVar;
        this.f4148f = d0Var;
        this.f4149g = list;
        this.f4150h = aVar;
        this.f4151i = bVar;
        this.f4152j = str;
        this.f4153k = cVar;
        this.f4145c = z;
        this.f4146d = f2;
    }
}

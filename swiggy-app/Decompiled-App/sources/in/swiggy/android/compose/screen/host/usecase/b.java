package in.swiggy.android.compose.screen.host.usecase;

import android.content.SharedPreferences;
import in.swiggy.android.compose.cartcrouton.f;
import in.swiggy.android.compose.screen.host.y0;
import in.swiggy.android.widget.compose.kit.b2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35736a;
    public final in.swiggy.android.analytics.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f35737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f35738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0 f35739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f35741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f35742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f35743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f35744j;

    public b(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2, SharedPreferences sharedPreferences, b2 b2Var, y0 y0Var, String str) {
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        b2Var.getClass();
        this.f35736a = aVar;
        this.b = aVar2;
        this.f35737c = sharedPreferences;
        this.f35738d = b2Var;
        this.f35739e = y0Var;
        this.f35740f = str;
        q0 q0VarA = i.a(null);
        this.f35741g = q0VarA;
        this.f35742h = i.d(q0VarA);
        this.f35743i = "";
        this.f35744j = LazyKt.lazy(new f(this, 6));
    }

    public final void a(in.swiggy.android.tejas.feature.restaurant.model.a aVar) {
        String str = this.f35739e.b.U;
        String str2 = this.f35743i;
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f35736a;
        aVar2.a(aVar2.f(9999, str, "impression-landing-page-floating-CTA", "-", str2));
        this.b.r(this.f35740f, aVar.d());
    }
}

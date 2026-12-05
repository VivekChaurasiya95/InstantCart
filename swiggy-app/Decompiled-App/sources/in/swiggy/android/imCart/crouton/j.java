package in.swiggy.android.imCart.crouton;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.p;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52132a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f52133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f52134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f52135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f52136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f52137g;

    public j(in.swiggy.android.listingkit.interfaces.k kVar) {
        kVar.getClass();
        this.f52132a = kVar;
        this.f52133c = new ObservableBoolean(false);
        this.f52134d = new ObservableField("");
        this.f52135e = new ObservableBoolean(false);
        this.f52136f = new ObservableField("");
    }

    public final void a(String str, String str2, String str3) {
        str.getClass();
        b();
        this.f52137g = str3;
        boolean z = !StringsKt.T(str);
        ObservableBoolean observableBoolean = this.f52133c;
        observableBoolean.f(z);
        observableBoolean.b();
        boolean z2 = (str2 == null || StringsKt.T(str2) || str3 == null || StringsKt.T(str3)) ? false : true;
        ObservableBoolean observableBoolean2 = this.f52135e;
        observableBoolean2.f(z2);
        observableBoolean2.b();
        if (str2 != null && !StringsKt.T(str2)) {
            this.f52136f.f(str2);
        }
        this.f52134d.f(str);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.b = n.w(n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new GenericToastHandler$subscribe$1(this, null), 3);
    }

    public final void b() {
        this.f52133c.f(false);
        u1 u1Var = this.b;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.b = null;
    }
}

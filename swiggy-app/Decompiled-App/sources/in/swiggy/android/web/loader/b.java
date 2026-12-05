package in.swiggy.android.web.loader;

import androidx.databinding.ObservableBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f68598a = new ObservableBoolean(false);

    public Function1 a() {
        return null;
    }

    public final ObservableBoolean b() {
        return this.f68598a;
    }

    public void c() {
        Function1 function1A = a();
        if (function1A != null) {
            function1A.invoke(Boolean.FALSE);
        }
        this.f68598a.f(false);
    }

    public void d() {
        Function1 function1A = a();
        if (function1A != null) {
            function1A.invoke(Boolean.TRUE);
        }
        this.f68598a.f(true);
    }
}

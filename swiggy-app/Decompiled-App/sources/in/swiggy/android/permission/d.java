package in.swiggy.android.permission;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f62152a;
    public final in.swiggy.android.nux.login.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f62153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f62154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f62155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f62156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function1 f62157g;

    public d(List list) {
        list.getClass();
        this.f62152a = list;
        this.b = new in.swiggy.android.nux.login.b(this, 11);
        f fVar = new f(new c(this, 0));
        this.f62153c = fVar;
        this.f62154d = new c(this, 1);
        MutableLiveData mutableLiveData = new MutableLiveData(fVar);
        this.f62155e = mutableLiveData;
        this.f62156f = mutableLiveData;
    }

    public final boolean a() {
        Context contextC = c();
        if (contextC == null) {
            return false;
        }
        Iterator it = this.f62152a.iterator();
        while (it.hasNext()) {
            if (androidx.compose.ui.graphics.b.a(contextC, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public abstract ArrayList b();

    public abstract Context c();

    public final MutableLiveData d() {
        return this.f62156f;
    }

    public final c e() {
        return this.f62154d;
    }

    public abstract androidx.activity.result.b f();

    public final void g() {
        try {
            f().a(this.f62152a.toArray(new String[0]));
        } catch (Exception e2) {
            Function1 function1 = this.f62157g;
            if (function1 != null) {
                function1.invoke(e2);
            }
        }
    }

    public final void h() {
        this.f62155e.setValue(this.f62153c);
    }
}

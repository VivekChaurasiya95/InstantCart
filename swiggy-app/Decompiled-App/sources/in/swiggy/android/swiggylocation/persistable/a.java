package in.swiggy.android.swiggylocation.persistable;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.utils.g;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.utils.w;
import io.reactivex.schedulers.f;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Context f64792a;
    public final transient SharedPreferences b;

    public a(Context context) {
        context.getClass();
        this.f64792a = context;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context);
        sharedPreferencesF.getClass();
        this.b = sharedPreferencesF;
    }

    public abstract String a();

    public abstract Object b();

    public abstract String c();

    public final String d() {
        return c().concat(".PRODUCTION");
    }

    public final Object e(Class cls) {
        String strConcat = d().concat(".old_deleted");
        String str = "";
        SharedPreferences sharedPreferences = this.b;
        Object objFromJson = null;
        if (!j.C(Boolean.valueOf(sharedPreferences.getBoolean(strConcat, false)))) {
            try {
                String string = sharedPreferences.getString(d(), "");
                if (string != null) {
                    str = string;
                }
                return in.swiggy.android.tejas.commons.utils.a.a().a(str, cls);
            } catch (Exception | IncompatibleClassChangeError unused) {
                return null;
            }
        }
        File file = new File(this.f64792a.getFilesDir(), d());
        if (file.exists()) {
            try {
                w.e(a(), "Loading from file:" + file);
                FileReader fileReader = new FileReader(file);
                Gson gson = in.swiggy.android.tejas.commons.utils.a.a().f31976a;
                objFromJson = gson == null ? gson.fromJson((Reader) fileReader, cls) : GsonInstrumentation.fromJson(gson, (Reader) fileReader, cls);
            } catch (Throwable th) {
                w.l(a(), th);
            }
        }
        g();
        e.P(sharedPreferences, strConcat, Boolean.TRUE);
        return objFromJson;
    }

    public final synchronized void f() {
        x.E(new g(this, 16), f.f86927c);
    }

    public synchronized void g() {
        x.E(new com.amazonaws.waf.mobilesdk.j.f(this, 8), f.f86927c);
    }
}

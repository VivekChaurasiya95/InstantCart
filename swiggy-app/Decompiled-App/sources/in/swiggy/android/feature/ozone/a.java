package in.swiggy.android.feature.ozone;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49678a;

    public a(dagger.a aVar) {
        aVar.getClass();
        this.f49678a = aVar;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.remove("access_token");
        editorEdit.remove("refresh_token");
        editorEdit.remove("access_token_expiry_time");
        editorEdit.apply();
    }

    public final String b() {
        return c().getString("access_token", null);
    }

    public final SharedPreferences c() {
        Object obj = this.f49678a.get();
        obj.getClass();
        return (SharedPreferences) obj;
    }

    public final boolean d() {
        long jU = j.U(Long.parseLong("86400"), c().getString("access_token_threshold_time", "86400")) * 1000;
        long jFloor = (long) (Math.floor(new Date().getTime() / 1000) * 1000.0d);
        Date date = new Date(jFloor);
        Date date2 = new Date(jFloor + jU);
        String string = c().getString("access_token_expiry_time", null);
        if (string == null) {
            return true;
        }
        Date date3 = new Date(j.U(new Date().getTime() / 1000, string) * 1000);
        return date.after(date3) || date2.after(date3);
    }

    public final boolean e() {
        return "true".equals(c().getString("migration_to_ozone_flag", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
    }

    public final void f(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.putString("access_token", str);
        editorEdit.putString("refresh_token", str2);
        editorEdit.putString("access_token_expiry_time", str3);
        editorEdit.apply();
    }
}

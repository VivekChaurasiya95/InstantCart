package in.swiggy.android.swiggylynx.plugin.dynamicXPWP;

import android.content.SharedPreferences;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f65308c;

    public a(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar) {
        sharedPreferences.getClass();
        this.b = sharedPreferences;
        this.f65308c = bVar;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        c.Companion.getClass();
        return a0.e(b.b);
    }
}

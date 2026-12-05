package in.swiggy.android.swiggylynx.plugin.tns;

import android.content.SharedPreferences;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f65897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65898d;

    public c(SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.koordinates.compass.core.b bVar) {
        this.b = sharedPreferences;
        this.f65897c = cVar;
        this.f65898d = bVar;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b);
    }
}

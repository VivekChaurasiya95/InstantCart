package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ca implements in.swiggy.android.compose.mrocart.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.menupage.d f39433a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.k f39434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f39435d;

    public ca(in.swiggy.android.menupage.d dVar, AppCompatActivity appCompatActivity, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences) {
        this.f39433a = dVar;
        this.b = appCompatActivity;
        this.f39434c = kVar;
        this.f39435d = sharedPreferences;
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void a(String str, String str2, boolean z) {
        str.getClass();
        in.swiggy.android.menupage.d.e(this.f39433a, this.b, str, Boolean.valueOf(z), str2, null, null, null, null, 0L, null, null, 3624);
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void b() {
        this.f39435d.edit().remove("MenuProgressBarCacheData").apply();
        in.swiggy.android.feature.menuprogressbar.a.b();
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void c(HashMap map) {
        in.swiggy.android.listingkit.interfaces.k.v(this.f39434c, "web_cart", null, map, 2);
    }
}

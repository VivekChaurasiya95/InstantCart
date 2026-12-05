package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import java.util.HashMap;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class h7 implements in.swiggy.android.compose.mrocart.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.menupage.d f39725a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LandingCollectionRoute f39726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.screen.host.i3 f39727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.k f39728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f39729f;

    public h7(in.swiggy.android.menupage.d dVar, AppCompatActivity appCompatActivity, LandingCollectionRoute landingCollectionRoute, in.swiggy.android.compose.screen.host.i3 i3Var, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences) {
        this.f39725a = dVar;
        this.b = appCompatActivity;
        this.f39726c = landingCollectionRoute;
        this.f39727d = i3Var;
        this.f39728e = kVar;
        this.f39729f = sharedPreferences;
    }

    public static final String d(in.swiggy.android.feature.cart.clear.c cVar, String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            cVar.b = str;
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            rVar.getClass();
            failure = rVar.d(in.swiggy.android.feature.cart.clear.c.Companion.serializer(), cVar);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = "";
        }
        return (String) failure;
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void a(String str, String str2, boolean z) {
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        in.swiggy.android.compose.screen.host.i3 i3Var = this.f39727d;
        in.swiggy.android.menupage.d.e(this.f39725a, this.b, str, boolValueOf, str2, null, null, null, null, i3Var.G, i3Var.F, this.f39726c.L, 40);
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void b() {
        this.f39729f.edit().remove("MenuProgressBarCacheData").apply();
        in.swiggy.android.feature.menuprogressbar.a.b();
    }

    @Override // in.swiggy.android.compose.mrocart.j
    public final void c(HashMap map) {
        in.swiggy.android.listingkit.interfaces.k.v(this.f39728e, "web_cart", null, map, 2);
    }
}

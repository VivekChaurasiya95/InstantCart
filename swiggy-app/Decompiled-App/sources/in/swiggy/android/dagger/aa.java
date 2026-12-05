package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.menupage.d f39329a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.k f39330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f39331d;

    public aa(in.swiggy.android.menupage.d dVar, AppCompatActivity appCompatActivity, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences) {
        this.f39329a = dVar;
        this.b = appCompatActivity;
        this.f39330c = kVar;
        this.f39331d = sharedPreferences;
    }

    public static final String a(in.swiggy.android.feature.cart.clear.c cVar, String str) {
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
}

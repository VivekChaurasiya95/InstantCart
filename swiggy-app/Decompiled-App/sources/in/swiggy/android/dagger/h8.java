package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.xd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f39730a;
    public final /* synthetic */ in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f39731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f39732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commons.utils.a f39733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j9 f39734f;

    public /* synthetic */ h8(AppCompatActivity appCompatActivity, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar2, j9 j9Var) {
        this.f39730a = appCompatActivity;
        this.b = kVar;
        this.f39731c = aVar;
        this.f39732d = sharedPreferences;
        this.f39733e = aVar2;
        this.f39734f = j9Var;
    }

    public final void a(String str, in.swiggy.android.compose.screen.host.n0 n0Var, xd xdVar) {
        xdVar.getClass();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.f39733e).a();
        AppCompatActivity appCompatActivity = this.f39730a;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        in.swiggy.android.analytics.interfaces.a aVar = this.f39731c;
        SharedPreferences sharedPreferences = this.f39732d;
        com.google.android.gms.ads.internal.client.b2 b2Var = new com.google.android.gms.ads.internal.client.b2(appCompatActivity, kVar, aVar, str, sharedPreferences, appTypeA, (Function2) n0Var, (BusinessLine) null, (Function0) null, false, this.f39734f, 2944);
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(appCompatActivity, new MenuComposeEntryDI$providesMenuVoiceSearchNavigator$1$permission$1(1, xdVar, xd.class, "request", "request(Lkotlin/jvm/functions/Function1;)V", 0));
        if (fVar.z()) {
            b2Var.d();
        } else if (Boolean.valueOf(sharedPreferences.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
            b2Var.b(fVar);
        } else {
            b2Var.c(fVar);
        }
    }
}

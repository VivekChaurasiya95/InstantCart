package in.swiggy.android.suggesterpage.services;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.network.f;
import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.deeplink.c;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mvvm.services.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn_common.helpers.b;
import in.swiggy.android.permission.e;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements j, in.swiggy.android.searchcommons.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SuggesterFragment f64682a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f64683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f64684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f64685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.a f64686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f64687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f64688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f64689i;

    public a(SuggesterFragment suggesterFragment, SharedPreferences sharedPreferences, k kVar, c cVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commoninterfaces.a aVar2, b bVar) {
        suggesterFragment.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f64682a = suggesterFragment;
        this.b = sharedPreferences;
        this.f64683c = kVar;
        this.f64684d = cVar;
        this.f64685e = aVar;
        this.f64686f = aVar2;
        this.f64687g = "";
        this.f64688h = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 9));
        this.f64689i = new e(suggesterFragment, z.c("android.permission.RECORD_AUDIO"));
    }

    public final void a(in.swiggy.android.apputils.e eVar, String str) {
        str.getClass();
        FragmentActivity activity = this.f64682a.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            eVar.a(appCompatActivity, str);
            appCompatActivity.finish();
        }
    }

    @Override // in.swiggy.android.searchkit.f
    public final List d() {
        Object objB;
        try {
            FragmentActivity activity = this.f64682a.getActivity();
            if (activity == null) {
                return null;
            }
            InputStream inputStreamOpen = activity.getResources().getAssets().open("emoji_db.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                bufferedReader.close();
                r rVar = t.f32023a;
                if (StringsKt.T(strS)) {
                    objB = null;
                } else {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(strS, new kotlinx.serialization.internal.e(in.swiggy.android.searchkit.exploretab.c.Companion.serializer(), 0));
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                        objB = null;
                    }
                }
                return (ArrayList) objB;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    com.facebook.appevents.c.j(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            w.l("SuggesterControllerService", e2);
            return null;
        }
    }

    @Override // in.swiggy.android.searchcommons.interfaces.a
    public final boolean l() {
        return true;
    }

    @Override // in.swiggy.android.searchcommons.interfaces.a
    public final void n(String str, BusinessLine businessLine, Function0 function0) {
        str.getClass();
        businessLine.getClass();
        SharedPreferences sharedPreferences = this.b;
        sharedPreferences.getClass();
        boolean zBooleanValue = Boolean.valueOf(sharedPreferences.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue();
        SuggesterFragment suggesterFragment = this.f64682a;
        AppType appTypeA = ((d) ((in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1()).f64695f).a();
        SuggesterFragmentService$openVoiceSearchHalfCard$1 suggesterFragmentService$openVoiceSearchHalfCard$1 = new SuggesterFragmentService$openVoiceSearchHalfCard$1(2, this, a.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0);
        e eVar = this.f64689i;
        eVar.getClass();
        k kVar = this.f64683c;
        kVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f64685e;
        aVar.getClass();
        appTypeA.getClass();
        FragmentActivity activity = suggesterFragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            AppCompatActivity appCompatActivity2 = appCompatActivity;
            b2 b2Var = new b2(appCompatActivity2, kVar, aVar, str, sharedPreferences, appTypeA, (Function2) suggesterFragmentService$openVoiceSearchHalfCard$1, businessLine, (Function0) null, false, (j9) null, 3840);
            f fVar = new f(appCompatActivity2, eVar);
            if (fVar.z()) {
                b2Var.d();
            } else if (zBooleanValue) {
                b2Var.b(fVar);
            } else {
                b2Var.c(fVar);
            }
        }
    }
}

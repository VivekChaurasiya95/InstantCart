package in.swiggy.android.commonapp.search.compose.voice;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.airbnb.lottie.network.f;
import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.contract.o;
import in.swiggy.android.compose.search.navigation.g;
import in.swiggy.android.compose.search.navigation.t;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dosplitbill.presentation.ui.c;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31819a;
    public final in.swiggy.android.permission.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f31820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f31822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f31823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j9 f31824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f31825h;

    public b(AppCompatActivity appCompatActivity, in.swiggy.android.permission.b bVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar2, j9 j9Var) {
        appCompatActivity.getClass();
        bVar.getClass();
        kVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        j9Var.getClass();
        this.f31819a = appCompatActivity;
        this.b = bVar;
        this.f31820c = kVar;
        this.f31821d = aVar;
        this.f31822e = sharedPreferences;
        this.f31823f = aVar2;
        this.f31824g = j9Var;
    }

    public final VoiceSearchHalfCardFragment a() {
        a aVar = this.f31825h;
        this.f31825h = null;
        Fragment fragmentFindFragmentByTag = this.f31819a.getSupportFragmentManager().findFragmentByTag("VoiceSearchHalfCardFragment");
        VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = fragmentFindFragmentByTag instanceof VoiceSearchHalfCardFragment ? (VoiceSearchHalfCardFragment) fragmentFindFragmentByTag : null;
        if (voiceSearchHalfCardFragment == null || aVar == null || voiceSearchHalfCardFragment.y1 != this.f31824g || voiceSearchHalfCardFragment.d2 != aVar) {
            return null;
        }
        voiceSearchHalfCardFragment.d2 = new c(5);
        return voiceSearchHalfCardFragment;
    }

    public final boolean b() {
        AppCompatActivity appCompatActivity = this.f31819a;
        return (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || !appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) || appCompatActivity.getSupportFragmentManager().isDestroyed() || appCompatActivity.getSupportFragmentManager().isStateSaved()) ? false : true;
    }

    public final void c(t tVar, g gVar) {
        if (b() && ((Boolean) tVar.invoke()).booleanValue()) {
            AppCompatActivity appCompatActivity = this.f31819a;
            Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("VoiceSearchHalfCardFragment");
            if (fragmentFindFragmentByTag != null) {
                if (!(fragmentFindFragmentByTag instanceof VoiceSearchHalfCardFragment)) {
                    return;
                }
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) fragmentFindFragmentByTag;
                if (voiceSearchHalfCardFragment.y1 != this.f31824g || voiceSearchHalfCardFragment.isRemoving() || voiceSearchHalfCardFragment.isDetached()) {
                    return;
                }
            }
            a aVar = new a(this, tVar, gVar);
            this.f31825h = aVar;
            if (fragmentFindFragmentByTag != null) {
                ((VoiceSearchHalfCardFragment) fragmentFindFragmentByTag).d2 = aVar;
                return;
            }
            b2 b2Var = new b2(this.f31819a, this.f31820c, this.f31821d, "presearch", this.f31822e, ((d) this.f31823f).a(), (Function2) aVar, BusinessLine.Food, (Function0) null, false, this.f31824g, (Function0) new SearchVoiceBridgeImpl$launchVoiceSearch$delegate$1(0, aVar, a.class, "isActive", "isActive()Z", 0));
            f fVar = new f(appCompatActivity, this.b);
            if (fVar.z()) {
                b2Var.d();
                return;
            }
            SharedPreferences sharedPreferences = this.f31822e;
            sharedPreferences.getClass();
            if (Boolean.valueOf(sharedPreferences.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                b2Var.b(fVar);
            } else {
                b2Var.c(fVar);
            }
        }
    }
}

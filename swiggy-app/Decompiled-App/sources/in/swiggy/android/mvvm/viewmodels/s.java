package in.swiggy.android.mvvm.viewmodels;

import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f58195k = {new MutablePropertyReference1Impl(s.class, "dataHolder", "getDataHolder()Lin/swiggy/android/mndutils/model/LiteModeConfig;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(kotlin.jvm.internal.q.f87457a, s.class, "screenName", "getScreenName()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mndutils.b f58197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f58200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f58201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f58202j;

    public s(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mndutils.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f58196d = aVar;
        this.f58197e = bVar;
        this.f58198f = new in.swiggy.android.commonapp.navigator.d(28);
        this.f58199g = new in.swiggy.android.commonapp.navigator.d(28);
        this.f58200h = new MutableLiveData(Boolean.FALSE);
        this.f58201i = LazyKt.lazy(new r(this, 0));
        this.f58202j = LazyKt.lazy(new r(this, 1));
    }

    public final LiteModeConfig R3() {
        return (LiteModeConfig) this.f58198f.getValue(this, f58195k[0]);
    }

    public final MutableLiveData S3() {
        return this.f58200h;
    }

    public final void T3() {
        String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("network_Strength", this.f58197e.a().name())));
        string.getClass();
        this.f58196d.a(this.f58196d.f(9999, (String) this.f58199g.getValue(this, f58195k[1]), "lite-card", "", string));
    }
}

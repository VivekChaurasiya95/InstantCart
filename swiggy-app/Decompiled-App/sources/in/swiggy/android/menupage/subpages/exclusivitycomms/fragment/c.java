package in.swiggy.android.menupage.subpages.exclusivitycomms.fragment;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.menupage.subpages.exclusivitycomms.services.a f56587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Restaurant f56588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f56589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f56590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f56591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f56592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f56593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f56594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f56595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f56596m;

    public c(in.swiggy.android.menupage.subpages.exclusivitycomms.services.a aVar) {
        aVar.getClass();
        this.f56587d = aVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f56594k = mutableLiveData;
        this.f56595l = mutableLiveData;
        this.f56596m = new d(this, 18);
    }

    public static String R3(c cVar, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        jSONObject.put("has_checkbox", "FALSE");
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Restaurant restaurant;
        List<ExpectationNotifier> list;
        ExpectationNotifier expectationNotifier;
        HalfCardPopUpInfoData halfCardPopUpInfoData;
        if (this.f56589f == null) {
            this.f56587d.a();
            return;
        }
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MediaItem.class, new f()).create();
        in.swiggy.android.commons.utils.a aVar = this.f56591h;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            String str = this.f56589f;
            restaurant = (Restaurant) (gsonCreate == null ? gsonCreate.fromJson(str, Restaurant.class) : GsonInstrumentation.fromJson(gsonCreate, str, Restaurant.class));
        } else {
            restaurant = (Restaurant) m.t().a(this.f56589f, Restaurant.class);
        }
        this.f56588e = restaurant;
        if (restaurant == null || (list = restaurant.expectationNotifiers) == null || (expectationNotifier = list.get(0)) == null || (halfCardPopUpInfoData = expectationNotifier.getHalfCardPopUpInfoData()) == null) {
            return;
        }
        this.f56594k.setValue(halfCardPopUpInfoData);
    }
}

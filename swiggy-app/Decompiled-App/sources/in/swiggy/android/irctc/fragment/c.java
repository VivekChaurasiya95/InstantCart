package in.swiggy.android.irctc.fragment;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.discovery.usecases.e;
import in.swiggy.android.discovery.viewmodels.n;
import in.swiggy.android.feature.landing.viewmodel.f;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55289a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f55289a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        switch (this.f55289a) {
            case 0:
                d dVar = this.b;
                boolean zO = j.O(dVar.m4().getValue("android_dynamic_placeholder_enable"), j.O("true", true));
                SharedPreferences sharedPreferences = dVar.L7;
                String strT = zO ? j.T(sharedPreferences.getString("search_bar_placeholder_food_v2", "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}"), "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}") : j.T(sharedPreferences.getString("search_bar_placeholder_food", "Search for dishes & restaurants"), "Search for dishes & restaurants");
                MediatorLiveData mediatorLiveData = dVar.c4;
                ObservableField observableField = dVar.b8;
                IrctcFragmentViewModel$discoverySearchViewModelDelegate$1$1 irctcFragmentViewModel$discoverySearchViewModelDelegate$1$1 = new IrctcFragmentViewModel$discoverySearchViewModelDelegate$1$1(0, dVar, d.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                String str = dVar.Y1;
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = dVar.V3();
                Map map = (Map) dVar.n8.getValue();
                IrctcFragmentViewModel$discoverySearchViewModelDelegate$1$2 irctcFragmentViewModel$discoverySearchViewModelDelegate$1$2 = new IrctcFragmentViewModel$discoverySearchViewModelDelegate$1$2(0, dVar, d.class, "collapseAppBarLayout", "collapseAppBarLayout()V", 0);
                e eVar = dVar.m8;
                if (eVar != null) {
                    return new n(mediatorLiveData, observableField, strT, irctcFragmentViewModel$discoverySearchViewModelDelegate$1$1, str, cVarV3, map, false, null, irctcFragmentViewModel$discoverySearchViewModelDelegate$1$2, eVar, null, null, null, null, false, false, 129408);
                }
                Intrinsics.l("autoTransitionToSearchUsecase");
                throw null;
            default:
                d dVar2 = this.b;
                in.swiggy.android.analytics.interfaces.a aVarB4 = dVar2.b4();
                String str2 = dVar2.Y1;
                JSONObject jSONObjectPut = new JSONObject().put("error-title", "Oops! Something went wrong").put("error-description", "Please give it another try.");
                String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
                string.getClass();
                dVar2.b4().d(aVarB4.f(9999, str2, "click-error-cta", "food-api-failed", string));
                f.A4(dVar2, null, 3);
                return Unit.f87273a;
        }
    }
}

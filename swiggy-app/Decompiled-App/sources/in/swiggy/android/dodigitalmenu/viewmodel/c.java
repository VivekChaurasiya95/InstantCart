package in.swiggy.android.dodigitalmenu.viewmodel;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f46379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.tooltip.b f46382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f46383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f46384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f46386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f46387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f46388m;
    public final MutableLiveData n;
    public final MutableLiveData o;

    public c(ArrayList arrayList, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dodigitalmenu.tooltip.b bVar) {
        arrayList.getClass();
        pVar.getClass();
        aVar.getClass();
        str.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f46380e = aVar;
        this.f46381f = str;
        this.f46382g = bVar;
        this.f46388m = "";
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.n = mutableLiveData;
        this.o = mutableLiveData;
        try {
            mutableLiveData.postValue(in.swiggy.android.dodigitalmenu.mapper.b.a(arrayList, cVar, BusinessLine.Dineout, new a(this, 0), new a(this, 1), new a(this, 2)));
        } catch (Exception unused) {
            mutableLiveData.postValue(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R3(String str, boolean z) {
        Integer num;
        str.getClass();
        this.f46388m = str;
        in.swiggy.android.dodigitalmenu.tooltip.b bVar = this.f46382g;
        if (z) {
            String str2 = this.f46384i;
            if (str2 == null) {
                str2 = "";
            }
            SharedPreferences sharedPreferences = bVar.f46056a;
            String string = StringsKt.u0(str2).toString();
            if (string.length() != 0) {
                String string2 = sharedPreferences.getString("dm_conversation_nudge_table_id", null);
                String str3 = string2 != null ? string2 : "";
                long j2 = sharedPreferences.getLong("dm_conversation_nudge_table_id_timestamp", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z2 = jCurrentTimeMillis - j2 >= 10800000;
                if (!string.equals(str3) || z2) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("dm_conversation_nudge_table_id", string);
                    editorEdit.putLong("dm_conversation_nudge_table_id_timestamp", jCurrentTimeMillis);
                    editorEdit.putInt("dm_conversation_nudge_shown_count", 0);
                    editorEdit.apply();
                }
            }
        } else {
            SharedPreferences sharedPreferences2 = bVar.f46056a;
            String string3 = StringsKt.u0(str).toString();
            if (string3.length() != 0) {
                String string4 = sharedPreferences2.getString("dm_conversation_nudge_parent_order_id", null);
                if (!string3.equals(string4 != null ? string4 : "")) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putString("dm_conversation_nudge_parent_order_id", string3);
                    editorEdit2.putInt("dm_conversation_nudge_shown_count", 0);
                    editorEdit2.apply();
                }
            }
        }
        MutableLiveData mutableLiveData = this.n;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) mutableLiveData.getValue();
        if (aVar == null) {
            return;
        }
        List<in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f> list = aVar.f82441a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
        for (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVarA : list) {
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar = fVarA.u;
            if (dVar != null && (num = dVar.f82394f) != null) {
                int iIntValue = num.intValue();
                boolean z3 = dVar.f82395g;
                bVar.getClass();
                SharedPreferences sharedPreferences3 = bVar.f46056a;
                if (z3 && iIntValue > 0 && sharedPreferences3.getInt("dm_conversation_nudge_shown_count", 0) >= iIntValue) {
                    fVarA = in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f.a(fVarA, null, 6291455);
                } else {
                    int i2 = sharedPreferences3.getInt("dm_conversation_nudge_shown_count", 0);
                    SharedPreferences.Editor editorEdit3 = sharedPreferences3.edit();
                    editorEdit3.putInt("dm_conversation_nudge_shown_count", i2 + 1);
                    editorEdit3.apply();
                }
            }
            arrayList.add(fVarA);
        }
        mutableLiveData.setValue(in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a.a(aVar, arrayList, 0, 30));
    }

    public final String S3(String str, String str2) {
        JSONObject jSONObject;
        if (str2 != null) {
            try {
                jSONObject = StringsKt.T(str2) ? new JSONObject() : new JSONObject(str2);
            } catch (Exception unused) {
                return str2 == null ? "{}" : str2;
            }
        }
        jSONObject.put("user-name", this.f46387l);
        jSONObject.put("pin", this.f46383h);
        jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.f46386k);
        jSONObject.put("table_id", this.f46384i);
        jSONObject.put("table_no", this.f46385j);
        jSONObject.put("parent_order_id", this.f46388m);
        jSONObject.put("bottom-nav-value", str);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final void T3() {
        U3(new in.swiggy.android.dls.compose.addbutton.u(20), new BottomBarViewModel$sendTooltipCloseEvent$2(1, this.f46380e, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U3(Function1 function1, Function1 function2) {
        Object next;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar;
        try {
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) this.n.getValue();
            if (aVar != null) {
                Iterator it = aVar.f82441a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) next).u == null);
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) next;
                if (fVar != null && (dVar = fVar.u) != null && (eVar = dVar.f82393e) != null) {
                    String str = fVar.b;
                    if (str == null) {
                        str = "";
                    }
                    String strS3 = S3(str, eVar.f82397c);
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.f46380e;
                    String str2 = eVar.f82396a;
                    if (str2 == null) {
                        str2 = this.f46381f;
                    }
                    String str3 = str2;
                    String str4 = (String) function1.invoke(eVar);
                    String str5 = eVar.b;
                    if (str5 == null) {
                        str5 = fVar.f82402a;
                    }
                    String str6 = str5;
                    Integer num = eVar.f82400f;
                    in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(num != null ? num.intValue() : 0, str3, str4, str6, strS3);
                    cVarF.getClass();
                    function2.invoke(cVarF);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void V3() {
        U3(new in.swiggy.android.dls.compose.addbutton.u(19), new BottomBarViewModel$sendTooltipImpressionEvent$2(1, this.f46380e, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0));
    }
}

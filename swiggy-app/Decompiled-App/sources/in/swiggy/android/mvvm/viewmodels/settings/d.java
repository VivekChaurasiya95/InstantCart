package in.swiggy.android.mvvm.viewmodels.settings;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import androidx.work.impl.model.z;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.base.g;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.settings.ui.state.e;
import in.swiggy.android.mvvm.services.l;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.user.CommunicationChannelPreference;
import in.swiggy.android.tejas.feature.user.h;
import in.swiggy.android.tejas.feature.user.j;
import in.swiggy.android.tejas.feature.user.k;
import in.swiggy.android.tejas.feature.user.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends g {
    public static final /* synthetic */ int Q = 0;
    public final l D;
    public IFeatureFlags E;
    public in.swiggy.android.differentialapps.b F;
    public h G;
    public in.swiggy.android.tejas.feature.user.l H;
    public r I;
    public SharedPreferences J;
    public b K;
    public final q0 L;
    public final e0 M;
    public boolean N;
    public HashMap O;
    public final Lazy P;

    public d(l lVar) {
        this.D = lVar;
        q0 q0VarA = i.a(new e(null, null, null));
        this.L = q0VarA;
        this.M = i.d(q0VarA);
        this.O = new HashMap();
        this.P = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 27));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
        String upperCase = Build.MANUFACTURER.toUpperCase();
        upperCase.getClass();
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
        String strS = z.s();
        strS.getClass();
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new SettingsActivityViewModel$init$$inlined$launch$1(null, this, new k(upperCase, strS, true)), 2);
        this.O = r4(((in.swiggy.android.repositories.saveablecontexts.f) d4()).F);
        t4();
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d("settings");
        b4().h("settings");
    }

    public final void p4() {
        q0 q0Var;
        Object value;
        e eVar;
        in.swiggy.android.composer.feature.settings.ui.state.d dVarA;
        do {
            q0Var = this.L;
            value = q0Var.getValue();
            eVar = (e) value;
            in.swiggy.android.composer.feature.settings.ui.state.d dVar = eVar.b;
            if (dVar != null) {
                List list = dVar.f38896c;
                ArrayList<in.swiggy.android.composer.feature.settings.ui.state.a> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Set) this.P.getF87262a()).contains(((in.swiggy.android.composer.feature.settings.ui.state.a) obj).f38887c)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (in.swiggy.android.composer.feature.settings.ui.state.a aVarA : arrayList) {
                    if (aVarA.f38888d) {
                        aVarA = in.swiggy.android.composer.feature.settings.ui.state.a.a(aVarA, false, false, 7);
                    }
                    arrayList2.add(aVarA);
                }
                dVarA = in.swiggy.android.composer.feature.settings.ui.state.d.a(dVar, arrayList2, null, 11);
            } else {
                dVarA = null;
            }
        } while (!q0Var.j(value, e.a(eVar, dVarA, null, 5)));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    public final ArrayList q4() {
        String string;
        HashMap map = this.O;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((Set) this.P.getF87262a()).contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            CommunicationChannelPreference communicationChannelPreference = (CommunicationChannelPreference) entry2.getValue();
            int iHashCode = str.hashCode();
            if (iHashCode != 3582) {
                if (iHashCode != 114009) {
                    if (iHashCode != 3343799) {
                        if (iHashCode == 1934780818 && str.equals("whatsapp")) {
                            string = f4().getString(in.swiggy.android.nux_kit.c.whatsapp);
                        } else {
                            string = "";
                        }
                    } else if (str.equals("mail")) {
                        string = f4().getString(in.swiggy.android.nux_kit.c.email_id);
                    } else {
                        string = "";
                    }
                } else if (str.equals("sms")) {
                    string = f4().getString(in.swiggy.android.nux_kit.c.sms);
                } else {
                    string = "";
                }
            } else if (str.equals("pn")) {
                string = f4().getString(m.push_notification);
            } else {
                string = "";
            }
            Boolean enabled = communicationChannelPreference.getEnabled();
            arrayList.add(new in.swiggy.android.composer.feature.settings.ui.state.a(string, str, enabled != null ? enabled.booleanValue() : true, false));
        }
        return arrayList;
    }

    public final HashMap r4(in.swiggy.android.tejas.feature.user.c cVar) {
        in.swiggy.android.tejas.feature.user.a allCommunicationCategory;
        in.swiggy.android.tejas.feature.user.d communicationTypes;
        j promotionChannels;
        in.swiggy.android.tejas.feature.user.b communicationChannels;
        return (cVar == null || (allCommunicationCategory = cVar.getAllCommunicationCategory()) == null || (communicationTypes = allCommunicationCategory.getCommunicationTypes()) == null || (promotionChannels = communicationTypes.getPromotionChannels()) == null || (communicationChannels = promotionChannels.getCommunicationChannels()) == null) ? this.O : p0.e(new Pair("pn", communicationChannels.getPn()), new Pair("sms", communicationChannels.getSms()), new Pair("mail", communicationChannels.getMail()), new Pair("whatsapp", communicationChannels.getWhatsapp()));
    }

    public final String s4() {
        return f4().getString(in.swiggy.android.nux_kit.c.title_activity_settings_page);
    }

    public final void t4() {
        in.swiggy.android.composer.feature.settings.ui.state.c cVar = new in.swiggy.android.composer.feature.settings.ui.state.c(f4().getString(in.swiggy.android.accounts.h.order_related_messages), f4().getString(in.swiggy.android.accounts.h.order_related_sms_preference_description));
        in.swiggy.android.composer.feature.settings.ui.state.d dVar = !this.O.isEmpty() ? new in.swiggy.android.composer.feature.settings.ui.state.d(f4().getString(in.swiggy.android.accounts.h.reminder_related_sms_preference_title), f4().getString(in.swiggy.android.accounts.h.reminder_related_sms_preference_description), q4(), kotlin.collections.z.c("sms")) : null;
        SharedPreferences sharedPreferences = this.J;
        if (sharedPreferences == null) {
            Intrinsics.l("sharePreferences");
            throw null;
        }
        boolean zT = v.t(sharedPreferences, "account_deletion_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        this.N = zT;
        String string = f4().getString(in.swiggy.android.composer.d.account_deletion_dialog_title);
        String string2 = f4().getString(in.swiggy.android.composer.d.account_deletion_dialog_message);
        string.getClass();
        string2.getClass();
        e eVar = new e(cVar, dVar, new in.swiggy.android.composer.feature.settings.ui.state.b(null, string, string2, false, false, zT));
        q0 q0Var = this.L;
        q0Var.getClass();
        q0Var.l(null, eVar);
    }

    public final void u4(String str, boolean z) {
        d dVar;
        String str2;
        boolean z2;
        q0 q0Var;
        Object value;
        e eVar;
        in.swiggy.android.composer.feature.settings.ui.state.d dVarA;
        in.swiggy.android.tejas.feature.user.a allCommunicationCategory;
        in.swiggy.android.tejas.feature.user.d communicationTypes;
        j promotionChannels;
        str.getClass();
        this.O.put(str, new CommunicationChannelPreference(Boolean.valueOf(z)));
        CommunicationChannelPreference communicationChannelPreference = (CommunicationChannelPreference) this.O.get("whatsapp");
        if (communicationChannelPreference == null) {
            communicationChannelPreference = new CommunicationChannelPreference(Boolean.TRUE);
        }
        CommunicationChannelPreference communicationChannelPreference2 = (CommunicationChannelPreference) this.O.get("mail");
        if (communicationChannelPreference2 == null) {
            communicationChannelPreference2 = new CommunicationChannelPreference(Boolean.TRUE);
        }
        CommunicationChannelPreference communicationChannelPreference3 = (CommunicationChannelPreference) this.O.get("sms");
        if (communicationChannelPreference3 == null) {
            communicationChannelPreference3 = new CommunicationChannelPreference(Boolean.TRUE);
        }
        CommunicationChannelPreference communicationChannelPreference4 = (CommunicationChannelPreference) this.O.get("pn");
        if (communicationChannelPreference4 == null) {
            communicationChannelPreference4 = new CommunicationChannelPreference(Boolean.TRUE);
        }
        in.swiggy.android.tejas.feature.user.b bVar = new in.swiggy.android.tejas.feature.user.b(communicationChannelPreference, communicationChannelPreference2, communicationChannelPreference4, communicationChannelPreference3);
        in.swiggy.android.tejas.feature.user.c cVar = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).F;
        if (cVar != null && (allCommunicationCategory = cVar.getAllCommunicationCategory()) != null && (communicationTypes = allCommunicationCategory.getCommunicationTypes()) != null && (promotionChannels = communicationTypes.getPromotionChannels()) != null) {
            promotionChannels.b(bVar);
        }
        in.swiggy.android.tejas.feature.user.f fVar = new in.swiggy.android.tejas.feature.user.f(cVar);
        if (fVar.getData() != null) {
            try {
                dVar = this;
                str2 = str;
                z2 = z;
                try {
                    n.w(ViewModelKt.getViewModelScope(this), f.c().plus(f.b().w2()), null, new SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1(null, dVar, fVar, str2, z2), 2);
                } catch (Throwable th) {
                    th = th;
                    w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, th);
                    dVar.v4(null);
                }
            } catch (Throwable th2) {
                th = th2;
                dVar = this;
                str2 = str;
                z2 = z;
            }
        } else {
            dVar = this;
            str2 = str;
            z2 = z;
        }
        do {
            q0Var = dVar.L;
            value = q0Var.getValue();
            eVar = (e) value;
            in.swiggy.android.composer.feature.settings.ui.state.d dVar2 = eVar.b;
            if (dVar2 != null) {
                List list = dVar2.f38896c;
                ArrayList<in.swiggy.android.composer.feature.settings.ui.state.a> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Set) dVar.P.getF87262a()).contains(((in.swiggy.android.composer.feature.settings.ui.state.a) obj).f38887c)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (in.swiggy.android.composer.feature.settings.ui.state.a aVarA : arrayList) {
                    if (aVarA.f38887c.equals(str2)) {
                        aVarA = in.swiggy.android.composer.feature.settings.ui.state.a.a(aVarA, z2, false, 13);
                    }
                    arrayList2.add(aVarA);
                }
                dVarA = in.swiggy.android.composer.feature.settings.ui.state.d.a(dVar2, arrayList2, null, 11);
            } else {
                dVarA = null;
            }
        } while (!q0Var.j(value, e.a(eVar, dVarA, null, 5)));
    }

    public final void v4(in.swiggy.android.tejas.g gVar) {
        boolean z = (gVar != null ? gVar.a() : null) instanceof in.swiggy.android.tejas.commons.error.r;
        l lVar = this.D;
        if (z) {
            s sVarA = gVar != null ? gVar.a() : null;
            sVarA.getClass();
            if (x.q(((in.swiggy.android.tejas.commons.error.r) sVarA).b(), "Network NOT available", true)) {
                String string = f4().getString(m.no_internet_available);
                lVar.getClass();
                string.getClass();
                ((in.swiggy.android.mvvm.services.m) lVar.f12629a).G0(-1, string);
                return;
            }
        }
        String string2 = f4().getString(m.unable_to_save_preference_try_again);
        lVar.getClass();
        string2.getClass();
        ((in.swiggy.android.mvvm.services.m) lVar.f12629a).G0(-1, string2);
    }

    public final void w4(String str, GTMEventsType gTMEventsType) {
        str.getClass();
        gTMEventsType.getClass();
        b bVar = this.K;
        if (bVar == null) {
            Intrinsics.l("accountDeleteAnalyticHandler");
            throw null;
        }
        str.getClass();
        gTMEventsType.getClass();
        switch (a.f58218a[gTMEventsType.ordinal()]) {
            case 1:
                bVar.a().a(bVar.a().t("settings", "impression-account-deletion", "", 9999));
                return;
            case 2:
                bVar.a().d(bVar.a().t("settings", "click-account-deletion", "", 9999));
                return;
            case 3:
                bVar.a().d(bVar.a().t("settings", "click-confirm-account-deletion", "", 9999));
                return;
            case 4:
                bVar.a().d(bVar.a().t("settings", "click-cancel-account-deletion", "", 9999));
                return;
            case 5:
                bVar.a().a(bVar.a().t("settings", "impression-reconfirmation-dialog", "", 9999));
                return;
            case 6:
                in.swiggy.android.analytics.interfaces.a aVarA = bVar.a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_message", str);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                bVar.a().a(aVarA.f(9999, "settings", "impression-account-deletion-error", "", string));
                return;
            default:
                p.j();
                return;
        }
    }

    public final void x4(String str, boolean z, boolean z2) {
        while (true) {
            q0 q0Var = this.L;
            Object value = q0Var.getValue();
            boolean z3 = this.N;
            String string = f4().getString(in.swiggy.android.composer.d.account_deletion_dialog_title);
            String string2 = f4().getString(in.swiggy.android.composer.d.account_deletion_dialog_message);
            string.getClass();
            string2.getClass();
            String str2 = str;
            boolean z4 = z;
            boolean z5 = z2;
            if (q0Var.j(value, e.a((e) value, null, new in.swiggy.android.composer.feature.settings.ui.state.b(str2, string, string2, z5, z4, z3), 3))) {
                return;
            }
            str = str2;
            z2 = z5;
            z = z4;
        }
    }
}

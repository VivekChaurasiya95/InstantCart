package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.widget_item_dinersone_restaurant_kit.h, in.swiggy.dls.do_component_kit.utils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45628a;
    public final in.swiggy.android.tejas.feature.bot.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.events.f f45629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.swiggy.mxn_kit.dineout.a f45631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f45632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f45634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f45635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f45636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f45637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f45638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f45639m;
    public final d n;

    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.dochatbot.viewmodels.d] */
    /* JADX WARN: Type inference failed for: r1v11, types: [in.swiggy.android.dochatbot.viewmodels.d] */
    public e(String str, in.swiggy.android.tejas.feature.bot.b bVar, in.swiggy.android.dochatbot.events.f fVar, int i2, final in.swiggy.android.mvvm.services.k kVar) {
        SearchLabel data;
        str.getClass();
        bVar.getClass();
        fVar.getClass();
        kVar.getClass();
        this.f45628a = str;
        this.b = bVar;
        this.f45629c = fVar;
        this.f45630d = i2;
        LabelEntity labelEntityB = bVar.a().b();
        String text = (labelEntityB == null || (data = labelEntityB.getData()) == null) ? null : data.getText();
        this.f45633g = text == null ? "" : text;
        this.f45634h = this;
        this.f45635i = new ObservableField(kVar.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
        this.f45636j = new ObservableField(kVar.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
        final int i3 = 0;
        this.f45637k = new ObservableBoolean(false);
        this.f45638l = new ObservableBoolean(false);
        this.f45639m = new Function0(this) { // from class: in.swiggy.android.dochatbot.viewmodels.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str2;
                int i4 = i3;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        ObservableBoolean observableBoolean = eVar.f45637k;
                        ObservableField observableField = eVar.f45636j;
                        observableBoolean.f(!observableBoolean.b);
                        eVar.f45638l.f(false);
                        boolean z = observableBoolean.b;
                        ObservableField observableField2 = eVar.f45635i;
                        if (z) {
                            observableField2.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_filled_bot));
                            observableField.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                        } else {
                            observableField2.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                            observableField.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                        }
                        in.swiggy.android.dochatbot.events.f fVar2 = eVar.f45629c;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar = eVar.f45631e;
                        String str3 = aVar != null ? aVar.f85385a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = aVar != null ? aVar.b : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = aVar != null ? aVar.f85386c : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = eVar.f45633g;
                        String strValueOf = String.valueOf(observableBoolean.b);
                        String str7 = eVar.f45628a;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar2 = eVar.f45631e;
                        String str8 = aVar2 != null ? aVar2.f85390g : null;
                        str2 = str8 != null ? str8 : "";
                        int i5 = eVar.f45630d;
                        switch (fVar2.f45521a) {
                            case 0:
                                str6.getClass();
                                strValueOf.getClass();
                                str7.getClass();
                                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str3), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str4), new Pair("parent_message_id", str5), new Pair("message", str6), new Pair("state", strValueOf))));
                                string.getClass();
                                fVar2.b.d(fVar2.b.s(str7, "message", "Like", i5 + 1, string, p0.c()));
                                break;
                            default:
                                str6.getClass();
                                strValueOf.getClass();
                                str7.getClass();
                                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str3), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str4), new Pair("parent_message_id", str5), new Pair("message", str6), new Pair("state", strValueOf))));
                                string2.getClass();
                                fVar2.b.d(fVar2.b.s(str7, "message", "Like", i5 + 1, string2, p0.c()));
                                break;
                        }
                        break;
                    default:
                        ObservableBoolean observableBoolean2 = eVar.f45637k;
                        ObservableField observableField3 = eVar.f45635i;
                        observableBoolean2.f(false);
                        ObservableBoolean observableBoolean3 = eVar.f45638l;
                        observableBoolean3.f(!observableBoolean3.b);
                        boolean z2 = observableBoolean3.b;
                        ObservableField observableField4 = eVar.f45636j;
                        if (z2) {
                            observableField4.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot_filled));
                            observableField3.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                        } else {
                            observableField4.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                            observableField3.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                        }
                        in.swiggy.android.dochatbot.events.f fVar3 = eVar.f45629c;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar3 = eVar.f45631e;
                        String str9 = aVar3 != null ? aVar3.f85385a : null;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String str10 = aVar3 != null ? aVar3.b : null;
                        String str11 = aVar3 != null ? aVar3.f85386c : null;
                        if (str11 == null) {
                            str11 = "";
                        }
                        String str12 = eVar.f45633g;
                        String strValueOf2 = String.valueOf(observableBoolean3.b);
                        String str13 = eVar.f45628a;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar4 = eVar.f45631e;
                        String str14 = aVar4 != null ? aVar4.f85390g : null;
                        str2 = str14 != null ? str14 : "";
                        int i6 = eVar.f45630d;
                        switch (fVar3.f45521a) {
                            case 0:
                                str12.getClass();
                                strValueOf2.getClass();
                                str13.getClass();
                                String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str9), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str10), new Pair("parent_message_id", str11), new Pair("message", str12), new Pair("state", strValueOf2))));
                                string3.getClass();
                                fVar3.b.d(fVar3.b.s(str13, "message", "Dislike", i6 + 1, string3, p0.c()));
                                break;
                            default:
                                str12.getClass();
                                strValueOf2.getClass();
                                str13.getClass();
                                String string4 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str9), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str10), new Pair("parent_message_id", str11), new Pair("message", str12), new Pair("state", strValueOf2))));
                                string4.getClass();
                                fVar3.b.d(fVar3.b.s(str13, "message", "Dislike", i6 + 1, string4, p0.c()));
                                break;
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 1;
        this.n = new Function0(this) { // from class: in.swiggy.android.dochatbot.viewmodels.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str2;
                int i5 = i4;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        ObservableBoolean observableBoolean = eVar.f45637k;
                        ObservableField observableField = eVar.f45636j;
                        observableBoolean.f(!observableBoolean.b);
                        eVar.f45638l.f(false);
                        boolean z = observableBoolean.b;
                        ObservableField observableField2 = eVar.f45635i;
                        if (z) {
                            observableField2.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_filled_bot));
                            observableField.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                        } else {
                            observableField2.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                            observableField.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                        }
                        in.swiggy.android.dochatbot.events.f fVar2 = eVar.f45629c;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar = eVar.f45631e;
                        String str3 = aVar != null ? aVar.f85385a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = aVar != null ? aVar.b : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = aVar != null ? aVar.f85386c : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = eVar.f45633g;
                        String strValueOf = String.valueOf(observableBoolean.b);
                        String str7 = eVar.f45628a;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar2 = eVar.f45631e;
                        String str8 = aVar2 != null ? aVar2.f85390g : null;
                        str2 = str8 != null ? str8 : "";
                        int i6 = eVar.f45630d;
                        switch (fVar2.f45521a) {
                            case 0:
                                str6.getClass();
                                strValueOf.getClass();
                                str7.getClass();
                                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str3), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str4), new Pair("parent_message_id", str5), new Pair("message", str6), new Pair("state", strValueOf))));
                                string.getClass();
                                fVar2.b.d(fVar2.b.s(str7, "message", "Like", i6 + 1, string, p0.c()));
                                break;
                            default:
                                str6.getClass();
                                strValueOf.getClass();
                                str7.getClass();
                                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str3), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str4), new Pair("parent_message_id", str5), new Pair("message", str6), new Pair("state", strValueOf))));
                                string2.getClass();
                                fVar2.b.d(fVar2.b.s(str7, "message", "Like", i6 + 1, string2, p0.c()));
                                break;
                        }
                        break;
                    default:
                        ObservableBoolean observableBoolean2 = eVar.f45637k;
                        ObservableField observableField3 = eVar.f45635i;
                        observableBoolean2.f(false);
                        ObservableBoolean observableBoolean3 = eVar.f45638l;
                        observableBoolean3.f(!observableBoolean3.b);
                        boolean z2 = observableBoolean3.b;
                        ObservableField observableField4 = eVar.f45636j;
                        if (z2) {
                            observableField4.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot_filled));
                            observableField3.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                        } else {
                            observableField4.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_down_bot));
                            observableField3.f(kVar2.f(in.swiggy.android.dochatbot.c.ic_thumbs_up_bot));
                        }
                        in.swiggy.android.dochatbot.events.f fVar3 = eVar.f45629c;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar3 = eVar.f45631e;
                        String str9 = aVar3 != null ? aVar3.f85385a : null;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String str10 = aVar3 != null ? aVar3.b : null;
                        String str11 = aVar3 != null ? aVar3.f85386c : null;
                        if (str11 == null) {
                            str11 = "";
                        }
                        String str12 = eVar.f45633g;
                        String strValueOf2 = String.valueOf(observableBoolean3.b);
                        String str13 = eVar.f45628a;
                        in.swiggy.swiggy.mxn_kit.dineout.a aVar4 = eVar.f45631e;
                        String str14 = aVar4 != null ? aVar4.f85390g : null;
                        str2 = str14 != null ? str14 : "";
                        int i7 = eVar.f45630d;
                        switch (fVar3.f45521a) {
                            case 0:
                                str12.getClass();
                                strValueOf2.getClass();
                                str13.getClass();
                                String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str9), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str10), new Pair("parent_message_id", str11), new Pair("message", str12), new Pair("state", strValueOf2))));
                                string3.getClass();
                                fVar3.b.d(fVar3.b.s(str13, "message", "Dislike", i7 + 1, string3, p0.c()));
                                break;
                            default:
                                str12.getClass();
                                strValueOf2.getClass();
                                str13.getClass();
                                String string4 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", str9), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str10), new Pair("parent_message_id", str11), new Pair("message", str12), new Pair("state", strValueOf2))));
                                string4.getClass();
                                fVar3.b.d(fVar3.b.s(str13, "message", "Dislike", i7 + 1, string4, p0.c()));
                                break;
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.h
    public final void X(in.swiggy.swiggy.mxn_kit.dineout.a aVar) {
        this.f45631e = aVar;
    }

    @Override // in.swiggy.dls.do_component_kit.utils.e
    public final void a(Exception exc) {
        in.swiggy.android.analytics.newrelic.b bVar = this.f45632f;
        if (bVar != null) {
            bVar.a("DineoutCustomHtmlParser", p0.i(new Pair("DineoutCustomHtmlParser", exc)));
        } else {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}

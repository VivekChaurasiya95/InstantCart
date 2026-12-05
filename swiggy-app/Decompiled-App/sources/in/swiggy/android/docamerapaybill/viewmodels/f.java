package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.ValidationData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.paybill.generation.compose.p;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableField A;
    public GenerateBillWidgetEntity A0;
    public final ObservableField B;
    public final ObservableBoolean C;
    public GenerateBillWidgetState C0;
    public final ObservableBoolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public final ObservableInt G;
    public final MutableLiveData H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public TextInfoV2 O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public ValidationData S;
    public String T;
    public String U;
    public final HashMap V;
    public boolean W;
    public TextInfoV2 X;
    public in.swiggy.android.analytics.interfaces.a Y;
    public String Z;
    public final ObservableField c0;
    public a c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f45456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45457e;
    public final LinkedHashMap e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.services.a f45458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f45460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f45462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f45463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f45464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f45465m;
    public final int n;
    public final int o;
    public final int p;
    public AnalyticsData p0;
    public final int q;
    public final ObservableInt r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public f(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, String str, in.swiggy.android.discovery.services.a aVar, String str2, boolean z, boolean z2, b bVar) {
        str.getClass();
        this.f45456d = cVar;
        this.f45457e = str;
        this.f45458f = aVar;
        this.f45459g = str2;
        this.f45460h = z;
        this.f45461i = z2;
        this.f45462j = bVar;
        this.f45463k = new ObservableField();
        this.f45464l = new ObservableField();
        this.f45465m = new ObservableField();
        int iN = kVar.n(in.swiggy.android.mvvm.i.default_status_bar_height);
        this.n = iN;
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_60dp);
        int iN3 = kVar.n(in.swiggy.android.dls.h.spacing_0);
        int iN4 = kVar.n(in.swiggy.android.docamerapaybill.b.dimen_20dp);
        this.o = iN4;
        this.p = kVar.n(in.swiggy.android.docamerapaybill.b.dimen_16dp);
        this.q = kVar.n(in.swiggy.android.docamerapaybill.b.dimen_8dp);
        this.r = new ObservableInt(iN4);
        this.s = new ObservableField();
        this.t = new ObservableField(Integer.valueOf(iN2));
        this.u = new ObservableField(Integer.valueOf(iN3));
        this.v = new ObservableField();
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableField();
        this.A = new ObservableField();
        this.B = new ObservableField();
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableBoolean(true);
        this.G = new ObservableInt(iN);
        this.H = new MutableLiveData();
        this.I = new ObservableBoolean(false);
        this.J = new ObservableBoolean(false);
        this.K = new ObservableField();
        this.L = new ObservableField();
        this.M = new ObservableField();
        this.N = new ObservableField();
        this.P = new ObservableField();
        this.Q = new ObservableField();
        this.R = new ObservableField();
        this.V = p0.e(new Pair("viewRxFlag", Boolean.FALSE));
        this.c0 = new ObservableField();
        Boolean bool = Boolean.TRUE;
        this.e1 = p0.i(new Pair("pay_bill_bill_input_entity_missing", bool), new Pair("pay_bill_cta_list_entity_missing", bool), new Pair("pay_bill_restaurant_info_entity_missing", bool));
    }

    public static DoTextInfoV2 R3(String str, String str2, LabelFont labelFont, String str3, TextStyleV2 textStyleV2) {
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        if (str == null || StringsKt.T(str)) {
            return new DoTextInfoV2("", in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis"), textStyleV2, false);
        }
        if (str2 == null) {
            str2 = str3;
        }
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(str2, "text_color_high_emphasis");
        if (labelFont != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)) != null && (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) != null) {
            textStyleV2 = textStyleV2L0;
        }
        return new DoTextInfoV2(str, textColorC, textStyleV2, true);
    }

    public static void W3(TextInfoV2 textInfoV2, ObservableField observableField) {
        if (textInfoV2 == null || textInfoV2.getTitle() == null) {
            return;
        }
        observableField.f(in.swiggy.android.doutils.f.a(textInfoV2));
    }

    public final String S3(String str) {
        if (str == null) {
            str = "";
        }
        String str2 = str;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f45456d;
        int iD = bVar.b.d();
        BusinessLine businessLine = BusinessLine.Dineout;
        bVar.getClass();
        businessLine.getClass();
        return in.swiggy.android.commons.utils.imageutil.g.m(iD, -1, 32, businessLine, str2, false, false, this.f45460h, this.f45461i);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    public final in.swiggy.android.analytics.gtm.c T3(boolean z) {
        String clickObjectName;
        String screenName;
        String value;
        Integer position;
        AnalyticsData analyticsData = this.p0;
        if (z) {
            if (analyticsData != null) {
                clickObjectName = analyticsData.getImpressionObjectName();
            } else {
                clickObjectName = null;
            }
        } else if (analyticsData != null) {
            clickObjectName = analyticsData.getClickObjectName();
        } else {
            clickObjectName = null;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        AnalyticsData analyticsData2 = this.p0;
        if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
            screenName = this.f45457e;
        }
        String str = screenName;
        if (clickObjectName == null) {
            clickObjectName = "paybill_outlet_switcher";
        }
        String str2 = clickObjectName;
        AnalyticsData analyticsData3 = this.p0;
        if (analyticsData3 == null || (value = analyticsData3.getValue()) == null) {
            value = "outlet_switcher_dropdown";
        }
        String str3 = value;
        AnalyticsData analyticsData4 = this.p0;
        int iIntValue = (analyticsData4 == null || (position = analyticsData4.getPosition()) == null) ? 9999 : position.intValue();
        AnalyticsData analyticsData5 = this.p0;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(iIntValue, str, str2, str3, analyticsData5 != null ? analyticsData5.getContext() : null);
        cVarF.getClass();
        return cVarF;
    }

    public final void U3(GenerateBillWidgetEntity generateBillWidgetEntity) {
        GenerateBillWidgetState generateBillWidgetState;
        GenerateBillWidgetStateConfig generateBillWidgetStateConfig;
        AnalyticsData analytics;
        String impressionObjectName;
        this.A0 = generateBillWidgetEntity;
        Object value = new in.swiggy.android.widget.paybill.generation.compose.h(generateBillWidgetEntity, false, false).f76098a.f87960a.getValue();
        p pVar = value instanceof p ? (p) value : null;
        this.H.setValue(pVar);
        boolean z = pVar != null;
        this.E.f(z);
        this.F.f(!z);
        this.G.f(z ? 0 : this.n);
        GenerateBillWidgetState currentState = generateBillWidgetEntity.getData().getCurrentState();
        GenerateBillWidgetState generateBillWidgetState2 = GenerateBillWidgetState.Received;
        if (currentState == generateBillWidgetState2 || currentState == (generateBillWidgetState = GenerateBillWidgetState.Invalid) || this.C0 == currentState) {
            return;
        }
        this.C0 = currentState;
        a aVar = this.c1;
        in.swiggy.android.docamerapaybill.analytics.a aVar2 = aVar != null ? (in.swiggy.android.docamerapaybill.analytics.a) aVar.invoke() : new in.swiggy.android.docamerapaybill.analytics.a(false);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.Y;
        if (aVar3 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        String str = this.f45457e;
        str.getClass();
        GenerateBillWidgetState currentState2 = generateBillWidgetEntity.getData().getCurrentState();
        if (currentState2 == generateBillWidgetState2 || currentState2 == generateBillWidgetState || (generateBillWidgetStateConfig = generateBillWidgetEntity.getData().getStates().get(currentState2)) == null || (analytics = generateBillWidgetStateConfig.getAnalytics()) == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) {
            return;
        }
        aVar3.a(in.swiggy.android.nux.fragments.b.u(aVar3, analytics, impressionObjectName, aVar2, str));
    }

    public final void V3(TextInfoV2 textInfoV2) {
        String title = textInfoV2 != null ? textInfoV2.getTitle() : null;
        ObservableField observableField = this.P;
        if (title == null || StringsKt.T(title)) {
            observableField.f(new DoTextInfoV2(4, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, (TextStyleV2) null, ""));
        } else {
            observableField.f(new DoTextInfoV2(title, in.swiggy.android.dlsutils.e.c(textInfoV2 != null ? textInfoV2.getColor() : null, "text_color_high_emphasis"), TextStyleV2.BODY3_NEUTRAL_MEDIUM, true));
        }
        Y3();
    }

    public final void X3(GenerateBillWidgetState generateBillWidgetState, Boolean bool) {
        generateBillWidgetState.getClass();
        GenerateBillWidgetEntity generateBillWidgetEntity = this.A0;
        if (generateBillWidgetEntity == null) {
            return;
        }
        U3(GenerateBillWidgetEntity.copy$default(generateBillWidgetEntity, GenerateBillWidgetData.copy$default(generateBillWidgetEntity.getData(), null, null, null, null, generateBillWidgetState, null, bool != null ? bool.booleanValue() : generateBillWidgetEntity.getData().getHideCancelButton(), 47, null), null, 2, null));
    }

    public final void Y3() {
        int i2;
        if (this.J.b) {
            DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) this.P.b;
            i2 = (doTextInfoV2 == null || !doTextInfoV2.f79603d) ? this.p : this.q;
        } else {
            i2 = this.o;
        }
        this.r.f(i2);
    }

    public final void Z3(long j2) {
        TextInfoV2 textInfoV2;
        this.X = this.O;
        this.W = false;
        ValidationData validationData = this.S;
        if (validationData == null) {
            textInfoV2 = null;
        } else if (j2 < validationData.getMinAllowed()) {
            String minValidationInfo = validationData.getMinValidationInfo();
            TextInfoV2 textInfoV3 = this.X;
            textInfoV2 = new TextInfoV2(minValidationInfo, "color_negative", textInfoV3 != null ? textInfoV3.getFont() : null, 24);
        } else if (j2 > validationData.getMaxAllowed()) {
            String maxValidationInfo = validationData.getMaxValidationInfo();
            TextInfoV2 textInfoV4 = this.X;
            textInfoV2 = new TextInfoV2(maxValidationInfo, "color_negative", textInfoV4 != null ? textInfoV4.getFont() : null, 24);
        } else {
            this.W = true;
            textInfoV2 = null;
        }
        if (this.J.b) {
            V3(textInfoV2);
        } else {
            if (textInfoV2 == null) {
                textInfoV2 = this.O;
            }
            this.X = textInfoV2;
            V3(null);
            W3(this.X, this.N);
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.n(this.W);
    }
}

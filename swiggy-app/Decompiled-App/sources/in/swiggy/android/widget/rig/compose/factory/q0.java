package in.swiggy.android.widget.rig.compose.factory;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.rig.compose.kit.v1;
import in.swiggy.android.widget.rig.compose.kit.y1;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 extends in.swiggy.android.widget.compose.kit.o {
    public boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f77560a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.richnotification.internal.builder.d f77562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d f77563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.compose.factory.a f77564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.searchresults.guidedsearch.d f77565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f77568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f77569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f77570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f77571m;
    public final Map n;
    public final Function0 o;
    public final Restaurant p;
    public final in.swiggy.android.listingkit.handlers.a q;
    public final LinkedHashMap r;
    public final ArrayList s;
    public final v1 t;
    public final RestaurantEntity u;
    public final com.google.android.gms.measurement.internal.v v;
    public final kotlinx.coroutines.flow.e0 w;
    public boolean x;
    public LambdaSubscriber y;
    public boolean z;

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public q0(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r47v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static final JSONObject h(PriceComparisonCommsItem priceComparisonCommsItem) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String identifier = priceComparisonCommsItem.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, identifier);
        PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
        String text = textbox != null ? textbox.getText() : null;
        jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, text != null ? text : "");
        return jSONObject;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.analytics.attribution.b bVar2;
        String clickObjectName;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        bVar.getClass();
        if (!this.x && ((Boolean) this.o.invoke()).booleanValue() && bVar.equals(y1.f77850a)) {
            Restaurant restaurant = this.p;
            boolean zQ = restaurant.q();
            AnalyticsData analyticsData = this.b;
            if (zQ && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && (title = orderabilityCommunication.getTitle()) != null) {
                String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                String str = restaurant.mId;
                String text = title.getText();
                Map mapQ = androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()));
                in.swiggy.android.analytics.interfaces.a aVar = this.f77566h;
                aVar.d(aVar.i(screenName, "click-dish-preorder-comm", str, null, text, mapQ));
            }
            new d(this).onClick();
            if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                i(analyticsData, clickObjectName, false, this.f77570l);
            }
            if (this.f77560a.getData().getCta() != null || (bVar2 = this.f77561c) == null) {
                return;
            }
            this.f77566h.k(bVar2);
        }
    }

    public final String g(String str) {
        String str2;
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(this.p.isPromoted)));
        RIGEntity rIGEntity = this.f77560a;
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(strJ, "widget_name", id);
        Map map = this.f77571m;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strB = in.swiggy.android.searchutils.c.d(strB, "tab_name", str2);
        }
        return in.swiggy.android.searchutils.c.d(strB, "rig_title", rIGEntity.getData().getDishGroupTitle());
    }

    public final void i(AnalyticsData analyticsData, String str, boolean z, boolean z2) {
        HighPriorityMetaData highPriorityMetaData;
        String screenName = analyticsData.getScreenName();
        if (screenName == null) {
            return;
        }
        String value = analyticsData.getValue();
        if (value == null) {
            value = "-";
        }
        String str2 = value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String strG = g(analyticsData.getContext());
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f77566h.s(screenName, str, str2, iIntValue, strG, extraData);
        in.swiggy.android.analytics.interfaces.a aVar = this.f77566h;
        if (z2) {
            Restaurant restaurant = this.p;
            RIGEntity rIGEntity = this.f77560a;
            com.google.android.gms.measurement.internal.v vVar = this.v;
            if (z) {
                cVarS.getClass();
                RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.r(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            } else {
                cVarS.getClass();
                RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.b(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            }
        }
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.x || this.y != null) {
            return;
        }
        this.y = this.f77565g.f(this.p, new in.swiggy.android.widget.restaurant.commons.i(7));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData;
        String impressionObjectName;
        if (this.x || !((Boolean) this.o.invoke()).booleanValue() || (analyticsData = this.b) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        i(analyticsData, impressionObjectName, true, this.f77570l);
    }

    public final String o() {
        RIGEntity rIGEntity = this.f77560a;
        String id = rIGEntity.getData().getId();
        if (id != null) {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id != null) {
                return id;
            }
        }
        String widgetId = rIGEntity.getWidgetId();
        String str = StringsKt.T(widgetId) ? null : widgetId;
        return str == null ? defpackage.w.k("rig_", this.p.mId) : str;
    }
}

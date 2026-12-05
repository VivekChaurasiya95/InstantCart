package in.swiggy.android.widget.rig.compose.factory;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigOptimisedComposeViewModel$_itemFlow$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.rig.compose.kit.n, Unit> {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r rVar;
        String str;
        Integer position;
        TextMessage title;
        in.swiggy.android.widget.rig.compose.kit.n nVar = (in.swiggy.android.widget.rig.compose.kit.n) obj;
        nVar.getClass();
        u uVar = (u) this.receiver;
        AnalyticsData analyticsData = uVar.b;
        if (!uVar.E && ((Boolean) uVar.t.invoke()).booleanValue()) {
            int iIntValue = 0;
            iIntValue = 0;
            if (nVar.equals(in.swiggy.android.widget.rig.compose.kit.u.f77821a)) {
                Restaurant restaurant = uVar.u;
                if (!uVar.G && restaurant.q()) {
                    OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                    if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null) {
                        uVar.G = true;
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication2 != null && (title = orderabilityCommunication2.getTitle()) != null) {
                            in.swiggy.android.analytics.interfaces.a aVar = uVar.f77586j;
                            aVar.a(aVar.i(analyticsData != null ? analyticsData.getScreenName() : null, "impression-dish-preorder-comm", restaurant.mId, null, title.getText(), androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()))));
                        }
                    }
                }
            } else if (nVar.equals(in.swiggy.android.widget.rig.compose.kit.r.f77786a)) {
                ArrayList arrayList = uVar.y;
                if (!uVar.H) {
                    if (arrayList.size() + (uVar.A == null ? 0 : 1) + (uVar.B == null ? 0 : 1) > 1 && (rVar = (r) CollectionsKt.d0(arrayList)) != null && (str = (String) rVar.f77573c.invoke()) != null) {
                        uVar.H = true;
                        in.swiggy.android.analytics.interfaces.a aVar2 = uVar.f77586j;
                        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                        String value = analyticsData != null ? analyticsData.getValue() : null;
                        if (value == null) {
                            value = "";
                        }
                        String str2 = value;
                        if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                            iIntValue = position.intValue();
                        }
                        aVar2.a(aVar2.s(screenName, "impression-horizontal-end", str2, iIntValue, str, uVar.v));
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MroCartEntry mroCartEntry;
        List list;
        MroCartContext context;
        q8 q8Var = ((pb) this.receiver).v;
        in.swiggy.android.analytics.interfaces.a aVar = q8Var.f35455e;
        k9 k9Var = (k9) q8Var.f35458h.getValue();
        if (k9Var instanceof j9) {
            ArrayList arrayListA = q8Var.a();
            MroCartScope.Companion companion = MroCartScope.INSTANCE;
            MroCartEntry mroCartEntry2 = (MroCartEntry) CollectionsKt.firstOrNull(arrayListA);
            MroCartScope mroCartScopeFromScopeValue = companion.fromScopeValue((mroCartEntry2 == null || (context = mroCartEntry2.getContext()) == null) ? null : context.getScope());
            if (arrayListA.size() > 1) {
                list = arrayListA;
                if (mroCartScopeFromScopeValue != MroCartScope.MRO) {
                    list = arrayListA;
                    if (mroCartScopeFromScopeValue != MroCartScope.AIP) {
                        list = null;
                    }
                }
            } else {
                list = null;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
            String strB0 = list.size() > 1 ? CollectionsKt.b0(list, CLConstants.SALT_DELIMETER, null, null, new a8(4), 30) : null;
            if (strB0 != null && !Intrinsics.e(q8Var.t, strB0)) {
                q8.g(q8Var, "impression-cart", list, 2);
                q8Var.t = strB0;
            }
        } else if ((k9Var instanceof f9) && (mroCartEntry = (MroCartEntry) CollectionsKt.p0(q8Var.a())) != null && q8Var.b.isMultiCartEnabledForScope(mroCartEntry.getContext().getScope())) {
            String strM = defpackage.w.m(mroCartEntry.getContext().getScope(), ":", mroCartEntry.getContext().getRestaurantId());
            if (!Intrinsics.e(q8Var.s, strM)) {
                aVar.a(aVar.t("menu", "impression-cart", null, 9999));
                q8Var.s = strM;
            }
        }
        return Unit.f87273a;
    }
}

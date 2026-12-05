package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class kb implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35160a;
    public final /* synthetic */ pb b;

    public /* synthetic */ kb(pb pbVar, int i2) {
        this.f35160a = i2;
        this.b = pbVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f35160a;
        pb pbVar = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                jd jdVar = pbVar.Z;
                if ((!jdVar.f35126c || jdVar.f35131h) && jdVar.f35127d.getValue() == null) {
                    pbVar.O.a(jg.f35138a);
                }
                return Unit.f87273a;
            case 1:
                int i3 = pb.D3;
                pbVar.B4();
                return Unit.f87273a;
            case 2:
                boolean z = ((k9) obj) instanceof f9;
                if (pbVar.j3 == z) {
                    return Unit.f87273a;
                }
                pbVar.j3 = z;
                pbVar.B4();
                return Unit.f87273a;
            case 3:
                pbVar.M2 = 0;
                ((androidx.compose.runtime.w2) pbVar.e2).setValue(0);
                ((androidx.compose.runtime.w2) pbVar.c2).setValue(null);
                ((androidx.compose.runtime.w2) pbVar.d2).setValue(null);
                ((androidx.compose.runtime.w2) pbVar.Z1).setValue(Boolean.TRUE);
                pbVar.Q2 = false;
                kotlinx.coroutines.flow.q0 q0Var = pbVar.n2;
                ld ldVar = new ld(15, false, false, false);
                q0Var.getClass();
                q0Var.l(null, ldVar);
                kotlinx.coroutines.flow.q0 q0Var2 = pbVar.p2;
                Boolean bool = Boolean.FALSE;
                q0Var2.getClass();
                q0Var2.l(null, bool);
                pbVar.o4();
                pbVar.y1.j();
                pbVar.Y3();
                return Unit.f87273a;
            default:
                q8 q8Var = pbVar.v;
                in.swiggy.android.dishkit.b0 b0Var = (in.swiggy.android.dishkit.b0) ((in.swiggy.android.commons.utils.l) obj).a();
                if (Intrinsics.e(b0Var, in.swiggy.android.dishkit.x.f43899a)) {
                    z7 z7Var = q8Var.f35457g;
                    kotlinx.coroutines.flow.q0 q0Var3 = z7Var.f35978k;
                    Object value = q0Var3.getValue();
                    l9 l9Var = value instanceof l9 ? (l9) value : null;
                    if (l9Var != null) {
                        int i4 = z7Var.F + 1;
                        z7Var.F = i4;
                        String str = l9Var.f35206a;
                        String str2 = l9Var.b;
                        TextColor textColor = l9Var.f35208d;
                        TextColor textColor2 = l9Var.f35209e;
                        textColor.getClass();
                        textColor2.getClass();
                        q0Var3.l(null, new l9(str, str2, i4, textColor, textColor2));
                        z7Var.n("impression-toast-cart-reject", true);
                    }
                } else if (Intrinsics.e(b0Var, in.swiggy.android.dishkit.z.f43901a)) {
                    q8Var.f35457g.D = true;
                } else if (Intrinsics.e(b0Var, in.swiggy.android.dishkit.y.f43900a)) {
                    z7 z7Var2 = q8Var.f35457g;
                    z7Var2.D = false;
                    z7Var2.h();
                } else if (b0Var instanceof in.swiggy.android.dishkit.a0) {
                    in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar = ((in.swiggy.android.dishkit.a0) b0Var).f43863a;
                    int i5 = pb.D3;
                    in.swiggy.android.tejas.feature.menu.cartreject.model.c cVarA = bVar.a().a();
                    if (cVarA != null) {
                        TextMessage textMessageA = cVarA.a();
                        String text = textMessageA != null ? textMessageA.getText() : null;
                        if (text == null) {
                            text = "";
                        }
                        String str3 = text;
                        if (!StringsKt.T(str3)) {
                            AnalyticsData analyticsData = bVar.getAnalyticsData();
                            Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                            if (extraData == null || extraData.isEmpty()) {
                                extraData = null;
                            }
                            if (extraData == null) {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                RequestContextMetadata contextMetadata = bVar.getContextMetadata();
                                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                                String widgetId = bVar.getWidgetId();
                                aVar.getClass();
                                extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                            }
                            Map<String, String> map = extraData;
                            TextMessage textMessageB = cVarA.b();
                            String text2 = textMessageB != null ? textMessageB.getText() : null;
                            TextMessage textMessageA2 = cVarA.a();
                            TextColor textColorG = b8.g(textMessageA2 != null ? textMessageA2.getColor() : null);
                            TextMessage textMessageB2 = cVarA.b();
                            ye yeVar = new ye(str3, text2, map, textColorG, b8.g(textMessageB2 != null ? textMessageB2.getColor() : null));
                            q8Var.getClass();
                            z7 z7Var3 = q8Var.f35457g;
                            Restaurant restaurant = z7Var3.p;
                            if (restaurant != null) {
                                z7Var3.b(restaurant, yeVar);
                            }
                        }
                    }
                } else if (b0Var != null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
        }
    }
}

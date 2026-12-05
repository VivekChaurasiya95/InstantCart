package in.swiggy.android.composer.feature.voiceSearch.ui;

import androidx.compose.animation.c0;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.o;
import androidx.compose.foundation.lazy.l;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.ui.q;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.address.ui.editaddressV2.j;
import in.swiggy.address.ui.editaddressV2.k;
import in.swiggy.android.dosplitbill.data.model.Contact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38974a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38975c;

    public /* synthetic */ a(List list, Function1 function1, int i2) {
        this.f38974a = i2;
        this.b = list;
        this.f38975c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38974a;
        final Function1 function1 = this.f38975c;
        final List list = this.b;
        l lVar = (l) obj;
        switch (i2) {
            case 0:
                lVar.getClass();
                lVar.n(list.size(), null, new j(list, 11), new androidx.compose.runtime.internal.f(new k(list, function1, list, 4), true, 2039820996));
                break;
            default:
                lVar.getClass();
                final in.swiggy.android.dosplitbill.presentation.ui.b bVar = new in.swiggy.android.dosplitbill.presentation.ui.b(2);
                lVar.n(list.size(), new Function1<Integer, Object>() { // from class: in.swiggy.android.dosplitbill.presentation.ui.components.SelectedContactsRowKt$SelectedContactsRow$lambda$0$0$0$0$$inlined$items$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return bVar.invoke(list.get(((Number) obj2).intValue()));
                    }
                }, new Function1<Integer, Object>() { // from class: in.swiggy.android.dosplitbill.presentation.ui.components.SelectedContactsRowKt$SelectedContactsRow$lambda$0$0$0$0$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        list.get(((Number) obj2).intValue());
                        return null;
                    }
                }, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.dosplitbill.presentation.ui.components.SelectedContactsRowKt$SelectedContactsRow$lambda$0$0$0$0$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int i3;
                        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj2;
                        int iIntValue = ((Number) obj3).intValue();
                        m mVar = (m) obj4;
                        int iIntValue2 = ((Number) obj5).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i3 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
                        } else {
                            i3 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i3 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                        }
                        i0 i0Var = (i0) mVar;
                        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
                            Contact contact = (Contact) list.get(iIntValue);
                            i0Var.j0(-297513029);
                            Object objU = i0Var.U();
                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = t.p(Boolean.FALSE);
                                i0Var.t0(objU);
                            }
                            h1 h1Var = (h1) objU;
                            String str = contact.f47278a;
                            Object objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = new SelectedContactsRowKt$SelectedContactsRow$1$1$1$1$2$1$1(h1Var, null);
                                i0Var.t0(objU2);
                            }
                            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU2);
                            q qVarA = androidx.compose.foundation.lazy.d.a(dVar, androidx.compose.animation.core.c.h(1.0f, 1500.0f, null, 4), androidx.compose.animation.core.c.i(200, 0, null, 6), 1);
                            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                            w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                            Object objU3 = i0Var.U();
                            if (objU3 == w0Var) {
                                objU3 = e.f47325a;
                                i0Var.t0(objU3);
                            }
                            o.f(zBooleanValue, qVarA, c0.o(w1VarI, (Function1) objU3).a(c0.e(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), 2)), null, null, androidx.compose.runtime.internal.g.d(-818423301, new f(contact, function1), i0Var), i0Var, 1572864, 24);
                            i0Var.s(false);
                        } else {
                            i0Var.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -632812321));
                break;
        }
        return Unit.f87273a;
    }
}

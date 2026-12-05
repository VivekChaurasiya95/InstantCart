package in.swiggy.address.formV2.ui.common;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.compose.search.core.i;
import in.swiggy.android.compose.search.core.q;
import in.swiggy.android.compose.search.core.u;
import in.swiggy.android.composer.common.genericpermission.data.DialogDismissAction;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.feature.userConsent.ui.EventType;
import in.swiggy.android.feature.userConsent.ui.PopUpType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28217a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ d(int i2, Function1 function1) {
        this.f28217a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28217a;
        in.swiggy.android.widget.entity.masthead.compose.kit.d dVar = in.swiggy.android.widget.entity.masthead.compose.kit.d.f71309a;
        u uVar = u.f36146a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(in.swiggy.address.formV2.statemanagers.common.b.f27970a);
                return Unit.f87273a;
            case 1:
                function1.invoke(AddressFromAnalyticsActions.DISMISS);
                return Unit.f87273a;
            case 2:
                function1.invoke(AddressFromAnalyticsActions.DISMISS);
                return Unit.f87273a;
            case 3:
                function1.invoke(in.swiggy.address.v5.ui.errorDialog.data.a.f29034a);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar != null) {
                    return (in.swiggy.klytics.model.output.g) function1.invoke(new in.swiggy.klytics.eventObjects.mysuper.a((in.swiggy.klytics.transformer.c) gVar.b));
                }
                Intrinsics.l("core");
                throw null;
            case 5:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 != null) {
                    return (in.swiggy.klytics.model.output.g) function1.invoke(new in.swiggy.klytics.eventObjects.iplevents.a((in.swiggy.klytics.transformer.c) gVar2.b));
                }
                Intrinsics.l("core");
                throw null;
            case 6:
                function1.invoke(in.swiggy.android.compose.instamart.error.d.f33149a);
                return Unit.f87273a;
            case 7:
                function1.invoke(in.swiggy.android.compose.instamart.error.c.f33148a);
                return Unit.f87273a;
            case 8:
                function1.invoke(uVar);
                return Unit.f87273a;
            case 9:
                function1.invoke(q.f36138a);
                return Unit.f87273a;
            case 10:
                function1.invoke(uVar);
                return Unit.f87273a;
            case 11:
                function1.invoke(uVar);
                return Unit.f87273a;
            case 12:
                function1.invoke(i.f36112a);
                return Unit.f87273a;
            case 13:
                function1.invoke(DialogDismissAction.DISMISS);
                return Unit.f87273a;
            case 14:
                function1.invoke(DialogDismissAction.DISMISS);
                return Unit.f87273a;
            case 15:
                function1.invoke(ClonedAppScreenState.SCREEN_SUBMIT_RESPONSE);
                return Unit.f87273a;
            case 16:
                function1.invoke(Boolean.FALSE);
                return Unit.f87273a;
            case 17:
                function1.invoke(Boolean.TRUE);
                return Unit.f87273a;
            case 18:
                function1.invoke(Boolean.FALSE);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                function1.invoke(Boolean.FALSE);
                return Unit.f87273a;
            case 20:
                function1.invoke(Boolean.TRUE);
                return Unit.f87273a;
            case 21:
                function1.invoke(in.swiggy.android.dosplitbill.presentation.mvi.a.f47284a);
                return Unit.f87273a;
            case 22:
                function1.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.STOP_SHARING, EventType.IMPRESSION));
                return Unit.f87273a;
            case 23:
                function1.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.START_SHARING, EventType.IMPRESSION));
                return Unit.f87273a;
            case 24:
                function1.invoke(in.swiggy.android.widget.compact.item.v2.compose.kit.b.f69794a);
                return Unit.f87273a;
            case 25:
                function1.invoke(in.swiggy.android.widget.compact.item.v2.compose.kit.c.f69795a);
                return Unit.f87273a;
            case 26:
                function1.invoke(in.swiggy.android.widget.compact.item.v2.compose.kit.a.f69793a);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                function1.invoke(dVar);
                return Unit.f87273a;
            default:
                function1.invoke(dVar);
                return Unit.f87273a;
        }
    }
}

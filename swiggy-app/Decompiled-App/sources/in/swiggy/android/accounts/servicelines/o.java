package in.swiggy.android.accounts.servicelines;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.InstamartProductDescriptionActivity;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.addresskit.models.IacPnPayload;
import in.swiggy.android.addresskit.models.NudgeActionTarget;
import in.swiggy.android.addresskit.models.NudgeActionType;
import in.swiggy.android.addresskit.models.NudgeActions;
import in.swiggy.android.apputils.e0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.mvvm.viewmodels.g0;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29653a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29653a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                return Unit.f87273a;
            case 5:
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                int i2 = InstamartProductDescriptionActivity.B;
                return new in.swiggy.android.feature.search.instamart.c();
            case 11:
                int i3 = SettingsUpdateActivity.E;
                return new g0();
            case 12:
                return Unit.f87273a;
            case 13:
                return IacPnPayload._childSerializers$_anonymous_();
            case 14:
                return NudgeActionTarget._init_$_anonymous_();
            case 15:
                return NudgeActionType._init_$_anonymous_();
            case 16:
                return NudgeActions._childSerializers$_anonymous_();
            case 17:
                return NudgeActions._childSerializers$_anonymous_$0();
            case 18:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar.b;
                cVar.getClass();
                return cVar.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-nps-crouton", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar2.getClass();
                return cVar2.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-logout", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 20:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar3 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar3.b;
                cVar3.getClass();
                return cVar3.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-refer-and-earn", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 21:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar4 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar4 = (in.swiggy.klytics.transformer.c) gVar4.b;
                cVar4.getClass();
                return cVar4.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-refer-and-earn", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 22:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar5 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar5 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar5 = (in.swiggy.klytics.transformer.c) gVar5.b;
                cVar5.getClass();
                return cVar5.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "past_order_fab", "-", 9999L, "-", new in.swiggy.klytics.model.input.e(p0.c())));
            case 23:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar6 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar6 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar6 = (in.swiggy.klytics.transformer.c) gVar6.b;
                cVar6.getClass();
                return cVar6.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-swiggy-money", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 24:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar7 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar7 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar7 = (in.swiggy.klytics.transformer.c) gVar7.b;
                cVar7.getClass();
                return cVar7.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "past_order_fab", "-", 9999L, "-", new in.swiggy.klytics.model.input.e(p0.c())));
            case 25:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar8 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar8 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar8 = (in.swiggy.klytics.transformer.c) gVar8.b;
                cVar8.getClass();
                return cVar8.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-payments-and-refunds-notification-shown", "-", 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 26:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return f0.b("{\"strip_flip_max_count\":0,\"tooltip_image_asset\":\"android/static-assets/images/toingTooltip.png\",\"tooltip_max_lifetime_shows\":2}", new e0(0, "android/static-assets/images/3xratio.png", 2));
            case 28:
                return new in.swiggy.android.networkutils.d();
            default:
                return Unit.f87273a;
        }
    }

    public /* synthetic */ o(int i2) {
        this.f29653a = i2;
    }
}

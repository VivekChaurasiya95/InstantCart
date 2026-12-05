package in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable;

import android.os.Handler;
import android.os.Looper;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.swiggylynx.plugin.payment.walletplugin.GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeWebViewWithParams.CloseWebViewWithParamsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.f;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getUnreadConversationData.GetUnreadConversationsPayloadData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getUnreadConversationData.UnreadConversationsData$$serializer;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.instamart.IMInitPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.mediapicker.AndroidMediaUploadRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationCollectionPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationDishItem$$serializer;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationRestaurantPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationRestaurantPayload$$serializer;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.PermissionStatus;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.PermissionStatusResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.d;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PendingPaymentRequestParams;
import in.swiggy.android.swiggylynx.state.IMCartResponseResult;
import in.swiggy.android.swiggylynx.state.IMCartResponseStatus;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.swiggylynx.ui.h;
import in.swiggy.android.swiggylynx.ui.k;
import in.swiggy.android.swiggylynx.utils.FullScreenWhitelistedData;
import in.swiggy.android.swiggylynx.utils.FullScreenWhitelistedWebView$$serializer;
import in.swiggy.android.swiggylynx.utils.SwiggyDomainsConfig;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65639a;

    public /* synthetic */ a(int i2) {
        this.f65639a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f65639a) {
            case 0:
                IsUpiAvailableResponsePayload.Companion companion = IsUpiAvailableResponsePayload.Companion;
                return new e(z1.f88597a, 0);
            case 1:
                GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.Companion companion2 = GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.Companion;
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, z1Var);
            case 2:
                return Unit.f87273a;
            case 3:
                f fVar = i.Companion;
                return Boolean.FALSE;
            case 4:
                CloseWebViewWithParamsRequestPayload.Companion companion3 = CloseWebViewWithParamsRequestPayload.Companion;
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, z1Var2);
            case 5:
                GetUnreadConversationsPayloadData.Companion companion4 = GetUnreadConversationsPayloadData.Companion;
                return new e(UnreadConversationsData$$serializer.INSTANCE, 0);
            case 6:
                IMInitPayload.Companion companion5 = IMInitPayload.Companion;
                z1 z1Var3 = z1.f88597a;
                return new e(new h0(z1Var3, z1Var3), 0);
            case 7:
                IMInitPayload.Companion companion6 = IMInitPayload.Companion;
                z1 z1Var4 = z1.f88597a;
                return new r0(z1Var4, z1Var4);
            case 8:
                AndroidMediaUploadRequestPayload.Companion companion7 = AndroidMediaUploadRequestPayload.Companion;
                return new e(z1.f88597a, 0);
            case 9:
                AndroidMediaUploadRequestPayload.Companion companion8 = AndroidMediaUploadRequestPayload.Companion;
                return new e(z1.f88597a, 0);
            case 10:
                AndroidMediaUploadRequestPayload.Companion companion9 = AndroidMediaUploadRequestPayload.Companion;
                return new e(z1.f88597a, 0);
            case 11:
                CurationCollectionPayload.Companion companion10 = CurationCollectionPayload.Companion;
                return new e(j.x(CurationRestaurantPayload$$serializer.INSTANCE), 0);
            case 12:
                CurationRestaurantPayload.Companion companion11 = CurationRestaurantPayload.INSTANCE;
                return new e(j.x(CurationDishItem$$serializer.INSTANCE), 0);
            case 13:
                return PermissionStatus._init_$_anonymous_();
            case 14:
                PermissionStatusResponsePayload.Companion companion12 = PermissionStatusResponsePayload.Companion;
                return PermissionStatus.INSTANCE.serializer();
            case 15:
                return p0.e(new Pair(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.swiggylynx.f.custom_intent_item)));
            case 16:
                PendingPaymentRequestParams.Companion companion13 = PendingPaymentRequestParams.INSTANCE;
                z1 z1Var5 = z1.f88597a;
                return new r0(z1Var5, z1Var5);
            case 17:
                PendingPaymentRequestParams.Companion companion14 = PendingPaymentRequestParams.INSTANCE;
                z1 z1Var6 = z1.f88597a;
                return new r0(z1Var6, z1Var6);
            case 18:
                PendingPaymentRequestParams.Companion companion15 = PendingPaymentRequestParams.INSTANCE;
                z1 z1Var7 = z1.f88597a;
                return new r0(z1Var7, z1Var7);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                IMCartResponseResult.Companion companion16 = IMCartResponseResult.Companion;
                return IMCartResponseStatus.INSTANCE.serializer();
            case 20:
                return IMCartResponseStatus._init_$_anonymous_();
            case 21:
                return new Handler(Looper.getMainLooper());
            case 22:
                h hVar = LynxActivity.Companion;
                return Unit.f87273a;
            case 23:
                h hVar2 = LynxActivity.Companion;
                return Unit.f87273a;
            case 24:
                h hVar3 = LynxActivity.Companion;
                return new in.swiggy.android.swiggylynx.ui.i();
            case 25:
                h hVar4 = LynxActivity.Companion;
                return new k();
            case 26:
                WhitelistedDeeplinkDomainConfig.Companion companion17 = WhitelistedDeeplinkDomainConfig.Companion;
                return new e(z1.f88597a, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Long.valueOf(j.U(-1L, "0"));
            case 28:
                FullScreenWhitelistedData.Companion companion18 = FullScreenWhitelistedData.Companion;
                return new e(FullScreenWhitelistedWebView$$serializer.INSTANCE, 0);
            default:
                SwiggyDomainsConfig.Companion companion19 = SwiggyDomainsConfig.Companion;
                return new e(z1.f88597a, 0);
        }
    }
}

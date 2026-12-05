package com.google.accompanist.drawablepainter;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import androidx.appcompat.app.v;
import androidx.appcompat.view.f;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.data.d0;
import com.moengage.core.internal.model.storage.StorageEncryptionState;
import com.moengage.core.internal.rest.e;
import com.moengage.pushbase.model.action.NavigationAction;
import com.moengage.pushbase.model.action.g;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16524a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f16524a = i2;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKey;
        int i2 = this.f16524a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new androidx.vectordrawable.graphics.drawable.c((c) obj, 1);
            case 1:
                return (Bitmap) ((com.mixpanel.android.sessionreplay.tracking.a) obj).f23796a.poll();
            case 2:
                return "Core_SessionHandler onNotificationClicked() : Source: " + ((com.moengage.core.internal.model.analytics.c) obj);
            case 3:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl addUniversalLinkClick(): " + ((com.moengage.campaigns.core.internal.repository.entity.ulink.a) obj);
            case 4:
                return "Core_AuthenticationHandler onAuthenticationFailure() : data: " + ((e) obj);
            case 5:
                return "Core_AuthenticationHandler invalidateToken() : " + ((com.moengage.core.internal.rest.d) obj);
            case 6:
                return "Core_DataUtils getBackgroundSyncInterval() : Sync Interval: " + ((Ref$LongRef) obj).f87428a;
            case 7:
                return "Core_ReportsHandler onSyncDataFail() : updating retry count and retry reason for the batch, batchNumber: " + ((d0) obj).f24235c;
            case 8:
                com.moengage.core.internal.model.data.a aVar = (com.moengage.core.internal.model.data.a) obj;
                return "Core_ReportsHandler onSyncDataFail() : updating retry count and retry reason for the batch, retry count: " + aVar.f24221c + ", reasons: " + aVar.f24222d;
            case 9:
                ((v) obj).getClass();
                return "Core_SyncHandler onAppClose() : ";
            case 10:
                return "Core_UserAttributeHandler cacheAttribute() : Will cache attribute: " + ((com.moengage.core.internal.model.database.entity.a) obj);
            case 11:
                return "Core_CrashExceptionHandler uncaughtException(): " + ((Thread) obj).getName();
            case 12:
                return "Core_ActionNotifier onUserAttributeTracked() : Data: " + ((com.moengage.core.internal.collection.impl.a) obj);
            case 13:
                return "Core_MigrationHandler migrateDatabase() : previous state " + ((StorageEncryptionState) obj);
            case 14:
                ((v) obj).getClass();
                return "Core_BaseDao update() : ";
            case 15:
                String str = (String) ((io.ktor.client.plugins.api.c) obj).b;
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                KeyStore.Entry entry = keyStore.getEntry(str, null);
                KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
                if (secretKeyEntry != null && (secretKey = secretKeyEntry.getSecretKey()) != null) {
                    return secretKey;
                }
                KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY);
                keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(false).build());
                SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
                secretKeyGenerateKey.getClass();
                return secretKeyGenerateKey;
            case 16:
                StringBuilder sb = new StringBuilder("Core_CoreUtility verifyClassOnPath() : One of the ");
                String string = Arrays.toString((String[]) obj);
                string.getClass();
                sb.append(string);
                sb.append(" not found.");
                return sb.toString();
            case 17:
                ((com.moengage.core.internal.b) obj).getClass();
                return "PushAmp_6.3.0_ResponseParser processSuccessResponse() : ";
            case 18:
                return "PushBase_9.5.0_BigPictureNotificationBuilder  getAnimatedImageFile() : " + ((Throwable) obj).getMessage();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((com.moengage.pushbase.internal.d) obj).getClass();
                return "PushBase_9.5.0_ConditionValidator canShowPushNotificationInCurrentState() : Check if notification can be shown in current state.";
            case 20:
                return "PushBase_9.5.0_NotificationBuilder addAutoDismissIfAny() : Dismiss time: " + ((com.moengage.pushbase.model.d) ((f) obj).f370d).f24762j.f24728g;
            case 21:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : Action " + ((NavigationAction) obj);
            case 22:
                return "RichPush_6.4.1_DefaultActionUpdater updateNavigationAction() : Navigation Action: " + ((g) obj);
            case 23:
                return "RichPush_6.4.1_DefaultActionUpdater updateCouponActionInPayload() : Coupon Action: " + ((com.moengage.pushbase.model.action.d) obj);
            case 24:
                return "RichPush_6.4.1_IntentActionHandler handleAction(): will process ".concat((String) ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj).f73383c);
            case 25:
                return "RichPush_6.4.1_IntentActionHandler handleProgressUpdateAction(): " + ((Bundle) obj).getString("gcm_campaign_id");
            case 26:
                return "RichPush_6.4.1_CarouselBuilder downloadAndSaveImages() : Download complete, success count: " + ((int[]) obj)[0];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "RichPush_6.4.1_CarouselBuilder buildSimpleCarousel() : Template: " + ((androidx.browser.customtabs.d) ((androidx.profileinstaller.a) ((com.moengage.richnotification.internal.builder.d) obj).b).f11314g);
            case 28:
                return "RichPush_6.4.1_CarouselBuilder removeFailedImagesFromPayload() : Updated Rich push payload: " + ((JSONObject) obj);
            default:
                return "RichPush_6.4.1_CarouselBuilder buildAutoStartCarousel() : Building Card: " + ((com.moengage.richnotification.internal.models.a) obj);
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f16524a = i2;
        this.b = obj;
    }
}

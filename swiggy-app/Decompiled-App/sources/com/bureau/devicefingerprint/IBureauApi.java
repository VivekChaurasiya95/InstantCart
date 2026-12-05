package com.bureau.devicefingerprint;

import android.app.Activity;
import androidx.annotation.Keep;
import com.bureau.base.h;
import com.bureau.base.models.BureauConfig;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0011H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0011H&¢\u0006\u0004\b\u001a\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/bureau/devicefingerprint/IBureauApi;", "", "Lcom/bureau/base/models/BureauConfig;", PaymentConstants.Category.CONFIG, "Landroid/app/Activity;", "activity", "init", "(Lcom/bureau/base/models/BureauConfig;Landroid/app/Activity;)Lcom/bureau/devicefingerprint/IBureauApi;", "", "isInitialized", "()Z", "Lcom/bureau/base/h;", "module", "Lcom/bureau/devicefingerprint/BureauAPI;", "addModule", "(Lcom/bureau/base/h;)Lcom/bureau/devicefingerprint/BureauAPI;", "", "", "metaInfo", "", "setMetaInfo", "(Ljava/util/Map;)V", "flow", "setFlow", "(Ljava/lang/String;)V", AnalyticsAttribute.USER_ID_ATTRIBUTE, "setUserId", "getUserId", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/bureau/devicefingerprint/tools/DataCallback;", "callback", "submit", "(Lcom/bureau/devicefingerprint/tools/DataCallback;)V", "asyncSubmit", "()Ljava/lang/String;", "Lcom/bureau/devicefingerprint/models/PayLoadCallback;", "payLoadCallback", "getPayload", "(Lcom/bureau/devicefingerprint/models/PayLoadCallback;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IBureauApi {
    @NotNull
    BureauAPI addModule(@NotNull h module);

    @NotNull
    String asyncSubmit();

    void getPayload(@NotNull PayLoadCallback payLoadCallback);

    Object getUserId(@NotNull d<? super String> dVar);

    @NotNull
    IBureauApi init(@NotNull BureauConfig config, Activity activity);

    boolean isInitialized();

    void setFlow(@NotNull String flow);

    void setMetaInfo(@NotNull Map<String, String> metaInfo);

    void setUserId(@NotNull String userId);

    void submit(@NotNull DataCallback callback);
}

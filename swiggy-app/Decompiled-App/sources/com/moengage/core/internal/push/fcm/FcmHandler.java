package com.moengage.core.internal.push.fcm;

import android.content.Context;
import androidx.annotation.Keep;
import com.moengage.core.internal.a;
import com.moengage.core.internal.model.t;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moengage/core/internal/push/fcm/FcmHandler;", "Lcom/moengage/core/internal/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "", "registerForPushToken", "(Landroid/content/Context;)V", "setupOnAppForeground", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "setup", "(Lcom/moengage/core/internal/model/t;)V", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface FcmHandler extends a {
    @Override // com.moengage.core.internal.a
    @NotNull
    /* synthetic */ List getModuleInfo();

    void registerForPushToken(@NotNull Context context);

    void setup(@NotNull t sdkInstance);

    void setupOnAppForeground(@NotNull Context context);
}

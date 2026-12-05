package com.moengage.core.internal.push.pushamp;

import android.content.Context;
import androidx.annotation.Keep;
import com.moengage.core.internal.model.t;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/moengage/core/internal/push/pushamp/PushAmpHandler;", "Lcom/moengage/core/internal/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "", "setupOnAppForeground", "(Landroid/content/Context;)V", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "setupPushAmpForBackgroundMode", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;)V", "clearData", "setup", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface PushAmpHandler extends com.moengage.core.internal.a {
    void clearData(@NotNull Context context, @NotNull t sdkInstance);

    @Override // com.moengage.core.internal.a
    @NotNull
    /* synthetic */ List getModuleInfo();

    void setup(@NotNull Context context, @NotNull t sdkInstance);

    void setupOnAppForeground(@NotNull Context context);

    void setupPushAmpForBackgroundMode(@NotNull Context context, @NotNull t sdkInstance);
}

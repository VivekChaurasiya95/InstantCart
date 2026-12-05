package in.juspay.hyper.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R*\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\t\u0010\fR&\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\r\u0010\f¨\u0006\u0011"}, d2 = {"Lin/juspay/hyper/core/JuspayCoreLib;", "", "()V", "<set-?>", "Landroid/content/Context;", "applicationContext", "getApplicationContext$annotations", "getApplicationContext", "()Landroid/content/Context;", "isAppDebuggable", "", "isAppDebuggable$annotations", "()Z", "isMultiClientIntegration", "isMultiClientIntegration$annotations", "setApplicationContext", "", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class JuspayCoreLib {

    @NotNull
    public static final JuspayCoreLib INSTANCE = new JuspayCoreLib();
    private static Context applicationContext;
    private static boolean isMultiClientIntegration;

    private JuspayCoreLib() {
    }

    public static final Context getApplicationContext() {
        return applicationContext;
    }

    public static /* synthetic */ void getApplicationContext$annotations() {
    }

    public static final boolean isAppDebuggable() {
        Context context = applicationContext;
        return (context == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    public static /* synthetic */ void isAppDebuggable$annotations() {
    }

    public static final boolean isMultiClientIntegration() {
        return isMultiClientIntegration;
    }

    public static /* synthetic */ void isMultiClientIntegration$annotations() {
    }

    @SuppressLint({"DiscouragedApi"})
    public static final void setApplicationContext(@NotNull Context applicationContext2) {
        applicationContext2.getClass();
        applicationContext = applicationContext2;
        try {
            isMultiClientIntegration = Intrinsics.e(applicationContext2.getString(applicationContext2.getResources().getIdentifier("multiclient_integration", "string", applicationContext2.getPackageName())), "true");
        } catch (Resources.NotFoundException unused) {
        }
    }
}

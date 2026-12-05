package in.swiggy.android.feature.dynamicAppIcon;

import android.content.ComponentName;
import android.content.Context;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/feature/dynamicAppIcon/LauncherIcon;", "", PayU3DS2Constants.KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "HomeIcon", "HomeIconClone", "FestiveIcon", "componentName", "Landroid/content/ComponentName;", "getComponentName", "ctx", "Landroid/content/Context;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LauncherIcon {
    HomeIcon("HomeIcon"),
    HomeIconClone("HomeIconClone"),
    FestiveIcon("FestiveIcon");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private volatile ComponentName componentName;

    @NotNull
    private final String key;

    LauncherIcon(String str) {
        this.key = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final ComponentName getComponentName(@NotNull Context ctx) {
        ComponentName componentName;
        ctx.getClass();
        ComponentName componentName2 = this.componentName;
        if (componentName2 != null) {
            return componentName2;
        }
        synchronized (this) {
            componentName = this.componentName;
            if (componentName == null) {
                componentName = new ComponentName(ctx.getPackageName(), "in.swiggy.android." + this.key);
                this.componentName = componentName;
            }
        }
        return componentName;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}

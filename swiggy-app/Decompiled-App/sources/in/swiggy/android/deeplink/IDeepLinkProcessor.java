package in.swiggy.android.deeplink;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/deeplink/IDeepLinkProcessor;", "", "matches", "", "intent", "Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "renderTarget", "", "childIntent", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getIntentFlags", "", "renderWithBottomBar", "deeplink", ""}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IDeepLinkProcessor {
    default int getIntentFlags() {
        return 603979776;
    }

    boolean matches(@NotNull Intent intent);

    @NotNull
    Intent process(@NotNull Intent intent);

    void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity);

    void renderWithBottomBar(@NotNull Intent childIntent, @NotNull AppCompatActivity activity, @NotNull String deeplink);
}

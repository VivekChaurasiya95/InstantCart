package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplink.IDeepLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0004J\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "T", "Lin/swiggy/android/deeplink/IDeepLinkResolver;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "mApp", "Landroid/app/Application;", "linkResolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/deeplink/IDeepLinkResolver;)V", "renderTarget", "", "childIntent", "Landroid/content/Intent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getCommonIntent", "callSuperRenderTarget", "getIntentForHomeActivity", "Landroid/os/Bundle;", "intent", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class HomeTabBaseLinkProcessor<T extends IDeepLinkResolver> extends BaseLinkProcessor<T> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTabBaseLinkProcessor(@NotNull Application application, @NotNull T t) {
        super(application, t);
        application.getClass();
        t.getClass();
    }

    public final void callSuperRenderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        super.renderTarget(childIntent, activity);
    }

    @NotNull
    public final Intent getCommonIntent(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        Intent intent = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent.setAction(childIntent.getAction());
        intent.setData(childIntent.getData());
        intent.putExtras(getIntentForHomeActivity(childIntent, activity));
        return intent;
    }

    @NotNull
    public abstract Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity);

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof HomeActivity) {
            ((HomeActivity) activity).onNewIntent(getCommonIntent(childIntent, activity));
        } else if (activity instanceof DeepLinkActivity) {
            super.renderTarget(getCommonIntent(childIntent, activity), activity);
        } else {
            super.renderTarget(childIntent, activity);
        }
    }
}

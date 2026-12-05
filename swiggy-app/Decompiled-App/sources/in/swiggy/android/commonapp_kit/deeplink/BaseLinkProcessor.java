package in.swiggy.android.commonapp_kit.deeplink;

import android.app.Application;
import android.app.TaskStackBuilder;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.d;
import com.facebook.appevents.j;
import com.moengage.richnotification.internal.models.g;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplink.IDeepLinkProcessor;
import in.swiggy.android.deeplink.IDeepLinkResolver;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.repositories.saveablecontexts.f;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\f\b&\u0018\u0000 0*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00011B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, d2 = {"Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplink/IDeepLinkResolver;", "T", "Lin/swiggy/android/deeplink/IDeepLinkProcessor;", "Landroid/app/Application;", "mApp", "linkResolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/deeplink/IDeepLinkResolver;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/content/Intent;", "getLoginActivityIntent", "(Landroidx/appcompat/app/AppCompatActivity;)Landroid/content/Intent;", "childIntent", "parentIntent", "", "shouldAddLoginIntent", "(Landroid/content/Intent;Landroid/content/Intent;)Z", "Lin/swiggy/android/commonapp_kit/interfaces/a;", "getApplication", "()Lin/swiggy/android/commonapp_kit/interfaces/a;", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "startActivity", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Intent;)V", "getAdditionalBackStackIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", "originalIntent", "newIntent", "shouldHandleLoginScenario", "(Landroid/content/Intent;Landroid/content/Intent;)V", "intent", "matches", "(Landroid/content/Intent;)Z", "setGiftingFow", "(Landroid/content/Intent;)V", "", "deeplink", "renderWithBottomBar", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "Landroid/app/Application;", "getMApp", "()Landroid/app/Application;", "Lin/swiggy/android/deeplink/IDeepLinkResolver;", "getLinkResolver", "()Lin/swiggy/android/deeplink/IDeepLinkResolver;", "Companion", "in/swiggy/android/commonapp_kit/deeplink/a", "commonapp-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseLinkProcessor<T extends IDeepLinkResolver> implements IDeepLinkProcessor {
    public static final int ACTIVITY_RESULT_CODE_MENU = 123;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public static final String TRUE = "true";

    @NotNull
    private final T linkResolver;

    @NotNull
    private final Application mApp;

    public BaseLinkProcessor(@NotNull Application application, @NotNull T t) {
        application.getClass();
        t.getClass();
        this.mApp = application;
        this.linkResolver = t;
    }

    private final Intent getLoginActivityIntent(AppCompatActivity activity) {
        getApplication().getClass();
        Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
        intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelLogin_Deeplink");
        intent.putExtra("comingFrom", "deeplink");
        return intent;
    }

    private final boolean shouldAddLoginIntent(Intent childIntent, Intent parentIntent) {
        Bundle extras = childIntent.getExtras();
        Boolean boolValueOf = null;
        if (!Intrinsics.e(extras != null ? Boolean.valueOf(extras.containsKey("requireLogin")) : null, Boolean.TRUE)) {
            return false;
        }
        ComponentCallbacks2 componentCallbacks2 = this.mApp;
        in.swiggy.android.commonapp_kit.interfaces.a aVar = componentCallbacks2 instanceof in.swiggy.android.commonapp_kit.interfaces.a ? (in.swiggy.android.commonapp_kit.interfaces.a) componentCallbacks2 : null;
        if (aVar != null) {
            dagger.a aVar2 = ((CommonAppApplication) aVar).f29220f;
            if (aVar2 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            Object obj = aVar2.get();
            obj.getClass();
            boolValueOf = Boolean.valueOf(((f) ((in.swiggy.android.repositories.interfaces.a) obj)).T());
        }
        return j.C(boolValueOf);
    }

    public Intent getAdditionalBackStackIntent(@NotNull Intent childIntent) {
        childIntent.getClass();
        return null;
    }

    @NotNull
    public final in.swiggy.android.commonapp_kit.interfaces.a getApplication() {
        ComponentCallbacks2 componentCallbacks2 = this.mApp;
        componentCallbacks2.getClass();
        return (in.swiggy.android.commonapp_kit.interfaces.a) componentCallbacks2;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    public /* bridge */ int getIntentFlags() {
        return super.getIntentFlags();
    }

    @NotNull
    public final T getLinkResolver() {
        return this.linkResolver;
    }

    @NotNull
    public final Application getMApp() {
        return this.mApp;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    public boolean matches(@NotNull Intent intent) {
        intent.getClass();
        return this.linkResolver.resolve(intent.getDataString());
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String className;
        ComponentName component;
        String className2;
        String className3;
        String className4;
        childIntent.getClass();
        activity.getClass();
        if ((activity instanceof DeepLinkActivity) || (activity instanceof IMLauncherActivity)) {
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this.mApp);
            Application application = this.mApp;
            getApplication().getClass();
            Intent intent = new Intent(application, (Class<?>) HomeActivity.class);
            intent.putExtra("deeplink", true);
            if (childIntent.getBooleanExtra("is_seo_flow", false)) {
                intent.putExtra("is_seo_flow", true);
            }
            intent.setFlags(getIntentFlags());
            childIntent.setFlags(getIntentFlags());
            ComponentName component2 = childIntent.getComponent();
            String className5 = component2 != null ? component2.getClassName() : null;
            getApplication().getClass();
            if (!Intrinsics.e(className5, HomeActivity.class.getCanonicalName())) {
                taskStackBuilderCreate.addNextIntent(intent);
            }
            Intent additionalBackStackIntent = getAdditionalBackStackIntent(childIntent);
            if (additionalBackStackIntent != null) {
                additionalBackStackIntent.setFlags(getIntentFlags());
                taskStackBuilderCreate.addNextIntent(additionalBackStackIntent);
            }
            taskStackBuilderCreate.addNextIntent(childIntent);
            if (shouldAddLoginIntent(childIntent, intent)) {
                taskStackBuilderCreate.addNextIntent(getLoginActivityIntent(activity));
            }
            taskStackBuilderCreate.startActivities();
            setGiftingFow(childIntent);
            return;
        }
        ComponentName component3 = childIntent.getComponent();
        String str = "";
        if (component3 == null || (className = component3.getClassName()) == null) {
            className = "";
        }
        getApplication().getClass();
        if (StringsKt.K(className, "HomeActivity", false)) {
            childIntent.addFlags(603979776);
        }
        Application application2 = this.mApp;
        in.swiggy.android.commonapp_kit.interfaces.a aVar = application2 instanceof in.swiggy.android.commonapp_kit.interfaces.a ? (in.swiggy.android.commonapp_kit.interfaces.a) application2 : null;
        Class<MenuV2Activity> cls = aVar != null ? MenuV2Activity.class : null;
        Class cls2 = aVar != null ? IrctcActivity.class : null;
        if (childIntent.getBooleanExtra("compose_menu_launch_for_result", false)) {
            activity.startActivityForResult(childIntent, ACTIVITY_RESULT_CODE_MENU);
        } else {
            if (cls != null) {
                ComponentName component4 = childIntent.getComponent();
                if (component4 == null || (className4 = component4.getClassName()) == null) {
                    className4 = "";
                }
                if (StringsKt.K(className4, cls.getSimpleName(), false)) {
                    activity.startActivityForResult(childIntent, ACTIVITY_RESULT_CODE_MENU);
                }
            }
            if (cls2 == null) {
                component = childIntent.getComponent();
                if (component != null && (className2 = component.getClassName()) != null) {
                    str = className2;
                }
                getApplication().getClass();
                if (StringsKt.K(str, "SearchActivity", false) || childIntent.getFlags() != 536870912) {
                    startActivity(activity, childIntent);
                } else {
                    startActivity(activity, childIntent);
                }
            } else {
                ComponentName component5 = childIntent.getComponent();
                if (component5 == null || (className3 = component5.getClassName()) == null) {
                    className3 = "";
                }
                if (StringsKt.K(className3, cls2.getSimpleName(), false)) {
                    childIntent.setFlags(67108864);
                    activity.startActivity(childIntent);
                } else {
                    component = childIntent.getComponent();
                    if (component != null) {
                        str = className2;
                    }
                    getApplication().getClass();
                    if (StringsKt.K(str, "SearchActivity", false)) {
                        startActivity(activity, childIntent);
                    } else {
                        startActivity(activity, childIntent);
                    }
                }
            }
        }
        if (childIntent.getBooleanExtra("addToBackStack", true)) {
            return;
        }
        activity.finish();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderWithBottomBar(@NotNull Intent childIntent, @NotNull AppCompatActivity activity, @NotNull String deeplink) {
        childIntent.getClass();
        activity.getClass();
        deeplink.getClass();
        if (!(activity instanceof DeepLinkActivity) && !(activity instanceof IMLauncherActivity)) {
            getApplication().getClass();
            childIntent.setClass(activity, HomeActivity.class);
            childIntent.putExtra("landingActivity", "");
            childIntent.setData(Uri.parse(deeplink));
            childIntent.addFlags(603979776);
            activity.startActivity(childIntent);
            return;
        }
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this.mApp);
        Application application = this.mApp;
        getApplication().getClass();
        Intent intent = new Intent(application, (Class<?>) HomeActivity.class);
        intent.putExtra("deeplink", true);
        if (childIntent.getBooleanExtra("is_seo_flow", false)) {
            intent.putExtra("is_seo_flow", true);
        }
        intent.setFlags(getIntentFlags());
        childIntent.setFlags(getIntentFlags());
        getApplication().getClass();
        childIntent.setClass(activity, HomeActivity.class);
        childIntent.putExtra("landingActivity", "");
        ((CommonAppApplication) getApplication()).getClass();
        childIntent.setData(Boolean.valueOf(d.Z(AppType.Swiggy)).equals(Boolean.TRUE) ? new g(deeplink, 1).b(this.mApp) : Uri.parse(deeplink));
        taskStackBuilderCreate.addNextIntent(childIntent);
        if (shouldAddLoginIntent(childIntent, intent)) {
            taskStackBuilderCreate.addNextIntent(getLoginActivityIntent(activity));
        }
        taskStackBuilderCreate.startActivities();
        setGiftingFow(childIntent);
    }

    public final void setGiftingFow(@NotNull Intent intent) {
        intent.getClass();
        getApplication();
    }

    public final void shouldHandleLoginScenario(@NotNull Intent originalIntent, @NotNull Intent newIntent) {
        String queryParameter;
        Set<String> queryParameterNames;
        originalIntent.getClass();
        newIntent.getClass();
        String dataString = originalIntent.getDataString();
        if (dataString != null) {
            Uri uri = Uri.parse(dataString);
            Boolean boolValueOf = null;
            Boolean boolValueOf2 = (uri == null || (queryParameterNames = uri.getQueryParameterNames()) == null) ? null : Boolean.valueOf(queryParameterNames.contains("requireLogin"));
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.e(boolValueOf2, bool)) {
                Uri uri2 = Uri.parse(dataString);
                if (uri2 != null && (queryParameter = uri2.getQueryParameter("requireLogin")) != null) {
                    boolValueOf = Boolean.valueOf(queryParameter.equalsIgnoreCase("true"));
                }
                if (Intrinsics.e(boolValueOf, bool)) {
                    newIntent.putExtra("requireLogin", true);
                }
            }
        }
    }

    public void startActivity(@NotNull AppCompatActivity activity, @NotNull Intent childIntent) {
        activity.getClass();
        childIntent.getClass();
        Bundle bundleExtra = childIntent.getBundleExtra("EDP_TRANSITION_BUNDLE");
        if (bundleExtra != null) {
            activity.startActivity(childIntent, bundleExtra);
        } else {
            activity.startActivity(childIntent);
        }
    }
}

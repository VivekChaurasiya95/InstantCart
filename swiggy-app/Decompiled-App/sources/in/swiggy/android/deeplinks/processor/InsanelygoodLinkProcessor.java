package in.swiggy.android.deeplinks.processor;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IInsanelyGoodLinkResolver;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001f¨\u0006\""}, d2 = {"Lin/swiggy/android/deeplinks/processor/InsanelygoodLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IInsanelyGoodLinkResolver;", "Lin/swiggy/android/payment/behaviour/a;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "insanelygoodLinkResolver", "Lin/swiggy/android/tejas/api/a;", "apiBaseUrl", "Lin/swiggy/koordinates/compass/core/b;", "locationContext", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IInsanelyGoodLinkResolver;Lin/swiggy/android/tejas/api/a;Lin/swiggy/koordinates/compass/core/b;Landroid/content/SharedPreferences;)V", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "launchInsanelygoodFlow", "(Landroid/net/Uri;)Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/tejas/api/a;", "Lin/swiggy/koordinates/compass/core/b;", "Landroid/content/SharedPreferences;", "Companion", "in/swiggy/android/deeplinks/processor/p", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InsanelygoodLinkProcessor extends BaseLinkProcessor<IInsanelyGoodLinkResolver> implements in.swiggy.android.payment.behaviour.a {
    public static final int $stable = 8;

    @NotNull
    public static final p Companion = new p();
    public static final int REQUEST_CODE_INSANELYGOOD = 9911;

    @NotNull
    private final in.swiggy.android.tejas.api.a apiBaseUrl;

    @NotNull
    private final in.swiggy.koordinates.compass.core.b locationContext;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsanelygoodLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IInsanelyGoodLinkResolver iInsanelyGoodLinkResolver, @NotNull in.swiggy.android.tejas.api.a aVar, @NotNull in.swiggy.koordinates.compass.core.b bVar, @NotNull SharedPreferences sharedPreferences) {
        super(swiggyApplication, iInsanelyGoodLinkResolver);
        swiggyApplication.getClass();
        iInsanelyGoodLinkResolver.getClass();
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        this.apiBaseUrl = aVar;
        this.locationContext = bVar;
        this.sharedPreferences = sharedPreferences;
    }

    private final Intent launchInsanelygoodFlow(Uri uri) {
        Context applicationContext = getMApp().getApplicationContext();
        applicationContext.getClass();
        init(applicationContext);
        Intent intent = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent.putExtra("landingActivity", "insanelygood");
        intent.putExtra("show_dash_loaders", true);
        intent.putExtra("isInsanelygood", true);
        if (uri != null) {
            p pVar = Companion;
            in.swiggy.android.tejas.api.a aVar = this.apiBaseUrl;
            in.swiggy.koordinates.compass.core.b bVar = this.locationContext;
            SharedPreferences sharedPreferences = this.sharedPreferences;
            pVar.getClass();
            aVar.getClass();
            bVar.getClass();
            sharedPreferences.getClass();
            String path = uri.getPath();
            String strL = "";
            if (path != null) {
                if ((path.length() > 0 ? path : null) != null) {
                    String strX = StringsKt.X(path, RemoteSettings.FORWARD_SLASH_STRING);
                    String encodedQuery = uri.getEncodedQuery();
                    if (encodedQuery != null) {
                        strL = com.airbnb.lottie.compose.a.l(strX, com.bumptech.glide.d.a0(encodedQuery) ? "" : "?".concat(encodedQuery));
                    } else {
                        strL = strX;
                    }
                }
            }
            String strQ = com.payu.otpparser.d.Q(sharedPreferences);
            ((in.swiggy.android.dependencyconfig.b) aVar).b.getClass();
            String strM = com.payu.otpparser.d.M("https://insanelygood.swiggy.com/insanelygood/".concat(strL), com.payu.otpparser.d.K(bVar), strQ);
            Set setU = kotlin.collections.x.U(new SwiggyLynxPluginData[]{new SwiggyLynxPluginData.DashPluginData(strM), new SwiggyLynxPluginData.PaymentLynxPluginData("INSANELYGOOD")});
            HashMap map = new HashMap();
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
                map.put(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a());
            }
            map.put("versionCode", "1895");
            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(new LynxData(strM, false, 0, map, setU, null, false, null, 230, null), false, null, null, null, null, null, 126).b());
        }
        return intent;
    }

    @Override // in.swiggy.android.payment.behaviour.a
    public /* bridge */ void init(@NotNull Context context) {
        super.init(context);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri data = intent.getData();
        if (in.swiggy.android.utils.toolargetool.d.q(this.sharedPreferences)) {
            return launchInsanelygoodFlow(data);
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String className;
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof DeepLinkActivity) {
            super.renderTarget(childIntent, activity);
            return;
        }
        ComponentName component = childIntent.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        if (StringsKt.K(className, "HomeActivity", false)) {
            childIntent.addFlags(603979776);
        }
        activity.startActivityForResult(childIntent, REQUEST_CODE_INSANELYGOOD);
    }
}

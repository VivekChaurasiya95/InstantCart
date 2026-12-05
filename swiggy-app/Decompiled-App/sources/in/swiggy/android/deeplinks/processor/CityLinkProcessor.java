package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.resolver.interfaces.ICityLinkResolver;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CityLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICityLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "cityLinkResolver", "Lin/swiggy/android/deeplinkactivity/i;", "killSwitchEvaluator", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ICityLinkResolver;Lin/swiggy/android/deeplinkactivity/i;Ldagger/a;)V", "", "isMenuComposeMigrationEnabled", "()Z", "Landroid/net/Uri;", "", "resolveCartScopeForMenuDeeplink", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinkactivity/i;", "Ldagger/a;", "Companion", "in/swiggy/android/deeplinks/processor/c", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CityLinkProcessor extends BaseLinkProcessor<ICityLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final c Companion = new c();

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.deeplinkactivity.i killSwitchEvaluator;

    /* JADX INFO: renamed from: in.swiggy.android.deeplinks.processor.CityLinkProcessor$resolveCartScopeForMenuDeeplink$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        public AnonymousClass1(MroCartScope.Companion companion) {
            super(1, companion, MroCartScope.Companion.class, "normalizeScopeValue", "normalizeScopeValue(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((MroCartScope.Companion) this.receiver).normalizeScopeValue((String) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CityLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ICityLinkResolver iCityLinkResolver, @NotNull in.swiggy.android.deeplinkactivity.i iVar, @NotNull dagger.a aVar) {
        super(swiggyApplication, iCityLinkResolver);
        swiggyApplication.getClass();
        iCityLinkResolver.getClass();
        iVar.getClass();
        aVar.getClass();
        this.killSwitchEvaluator = iVar;
        this.featureFlags = aVar;
    }

    private final boolean isMenuComposeMigrationEnabled() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_menu_compose_migration"), true);
    }

    private final String resolveCartScopeForMenuDeeplink(Uri uri) {
        Object next;
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            androidx.core.view.f0 f0Var = (androidx.core.view.f0) it;
            if (!f0Var.hasNext()) {
                next = null;
                break;
            }
            next = f0Var.next();
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        return (String) next;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String str = uri.getPathSegments().get(1);
        str.getClass();
        PostableMenuRequest postableMenuRequest = new PostableMenuRequest(StringsKt.u0(str).toString(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554430);
        if (!isMenuComposeMigrationEnabled() || this.killSwitchEvaluator.a(null, false, false) != null) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) MenuV2Activity.class);
            intent2.putExtra("postable_data", postableMenuRequest);
            intent2.putExtra("launchReferrer", intent.getDataString());
            intent2.putExtra("landingActivity", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
            intent2.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "0010");
            in.swiggy.android.menucommons.instrumentation.b.b(intent2);
            return intent2;
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) ComposeHostActivity.class);
        intent3.putExtra("compose_menu_launch_for_result", true);
        Bundle bundle = new Bundle();
        String str2 = uri.getPathSegments().get(1);
        str2.getClass();
        String string = StringsKt.u0(str2).toString();
        String dataString = intent.getDataString();
        String str3 = uri.getPathSegments().get(1);
        str3.getClass();
        kc.s(bundle, new MenuRoute(null, null, null, string, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataString, null, null, null, false, null, false, null, 0, in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, null, false, StringsKt.u0(str3).toString(), null, null, null, null, false, intent.getDataString(), resolveCartScopeForMenuDeeplink(uri), null, false, 2147483639, 66318079));
        intent3.putExtras(bundle);
        in.swiggy.android.menucommons.instrumentation.b.b(intent3);
        return intent3;
    }
}

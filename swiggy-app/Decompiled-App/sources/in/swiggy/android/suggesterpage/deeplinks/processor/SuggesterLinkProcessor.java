package in.swiggy.android.suggesterpage.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.f0;
import com.bumptech.glide.d;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.suggesterpage.deeplinks.resolver.interfaces.ISuggesterLinkResolver;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/suggesterpage/deeplinks/processor/SuggesterLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/suggesterpage/deeplinks/resolver/interfaces/ISuggesterLinkResolver;", "Landroid/app/Application;", "mApp", "suggesterLinkResolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/suggesterpage/deeplinks/resolver/interfaces/ISuggesterLinkResolver;)V", "Landroid/content/Intent;", "intent", "Landroid/net/Uri;", "uri", "", "resolveCartScope", "(Landroid/content/Intent;Landroid/net/Uri;)Ljava/lang/String;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/suggesterpage/deeplinks/processor/a", "suggesterpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuggesterLinkProcessor extends BaseLinkProcessor<ISuggesterLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final String QUERY_PARAM_CART_SCOPE = "cartScope";

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    /* JADX INFO: renamed from: in.swiggy.android.suggesterpage.deeplinks.processor.SuggesterLinkProcessor$resolveCartScope$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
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
    public SuggesterLinkProcessor(@NotNull Application application, @NotNull ISuggesterLinkResolver iSuggesterLinkResolver) {
        super(application, iSuggesterLinkResolver);
        application.getClass();
        iSuggesterLinkResolver.getClass();
    }

    private final String resolveCartScope(Intent intent, Uri uri) {
        Object next;
        Iterator it = s.l(s.g(x.r(new String[]{intent.getStringExtra("extra_mro_cart_scope"), uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter(QUERY_PARAM_CART_SCOPE), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            f0 f0Var = (f0) it;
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
        String queryParameter;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        Bundle bundle = new Bundle();
        String queryParameter2 = uri.getQueryParameter("category");
        bundle.putString("category", queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null);
        bundle.putString("launchReferrer", intent.getDataString());
        bundle.putString("landingActivity", "contextualSearch");
        String queryParameter3 = uri.getQueryParameter("autoSuggestLimit");
        bundle.putString("autoSuggestLimit", queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null);
        if (d.d0(uri.getQueryParameter(ComposeSessionReplayConstants.CSS.PLACEHOLDER)) && (queryParameter = uri.getQueryParameter(ComposeSessionReplayConstants.CSS.PLACEHOLDER)) != null) {
            bundle.putString(ComposeSessionReplayConstants.CSS.PLACEHOLDER, queryParameter);
        }
        String queryParameter4 = uri.getQueryParameter("entryPoint");
        if (queryParameter4 != null) {
            bundle.putString("entryPoint", queryParameter4);
        }
        String strResolveCartScope = resolveCartScope(intent, uri);
        if (strResolveCartScope != null) {
            bundle.putString("extra_mro_cart_scope", strResolveCartScope);
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) SuggesterActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(bundle);
        return intent2;
    }
}

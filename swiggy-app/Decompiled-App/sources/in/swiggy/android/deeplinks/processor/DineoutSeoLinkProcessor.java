package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DineoutSeoLinkResolver;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DineoutSeoLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/DineoutSeoLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "application", "resolver", "Lin/swiggy/android/deeplink/interfaces/b;", "deeplinkPreProcessor", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/DineoutSeoLinkResolver;Lin/swiggy/android/deeplink/interfaces/b;)V", "Landroid/content/Intent;", "intent", "createDineoutHomeIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "Lin/swiggy/android/SwiggyApplication;", "Lin/swiggy/android/deeplink/interfaces/b;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutSeoLinkProcessor extends BaseLinkProcessor<DineoutSeoLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final SwiggyApplication application;

    @NotNull
    private final in.swiggy.android.deeplink.interfaces.b deeplinkPreProcessor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutSeoLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull DineoutSeoLinkResolver dineoutSeoLinkResolver, @NotNull in.swiggy.android.deeplink.interfaces.b bVar) {
        super(swiggyApplication, dineoutSeoLinkResolver);
        swiggyApplication.getClass();
        dineoutSeoLinkResolver.getClass();
        bVar.getClass();
        this.application = swiggyApplication;
        this.deeplinkPreProcessor = bVar;
    }

    private final Intent createDineoutHomeIntent(Intent intent) {
        String strE = ((in.swiggy.android.deeplinks.a) this.deeplinkPreProcessor).e("swiggydiners://home");
        Intent intent2 = new Intent(this.application, (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(Uri.parse(strE));
        intent2.putExtra("landingActivity", "");
        intent2.putExtra("deeplink", strE);
        intent2.putExtra("launchReferrer", intent.getDataString());
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Object next;
        String str;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Map mapA = in.swiggy.android.deeplinks.parser.b.a(dataString);
        Set setKeySet = mapA.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.e((String) it.next(), in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)) {
                    Iterator it2 = mapA.entrySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        Map.Entry entry = (Map.Entry) next;
                        if (!Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY) && !Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY)) {
                            break;
                        }
                    }
                    Map.Entry entry2 = (Map.Entry) next;
                    String str2 = ((entry2 == null || (str = (String) entry2.getValue()) == null) && (str = (String) mapA.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY)) == null) ? "" : str;
                    Intent intent2 = new Intent(this.application, (Class<?>) SearchActivity.class);
                    intent2.setAction(intent.getAction());
                    intent2.setData(intent.getData());
                    intent2.setFlags(603979776);
                    intent2.putExtra("landingActivity", "explore");
                    intent2.putExtra("deeplink_uri", dataString);
                    intent2.putExtra("launchReferrer", dataString);
                    String strReplace = str2.replace('-', SafeJsonPrimitive.NULL_CHAR);
                    strReplace.getClass();
                    intent2.putExtra("query", strReplace);
                    intent2.putExtra("screenSource", "dineout");
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    intent2.putExtra("marketplace", aVar.d(MarketPlace.INSTANCE.serializer(), MarketPlaces.DINEOUT.getMarketplace()));
                    com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
                    z1 z1Var = z1.f88597a;
                    intent2.putExtra("metaMap", aVar.d(com.facebook.appevents.j.d(z1Var, z1Var), mapA));
                    return intent2;
                }
            }
        }
        return createDineoutHomeIntent(intent);
    }
}

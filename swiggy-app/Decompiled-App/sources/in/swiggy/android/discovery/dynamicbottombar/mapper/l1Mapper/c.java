package in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper;

import android.content.Intent;
import android.net.Uri;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.deeplinks.processor.WebLinkProcessorV2;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenLinkResolver;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41824a;
    public final Object b;

    public c(dagger.a aVar) {
        this.f41824a = 3;
        aVar.getClass();
        this.b = aVar;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b
    public final boolean a(String str) {
        int i2 = this.f41824a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                try {
                    if (((DiscoveryScreenLinkResolver) obj).resolve(str) && !StringsKt.K(str, CollectionType.QUICKS.getValue(), false)) {
                        return true;
                    }
                } catch (Exception unused) {
                }
                return false;
            case 1:
                return x.x(str, "swiggydiners://", false) && StringsKt.K(str, "events_home", false);
            case 2:
                try {
                    Intent intent = new Intent();
                    intent.setData(Uri.parse(str));
                    return ((WebLinkProcessorV2) obj).matches(intent);
                } catch (Exception unused2) {
                    return false;
                }
            default:
                return com.facebook.appevents.cloudbridge.c.C(str);
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b
    public final Function0 c(String str, t tVar) {
        switch (this.f41824a) {
            case 0:
                return new in.swiggy.android.discovery.dynamicbottombar.mapper.d(str, tVar, this);
            case 1:
                return new in.swiggy.android.composer.feature.referral.ui.t(this, str, tVar, false, 18);
            case 2:
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                return new l(9, this, intent);
            default:
                return new in.swiggy.android.feature.collection.compose.b(11, this, tVar, str);
        }
    }

    public /* synthetic */ c(BaseLinkProcessor baseLinkProcessor, int i2) {
        this.f41824a = i2;
        this.b = baseLinkProcessor;
    }

    public c(DiscoveryScreenLinkProcessor discoveryScreenLinkProcessor, DiscoveryScreenLinkResolver discoveryScreenLinkResolver) {
        this.f41824a = 0;
        this.b = discoveryScreenLinkResolver;
    }
}

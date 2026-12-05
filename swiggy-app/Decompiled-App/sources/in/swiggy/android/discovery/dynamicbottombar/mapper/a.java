package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplink.IDeepLinkResolver;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutScenesLinkProcessor;
import in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DineoutScenesLinkResolver;
import in.swiggy.android.deeplinks.resolver.LandingCollectionDeeplinkResolver;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41812a;
    public final BaseLinkProcessor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IDeepLinkResolver f41813c;

    public a(CollectionLinkProcessor collectionLinkProcessor, CollectionLinkResolver collectionLinkResolver) {
        this.f41812a = 0;
        collectionLinkResolver.getClass();
        this.b = collectionLinkProcessor;
        this.f41813c = collectionLinkResolver;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        int i2 = this.f41812a;
        IDeepLinkResolver iDeepLinkResolver = this.f41813c;
        switch (i2) {
            case 0:
                try {
                    return ((CollectionLinkResolver) iDeepLinkResolver).resolve(str);
                } catch (Exception unused) {
                    return false;
                }
            case 1:
                try {
                    return ((DineoutScenesLinkResolver) iDeepLinkResolver).resolve(str);
                } catch (Exception unused2) {
                    return false;
                }
            default:
                try {
                    return ((LandingCollectionDeeplinkResolver) iDeepLinkResolver).resolve(str);
                } catch (Exception unused3) {
                    return false;
                }
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        int i2 = this.f41812a;
        BaseLinkProcessor baseLinkProcessor = this.b;
        switch (i2) {
            case 0:
                Bundle extras = ((CollectionLinkProcessor) baseLinkProcessor).createXmlCollectionIntent(str).getExtras();
                if (extras == null) {
                    return null;
                }
                extras.putBoolean("IS_LAUNCHED_FROM_HOME", true);
                extras.putBoolean("hide_overlays", true);
                return extras;
            case 1:
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                Bundle extras2 = ((DineoutScenesLinkProcessor) baseLinkProcessor).process(intent).getExtras();
                if (extras2 == null) {
                    return null;
                }
                extras2.putBoolean("IS_LAUNCHED_FROM_HOME", true);
                extras2.putString("layout_type", LayoutType.EVENTS.getValue());
                extras2.putString("screen_type", DiscoveryType.LANDING.getValue());
                extras2.putBoolean("hide_overlays", true);
                return extras2;
            default:
                Intent intent2 = new Intent();
                intent2.setData(Uri.parse(str));
                Bundle extras3 = ((LandingCollectionDeeplinkProcessor) baseLinkProcessor).process(intent2).getExtras();
                if (extras3 == null) {
                    return null;
                }
                extras3.putBoolean("IS_LAUNCHED_FROM_HOME", true);
                return extras3;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        switch (this.f41812a) {
            case 0:
                return new in.swiggy.android.composer.feature.referral.ui.t(this, str, tVar, false, 14);
            case 1:
                return new in.swiggy.android.composer.feature.referral.ui.t(15, tVar, this, str);
            default:
                return new l(5, this, str);
        }
    }

    public /* synthetic */ a(BaseLinkProcessor baseLinkProcessor, IDeepLinkResolver iDeepLinkResolver, int i2) {
        this.f41812a = i2;
        this.b = baseLinkProcessor;
        this.f41813c = iDeepLinkResolver;
    }
}

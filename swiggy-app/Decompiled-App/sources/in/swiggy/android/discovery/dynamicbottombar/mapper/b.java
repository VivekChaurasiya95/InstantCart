package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.appevents.j;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenLinkResolver;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryScreenLinkProcessor f41814a;
    public final DiscoveryScreenLinkResolver b;

    public b(DiscoveryScreenLinkProcessor discoveryScreenLinkProcessor, DiscoveryScreenLinkResolver discoveryScreenLinkResolver) {
        this.f41814a = discoveryScreenLinkProcessor;
        this.b = discoveryScreenLinkResolver;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        try {
            return this.b.resolve(str) && StringsKt.K(str, CollectionType.QUICKS.getValue(), false);
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        Bundle extras = this.f41814a.process(intent).getExtras();
        if (extras == null) {
            return null;
        }
        extras.putBoolean("IS_LAUNCHED_FROM_HOME", true);
        extras.putBoolean("hide_overlays", true);
        Uri data = intent.getData();
        extras.putBoolean("excludePageTabs", j.O(data != null ? data.getQueryParameter("excludePageTabs") : null, false));
        return extras;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        return new l(4, str, this);
    }
}

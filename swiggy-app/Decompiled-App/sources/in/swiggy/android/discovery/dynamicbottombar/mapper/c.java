package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.os.Bundle;
import android.os.SystemClock;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.discovery.utils.o;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.perfmetrics.h;
import java.util.LinkedHashMap;
import java.util.Optional;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryScreenResolver f41815a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Optional f41816c;

    public c(DiscoveryScreenResolver discoveryScreenResolver, dagger.a aVar, Optional optional) {
        aVar.getClass();
        optional.getClass();
        this.f41815a = discoveryScreenResolver;
        this.b = aVar;
        this.f41816c = optional;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        return this.f41815a.resolve(str) && !StringsKt.K(str, CollectionType.QUICKS.getValue(), false);
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        Bundle bundle = new Bundle();
        in.swiggy.android.discovery.b.K(str, bundle, true);
        return bundle;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        String strConcat = "discovery-fragment-".concat(in.swiggy.android.discovery.f.b(str));
        o.d(strConcat, "MapperToWrapper");
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("", strConcat);
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        Object obj = this.b.get();
        obj.getClass();
        if (in.swiggy.android.perfmetrics.utils.a.c((IFeatureFlags) obj)) {
            in.swiggy.android.perfmetrics.utils.a.b.put("discovery_fragmentMapper_to_onViewCreated", Long.valueOf(SystemClock.uptimeMillis()));
        }
        return new in.swiggy.android.composer.feature.referral.ui.t(this, str, tVar, false, 16);
    }
}

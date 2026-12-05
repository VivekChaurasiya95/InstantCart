package in.swiggy.android.discovery.tabs.mapper;

import android.os.Bundle;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.discovery.tabs.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionLinkProcessor f42617a;
    public final CollectionLinkResolver b;

    public a(CollectionLinkProcessor collectionLinkProcessor, CollectionLinkResolver collectionLinkResolver) {
        collectionLinkResolver.getClass();
        this.f42617a = collectionLinkProcessor;
        this.b = collectionLinkResolver;
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final boolean a(String str) {
        try {
            return this.b.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Bundle b(String str) {
        str.getClass();
        Bundle extras = this.f42617a.createXmlCollectionIntent(str).getExtras();
        if (extras == null) {
            return null;
        }
        extras.putBoolean("IS_LAUNCHED_FROM_HOME", true);
        extras.putBoolean("hide_overlays", true);
        return extras;
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Function0 c(String str) {
        str.getClass();
        return new l(15, this, str);
    }
}

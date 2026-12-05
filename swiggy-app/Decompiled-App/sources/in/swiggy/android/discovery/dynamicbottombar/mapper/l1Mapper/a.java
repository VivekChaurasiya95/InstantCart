package in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionLinkProcessor f41822a;
    public final CollectionLinkResolver b;

    public a(CollectionLinkProcessor collectionLinkProcessor, CollectionLinkResolver collectionLinkResolver) {
        collectionLinkResolver.getClass();
        this.f41822a = collectionLinkProcessor;
        this.b = collectionLinkResolver;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b
    public final boolean a(String str) {
        try {
            return this.b.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.b
    public final Function0 c(String str, t tVar) {
        return new in.swiggy.android.composer.feature.referral.ui.t(17, tVar, this, str);
    }
}

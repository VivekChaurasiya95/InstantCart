package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IDinersLinkResolver f41827a;
    public final in.swiggy.android.apputils.bottombar.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f41828c;

    public b(IDinersLinkResolver iDinersLinkResolver, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, IFeatureFlags iFeatureFlags) {
        iDinersLinkResolver.getClass();
        dVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f41827a = iDinersLinkResolver;
        this.b = dVar;
        this.f41828c = iFeatureFlags;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final boolean a(String str) {
        str.getClass();
        return this.f41827a.resolve(str);
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final String b(String str) {
        Object next;
        boolean zResolve;
        str.getClass();
        IDinersLinkResolver iDinersLinkResolver = this.f41827a;
        if (iDinersLinkResolver.resolve(str)) {
            Iterator it = this.b.b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
                zResolve = false;
                if (StringsKt.K(str, "swiggydiners://home", false)) {
                    zResolve = iDinersLinkResolver.resolve(bottomBarInfo.getCta().getLink());
                }
            } while (!zResolve);
            BottomBarInfo bottomBarInfo2 = (BottomBarInfo) next;
            if (bottomBarInfo2 != null) {
                return bottomBarInfo2.getCta().getLink();
            }
        }
        return null;
    }
}

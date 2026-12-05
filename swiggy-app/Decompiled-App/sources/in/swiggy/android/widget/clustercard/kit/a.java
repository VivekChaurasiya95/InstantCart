package in.swiggy.android.widget.clustercard.kit;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BottomBarItemThemeConfig f69459a = new BottomBarItemThemeConfig(new BottomBarBackgroundDetails("#7AA2F2", null, null, null, null, 30, null), new BottomBarBackgroundDetails("#E8EEFC", null, null, null, null, 30, null), new StrokeDetails(0, 0, "#081E54"), new StrokeDetails(0, 0, "#6A7798"), "#081E54", "#6A7798", in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, new IconOpacity(Float.valueOf(0.4f), null, 2, null));

    public static boolean a(c cVar, boolean z) {
        boolean z2;
        cVar.getClass();
        if (z) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z2 = false;
            } else {
                j jVar = bVar.b;
                z2 = l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }
}

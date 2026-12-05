package in.swiggy.android.track.v4.repository.local;

import android.content.Context;
import android.os.Build;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderFragmentV4 f66980a;

    public c(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar) {
        trackOrderFragmentV4.getClass();
        this.f66980a = trackOrderFragmentV4;
    }

    public static int e(List list) {
        String strT;
        boolean zE;
        List<String> listPathSegments;
        if (list == null) {
            return -1;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String link = ((GridImageItem) it.next()).getAction().getLink();
            if (link == null) {
                zE = false;
            } else {
                if (x.x(link, "swiggy://", false)) {
                    strT = x.t(link, "swiggy://", "https://www.swiggy.com/", false);
                } else if (x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (x.x(link, "toing://", false)) {
                    strT = x.t(link, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT = x.x(link, "instamart://", false) ? x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
                }
                HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                if (x.x(link, "swiggy://", false) || x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(link, "instamart://", false) || x.x(link, "swiggydiners://", false) || x.x(link, "toing://", false)) {
                    try {
                        int length = link.length();
                        int iQ = StringsKt.Q(link, ':', 0, 6);
                        int i3 = iQ + 2;
                        if (length > i3 && link.charAt(iQ + 1) == '/' && link.charAt(i3) == '/') {
                            int i4 = iQ + 3;
                            int i5 = i4;
                            while (i5 < length) {
                                char cCharAt = link.charAt(i5);
                                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                    break;
                                }
                                i5++;
                            }
                            link.substring(i4, i5);
                        }
                    } catch (Exception unused) {
                    }
                } else if (httpUrlV != null) {
                    httpUrlV.getHost();
                }
                if (httpUrlV != null) {
                    httpUrlV.query();
                }
                ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
                if (httpUrlV != null) {
                    httpUrlV.encodedPath();
                }
                zE = Intrinsics.e(CollectionsKt.W(0, arrayListL), "push_notification_permission");
            }
            if (zE) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void a(ArrayList arrayList) {
        Context f30397e;
        List<GridImageItem> info;
        CardGrid data;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof GridEntity) {
                GridEntity gridEntity = (GridEntity) listingCardEntity;
                if (gridEntity.getData().getWidgetItem() instanceof GridImageSection) {
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    GridImageSection gridImageSection = widgetItem instanceof GridImageSection ? (GridImageSection) widgetItem : null;
                    if (e(gridImageSection != null ? gridImageSection.getInfo() : null) != -1) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        if (i3 != -1) {
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) arrayList.get(i3);
            GridEntity gridEntity2 = listingCardEntity2 instanceof GridEntity ? (GridEntity) listingCardEntity2 : null;
            GridWidgetItem widgetItem2 = (gridEntity2 == null || (data = gridEntity2.getData()) == null) ? null : data.getWidgetItem();
            GridImageSection gridImageSection2 = widgetItem2 instanceof GridImageSection ? (GridImageSection) widgetItem2 : null;
            int iE = e(gridImageSection2 != null ? gridImageSection2.getInfo() : null);
            GridImageItem gridImageItem = (gridImageSection2 == null || (info = gridImageSection2.getInfo()) == null) ? null : (GridImageItem) CollectionsKt.W(iE, info);
            if (gridEntity2 == null || gridImageSection2 == null || gridImageItem == null || (f30397e = this.f66980a.getF30397e()) == null) {
                return;
            }
            if (Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(f30397e, "android.permission.POST_NOTIFICATIONS") == 0) {
                if (gridImageSection2.getInfo().size() - 1 <= 0) {
                    arrayList.remove(i3);
                    return;
                }
                int rows = gridEntity2.getData().getLayout().getRows();
                int columns = gridEntity2.getData().getLayout().getColumns();
                if (rows == 1) {
                    columns--;
                }
                int i4 = columns;
                CardGrid data2 = gridEntity2.getData();
                List<GridImageItem> info2 = gridImageSection2.getInfo();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : info2) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    if (i2 != iE) {
                        arrayList2.add(obj);
                    }
                    i2 = i5;
                }
                arrayList.set(i3, new GridEntity(data2.copy((16382 & 1) != 0 ? data2.header : null, (16382 & 2) != 0 ? data2.layout : GridLayout.copy$default(gridEntity2.getData().getLayout(), rows, i4, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777212, null), (16382 & 4) != 0 ? data2.widgetItem : GridImageSection.copy$default(gridImageSection2, arrayList2, null, null, 6, null), (16382 & 8) != 0 ? data2.id : null, (16382 & 16) != 0 ? data2.footer : null, (16382 & 32) != 0 ? data2.type : null, (16382 & 64) != 0 ? data2.isMenuVisitable : false, (16382 & 128) != 0 ? data2.analytics : null, (16382 & 256) != 0 ? data2.animationConfig : null, (16382 & 512) != 0 ? data2.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data2.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data2.entityType : null, (16382 & 4096) != 0 ? data2.frequencyCapping : null, (16382 & 8192) != 0 ? data2.entityId : null), gridEntity2.getWidgetId(), null, null, null, false, null, null, null, 508, null));
            }
        }
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final int c() {
        return 1;
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void d(ArrayList arrayList, a aVar) {
        aVar.getClass();
    }

    @Override // in.swiggy.android.track.v4.repository.local.b
    public final void b(ArrayList arrayList) {
    }
}

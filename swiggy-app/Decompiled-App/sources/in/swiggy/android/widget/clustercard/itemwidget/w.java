package in.swiggy.android.widget.clustercard.itemwidget;

import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.MediaType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.dls.im.componentkit.items.CreativeAssetType;
import java.util.HashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69437a;
    public final /* synthetic */ z b;

    public /* synthetic */ w(z zVar, int i2) {
        this.f69437a = i2;
        this.b = zVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CreativeAssetType creativeAssetType;
        MediaType media_type;
        int i2 = this.f69437a;
        z zVar = this.b;
        switch (i2) {
            case 0:
                z zVar2 = this.b;
                in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(zVar2.X1, "", zVar2.f69445f, zVar2.f69442c.getData().f(), null, new ItemsCollectionClusterCardViewModel$dynamicLottieValuesUseCase$2$1(1, zVar2, z.class, "onHeaderTimerEnded", "onHeaderTimerEnded(Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshInfo;)V", 0), null, 161);
                dVar.c();
                return dVar;
            case 1:
                int i3 = in.swiggy.android.widget.clustercard.y.grid_item_widget;
                HashMap mapE = p0.e(new Pair(m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i3)), new Pair(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i3)), new Pair(in.swiggy.android.widget.clustercard.itemwidget.tab.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.clustercard.y.grid_items_collection_cluster_card_loading_item)), new Pair(in.swiggy.android.widget.clustercard.itemwidget.tab.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.clustercard.y.grid_items_collection_cluster_card_empty_item)), new Pair(in.swiggy.android.viewmodelfactoryutils.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.clustercard.y.grid_items_collection_cluster_card_error_item)));
                Set set = zVar.x1;
                if (set == null) {
                    Intrinsics.l("userPassWidgetViewModelFactories");
                    throw null;
                }
                if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                    mapE.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.clustercard.y.item_pass_cluster_card));
                }
                return mapE;
            case 2:
                dagger.a aVar = zVar.A1;
                if (aVar != null) {
                    return Boolean.valueOf(in.swiggy.android.feature.home.bookinghud.f.q((IFeatureFlags) aVar.get()).f69594d);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 3:
                return CollectionsKt.E0(zVar.O);
            case 4:
                return Integer.valueOf(zVar.p0);
            case 5:
                dagger.a aVar2 = zVar.U1;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q(zVar.b, false);
                return Unit.f87273a;
            case 6:
                return zVar.f69442c.getData().a();
            case 7:
                in.swiggy.android.commonsui.utils.dls.j jVar = zVar.f69443d;
                BusinessLine businessLine = BusinessLine.Instamart;
                int i4 = zVar.v;
                Integer numValueOf = Integer.valueOf(i4);
                if (i4 <= 0) {
                    numValueOf = null;
                }
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, numValueOf, Integer.valueOf(zVar.s), false, false, 994);
            default:
                ItemsCollectionCardEntity itemsCollectionCardEntity = zVar.f69442c;
                MediaConfig mediaConfigH = itemsCollectionCardEntity.getData().h();
                String creative_id = mediaConfigH != null ? mediaConfigH.getCreative_id() : null;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar3 = zVar.W1;
                if (aVar3 == null) {
                    Intrinsics.l("instamartDependenciesProvider");
                    throw null;
                }
                in.swiggy.android.analytics.newrelic.b bVar = aVar3.b.z;
                if (zVar.n != BusinessLine.Instamart) {
                    return null;
                }
                MediaConfig mediaConfigH2 = itemsCollectionCardEntity.getData().h();
                if (mediaConfigH2 == null || (media_type = mediaConfigH2.getMedia_type()) == null) {
                    creativeAssetType = null;
                } else if (Intrinsics.e(media_type, MediaType.MEDIA_TYPE_IMAGE.INSTANCE)) {
                    creativeAssetType = CreativeAssetType.IMAGE;
                } else {
                    creativeAssetType = Intrinsics.e(media_type, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) ? CreativeAssetType.LOTTIE : CreativeAssetType.INVALID;
                }
                if (creativeAssetType != CreativeAssetType.LOTTIE || creative_id == null || StringsKt.T(creative_id) || bVar == null) {
                    return null;
                }
                return new in.swiggy.android.analytics.newrelic.c(bVar, "cluster_card_lottie", zVar.f69452m, zVar.b, creative_id);
        }
    }
}

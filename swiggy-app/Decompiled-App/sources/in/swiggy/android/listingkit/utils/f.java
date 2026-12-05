package in.swiggy.android.listingkit.utils;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f55476a;

    public f(h hVar) {
        this.f55476a = hVar;
    }

    public static g a(f fVar, String str, String str2) {
        fVar.getClass();
        return new g(str, InstamartAssetExtensionReporter$AssetType.IMAGE, str2, "image_id");
    }

    public static List c(String str, InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType, String str2, String str3) {
        return a0.j(new g(str, instamartAssetExtensionReporter$AssetType, str3, "creative_id"), new g(str2, InstamartAssetExtensionReporter$AssetType.IMAGE, str3, "thumbnail_id"));
    }

    public final void b(GridWidgetItem gridWidgetItem, BusinessLine businessLine, String str) {
        ArrayList arrayList;
        Iterable iterableC;
        gridWidgetItem.getClass();
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        if (gridWidgetItem instanceof GridImageSection) {
            List<GridImageItem> info = ((GridImageSection) gridWidgetItem).getInfo();
            arrayList = new ArrayList(b0.q(info, 10));
            for (GridImageItem gridImageItem : info) {
                arrayList.add(a(this, gridImageItem.getImageId(), gridImageItem.getId()));
            }
        } else if (gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
            List<RemoteLottieEntity> info2 = ((in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) gridWidgetItem).getInfo();
            arrayList = new ArrayList(b0.q(info2, 10));
            for (RemoteLottieEntity remoteLottieEntity : info2) {
                arrayList.add(new g(remoteLottieEntity.getData().getLottieUrl(), InstamartAssetExtensionReporter$AssetType.LOTTIE, remoteLottieEntity.getData().getId(), "lottie_url"));
            }
        } else if (gridWidgetItem instanceof GridMediaSection) {
            List<Object> info3 = ((GridMediaSection) gridWidgetItem).getInfo();
            arrayList = new ArrayList();
            for (Object obj : info3) {
                if (obj instanceof GridImageItem) {
                    GridImageItem gridImageItem2 = (GridImageItem) obj;
                    iterableC = z.c(a(this, gridImageItem2.getImageId(), gridImageItem2.getId()));
                } else if (obj instanceof RemoteLottieEntity) {
                    RemoteLottieEntity remoteLottieEntity2 = (RemoteLottieEntity) obj;
                    iterableC = z.c(new g(remoteLottieEntity2.getData().getLottieUrl(), InstamartAssetExtensionReporter$AssetType.LOTTIE, remoteLottieEntity2.getData().getId(), "lottie_url"));
                } else if (obj instanceof VideoCard) {
                    VideoCard videoCard = (VideoCard) obj;
                    iterableC = c(videoCard.getVideoId(), InstamartAssetExtensionReporter$AssetType.VIDEO, videoCard.getThumbnail(), videoCard.getId());
                } else {
                    iterableC = EmptyList.f87280a;
                }
                f0.u(iterableC, arrayList);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        this.f55476a.b(businessLine, str, arrayList, null);
    }
}

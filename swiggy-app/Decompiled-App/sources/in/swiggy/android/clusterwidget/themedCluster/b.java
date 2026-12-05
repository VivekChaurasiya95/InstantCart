package in.swiggy.android.clusterwidget.themedCluster;

import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.clusterwidget.datamodel.k;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.mndutils.datamodel.e;
import in.swiggy.android.mndutils.datamodel.f;
import in.swiggy.android.mndutils.navigation.x;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31274a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f31275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f31276d;

    public b(c cVar, BusinessLine businessLine) {
        businessLine.getClass();
        this.f31274a = cVar;
        this.b = businessLine;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f31275c = mutableLiveData;
        this.f31276d = mutableLiveData;
    }

    public final void a(ArrayList arrayList, GridLayout gridLayout, GridWidgetItem gridWidgetItem) {
        if (gridWidgetItem instanceof GridImageSection) {
            GridImageSection gridImageSection = (GridImageSection) gridWidgetItem;
            Iterator<T> it = gridImageSection.getInfo().iterator();
            while (it.hasNext()) {
                b(arrayList, ((GridImageItem) it.next()).getImageId(), gridLayout, gridImageSection.getStyle());
            }
            return;
        }
        if (gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
            in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) gridWidgetItem;
            for (RemoteLottieEntity remoteLottieEntity : aVar.getInfo()) {
                c(arrayList, remoteLottieEntity.getData().getThumbnail(), gridLayout, aVar.getItemStyle());
                arrayList.add(new f(remoteLottieEntity.getData().getLottieUrl()));
            }
            return;
        }
        if (gridWidgetItem instanceof GridMediaSection) {
            GridMediaSection gridMediaSection = (GridMediaSection) gridWidgetItem;
            for (Object obj : gridMediaSection.getInfo()) {
                if (obj instanceof GridImageItem) {
                    b(arrayList, ((GridImageItem) obj).getImageId(), gridLayout, gridMediaSection.getStyle());
                } else if (obj instanceof RemoteLottieEntity) {
                    c(arrayList, ((RemoteLottieEntity) obj).getData().getThumbnail(), gridLayout, gridMediaSection.getStyle());
                } else if (obj instanceof VideoCard) {
                    String thumbnail = ((VideoCard) obj).getThumbnail();
                    ItemStyle style = gridMediaSection.getStyle();
                    if (!StringsKt.T(thumbnail)) {
                        d dVar = new d(gridLayout, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        c cVar = this.f31274a;
                        dVar.f85378f = cVar;
                        arrayList.add(new e(c.l(cVar, dVar.d(), dVar.e(), thumbnail, this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
                    }
                }
            }
        }
    }

    public final void b(ArrayList arrayList, String str, GridLayout gridLayout, ItemStyle itemStyle) {
        d dVar = new d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        c cVar = this.f31274a;
        dVar.f85378f = cVar;
        arrayList.add(new e(c.l(cVar, dVar.d(), dVar.e(), str, this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
    }

    public final void c(ArrayList arrayList, String str, GridLayout gridLayout, ItemStyle itemStyle) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        d dVar = new d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        c cVar = this.f31274a;
        dVar.f85378f = cVar;
        arrayList.add(new e(c.l(cVar, dVar.d(), dVar.e(), str, this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
    }

    public final void d(l lVar) {
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA;
        ArrayList arrayList = new ArrayList();
        List listI = lVar.i();
        ArrayList<in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b> arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        for (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar : arrayList2) {
            if (bVar != null) {
                List listC = z.c(CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER);
                in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA2 = bVar.a();
                if (CollectionsKt.N(listC, dVarA2 != null ? dVarA2.j() : null) && (dVarA = bVar.a()) != null) {
                    in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE = dVarA.e();
                    boolean z = bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c;
                    c cVar = this.f31274a;
                    if (z) {
                        float fC = dVarA.c();
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - dVarA.u().getStart()) - dVarA.u().getEnd();
                        k kVar = fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new k(iD, -2) : new k(iD, (int) (iD * fC));
                        arrayList.add(new e(c.l(cVar, kVar.b, kVar.f31171a, ((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVarE).b(), this.b, 48), BucketKey$BucketKeyValue.AGGRESSIVE));
                    } else if (bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) {
                        arrayList.add(new f(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) bVarE).b()));
                    }
                    for (ListingCardEntity listingCardEntity : dVarA.g()) {
                        if (listingCardEntity instanceof GridEntity) {
                            GridEntity gridEntity = (GridEntity) listingCardEntity;
                            a(arrayList, gridEntity.getData().getLayout(), gridEntity.getData().getWidgetItem());
                        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                            in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity;
                            Padding containerPadding = dVar.a().f().getContainerStyle().getContainerPadding();
                            for (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar : dVar.a().e()) {
                                Object objC = eVar.c();
                                if (objC instanceof GridImageItem) {
                                    float fD = eVar.d();
                                    containerPadding.getClass();
                                    j jVar = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                    arrayList.add(new e(c.l(cVar, (int) (((jVar.d() - containerPadding.getLeft()) - containerPadding.getRight()) * fD), (int) (((jVar.d() - containerPadding.getLeft()) - containerPadding.getRight()) * eVar.j()), ((GridImageItem) objC).getImageId(), this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
                                } else if (objC instanceof RemoteLottieItem) {
                                    float fD2 = eVar.d();
                                    containerPadding.getClass();
                                    j jVar2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                    int iD2 = (int) (((jVar2.d() - containerPadding.getLeft()) - containerPadding.getRight()) * fD2);
                                    int iD3 = (int) (((jVar2.d() - containerPadding.getLeft()) - containerPadding.getRight()) * eVar.j());
                                    RemoteLottieItem remoteLottieItem = (RemoteLottieItem) objC;
                                    if (com.google.android.play.core.appupdate.b.v0(remoteLottieItem.getThumbnail())) {
                                        arrayList.add(new e(c.l(cVar, iD2, iD3, remoteLottieItem.getThumbnail(), this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
                                    }
                                }
                            }
                        }
                    }
                    List<ListingCardEntity> listS = dVarA.s();
                    if (listS != null) {
                        for (ListingCardEntity listingCardEntity2 : listS) {
                            if (listingCardEntity2 instanceof GridEntity) {
                                GridEntity gridEntity2 = (GridEntity) listingCardEntity2;
                                a(arrayList, gridEntity2.getData().getLayout(), gridEntity2.getData().getWidgetItem());
                            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar2 = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity2;
                                Padding containerPadding2 = dVar2.a().f().getContainerStyle().getContainerPadding();
                                for (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar2 : dVar2.a().e()) {
                                    Object objC2 = eVar2.c();
                                    if (objC2 instanceof GridImageItem) {
                                        float fD3 = eVar2.d();
                                        containerPadding2.getClass();
                                        j jVar3 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                        arrayList.add(new e(c.l(cVar, (int) (((jVar3.d() - containerPadding2.getLeft()) - containerPadding2.getRight()) * fD3), (int) (((jVar3.d() - containerPadding2.getLeft()) - containerPadding2.getRight()) * eVar2.j()), ((GridImageItem) objC2).getImageId(), this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
                                    } else if (objC2 instanceof RemoteLottieItem) {
                                        float fD4 = eVar2.d();
                                        containerPadding2.getClass();
                                        j jVar4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
                                        int iD4 = (int) (((jVar4.d() - containerPadding2.getLeft()) - containerPadding2.getRight()) * fD4);
                                        int iD5 = (int) (((jVar4.d() - containerPadding2.getLeft()) - containerPadding2.getRight()) * eVar2.j());
                                        RemoteLottieItem remoteLottieItem2 = (RemoteLottieItem) objC2;
                                        if (com.google.android.play.core.appupdate.b.v0(remoteLottieItem2.getThumbnail())) {
                                            arrayList.add(new e(c.l(cVar, iD4, iD5, remoteLottieItem2.getThumbnail(), this.b, 48), BucketKey$BucketKeyValue.MODERATE_LOW));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f31275c.setValue(new in.swiggy.android.commons.utils.l(new x(arrayList)));
    }
}

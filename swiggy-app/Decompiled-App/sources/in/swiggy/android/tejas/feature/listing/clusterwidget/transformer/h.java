package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardList;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final dagger.a cardListStyleTransformer;

    @NotNull
    private final dagger.a clusterToggledStatesTransformer;

    @NotNull
    private final dagger.a resultEntityFactory;

    public h(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.resultEntityFactory = aVar;
        this.clusterToggledStatesTransformer = aVar2;
        this.cardListStyleTransformer = aVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CardListType cardListType;
        CardListStyle cardListStyle;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        ThemeType themeTypeP;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarF;
        WidgetMargin widgetMarginB;
        List arrayList;
        List<in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b> listA;
        GridMediaSection gridMediaSection;
        List<Object> info;
        RemoteLottieItem data;
        List info2;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e eVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e) obj;
        eVar.getClass();
        String strB = eVar.b();
        String strC = eVar.c();
        CardList cardListA = eVar.a();
        ArrayList<ListingCardEntity> arrayList2 = new ArrayList();
        Iterator it = cardListA.getCards().iterator();
        while (it.hasNext()) {
            List<ListingCardEntity> list = (List) ((in.swiggy.android.tejas.commons.transformers.c) this.resultEntityFactory.get()).transform((Card) it.next());
            if (list != null) {
                strB.getClass();
                strC.getClass();
                RequestContextMetadata requestContextMetadata = !StringsKt.T(strB) ? new RequestContextMetadata(strB, strC, null, null, 12, null) : null;
                for (ListingCardEntity listingCardEntity : list) {
                    if (requestContextMetadata != null) {
                        listingCardEntity.setContextMetadata(requestContextMetadata);
                    }
                    if ((listingCardEntity instanceof GridEntity) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.instamart.pathways.model.d) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) || (listingCardEntity instanceof NudgeListingCardEntity) || (listingCardEntity instanceof BalanceSummaryWidgetEntity)) {
                        arrayList2.add(listingCardEntity);
                    }
                }
            }
        }
        com.swiggy.gandalf.widgets.v2.CardListType card_list_type = cardListA.getCard_list_type();
        if (Intrinsics.e(card_list_type, com.swiggy.gandalf.widgets.v2.CardListType.CARD_LIST_TYPE_MASTHEAD.INSTANCE)) {
            cardListType = CardListType.MASTHEAD;
        } else if (Intrinsics.e(card_list_type, com.swiggy.gandalf.widgets.v2.CardListType.CARD_LIST_TYPE_STORIES.INSTANCE)) {
            cardListType = CardListType.STORIES;
        } else {
            if (!Intrinsics.e(card_list_type, com.swiggy.gandalf.widgets.v2.CardListType.CARD_LIST_TYPE_CLUSTER_WIDGET.INSTANCE)) {
                return null;
            }
            cardListType = CardListType.INLINE;
        }
        CardListType cardListType2 = cardListType;
        ArrayList<Object> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!(((ListingCardEntity) obj2) instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty() && !a0.j(CardListType.STORIES, CardListType.MASTHEAD).contains(cardListType2)) {
            return null;
        }
        CardListViewType cardListViewType = Intrinsics.e(cardListA.getCard_list_view_type(), com.swiggy.gandalf.widgets.v2.CardListViewType.CARD_LIST_VIEW_TYPE_THEMED.INSTANCE) ? CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER : CardListViewType.CARD_LIST_VIEW_TYPE_INVALID;
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA = null;
        for (ListingCardEntity listingCardEntity2 : arrayList2) {
            if (listingCardEntity2 instanceof GridEntity) {
                GridEntity gridEntity = (GridEntity) listingCardEntity2;
                GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a ? (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem : null;
                if (aVar == null || (info2 = aVar.getInfo()) == null) {
                    gridMediaSection = null;
                } else {
                    List list2 = info2;
                    gridMediaSection = null;
                    ArrayList arrayList5 = new ArrayList(b0.q(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((RemoteLottieEntity) it2.next()).getData().setShouldShowThumbnail(true);
                        arrayList5.add(Unit.f87273a);
                    }
                }
                GridWidgetItem widgetItem2 = gridEntity.getData().getWidgetItem();
                GridMediaSection gridMediaSection2 = widgetItem2 instanceof GridMediaSection ? (GridMediaSection) widgetItem2 : gridMediaSection;
                if (gridMediaSection2 != null && (info = gridMediaSection2.getInfo()) != null) {
                    List<Object> list3 = info;
                    ArrayList arrayList6 = new ArrayList(b0.q(list3, 10));
                    for (Object obj3 : list3) {
                        ?? r14 = obj3 instanceof RemoteLottieEntity ? (RemoteLottieEntity) obj3 : gridMediaSection;
                        if (r14 != 0 && (data = r14.getData()) != null) {
                            data.setShouldShowThumbnail(true);
                        }
                        arrayList6.add(Unit.f87273a);
                    }
                }
                arrayList4.add(gridEntity.getWidgetId());
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity2;
                List listE = dVar.a().e();
                ArrayList arrayList7 = new ArrayList(b0.q(listE, 10));
                Iterator it3 = listE.iterator();
                while (it3.hasNext()) {
                    Object objC = ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.e) it3.next()).c();
                    RemoteLottieItem remoteLottieItem = objC instanceof RemoteLottieItem ? (RemoteLottieItem) objC : null;
                    if (remoteLottieItem != null) {
                        remoteLottieItem.setShouldShowThumbnail(true);
                    }
                    arrayList7.add(Unit.f87273a);
                }
                arrayList4.add(dVar.a().d());
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.instamart.pathways.model.d) {
                arrayList4.add(((in.swiggy.android.tejas.feature.instamart.pathways.model.d) listingCardEntity2).b());
                z = true;
            } else if (listingCardEntity2 instanceof NudgeListingCardEntity) {
                arrayList4.add(((NudgeListingCardEntity) listingCardEntity2).getWidgetId());
            } else if (listingCardEntity2 instanceof BalanceSummaryWidgetEntity) {
                arrayList4.add(((BalanceSummaryWidgetEntity) listingCardEntity2).getWidgetId());
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                cVarA = ((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) listingCardEntity2).a();
            }
        }
        List listR0 = CollectionsKt.r0(arrayList4);
        if (Intrinsics.e(cardListA.getCard_list_type(), com.swiggy.gandalf.widgets.v2.CardListType.CARD_LIST_TYPE_CLUSTER_WIDGET.INSTANCE)) {
            in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) this.cardListStyleTransformer.get();
            com.swiggy.gandalf.widgets.v2.CardListStyle card_list_style = cardListA.getCard_list_style();
            if (card_list_style == null) {
                card_list_style = new com.swiggy.gandalf.widgets.v2.CardListStyle(null, null, null, 7, null);
            }
            cardListStyle = (CardListStyle) cVar.transform(card_list_style);
        } else {
            cardListStyle = null;
        }
        if (cardListStyle != null) {
            for (Object obj4 : arrayList3) {
                if (obj4 instanceof IConsumeParentWidgetStyling) {
                    ((IConsumeParentWidgetStyling) obj4).setParentStyling(cardListStyle);
                }
            }
        }
        if (cVarA == null || (listA = cVarA.a()) == null) {
            bVar = null;
        } else {
            bVar = null;
            for (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar2 : listA) {
                if (Intrinsics.e(listR0, CollectionsKt.r0(bVar2.o()))) {
                    bVar = bVar2;
                }
            }
        }
        if (bVar == null || (themeTypeP = bVar.p()) == null) {
            in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            themeTypeP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.defaultTheme;
        }
        ThemeType themeType = themeTypeP;
        float fD = bVar != null ? bVar.d() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (bVar == null || (bVarF = bVar.f()) == null) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            bVarF = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar3 = bVarF;
        boolean zL = bVar != null ? bVar.l() : false;
        String strC2 = bVar != null ? bVar.c() : null;
        String str = strC2 == null ? "" : strC2;
        if (cVarA == null || (widgetMarginB = cVarA.b()) == null) {
            WidgetMargin.INSTANCE.getClass();
            widgetMarginB = WidgetMargin.f16default;
        }
        WidgetMargin widgetMargin = widgetMarginB;
        boolean zC = cVarA != null ? cVarA.c() : false;
        String strK = bVar != null ? bVar.k() : null;
        String str2 = strK == null ? "" : strK;
        int iG = bVar != null ? bVar.g() : 80;
        FrequencyCapping frequencyCappingJ = bVar != null ? bVar.j() : null;
        String strH = bVar != null ? bVar.h() : null;
        String strI = bVar != null ? bVar.i() : null;
        if (cardListViewType != CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER) {
            CardListStyle cardListStyle2 = cardListStyle;
            CardListViewType cardListViewType2 = cardListViewType;
            String strE = bVar != null ? bVar.e() : null;
            boolean z2 = bVar == null;
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : arrayList2) {
                if (obj5 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                    arrayList8.add(obj5);
                }
            }
            return new in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d(arrayList3, cardListType2, themeType, fD, zL, str, widgetMargin, str2, bVar3, iG, strH, strI, frequencyCappingJ, cardListViewType2, cardListStyle2, strE, null, z, z2, zC, arrayList8.size(), bVar != null ? bVar.n() : null));
        }
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.f fVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.f) ((in.swiggy.android.tejas.commons.transformers.c) this.clusterToggledStatesTransformer.get()).transform(arrayList3);
        if (fVar == null || (arrayList = fVar.b()) == null) {
            arrayList = new ArrayList();
        }
        List list4 = arrayList;
        String strE2 = bVar != null ? bVar.e() : null;
        List listA2 = fVar != null ? fVar.a() : null;
        boolean z3 = bVar == null;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj6 : arrayList2) {
            if (obj6 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                arrayList9.add(obj6);
            }
        }
        return new in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d(list4, cardListType2, themeType, fD, zL, str, widgetMargin, str2, bVar3, iG, strH, strI, frequencyCappingJ, cardListViewType, cardListStyle, strE2, listA2, z, z3, zC, arrayList9.size(), bVar != null ? bVar.n() : null));
    }
}

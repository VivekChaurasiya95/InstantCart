package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MediatorLiveData;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mndutils.navigation.r2;
import in.swiggy.android.mndutils.navigation.s2;
import in.swiggy.android.mndutils.navigation.x2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.listing.fliptext.model.FlipTextData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42691a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f42692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, List list) {
        super(2, dVar);
        this.b = o0Var;
        this.f42692c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1 discoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1 = new DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1(dVar, this.b, this.f42692c);
        discoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1.f42691a = obj;
        return discoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listB;
        List listB2;
        Object next;
        ListingCardEntity listingCardEntityA;
        Object data;
        GridEntity gridEntityC;
        CardGrid data2;
        RemoteLottieEntity remoteLottieEntity;
        RemoteLottieItem data3;
        List listB3;
        FlipTextData flipTextDataA;
        String strB;
        ThemeInfo defaultMode;
        int iQ;
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.b;
        MediatorLiveData mediatorLiveData = o0Var.A;
        ThemeType themeType = o0Var.s;
        List list = this.f42692c;
        in.swiggy.android.mndutils.model.i iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        iVar = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.l) {
                    arrayList.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.l lVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.l) CollectionsKt.firstOrNull(arrayList);
            if (lVar != null) {
                if (themeType == ThemeType.DARK) {
                    WidgetTheme widgetThemeL = lVar.l();
                    if (widgetThemeL != null) {
                        defaultMode = widgetThemeL.getDarkMode();
                    } else {
                        defaultMode = null;
                    }
                } else {
                    WidgetTheme widgetThemeL2 = lVar.l();
                    if (widgetThemeL2 != null) {
                        defaultMode = widgetThemeL2.getDefaultMode();
                    } else {
                        defaultMode = null;
                    }
                }
                String backgroundColor = defaultMode != null ? defaultMode.getBackgroundColor() : null;
                if (o0Var.c5() && in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                    in.swiggy.android.mvvm.services.k kVarY4 = o0Var.y4();
                    int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                    int i3 = themeType != null ? in.swiggy.android.dlsutils.g.b[themeType.ordinal()] : -1;
                    if (i3 == 1) {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (i3 != 2) {
                        i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    iQ = kVarY4.t(iF, i2);
                } else {
                    iQ = com.facebook.appevents.internal.e.Q(backgroundColor, -1);
                }
                o0Var.w5(Integer.valueOf(iQ));
            }
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                    arrayList2.add(obj3);
                }
            }
            in.swiggy.android.tejas.feature.home.transformers.g gVar = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList2);
            if (gVar != null && (listB3 = gVar.b()) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listB3) {
                    if (obj4 instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a) {
                        arrayList3.add(obj4);
                    }
                }
                in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) CollectionsKt.firstOrNull(arrayList3);
                if (aVar != null && (flipTextDataA = aVar.a()) != null) {
                    in.swiggy.android.tejas.feature.home.b bVar = (in.swiggy.android.tejas.feature.home.b) CollectionsKt.W(0, flipTextDataA.getCardMessages());
                    if (bVar == null || (strB = bVar.b()) == null) {
                        strB = "";
                    }
                    String creativeId = flipTextDataA.getCreativeId();
                    in.swiggy.android.mndutils.model.g gVar2 = new in.swiggy.android.mndutils.model.g(strB, creativeId != null ? creativeId : "");
                    if (o0Var.f42908d.b()) {
                        ((in.swiggy.android.discovery.viewmodels.o) o0Var.Q2.getF87262a()).S3(gVar2);
                    }
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new r2(gVar2)));
                }
            }
        }
        if (list != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : list) {
                if (obj5 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                    arrayList4.add(obj5);
                }
            }
            in.swiggy.android.tejas.feature.home.transformers.g gVar3 = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList4);
            if (gVar3 != null && (listB2 = gVar3.b()) != null) {
                Iterator it = listB2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a));
                ListingCardEntity listingCardEntity = (ListingCardEntity) next;
                if (listingCardEntity != null) {
                    in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a ? (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity : null;
                    if (aVar2 != null && (listingCardEntityA = aVar2.a()) != null && (data = listingCardEntityA.getData()) != null) {
                        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c cVar = data instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c ? (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data : null;
                        if (cVar != null && (gridEntityC = cVar.c()) != null && (data2 = gridEntityC.getData()) != null) {
                            GridWidgetItem widgetItem = data2.getWidgetItem();
                            in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar3 = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a ? (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem : null;
                            if (aVar3 != null && (remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.W(0, aVar3.getInfo())) != null && (data3 = remoteLottieEntity.getData()) != null) {
                                ItemStyle itemStyle = aVar3.getItemStyle();
                                in.swiggy.android.mndutils.model.i iVar2 = new in.swiggy.android.mndutils.model.i(data3.getLottieUrl(), new in.swiggy.android.listingkit.utils.c(o0Var.f42910f, itemStyle != null ? itemStyle.getWidth() : null, itemStyle != null ? itemStyle.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112).c(), in.swiggy.android.utils.k.d(data2.getLayout().getWidgetPadding().getBottom(), o0Var.f42910f), data3.getDynamicInfoV2(), data3.getRemoteLottieProperties().getRepeatCount(), l0.b[data3.getRemoteLottieProperties().getRepeatMode().ordinal()] == 1 ? 2 : 1, null, new in.swiggy.android.discovery.fragment.c(24));
                                iVar2.f57217j = data3.getId();
                                iVar = iVar2;
                            }
                        }
                    }
                }
            }
        }
        if (iVar != null) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new s2(iVar)));
        }
        ArrayList arrayList5 = new ArrayList();
        if (list != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj6 : list) {
                if (obj6 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                    arrayList6.add(obj6);
                }
            }
            in.swiggy.android.tejas.feature.home.transformers.g gVar4 = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList6);
            if (gVar4 != null && (listB = gVar4.b()) != null) {
                ArrayList arrayList7 = new ArrayList();
                for (Object obj7 : listB) {
                    if (obj7 instanceof BottomBarEntity) {
                        arrayList7.add(obj7);
                    }
                }
                com.payu.otpparser.d.R(arrayList7, new p1(1, o0Var, arrayList5));
            }
        }
        o0Var.P4 = arrayList5;
        if (!arrayList5.isEmpty()) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new x2(o0Var.P4)));
        }
        return Unit.f87273a;
    }
}

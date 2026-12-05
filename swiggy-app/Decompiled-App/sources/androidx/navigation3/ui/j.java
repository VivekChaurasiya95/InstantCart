package androidx.navigation3.ui;

import androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1;
import androidx.work.impl.model.p;
import androidx.work.impl.model.r;
import androidx.work.impl.workers.ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1;
import coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1;
import coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1;
import com.google.accompanist.pager.Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.formV2.statemanagers.SaveAsStateManager$special$$inlined$map$1$2$1;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$special$$inlined$map$1$2$1;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$special$$inlined$map$2$2$1;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.UploadState;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.commonapp.search.compose.location.CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1;
import in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.compose.screen.host.n6;
import in.swiggy.android.compose.search.contract.n;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.state.SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1;
import in.swiggy.android.compose.search.state.SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1;
import in.swiggy.android.compose.search.state.SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.dagger.LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1;
import in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1;
import in.swiggy.android.discovery.fragment.DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1;
import in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1;
import in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dodigitalmenu.repository.DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1;
import in.swiggy.android.feature.collection.titleBar.controller.CollectionTitleBarController$special$$inlined$map$2$2$1;
import in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1;
import in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1;
import in.swiggy.android.foodcart.fragments.CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.giftingCart.GiftingCartImpl$cartUpdates$$inlined$map$1$2$1;
import in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1;
import in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1;
import in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1;
import in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1;
import in.swiggy.android.imCart.m;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11213a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    public /* synthetic */ j(kotlinx.coroutines.flow.h hVar, int i2) {
        this.f11213a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:141:0x024a  */
    /* JADX WARN: Code duplicated, block: B:164:0x029b  */
    /* JADX WARN: Code duplicated, block: B:180:0x02df  */
    /* JADX WARN: Code duplicated, block: B:203:0x034c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0388  */
    /* JADX WARN: Code duplicated, block: B:237:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:255:0x0401  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:275:0x0449  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:319:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:335:0x052e  */
    /* JADX WARN: Code duplicated, block: B:351:0x0572  */
    /* JADX WARN: Code duplicated, block: B:369:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:385:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:403:0x063a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:426:0x068b  */
    /* JADX WARN: Code duplicated, block: B:456:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:477:0x0749  */
    /* JADX WARN: Code duplicated, block: B:495:0x078a  */
    /* JADX WARN: Code duplicated, block: B:524:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:561:0x0899  */
    /* JADX WARN: Code duplicated, block: B:579:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:598:0x091c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        NavDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1 navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1;
        WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1;
        ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1;
        AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1;
        ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1;
        Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1 pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1;
        SaveAsStateManager$special$$inlined$map$1$2$1 saveAsStateManager$special$$inlined$map$1$2$1;
        BuildingPhotoStateManager$special$$inlined$map$1$2$1 buildingPhotoStateManager$special$$inlined$map$1$2$1;
        UploadState uploadState;
        BuildingPhotoStateManager$special$$inlined$map$2$2$1 buildingPhotoStateManager$special$$inlined$map$2$2$1;
        MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1 mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1;
        CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1 compassSearchLocationChangeSource$changes$$inlined$map$1$2$1;
        MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1 mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1;
        SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1 searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1;
        SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1 searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1;
        SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1 searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1;
        LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1 landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1;
        MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1 menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1;
        DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1 discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1;
        DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1 discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1;
        DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1 discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1;
        DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1 doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1;
        Object objA;
        CollectionTitleBarController$special$$inlined$map$2$2$1 collectionTitleBarController$special$$inlined$map$2$2$1;
        OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1 ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1;
        Object obj2;
        OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1 ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1;
        CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1 cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1;
        GiftingCartImpl$cartUpdates$$inlined$map$1$2$1 giftingCartImpl$cartUpdates$$inlined$map$1$2$1;
        Object bVar;
        InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1;
        InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1;
        InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1;
        InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1;
        int i2 = this.f11213a;
        l aVar = coil.size.b.f13398c;
        boolean z = false;
        kotlinx.coroutines.flow.h hVar = this.b;
        Object objA2 = null;
        switch (i2) {
            case 0:
                if (dVar instanceof NavDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1) {
                    navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1 = (NavDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i3 = navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj3 = navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1.f11166a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj3);
                    if (!((Boolean) obj).booleanValue()) {
                        navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, navDisplayKt__NavDisplayKt$NavDisplay$16$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
            case 1:
                if (dVar instanceof WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1) {
                    workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 = (WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1) dVar;
                    int i5 = workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 = new WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 = new WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1(this, dVar);
                }
                Object obj4 = workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1.f12613a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj4);
                    r rVar = (r) CollectionsKt.firstOrNull((List) obj);
                    objA2 = rVar != null ? rVar.a() : null;
                    workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(objA2, workSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
            case 2:
                if (dVar instanceof ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) {
                    constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = (ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) dVar;
                    int i7 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.b;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.b = i7 - Integer.MIN_VALUE;
                    } else {
                        constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1(this, dVar);
                    }
                } else {
                    constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1(this, dVar);
                }
                Object obj5 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.f12815a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i8 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.b;
                if (i8 == 0) {
                    kotlin.l.b(obj5);
                    if (obj instanceof androidx.work.impl.constraints.b) {
                        constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.b = 1;
                        if (hVar.emit(obj, constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj5);
                }
                return Unit.f87273a;
            case 3:
                if (dVar instanceof AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) {
                    asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = (AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) dVar;
                    int i9 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.b;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.b = i9 - Integer.MIN_VALUE;
                    } else {
                        asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = new AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(this, dVar);
                    }
                } else {
                    asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = new AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(this, dVar);
                }
                Object obj6 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.f13018a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.b;
                if (i10 == 0) {
                    kotlin.l.b(obj6);
                    long j2 = ((androidx.compose.ui.geometry.e) obj).f7003a;
                    if (j2 == 9205357640488583168L) {
                        objA2 = coil.size.f.f13399c;
                    } else if (androidx.compose.ui.geometry.e.d(j2) >= 0.5d && androidx.compose.ui.geometry.e.b(j2) >= 0.5d) {
                        float fD = androidx.compose.ui.geometry.e.d(j2);
                        l aVar2 = (Float.isInfinite(fD) || Float.isNaN(fD)) ? aVar : new coil.size.a(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(j2)));
                        float fB = androidx.compose.ui.geometry.e.b(j2);
                        if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                            aVar = new coil.size.a(kotlin.math.c.b(androidx.compose.ui.geometry.e.b(j2)));
                        }
                        objA2 = new coil.size.f(aVar2, aVar);
                    }
                    if (objA2 != null) {
                        asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.b = 1;
                        if (hVar.emit(objA2, asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj6);
                }
                return Unit.f87273a;
            case 4:
                if (dVar instanceof ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) {
                    constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = (ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) dVar;
                    int i11 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.b = i11 - Integer.MIN_VALUE;
                    } else {
                        constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = new ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1(this, dVar);
                    }
                } else {
                    constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = new ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1(this, dVar);
                }
                Object obj7 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.f13020a;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.b;
                if (i12 == 0) {
                    kotlin.l.b(obj7);
                    long j3 = ((androidx.compose.ui.unit.b) obj).f8722a;
                    if (!androidx.compose.ui.unit.b.l(j3)) {
                        l aVar3 = androidx.compose.ui.unit.b.e(j3) ? new coil.size.a(androidx.compose.ui.unit.b.i(j3)) : aVar;
                        if (androidx.compose.ui.unit.b.d(j3)) {
                            aVar = new coil.size.a(androidx.compose.ui.unit.b.h(j3));
                        }
                        objA2 = new coil.size.f(aVar3, aVar);
                    }
                    if (objA2 != null) {
                        constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.b = 1;
                        if (hVar.emit(objA2, constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj7);
                }
                return Unit.f87273a;
            case 5:
                if (dVar instanceof Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1) {
                    pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1 = (Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i13 = pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1.b = i13 - Integer.MIN_VALUE;
                    } else {
                        pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1 = new Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1 = new Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj8 = pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1.f16565a;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i14 = pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i14 == 0) {
                    kotlin.l.b(obj8);
                    if (!((Boolean) obj).booleanValue()) {
                        pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    }
                } else {
                    if (i14 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj8);
                }
                return Unit.f87273a;
            case 6:
                if (dVar instanceof SaveAsStateManager$special$$inlined$map$1$2$1) {
                    saveAsStateManager$special$$inlined$map$1$2$1 = (SaveAsStateManager$special$$inlined$map$1$2$1) dVar;
                    int i15 = saveAsStateManager$special$$inlined$map$1$2$1.b;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        saveAsStateManager$special$$inlined$map$1$2$1.b = i15 - Integer.MIN_VALUE;
                    } else {
                        saveAsStateManager$special$$inlined$map$1$2$1 = new SaveAsStateManager$special$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    saveAsStateManager$special$$inlined$map$1$2$1 = new SaveAsStateManager$special$$inlined$map$1$2$1(this, dVar);
                }
                Object obj9 = saveAsStateManager$special$$inlined$map$1$2$1.f27908a;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i16 = saveAsStateManager$special$$inlined$map$1$2$1.b;
                if (i16 == 0) {
                    kotlin.l.b(obj9);
                    in.swiggy.address.formV2.statemanagers.common.a aVar4 = (in.swiggy.address.formV2.statemanagers.common.a) obj;
                    if (aVar4.f27961a.length() > 0 && (aVar4.f27967h instanceof y)) {
                        z = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    saveAsStateManager$special$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(boolValueOf, saveAsStateManager$special$$inlined$map$1$2$1) == coroutineSingletons7) {
                        return coroutineSingletons7;
                    }
                } else {
                    if (i16 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj9);
                }
                return Unit.f87273a;
            case 7:
                if (dVar instanceof BuildingPhotoStateManager$special$$inlined$map$1$2$1) {
                    buildingPhotoStateManager$special$$inlined$map$1$2$1 = (BuildingPhotoStateManager$special$$inlined$map$1$2$1) dVar;
                    int i17 = buildingPhotoStateManager$special$$inlined$map$1$2$1.b;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        buildingPhotoStateManager$special$$inlined$map$1$2$1.b = i17 - Integer.MIN_VALUE;
                    } else {
                        buildingPhotoStateManager$special$$inlined$map$1$2$1 = new BuildingPhotoStateManager$special$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    buildingPhotoStateManager$special$$inlined$map$1$2$1 = new BuildingPhotoStateManager$special$$inlined$map$1$2$1(this, dVar);
                }
                Object obj10 = buildingPhotoStateManager$special$$inlined$map$1$2$1.f27925a;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i18 = buildingPhotoStateManager$special$$inlined$map$1$2$1.b;
                if (i18 == 0) {
                    kotlin.l.b(obj10);
                    List list = (List) obj;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.c) it.next();
                                if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a) || ((uploadState = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar).b) != UploadState.UPLOADING && uploadState != UploadState.FAILED)) {
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    buildingPhotoStateManager$special$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(boolValueOf2, buildingPhotoStateManager$special$$inlined$map$1$2$1) == coroutineSingletons8) {
                        return coroutineSingletons8;
                    }
                } else {
                    if (i18 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj10);
                }
                return Unit.f87273a;
            case 8:
                if (dVar instanceof BuildingPhotoStateManager$special$$inlined$map$2$2$1) {
                    buildingPhotoStateManager$special$$inlined$map$2$2$1 = (BuildingPhotoStateManager$special$$inlined$map$2$2$1) dVar;
                    int i19 = buildingPhotoStateManager$special$$inlined$map$2$2$1.b;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        buildingPhotoStateManager$special$$inlined$map$2$2$1.b = i19 - Integer.MIN_VALUE;
                    } else {
                        buildingPhotoStateManager$special$$inlined$map$2$2$1 = new BuildingPhotoStateManager$special$$inlined$map$2$2$1(this, dVar);
                    }
                } else {
                    buildingPhotoStateManager$special$$inlined$map$2$2$1 = new BuildingPhotoStateManager$special$$inlined$map$2$2$1(this, dVar);
                }
                Object obj11 = buildingPhotoStateManager$special$$inlined$map$2$2$1.f27927a;
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i20 = buildingPhotoStateManager$special$$inlined$map$2$2$1.b;
                if (i20 == 0) {
                    kotlin.l.b(obj11);
                    int i21 = in.swiggy.address.formV2.statemanagers.buildingPhoto.f.f27941a[((AddressTag) obj).ordinal()];
                    if (i21 != 1 && i21 != 2 && i21 != 3) {
                        p.j();
                        return null;
                    }
                    buildingPhotoStateManager$special$$inlined$map$2$2$1.b = 1;
                    if (hVar.emit("Location Photos", buildingPhotoStateManager$special$$inlined$map$2$2$1) == coroutineSingletons9) {
                        return coroutineSingletons9;
                    }
                } else {
                    if (i20 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj11);
                }
                return Unit.f87273a;
            case 9:
                if (dVar instanceof MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1) {
                    mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1 = (MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i22 = mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1.b = i22 - Integer.MIN_VALUE;
                    } else {
                        mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj12 = mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1.f29121a;
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i23 = mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i23 == 0) {
                    kotlin.l.b(obj12);
                    if (!((Boolean) obj).booleanValue()) {
                        mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, mapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons10) {
                            return coroutineSingletons10;
                        }
                    }
                } else {
                    if (i23 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj12);
                }
                return Unit.f87273a;
            case 10:
                if (dVar instanceof CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1) {
                    compassSearchLocationChangeSource$changes$$inlined$map$1$2$1 = (CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1) dVar;
                    int i24 = compassSearchLocationChangeSource$changes$$inlined$map$1$2$1.b;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        compassSearchLocationChangeSource$changes$$inlined$map$1$2$1.b = i24 - Integer.MIN_VALUE;
                    } else {
                        compassSearchLocationChangeSource$changes$$inlined$map$1$2$1 = new CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    compassSearchLocationChangeSource$changes$$inlined$map$1$2$1 = new CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1(this, dVar);
                }
                Object obj13 = compassSearchLocationChangeSource$changes$$inlined$map$1$2$1.f31385a;
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i25 = compassSearchLocationChangeSource$changes$$inlined$map$1$2$1.b;
                if (i25 == 0) {
                    kotlin.l.b(obj13);
                    in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) obj).f84864a;
                    n nVar = new n(eVar.f85061a, eVar.b);
                    compassSearchLocationChangeSource$changes$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(nVar, compassSearchLocationChangeSource$changes$$inlined$map$1$2$1) == coroutineSingletons11) {
                        return coroutineSingletons11;
                    }
                } else {
                    if (i25 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj13);
                }
                return Unit.f87273a;
            case 11:
                if (dVar instanceof MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1) {
                    mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1 = (MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i26 = mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1.b = i26 - Integer.MIN_VALUE;
                    } else {
                        mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj14 = mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1.f33748a;
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i27 = mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i27 == 0) {
                    kotlin.l.b(obj14);
                    if (((Number) obj).intValue() > 0) {
                        mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, mroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons12) {
                            return coroutineSingletons12;
                        }
                    }
                } else {
                    if (i27 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj14);
                }
                return Unit.f87273a;
            case 12:
                if (dVar instanceof SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1) {
                    searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1 = (SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i28 = searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1.b = i28 - Integer.MIN_VALUE;
                    } else {
                        searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1 = new SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1 = new SearchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj15 = searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1.f37463a;
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i29 = searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1.b;
                if (i29 == 0) {
                    kotlin.l.b(obj15);
                    f1 f1Var = (f1) obj;
                    Pair pair = new Pair(f1Var.b, f1Var.f36103i);
                    searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(pair, searchBarStateHolder$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons13) {
                        return coroutineSingletons13;
                    }
                } else {
                    if (i29 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj15);
                }
                return Unit.f87273a;
            case 13:
                if (dVar instanceof SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1) {
                    searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1 = (SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i30 = searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1.b = i30 - Integer.MIN_VALUE;
                    } else {
                        searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1 = new SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1 = new SearchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj16 = searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1.f37472a;
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i31 = searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1.b;
                if (i31 == 0) {
                    kotlin.l.b(obj16);
                    e1 e1Var = ((f1) obj).b;
                    searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(e1Var, searchComposeViewModel$3$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons14) {
                        return coroutineSingletons14;
                    }
                } else {
                    if (i31 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj16);
                }
                return Unit.f87273a;
            case 14:
                if (dVar instanceof SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1) {
                    searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1 = (SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i32 = searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1.b = i32 - Integer.MIN_VALUE;
                    } else {
                        searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1 = new SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1 = new SearchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj17 = searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1.f37478a;
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i33 = searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1.b;
                if (i33 == 0) {
                    kotlin.l.b(obj17);
                    f1 f1Var2 = (f1) obj;
                    if (Intrinsics.e(f1Var2.b, c1.f36085a) && f1Var2.f36101g != null) {
                        z = true;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(boolValueOf3, searchComposeViewModel$6$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons15) {
                        return coroutineSingletons15;
                    }
                } else {
                    if (i33 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj17);
                }
                return Unit.f87273a;
            case 15:
                if (dVar instanceof LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1) {
                    landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1 = (LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1) dVar;
                    int i34 = landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1.b;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1.b = i34 - Integer.MIN_VALUE;
                    } else {
                        landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1 = new LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1(this, dVar);
                    }
                } else {
                    landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1 = new LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1(this, dVar);
                }
                Object obj18 = landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1.f39278a;
                CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i35 = landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1.b;
                if (i35 == 0) {
                    kotlin.l.b(obj18);
                    Object objA3 = ((in.swiggy.android.commons.utils.l) obj).a();
                    in.swiggy.android.feature.menuv2.viewmodel.h hVar2 = objA3 instanceof in.swiggy.android.feature.menuv2.viewmodel.h ? (in.swiggy.android.feature.menuv2.viewmodel.h) objA3 : null;
                    if (hVar2 != null) {
                        CTA cta = hVar2.f49596a;
                        objA2 = new n6(cta.getType(), cta.getLink());
                    }
                    if (objA2 != null) {
                        landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1.b = 1;
                        if (hVar.emit(objA2, landingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1) == coroutineSingletons16) {
                            return coroutineSingletons16;
                        }
                    }
                } else {
                    if (i35 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj18);
                }
                return Unit.f87273a;
            case 16:
                if (dVar instanceof MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1) {
                    menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = (MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1) dVar;
                    int i36 = menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1.b;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1.b = i36 - Integer.MIN_VALUE;
                    } else {
                        menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = new MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, dVar);
                    }
                } else {
                    menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1 = new MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, dVar);
                }
                Object obj19 = menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1.f39283a;
                CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i37 = menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1.b;
                if (i37 == 0) {
                    kotlin.l.b(obj19);
                    Object objA4 = ((in.swiggy.android.commons.utils.l) obj).a();
                    objA2 = objA4 instanceof in.swiggy.android.feature.menuv2.viewmodel.h ? (in.swiggy.android.feature.menuv2.viewmodel.h) objA4 : null;
                    if (objA2 != null) {
                        menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1.b = 1;
                        if (hVar.emit(objA2, menuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1) == coroutineSingletons17) {
                            return coroutineSingletons17;
                        }
                    }
                } else {
                    if (i37 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj19);
                }
                return Unit.f87273a;
            case 17:
                if (dVar instanceof DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1) {
                    discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1 = (DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1) dVar;
                    int i38 = discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1.b;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1.b = i38 - Integer.MIN_VALUE;
                    } else {
                        discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1 = new DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1(this, dVar);
                    }
                } else {
                    discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1 = new DiscoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1(this, dVar);
                }
                Object obj20 = discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1.f41869a;
                CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i39 = discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1.b;
                if (i39 == 0) {
                    kotlin.l.b(obj20);
                    if (obj instanceof in.swiggy.android.commons.utils.l) {
                        discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1.b = 1;
                        if (hVar.emit(obj, discoveryFragment$listenToRatingRefreshEvents$1$1$invokeSuspend$$inlined$listen$1$2$1) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    }
                } else {
                    if (i39 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj20);
                }
                return Unit.f87273a;
            case 18:
                if (dVar instanceof DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1) {
                    discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1 = (DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i40 = discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i40 & Integer.MIN_VALUE) != 0) {
                        discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1.b = i40 - Integer.MIN_VALUE;
                    } else {
                        discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1 = new DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1 = new DiscoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj21 = discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1.f42101a;
                CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i41 = discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1.b;
                if (i41 == 0) {
                    kotlin.l.b(obj21);
                    q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) obj).b;
                    discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(qVar, discoveryViewModel$listenForLowNetworkChanges$1$2$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons19) {
                        return coroutineSingletons19;
                    }
                } else {
                    if (i41 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj21);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (dVar instanceof DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1) {
                    discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1 = (DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1) dVar;
                    int i42 = discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1.b;
                    if ((i42 & Integer.MIN_VALUE) != 0) {
                        discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1.b = i42 - Integer.MIN_VALUE;
                    } else {
                        discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1 = new DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1(this, dVar);
                    }
                } else {
                    discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1 = new DiscoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1(this, dVar);
                }
                Object obj22 = discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1.f42657a;
                CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i43 = discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1.b;
                if (i43 == 0) {
                    kotlin.l.b(obj22);
                    if (obj instanceof in.swiggy.android.imCart.l) {
                        discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1.b = 1;
                        if (hVar.emit(obj, discoveryListingUseCase$listenCartFailures$$inlined$filterIsInstance$1$2$1) == coroutineSingletons20) {
                            return coroutineSingletons20;
                        }
                    }
                } else {
                    if (i43 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj22);
                }
                return Unit.f87273a;
            case 20:
                if (dVar instanceof DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1) {
                    doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1 = (DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1) dVar;
                    int i44 = doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1.b;
                    if ((i44 & Integer.MIN_VALUE) != 0) {
                        doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1.b = i44 - Integer.MIN_VALUE;
                    } else {
                        doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1 = new DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1 = new DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1(this, dVar);
                }
                Object obj23 = doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1.f46042a;
                CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i45 = doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1.b;
                if (i45 == 0) {
                    kotlin.l.b(obj23);
                    Response response = (Response) obj;
                    if (response.isSuccessful()) {
                        ResponseBody responseBody = (ResponseBody) response.body();
                        if (responseBody != null) {
                            responseBody.close();
                        }
                        objA = new in.swiggy.android.tejas.h(2, new Integer(response.code()), Unit.f87273a);
                    } else {
                        objA = in.swiggy.android.tejas.r.a(in.swiggy.android.tejas.r.INSTANCE, response, response.body(), response.errorBody(), 8);
                    }
                    doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(objA, doDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1) == coroutineSingletons21) {
                        return coroutineSingletons21;
                    }
                } else {
                    if (i45 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj23);
                }
                return Unit.f87273a;
            case 21:
                if (dVar instanceof CollectionTitleBarController$special$$inlined$map$2$2$1) {
                    collectionTitleBarController$special$$inlined$map$2$2$1 = (CollectionTitleBarController$special$$inlined$map$2$2$1) dVar;
                    int i46 = collectionTitleBarController$special$$inlined$map$2$2$1.b;
                    if ((i46 & Integer.MIN_VALUE) != 0) {
                        collectionTitleBarController$special$$inlined$map$2$2$1.b = i46 - Integer.MIN_VALUE;
                    } else {
                        collectionTitleBarController$special$$inlined$map$2$2$1 = new CollectionTitleBarController$special$$inlined$map$2$2$1(this, dVar);
                    }
                } else {
                    collectionTitleBarController$special$$inlined$map$2$2$1 = new CollectionTitleBarController$special$$inlined$map$2$2$1(this, dVar);
                }
                Object obj24 = collectionTitleBarController$special$$inlined$map$2$2$1.f48203a;
                CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i47 = collectionTitleBarController$special$$inlined$map$2$2$1.b;
                if (i47 == 0) {
                    kotlin.l.b(obj24);
                    in.swiggy.android.feature.collection.titleBar.controller.c cVar2 = new in.swiggy.android.feature.collection.titleBar.controller.c(((Number) obj).floatValue());
                    collectionTitleBarController$special$$inlined$map$2$2$1.b = 1;
                    if (hVar.emit(cVar2, collectionTitleBarController$special$$inlined$map$2$2$1) == coroutineSingletons22) {
                        return coroutineSingletons22;
                    }
                } else {
                    if (i47 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj24);
                }
                return Unit.f87273a;
            case 22:
                if (dVar instanceof OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1) {
                    ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1 = (OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1) dVar;
                    int i48 = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1.b;
                    if ((i48 & Integer.MIN_VALUE) != 0) {
                        ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1.b = i48 - Integer.MIN_VALUE;
                    } else {
                        ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1(this, dVar);
                }
                Object obj25 = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1.f49656a;
                CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i49 = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1.b;
                if (i49 == 0) {
                    kotlin.l.b(obj25);
                    in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                    if (fVar instanceof in.swiggy.android.tejas.g) {
                        obj2 = ((in.swiggy.android.tejas.g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.p ? in.swiggy.android.commons.ozone.e.f31904a : in.swiggy.android.commons.ozone.c.f31902a;
                    } else {
                        obj2 = in.swiggy.android.commons.ozone.d.f31903a;
                    }
                    ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(obj2, ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$$inlined$map$1$2$1) == coroutineSingletons23) {
                        return coroutineSingletons23;
                    }
                } else {
                    if (i49 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj25);
                }
                return Unit.f87273a;
            case 23:
                if (dVar instanceof OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1) {
                    ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1 = (OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1) dVar;
                    int i50 = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1.b;
                    if ((i50 & Integer.MIN_VALUE) != 0) {
                        ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1.b = i50 - Integer.MIN_VALUE;
                    } else {
                        ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1 = new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1 = new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1(this, dVar);
                }
                Object obj26 = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1.f49667a;
                CoroutineSingletons coroutineSingletons24 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i51 = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1.b;
                if (i51 == 0) {
                    kotlin.l.b(obj26);
                    Object obj27 = ((in.swiggy.android.tejas.f) obj) instanceof in.swiggy.android.tejas.g ? in.swiggy.android.commons.ozone.c.b : in.swiggy.android.commons.ozone.f.f31905a;
                    ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(obj27, ozoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1) == coroutineSingletons24) {
                        return coroutineSingletons24;
                    }
                } else {
                    if (i51 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj26);
                }
                return Unit.f87273a;
            case 24:
                if (dVar instanceof CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1) {
                    cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1 = (CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i52 = cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i52 & Integer.MIN_VALUE) != 0) {
                        cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1.b = i52 - Integer.MIN_VALUE;
                    } else {
                        cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1 = new CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1 = new CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj28 = cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1.f51145a;
                CoroutineSingletons coroutineSingletons25 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i53 = cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i53 == 0) {
                    kotlin.l.b(obj28);
                    in.swiggy.matchhours_kit.state.f fVar2 = (in.swiggy.matchhours_kit.state.f) obj;
                    if (in.swiggy.android.dodineoutwidgets.di.a.w(fVar2)) {
                        Long l2 = fVar2.a().f85347e;
                        if (Intrinsics.e(l2 != null ? Boolean.valueOf(in.swiggy.android.dovoucher.di.a.t(l2.longValue())) : null, Boolean.TRUE)) {
                            cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                            if (hVar.emit(obj, cartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons25) {
                                return coroutineSingletons25;
                            }
                        }
                    }
                } else {
                    if (i53 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj28);
                }
                return Unit.f87273a;
            case 25:
                if (dVar instanceof GiftingCartImpl$cartUpdates$$inlined$map$1$2$1) {
                    giftingCartImpl$cartUpdates$$inlined$map$1$2$1 = (GiftingCartImpl$cartUpdates$$inlined$map$1$2$1) dVar;
                    int i54 = giftingCartImpl$cartUpdates$$inlined$map$1$2$1.b;
                    if ((i54 & Integer.MIN_VALUE) != 0) {
                        giftingCartImpl$cartUpdates$$inlined$map$1$2$1.b = i54 - Integer.MIN_VALUE;
                    } else {
                        giftingCartImpl$cartUpdates$$inlined$map$1$2$1 = new GiftingCartImpl$cartUpdates$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    giftingCartImpl$cartUpdates$$inlined$map$1$2$1 = new GiftingCartImpl$cartUpdates$$inlined$map$1$2$1(this, dVar);
                }
                Object obj29 = giftingCartImpl$cartUpdates$$inlined$map$1$2$1.f51604a;
                CoroutineSingletons coroutineSingletons26 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i55 = giftingCartImpl$cartUpdates$$inlined$map$1$2$1.b;
                if (i55 == 0) {
                    kotlin.l.b(obj29);
                    in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) obj;
                    if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                        in.swiggy.android.imCart.operations.f fVar3 = (in.swiggy.android.imCart.operations.f) iVar;
                        bVar = new in.swiggy.android.giftingCartKit.operations.d(fVar3.f52421a, fVar3.b, fVar3.f52422c, fVar3.f52423d, fVar3.f52424e, fVar3.f52425f, fVar3.f52426g);
                    } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                        in.swiggy.android.imCart.operations.e eVar2 = (in.swiggy.android.imCart.operations.e) iVar;
                        bVar = new in.swiggy.android.giftingCartKit.operations.b(eVar2.f52417a, eVar2.b, eVar2.f52418c, eVar2.f52419d, eVar2.f52420e);
                    } else {
                        bVar = in.swiggy.android.giftingCartKit.operations.e.f51701a;
                    }
                    giftingCartImpl$cartUpdates$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(bVar, giftingCartImpl$cartUpdates$$inlined$map$1$2$1) == coroutineSingletons26) {
                        return coroutineSingletons26;
                    }
                } else {
                    if (i55 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj29);
                }
                return Unit.f87273a;
            case 26:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1) dVar;
                    int i56 = instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1.b;
                    if ((i56 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1.b = i56 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1(this, dVar);
                }
                Object obj30 = instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1.f52049a;
                CoroutineSingletons coroutineSingletons27 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i57 = instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1.b;
                if (i57 == 0) {
                    kotlin.l.b(obj30);
                    if (obj instanceof m) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1.b = 1;
                        if (hVar.emit(obj, instamartCartCroutonStateProvider$croutonState$$inlined$filterIsInstance$1$2$1) == coroutineSingletons27) {
                            return coroutineSingletons27;
                        }
                    }
                } else {
                    if (i57 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj30);
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1) dVar;
                    int i58 = instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1.b;
                    if ((i58 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1.b = i58 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1(this, dVar);
                }
                Object obj31 = instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1.f52059a;
                CoroutineSingletons coroutineSingletons28 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i59 = instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1.b;
                if (i59 == 0) {
                    kotlin.l.b(obj31);
                    in.swiggy.android.imCart.crouton.compose.f fVar4 = new in.swiggy.android.imCart.crouton.compose.f((in.swiggy.android.imCart.operations.i) obj, null, null, null, null, 254);
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(fVar4, instamartCartCroutonStateProvider$croutonState$$inlined$map$1$2$1) == coroutineSingletons28) {
                        return coroutineSingletons28;
                    }
                } else {
                    if (i59 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj31);
                }
                return Unit.f87273a;
            case 28:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1) dVar;
                    int i60 = instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1.b;
                    if ((i60 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1.b = i60 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1(this, dVar);
                }
                Object obj32 = instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1.f52061a;
                CoroutineSingletons coroutineSingletons29 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i61 = instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1.b;
                if (i61 == 0) {
                    kotlin.l.b(obj32);
                    in.swiggy.android.imCart.crouton.compose.f fVar5 = new in.swiggy.android.imCart.crouton.compose.f(null, (in.swiggy.dls.im.componentkit.croutons.cart.a) obj, null, null, null, 253);
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1.b = 1;
                    if (hVar.emit(fVar5, instamartCartCroutonStateProvider$croutonState$$inlined$map$2$2$1) == coroutineSingletons29) {
                        return coroutineSingletons29;
                    }
                } else {
                    if (i61 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj32);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1) dVar;
                    int i62 = instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1.b;
                    if ((i62 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1.b = i62 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1(this, dVar);
                }
                Object obj33 = instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1.f52063a;
                CoroutineSingletons coroutineSingletons30 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i63 = instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1.b;
                if (i63 == 0) {
                    kotlin.l.b(obj33);
                    in.swiggy.android.imCart.crouton.compose.c cVar3 = new in.swiggy.android.imCart.crouton.compose.c((CouponLessCroutonData) obj);
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1.b = 1;
                    if (hVar.emit(cVar3, instamartCartCroutonStateProvider$croutonState$$inlined$map$3$2$1) == coroutineSingletons30) {
                        return coroutineSingletons30;
                    }
                } else {
                    if (i63 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj33);
                }
                return Unit.f87273a;
        }
    }
}

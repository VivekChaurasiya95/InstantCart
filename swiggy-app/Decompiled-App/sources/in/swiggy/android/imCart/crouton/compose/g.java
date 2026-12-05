package in.swiggy.android.imCart.crouton.compose;

import com.swiggy.android.dw.renderer.compose.i;
import com.swiggy.android.dw.renderer.compose.j;
import com.swiggy.android.dw.renderer.compose.k;
import com.swiggy.android.dw.renderer.view.utils.analytics.o;
import com.swiggy.android.dw.renderer.view.utils.analytics.p;
import com.swiggy.android.dw.renderer.view.utils.analytics.r;
import in.swiggy.android.instamart.discovery.landing.compose.screen.CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1;
import in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1;
import in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1;
import in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1;
import in.swiggy.android.nux.login.PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1;
import in.swiggy.android.nux.login.PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1;
import in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1;
import in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1;
import in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1;
import in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1;
import in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.scratchcards.ScratchCardUpdatePayload;
import in.swiggy.android.swiggylynx.ui.LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1;
import in.swiggy.android.track.v4.service.TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1;
import in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1;
import in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1;
import in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1;
import in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1;
import in.swiggy.grouporder.data.GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.mobilenativefoundation.store.store5.Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1;
import org.mobilenativefoundation.store.store5.impl.extensions.StoreKt$get$$inlined$filterNot$1$2$1;
import org.mobilenativefoundation.store.store5.m;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52097a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    public /* synthetic */ g(kotlinx.coroutines.flow.h hVar, int i2) {
        this.f52097a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x0252  */
    /* JADX WARN: Code duplicated, block: B:155:0x0293  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:189:0x0312  */
    /* JADX WARN: Code duplicated, block: B:208:0x0361  */
    /* JADX WARN: Code duplicated, block: B:226:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:244:0x03de  */
    /* JADX WARN: Code duplicated, block: B:269:0x0436  */
    /* JADX WARN: Code duplicated, block: B:287:0x0475  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:312:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:330:0x050c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0546  */
    /* JADX WARN: Code duplicated, block: B:371:0x059e  */
    /* JADX WARN: Code duplicated, block: B:389:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:405:0x061b  */
    /* JADX WARN: Code duplicated, block: B:423:0x065c  */
    /* JADX WARN: Code duplicated, block: B:439:0x069a  */
    /* JADX WARN: Code duplicated, block: B:457:0x06db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:475:0x071c  */
    /* JADX WARN: Code duplicated, block: B:491:0x0758  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:507:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f3, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0120, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0159, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0176, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018a, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x019f, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b2, code lost:
    
        if (r2.emit(r10, r0) == r12) goto L90;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1;
        InstamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1 instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1;
        CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1 categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1;
        DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1 dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1;
        DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1 dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1;
        DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1;
        DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1;
        PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1 postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1;
        PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1 postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1;
        in.swiggy.android.tejas.h hVar;
        in.swiggy.android.tejas.feature.address.model.f fVar;
        in.swiggy.android.tejas.commons.api.models.a aVar;
        NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1 nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1;
        NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1 nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1;
        NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1 nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1;
        in.swiggy.android.tejas.feature.address.model.f fVar2;
        in.swiggy.android.tejas.commons.api.models.a aVar2;
        OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1 oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1;
        OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1 oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1;
        in.swiggy.android.tejas.feature.address.model.f fVar3;
        in.swiggy.android.tejas.commons.api.models.a aVar3;
        LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1 lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1;
        TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1 trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1;
        ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1 itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1;
        DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1 dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1;
        DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1 dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1;
        DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1;
        DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1;
        DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1 dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1;
        GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1;
        Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1 fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1;
        StoreKt$get$$inlined$filterNot$1$2$1 storeKt$get$$inlined$filterNot$1$2$1;
        int i2 = this.f52097a;
        int i3 = 0;
        kotlinx.coroutines.flow.h hVar2 = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1) dVar;
                    int i4 = instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1(this, dVar);
                }
                Object obj2 = instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1.f52065a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1.b;
                if (i5 == 0) {
                    l.b(obj2);
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1.b = 1;
                    if (hVar2.emit(b.f52082a, instamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i5 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj2);
                }
                return Unit.f87273a;
            case 1:
                if (dVar instanceof InstamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1) {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1 = (InstamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1) dVar;
                    int i6 = instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1.b;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1.b = i6 - Integer.MIN_VALUE;
                    } else {
                        instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1(this, dVar);
                    }
                } else {
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1(this, dVar);
                }
                Object obj3 = instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1.f52067a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1.b;
                if (i7 == 0) {
                    l.b(obj3);
                    in.swiggy.android.widget.cart.crouton.compose.kit.l lVar = ((e) obj).f52089g;
                    instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1.b = 1;
                    if (hVar2.emit(lVar, instamartCartCroutonStateProvider$croutonState$$inlined$map$5$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i7 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj3);
                }
                return Unit.f87273a;
            case 2:
                if (dVar instanceof CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1) {
                    categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1 = (CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i8 = categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1.b = i8 - Integer.MIN_VALUE;
                    } else {
                        categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1 = new CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1 = new CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj4 = categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1.f53539a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i9 = categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i9 == 0) {
                    l.b(obj4);
                    if (((Boolean) obj).booleanValue()) {
                        categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, categoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj4);
                }
                return Unit.f87273a;
            case 3:
                if (dVar instanceof DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1) {
                    dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = (DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1) dVar;
                    int i10 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b = i10 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = new DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = new DynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj5 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1.f58738a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b;
                if (i11 == 0) {
                    l.b(obj5);
                    if (((Response) obj).isSuccessful()) {
                        dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, dynamicWidgetViewModel$fetchJSONDirect$$inlined$filter$1$2$1) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj5);
                }
                return Unit.f87273a;
            case 4:
                if (dVar instanceof DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1) {
                    dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1 = (DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1) dVar;
                    int i12 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1.b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1.b = i12 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1 = new DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1 = new DynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1(this, dVar);
                }
                Object obj6 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1.f58740a;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i13 = dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1.b;
                if (i13 == 0) {
                    l.b(obj6);
                    Object objBody = ((Response) obj).body();
                    dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(objBody, dynamicWidgetViewModel$fetchJSONDirect$$inlined$map$1$2$1) == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                } else {
                    if (i13 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj6);
                }
                return Unit.f87273a;
            case 5:
                if (dVar instanceof DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) {
                    dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = (DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) dVar;
                    int i14 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b = i14 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = new DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = new DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj7 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.f58752a;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i15 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b;
                if (i15 == 0) {
                    l.b(obj7);
                    if (((Response) obj).isSuccessful()) {
                        dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj7);
                }
                return Unit.f87273a;
            case 6:
                if (dVar instanceof DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) {
                    dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = (DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) dVar;
                    int i16 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b = i16 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = new DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = new DynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1(this, dVar);
                }
                Object obj8 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.f58754a;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i17 = dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b;
                if (i17 == 0) {
                    l.b(obj8);
                    Object objBody2 = ((Response) obj).body();
                    dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(objBody2, dynamicWidgetViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) == coroutineSingletons7) {
                        return coroutineSingletons7;
                    }
                } else {
                    if (i17 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj8);
                }
                return Unit.f87273a;
            case 7:
                if (dVar instanceof PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1) {
                    postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1 = (PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1) dVar;
                    int i18 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1.b;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1.b = i18 - Integer.MIN_VALUE;
                    } else {
                        postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1 = new PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1 = new PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj9 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1.f60602a;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i19 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1.b;
                if (i19 == 0) {
                    l.b(obj9);
                    if (((in.swiggy.android.tejas.f) obj) instanceof in.swiggy.android.tejas.h) {
                        postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$filter$1$2$1) == coroutineSingletons8) {
                            return coroutineSingletons8;
                        }
                    }
                } else {
                    if (i19 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj9);
                }
                return Unit.f87273a;
            case 8:
                if (dVar instanceof PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1) {
                    postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1 = (PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1) dVar;
                    int i20 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1.b;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1.b = i20 - Integer.MIN_VALUE;
                    } else {
                        postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1 = new PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1 = new PostLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1(this, dVar);
                }
                Object obj10 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1.f60604a;
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i21 = postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1.b;
                if (i21 == 0) {
                    l.b(obj10);
                    in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                    hVar = fVar4 instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar4 : null;
                    if (hVar == null || (aVar = (in.swiggy.android.tejas.commons.api.models.a) hVar.c()) == null || (fVar = (in.swiggy.android.tejas.feature.address.model.f) aVar.getData()) == null) {
                        fVar = new in.swiggy.android.tejas.feature.address.model.f(i3);
                    }
                    postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(fVar, postLoginViewModel$onReceiveSignInResult$lambda$0$$inlined$map$1$2$1) == coroutineSingletons9) {
                        return coroutineSingletons9;
                    }
                } else {
                    if (i21 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj10);
                }
                return Unit.f87273a;
            case 9:
                if (dVar instanceof NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1) {
                    nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1 = (NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i22 = nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1.b = i22 - Integer.MIN_VALUE;
                    } else {
                        nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1 = new NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1 = new NameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj11 = nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1.f60924a;
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i23 = nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1.b;
                if (i23 == 0) {
                    l.b(obj11);
                    nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit((String) obj, nameAndEmailFragmentViewModel$emailValidation$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons10) {
                        return coroutineSingletons10;
                    }
                } else {
                    if (i23 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj11);
                }
                return Unit.f87273a;
            case 10:
                if (dVar instanceof NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1) {
                    nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1 = (NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1) dVar;
                    int i24 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1.b;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1.b = i24 - Integer.MIN_VALUE;
                    } else {
                        nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1 = new NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1 = new NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj12 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1.f60926a;
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i25 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1.b;
                if (i25 == 0) {
                    l.b(obj12);
                    if (((in.swiggy.android.tejas.f) obj) instanceof in.swiggy.android.tejas.h) {
                        nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$filter$1$2$1) == coroutineSingletons11) {
                            return coroutineSingletons11;
                        }
                    }
                } else {
                    if (i25 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj12);
                }
                return Unit.f87273a;
            case 11:
                if (dVar instanceof NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1) {
                    nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1 = (NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1) dVar;
                    int i26 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1.b;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1.b = i26 - Integer.MIN_VALUE;
                    } else {
                        nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1 = new NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1 = new NameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1(this, dVar);
                }
                Object obj13 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1.f60928a;
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i27 = nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1.b;
                if (i27 == 0) {
                    l.b(obj13);
                    in.swiggy.android.tejas.f fVar5 = (in.swiggy.android.tejas.f) obj;
                    hVar = fVar5 instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar5 : null;
                    if (hVar == null || (aVar2 = (in.swiggy.android.tejas.commons.api.models.a) hVar.c()) == null || (fVar2 = (in.swiggy.android.tejas.feature.address.model.f) aVar2.getData()) == null) {
                        fVar2 = new in.swiggy.android.tejas.feature.address.model.f(i3);
                    }
                    nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(fVar2, nameAndEmailFragmentViewModel$onAuthenticationSuccess$lambda$0$$inlined$map$1$2$1) == coroutineSingletons12) {
                        return coroutineSingletons12;
                    }
                } else {
                    if (i27 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj13);
                }
                return Unit.f87273a;
            case 12:
                if (dVar instanceof OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1) {
                    oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1 = (OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1) dVar;
                    int i28 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1.b;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1.b = i28 - Integer.MIN_VALUE;
                    } else {
                        oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1 = new OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1 = new OTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj14 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1.f60941a;
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i29 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1.b;
                if (i29 == 0) {
                    l.b(obj14);
                    if (((in.swiggy.android.tejas.f) obj) instanceof in.swiggy.android.tejas.h) {
                        oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, oTPFragmentViewModel$onAuthenticationSuccess$$inlined$filter$1$2$1) == coroutineSingletons13) {
                            return coroutineSingletons13;
                        }
                    }
                } else {
                    if (i29 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj14);
                }
                return Unit.f87273a;
            case 13:
                if (dVar instanceof OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1) {
                    oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1 = (OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1) dVar;
                    int i30 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1.b;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1.b = i30 - Integer.MIN_VALUE;
                    } else {
                        oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1 = new OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1 = new OTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1(this, dVar);
                }
                Object obj15 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1.f60943a;
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i31 = oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1.b;
                if (i31 == 0) {
                    l.b(obj15);
                    in.swiggy.android.tejas.f fVar6 = (in.swiggy.android.tejas.f) obj;
                    hVar = fVar6 instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar6 : null;
                    if (hVar == null || (aVar3 = (in.swiggy.android.tejas.commons.api.models.a) hVar.c()) == null || (fVar3 = (in.swiggy.android.tejas.feature.address.model.f) aVar3.getData()) == null) {
                        fVar3 = new in.swiggy.android.tejas.feature.address.model.f(i3);
                    }
                    oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(fVar3, oTPFragmentViewModel$onAuthenticationSuccess$$inlined$map$1$2$1) == coroutineSingletons14) {
                        return coroutineSingletons14;
                    }
                } else {
                    if (i31 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj15);
                }
                return Unit.f87273a;
            case 14:
                if (dVar instanceof LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1) {
                    lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1 = (LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1) dVar;
                    int i32 = lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1.b;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1.b = i32 - Integer.MIN_VALUE;
                    } else {
                        lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1 = new LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1(this, dVar);
                    }
                } else {
                    lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1 = new LynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1(this, dVar);
                }
                Object obj16 = lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1.f65919a;
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i33 = lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1.b;
                if (i33 == 0) {
                    l.b(obj16);
                    if (obj instanceof ScratchCardUpdatePayload) {
                        lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1.b = 1;
                        if (hVar2.emit(obj, lynxActivity$initFlowListener$1$invokeSuspend$$inlined$listen$1$2$1) == coroutineSingletons15) {
                            return coroutineSingletons15;
                        }
                    }
                } else {
                    if (i33 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj16);
                }
                return Unit.f87273a;
            case 15:
                if (dVar instanceof TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1) {
                    trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1 = (TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i34 = trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1.b = i34 - Integer.MIN_VALUE;
                    } else {
                        trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1 = new TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1 = new TrackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj17 = trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1.f67082a;
                CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i35 = trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i35 == 0) {
                    l.b(obj17);
                    if (((Number) obj).intValue() > 0) {
                        trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, trackImmersiveAdsService$initiateImmersiveAds$6$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons16) {
                            return coroutineSingletons16;
                        }
                    }
                } else {
                    if (i35 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj17);
                }
                return Unit.f87273a;
            case 16:
                if (dVar instanceof ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1) {
                    itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1 = (ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i36 = itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1.b = i36 - Integer.MIN_VALUE;
                    } else {
                        itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1 = new ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1 = new ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj18 = itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1.f69347a;
                CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i37 = itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i37 == 0) {
                    l.b(obj18);
                    Pair pair = (Pair) obj;
                    int iIntValue = ((Number) pair.f87263a).intValue();
                    int iIntValue2 = ((Number) pair.b).intValue();
                    if (iIntValue > 0 && iIntValue2 > 0) {
                        itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, itemsCollectionClusterCardViewModel$startItemsConfigCollector$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons17) {
                            return coroutineSingletons17;
                        }
                    }
                } else {
                    if (i37 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj18);
                }
                return Unit.f87273a;
            case 17:
                if (dVar instanceof DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1) {
                    dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = (DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1) dVar;
                    int i38 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b = i38 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj19 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1.f71151a;
                CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i39 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b;
                if (i39 == 0) {
                    l.b(obj19);
                    if (((Response) obj).isSuccessful()) {
                        dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$filter$1$2$1) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    }
                } else {
                    if (i39 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj19);
                }
                return Unit.f87273a;
            case 18:
                if (dVar instanceof DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1) {
                    dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1 = (DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1) dVar;
                    int i40 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1.b;
                    if ((i40 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1.b = i40 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1(this, dVar);
                }
                Object obj20 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1.f71153a;
                CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i41 = dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1.b;
                if (i41 == 0) {
                    l.b(obj20);
                    Object objBody3 = ((Response) obj).body();
                    dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(objBody3, dynamicWidgetItemViewModel$fetchJSONDirect$$inlined$map$1$2$1) == coroutineSingletons19) {
                        return coroutineSingletons19;
                    }
                } else {
                    if (i41 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj20);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (dVar instanceof DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) {
                    dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = (DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) dVar;
                    int i42 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b;
                    if ((i42 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b = i42 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj21 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.f71165a;
                CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i43 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b;
                if (i43 == 0) {
                    l.b(obj21);
                    if (((Response) obj).isSuccessful()) {
                        dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1.b = 1;
                        if (hVar2.emit(obj, dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1) == coroutineSingletons20) {
                            return coroutineSingletons20;
                        }
                    }
                } else {
                    if (i43 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj21);
                }
                return Unit.f87273a;
            case 20:
                if (dVar instanceof DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) {
                    dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = (DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) dVar;
                    int i44 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b;
                    if ((i44 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b = i44 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1(this, dVar);
                }
                Object obj22 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.f71167a;
                CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i45 = dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b;
                if (i45 == 0) {
                    l.b(obj22);
                    Object objBody4 = ((Response) obj).body();
                    dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(objBody4, dynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$map$1$2$1) == coroutineSingletons21) {
                        return coroutineSingletons21;
                    }
                } else {
                    if (i45 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj22);
                }
                return Unit.f87273a;
            case 21:
                if (dVar instanceof DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1) {
                    dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1 = (DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1) dVar;
                    int i46 = dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1.b;
                    if ((i46 & Integer.MIN_VALUE) != 0) {
                        dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1.b = i46 - Integer.MIN_VALUE;
                    } else {
                        dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1 = new DynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1(this, dVar);
                }
                Object obj23 = dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1.f71174a;
                CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i47 = dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1.b;
                if (i47 == 0) {
                    l.b(obj23);
                    r rVar = (r) obj;
                    Object obj24 = rVar instanceof o ? j.f25515a : rVar instanceof p ? k.f25516a : i.f25514a;
                    dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(obj24, dynamicWidgetItemViewModel$getViewContext$$inlined$map$1$2$1) == coroutineSingletons22) {
                        return coroutineSingletons22;
                    }
                } else {
                    if (i47 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj23);
                }
                return Unit.f87273a;
            case 22:
                if (dVar instanceof GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1) {
                    groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 = (GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1) dVar;
                    int i48 = groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b;
                    if ((i48 & Integer.MIN_VALUE) != 0) {
                        groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = i48 - Integer.MIN_VALUE;
                    } else {
                        groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 = new GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 = new GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj25 = groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.f84390a;
                CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                switch (groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b) {
                    case 0:
                        l.b(obj25);
                        Response response = (Response) obj;
                        Object objBody5 = response.body();
                        int iCode = response.code();
                        if (response.code() == 503 || response.code() == 403) {
                            in.swiggy.android.tejas.g gVar = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
                            groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 1;
                        } else if (response.code() == 429) {
                            in.swiggy.android.tejas.g gVar2 = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.o(), null, null, 30);
                            groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 2;
                        } else if (objBody5 == null || !response.isSuccessful()) {
                            in.swiggy.android.tejas.g gVarA = in.swiggy.android.tejas.r.a(in.swiggy.android.tejas.r.INSTANCE, response, objBody5, response.errorBody(), 8);
                            groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 9;
                        } else if (!(objBody5 instanceof in.swiggy.android.tejas.commons.api.models.a)) {
                            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, objBody5, new Integer(iCode), 2);
                            groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 8;
                        } else {
                            in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) objBody5;
                            if (bVar.h()) {
                                in.swiggy.android.tejas.h hVarB2 = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, objBody5, new Integer(iCode), 2);
                                groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 5;
                            } else if (!CollectionsKt.N(in.swiggy.grouporder.data.a.f84394a, bVar.getStatusCode())) {
                                in.swiggy.android.tejas.g gVarA2 = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.r(1, bVar.getStatusMessage(), null), objBody5, new Integer(iCode), 18);
                                groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 7;
                            } else {
                                Integer statusCode = bVar.getStatusCode();
                                if (statusCode != null) {
                                    in.swiggy.android.tejas.g gVarA3 = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.f(bVar.getStatusMessage(), statusCode.intValue()), objBody5, new Integer(iCode), 18);
                                    groupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1.b = 6;
                                }
                            }
                        }
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        l.b(obj25);
                        break;
                    default:
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
                return Unit.f87273a;
            case 23:
                if (dVar instanceof Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1) {
                    fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1 = (Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1) dVar;
                    int i49 = fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1.b;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1.b = i49 - Integer.MIN_VALUE;
                    } else {
                        fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1 = new Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1 = new Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1(this, dVar);
                }
                Object obj26 = fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1.f90504a;
                CoroutineSingletons coroutineSingletons24 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i50 = fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1.b;
                if (i50 == 0) {
                    l.b(obj26);
                    org.mobilenativefoundation.store.store5.b bVar2 = new org.mobilenativefoundation.store.store5.b(obj);
                    fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1.b = 1;
                    if (hVar2.emit(bVar2, fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1) == coroutineSingletons24) {
                        return coroutineSingletons24;
                    }
                } else {
                    if (i50 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj26);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof StoreKt$get$$inlined$filterNot$1$2$1) {
                    storeKt$get$$inlined$filterNot$1$2$1 = (StoreKt$get$$inlined$filterNot$1$2$1) dVar;
                    int i51 = storeKt$get$$inlined$filterNot$1$2$1.b;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        storeKt$get$$inlined$filterNot$1$2$1.b = i51 - Integer.MIN_VALUE;
                    } else {
                        storeKt$get$$inlined$filterNot$1$2$1 = new StoreKt$get$$inlined$filterNot$1$2$1(this, dVar);
                    }
                } else {
                    storeKt$get$$inlined$filterNot$1$2$1 = new StoreKt$get$$inlined$filterNot$1$2$1(this, dVar);
                }
                Object obj27 = storeKt$get$$inlined$filterNot$1$2$1.f90608a;
                CoroutineSingletons coroutineSingletons25 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i52 = storeKt$get$$inlined$filterNot$1$2$1.b;
                if (i52 == 0) {
                    l.b(obj27);
                    m mVar = (m) obj;
                    if (!(mVar instanceof org.mobilenativefoundation.store.store5.k) && !(mVar instanceof org.mobilenativefoundation.store.store5.l)) {
                        storeKt$get$$inlined$filterNot$1$2$1.b = 1;
                        if (hVar2.emit(obj, storeKt$get$$inlined$filterNot$1$2$1) == coroutineSingletons25) {
                            return coroutineSingletons25;
                        }
                    }
                } else {
                    if (i52 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj27);
                }
                return Unit.f87273a;
        }
    }
}

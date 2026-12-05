package in.swiggy.android.launchApi.consumers;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.launchApi.consumers.FeedbackViewmodel$updateImRatingCroutonUIData$1", f = "FeedbackViewmodel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FeedbackViewmodel$updateImRatingCroutonUIData$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f55394a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewmodel$updateImRatingCroutonUIData$1(b bVar, d dVar) {
        super(2, dVar);
        this.f55394a = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FeedbackViewmodel$updateImRatingCroutonUIData$1(this.f55394a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackViewmodel$updateImRatingCroutonUIData$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.f55394a;
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = bVar.A;
        if (aVar != null && bVar.c().q.isEmpty() && k.a.C(aVar)) {
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC = bVar.c();
            Object obj2 = bVar.b.get();
            obj2.getClass();
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a((j) obj2, BusinessLine.Instamart, null, null, false, false, 1022);
            aVarC.getClass();
            if (aVarC.f61393k == null) {
                aVarC.f61393k = aVarA;
            }
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC2 = bVar.c();
            FeedbackViewmodel$updateImRatingCroutonUIData$1$1$1 feedbackViewmodel$updateImRatingCroutonUIData$1$1$1 = new FeedbackViewmodel$updateImRatingCroutonUIData$1$1$1(1, bVar, b.class, "onImRatingClick", "onImRatingClick(Lin/swiggy/android/overlays/imRatingCrouton/ui/ImRatingCroutonItemMeta;)V", 0);
            aVarC2.f61395m = feedbackViewmodel$updateImRatingCroutonUIData$1$1$1;
            LinkedHashMap linkedHashMap = aVarC2.q;
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                i2 = 1;
                if (!it.hasNext()) {
                    break;
                }
                in.swiggy.android.overlays.imRatingCrouton.ui.b.d((in.swiggy.android.overlays.imRatingCrouton.ui.b) ((Map.Entry) it.next()).getValue(), null, feedbackViewmodel$updateImRatingCroutonUIData$1$1$1, 1);
            }
            aVarC2.f61386d.setValue(CollectionsKt.E0(linkedHashMap.values()));
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC3 = bVar.c();
            FeedbackViewmodel$updateImRatingCroutonUIData$1$1$2 feedbackViewmodel$updateImRatingCroutonUIData$1$1$2 = new FeedbackViewmodel$updateImRatingCroutonUIData$1$1$2(2, bVar, b.class, "onImRatingImageClick", "onImRatingImageClick(Ljava/lang/String;Ljava/lang/String;)V", 0);
            aVarC3.f61394l = feedbackViewmodel$updateImRatingCroutonUIData$1$1$2;
            LinkedHashMap linkedHashMap2 = aVarC3.q;
            Iterator it2 = linkedHashMap2.entrySet().iterator();
            while (true) {
                i3 = 2;
                if (!it2.hasNext()) {
                    break;
                }
                in.swiggy.android.overlays.imRatingCrouton.ui.b.d((in.swiggy.android.overlays.imRatingCrouton.ui.b) ((Map.Entry) it2.next()).getValue(), feedbackViewmodel$updateImRatingCroutonUIData$1$1$2, null, 2);
            }
            aVarC3.f61386d.setValue(CollectionsKt.E0(linkedHashMap2.values()));
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC4 = bVar.c();
            FeedbackViewmodel$updateImRatingCroutonUIData$1$1$3 feedbackViewmodel$updateImRatingCroutonUIData$1$1$3 = new FeedbackViewmodel$updateImRatingCroutonUIData$1$1$3(0, bVar, b.class, "openRatingScreen", "openRatingScreen()V", 0);
            aVarC4.getClass();
            aVarC4.n = feedbackViewmodel$updateImRatingCroutonUIData$1$1$3;
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC5 = bVar.c();
            String title = aVar.getTitle();
            String orderId = aVar.getOrderId();
            aVarC5.getClass();
            title.getClass();
            orderId.getClass();
            aVarC5.f61388f.f(title);
            aVarC5.f61389g = orderId;
            for (in.swiggy.android.tejas.feature.launch.model.consumable.b bVar2 : aVar.getImRatingItems()) {
                in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC6 = bVar.c();
                String spinId = bVar2.getSpinId();
                String name = bVar2.getName();
                aVarC6.getClass();
                spinId.getClass();
                name.getClass();
                aVarC6.b(spinId, new in.swiggy.android.header_widget.c(name, 3));
                in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC7 = bVar.c();
                String spinId2 = bVar2.getSpinId();
                String image = bVar2.getImage();
                aVarC7.getClass();
                spinId2.getClass();
                image.getClass();
                aVarC7.b(spinId2, new in.swiggy.android.header_widget.c(image, i2));
                in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC8 = bVar.c();
                String spinId3 = bVar2.getSpinId();
                String productId = bVar2.getProductId();
                aVarC8.getClass();
                spinId3.getClass();
                productId.getClass();
                aVarC8.b(spinId3, new in.swiggy.android.header_widget.c(productId, i3));
            }
            in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC9 = bVar.c();
            List list = (List) aVarC9.f61387e.getValue();
            aVarC9.o.f(aVarC9.a(list != null ? list.size() : 0));
            String orderId2 = aVar.getOrderId();
            orderId2.getClass();
            bVar.u = orderId2;
            bVar.w = aVar.getOrderId();
            bVar.v = aVar.getOrderId();
        }
        return Unit.f87273a;
    }
}

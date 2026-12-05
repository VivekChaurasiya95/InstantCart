package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.feature.listing.splitcard.request.SplitCardRequestData;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$makeApiCall$1", f = "SplitPageOverlayViewModel.kt", l = {410}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplitPageOverlayViewModel$makeApiCall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55087a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPageOverlayViewModel$makeApiCall$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplitPageOverlayViewModel$makeApiCall$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitPageOverlayViewModel$makeApiCall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0148  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        dagger.a aVar;
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55087a;
        h hVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f55087a = 1;
            k[] kVarArr = h.e1;
            String strV3 = hVar.V3();
            Lazy lazy = hVar.u;
            if (strV3 == null) {
                aVar = hVar.z;
                if (aVar != null) {
                    Intrinsics.l("instamartMndRepository");
                    throw null;
                }
                objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) aVar.get()).e(hVar.T3(), "store-menu-items-instamart-hc", new SplitCardRequestData(hVar.U3().S3(), hVar.U3().O, null, null, null, null, null, null, null, null, null, Uri.parse((String) hVar.r.getF87262a()).getQueryParameter("collection.id"), 2044), hVar.W3().c()), this);
            } else {
                int iHashCode = strV3.hashCode();
                if (iHashCode != -1766307262) {
                    if (iHashCode != 1213838622) {
                        if (iHashCode == 1397913055 && strV3.equals("contextual_discovery_half_card")) {
                            dagger.a aVar2 = hVar.z;
                            if (aVar2 == null) {
                                Intrinsics.l("instamartMndRepository");
                                throw null;
                            }
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) obj2).e(hVar.T3(), (String) lazy.getF87262a(), null, hVar.W3().c()), this);
                        } else {
                            aVar = hVar.z;
                            if (aVar != null) {
                                Intrinsics.l("instamartMndRepository");
                                throw null;
                            }
                            objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) aVar.get()).e(hVar.T3(), "store-menu-items-instamart-hc", new SplitCardRequestData(hVar.U3().S3(), hVar.U3().O, null, null, null, null, null, null, null, null, null, Uri.parse((String) hVar.r.getF87262a()).getQueryParameter("collection.id"), 2044), hVar.W3().c()), this);
                        }
                    } else if (strV3.equals("view_similar_item_half_card")) {
                        dagger.a aVar3 = hVar.z;
                        if (aVar3 == null) {
                            Intrinsics.l("instamartMndRepository");
                            throw null;
                        }
                        Object obj3 = aVar3.get();
                        obj3.getClass();
                        objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) obj3).e(hVar.T3(), (String) lazy.getF87262a(), null, hVar.W3().c()), this);
                    } else {
                        aVar = hVar.z;
                        if (aVar != null) {
                            Intrinsics.l("instamartMndRepository");
                            throw null;
                        }
                        objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) aVar.get()).e(hVar.T3(), "store-menu-items-instamart-hc", new SplitCardRequestData(hVar.U3().S3(), hVar.U3().O, null, null, null, null, null, null, null, null, null, Uri.parse((String) hVar.r.getF87262a()).getQueryParameter("collection.id"), 2044), hVar.W3().c()), this);
                    }
                } else if (strV3.equals("contextual_discovery")) {
                    dagger.a aVar4 = hVar.A;
                    if (aVar4 == null) {
                        Intrinsics.l("contextualDiscoveryUseCase");
                        throw null;
                    }
                    objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.usecase.a) aVar4.get()).a((in.swiggy.android.instamart.models.b) hVar.N.getF87262a()), this);
                } else {
                    aVar = hVar.z;
                    if (aVar != null) {
                        Intrinsics.l("instamartMndRepository");
                        throw null;
                    }
                    objK = kotlinx.coroutines.flow.i.k(((in.swiggy.android.instamart.repository.e) aVar.get()).e(hVar.T3(), "store-menu-items-instamart-hc", new SplitCardRequestData(hVar.U3().S3(), hVar.U3().O, null, null, null, null, null, null, null, null, null, Uri.parse((String) hVar.r.getF87262a()).getQueryParameter("collection.id"), 2044), hVar.W3().c()), this);
                }
            }
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objK = obj;
        }
        n.w(ViewModelKt.getViewModelScope(hVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1(null, hVar, (in.swiggy.android.tejas.f) objK), 2);
        return Unit.f87273a;
    }
}

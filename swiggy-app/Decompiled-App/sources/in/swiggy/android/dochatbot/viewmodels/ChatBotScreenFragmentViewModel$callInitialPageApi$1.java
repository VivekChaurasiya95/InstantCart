package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$callInitialPageApi$1", f = "ChatBotScreenFragmentViewModel.kt", l = {704, 705}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$callInitialPageApi$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45587a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$callInitialPageApi$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$callInitialPageApi$1$1", f = "ChatBotScreenFragmentViewModel.kt", l = {706}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45588a;
        public final /* synthetic */ x b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.f f45589c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x xVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = xVar;
            this.f45589c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f45589c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:71:0x019e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objX3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f45588a;
            Object obj2 = null;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f45588a = 1;
                x xVar = this.b;
                ObservableBoolean observableBoolean = xVar.G;
                in.swiggy.android.tejas.f fVar = this.f45589c;
                boolean z = false;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                    in.swiggy.android.tejas.feature.listing.l lVarA = ((in.swiggy.android.tejas.feature.listing.m) hVar.c()).a();
                    lVarA.getClass();
                    List listF = lVarA.f();
                    if (listF != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : listF) {
                            if (obj3 instanceof in.swiggy.android.tejas.feature.bot.e) {
                                arrayList.add(obj3);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            objX3 = xVar.X3(lVarA, true, this);
                            if (objX3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                objX3 = Unit.f87273a;
                            }
                        }
                        if (objX3 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    List listI = lVarA.i();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : listI) {
                        if (obj4 instanceof in.swiggy.android.tejas.feature.bot.b) {
                            arrayList2.add(obj4);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        observableBoolean.f(false);
                    } else {
                        ((in.swiggy.android.tejas.feature.listing.m) hVar.c()).getClass();
                        xVar.V1 = true;
                        ObservableInt observableInt = xVar.N;
                        List listI2 = lVarA.i();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj5 : listI2) {
                            if (obj5 instanceof in.swiggy.android.tejas.feature.bot.b) {
                                arrayList3.add(obj5);
                            }
                        }
                        List listI3 = lVarA.i();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj6 : listI3) {
                            if (!(((ListingCardEntity) obj6) instanceof in.swiggy.android.tejas.feature.bot.b)) {
                                arrayList4.add(obj6);
                            }
                        }
                        in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) CollectionsKt.firstOrNull(arrayList3);
                        if (bVar != null) {
                            observableBoolean.f(false);
                            xVar.X1 = System.currentTimeMillis();
                            xVar.Y1 = System.currentTimeMillis();
                            in.swiggy.android.donetwork.repositories.b bVar2 = xVar.f45691m;
                            String string = UUID.randomUUID().toString();
                            string.getClass();
                            bVar2.getClass();
                            bVar2.b = string;
                            xVar.A1 = arrayList4;
                            xVar.y1.f(bVar);
                            AIBotParams aIBotParams = xVar.p;
                            if (aIBotParams != null && !aIBotParams.f45530d) {
                                z = true;
                            }
                            xVar.Z3(z);
                        }
                        if (lVarA.i().isEmpty()) {
                            xVar.W3();
                        }
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.addAll(lVarA.i());
                        for (Object obj7 : lVarA.i()) {
                            if (((ListingCardEntity) obj7) instanceof in.swiggy.android.tejas.feature.bot.b) {
                                obj2 = obj7;
                                break;
                            }
                        }
                        ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                        if (listingCardEntity != null) {
                            arrayList5.remove(listingCardEntity);
                        }
                        xVar.A1 = arrayList5;
                        xVar.A0 = true;
                        xVar.c0.setValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.FINAL_WITH_ANIM));
                        xVar.Y3();
                        xVar.c4();
                        xVar.a4();
                        observableInt.f(xVar.V3().size() - 1);
                        observableInt.b();
                        xVar.r.setValue(Boolean.TRUE);
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    observableBoolean.f(false);
                }
                objX3 = Unit.f87273a;
                if (objX3 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$callInitialPageApi$1(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$callInitialPageApi$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$callInitialPageApi$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r5, r7) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45587a;
        x xVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f45587a = 1;
                obj = x.S3(xVar, this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(xVar, (in.swiggy.android.tejas.f) obj, null);
            this.f45587a = 2;
        } catch (TimeoutCancellationException e2) {
            in.swiggy.android.commons.utils.w.l("ZeusScreenFragment", e2);
            xVar.getClass();
            d0 viewModelScope = ViewModelKt.getViewModelScope(xVar);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.internal.m.f88127a, null, new ChatBotScreenFragmentViewModel$handleApiCallFailure$1(xVar, null), 2);
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("ZeusScreenFragment", e3);
            xVar.getClass();
            d0 viewModelScope2 = ViewModelKt.getViewModelScope(xVar);
            kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope2, kotlinx.coroutines.internal.m.f88127a, null, new ChatBotScreenFragmentViewModel$handleApiCallFailure$1(xVar, null), 2);
        }
    }
}

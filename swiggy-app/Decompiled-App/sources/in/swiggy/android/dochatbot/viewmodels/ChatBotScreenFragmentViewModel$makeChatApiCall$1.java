package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.dochatbot.model.MessageType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1", f = "ChatBotScreenFragmentViewModel.kt", l = {361, 377, 441, 453}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$makeChatApiCall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45599a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f45600c;

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$1", f = "ChatBotScreenFragmentViewModel.kt", l = {339}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45601a;
        public final /* synthetic */ x b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x xVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            x xVar = this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f45601a;
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f45601a = 1;
                    if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                x.R3(xVar, new in.swiggy.android.dochatbot.model.a(MessageType.RESULT));
                in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
                String strValueOf = String.valueOf(xVar.e1.getValue());
                ObservableArrayList observableArrayListV3 = xVar.V3();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : observableArrayListV3) {
                    if (obj2 instanceof a) {
                        arrayList.add(obj2);
                    }
                }
                a aVar = (a) CollectionsKt.d0(arrayList);
                String strValueOf2 = String.valueOf(aVar != null ? (String) aVar.f45616c.b : null);
                String str = xVar.f45689k;
                String str2 = xVar.t;
                if (str2 == null) {
                    str2 = "";
                }
                fVarT3.e(strValueOf, strValueOf2, str, str2);
            } catch (CancellationException unused) {
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$2", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.f f45602a;
        public final /* synthetic */ x b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(x xVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f45602a = fVar;
            this.b = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, this.f45602a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            x xVar = this.b;
            ObservableInt observableInt = xVar.N;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.tejas.f fVar = this.f45602a;
            if (fVar instanceof in.swiggy.android.tejas.g) {
                xVar.C1 = false;
                xVar.Y1 = System.currentTimeMillis();
                xVar.d4();
                a aVar = xVar.U1;
                if (aVar != null) {
                    aVar.f45623j = true;
                }
                xVar.W3();
            } else {
                Object obj2 = null;
                if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                u1 u1Var = xVar.d2;
                if (u1Var != null && (!u1Var.U())) {
                    ObservableArrayList observableArrayListV3 = xVar.V3();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : observableArrayListV3) {
                        if (obj3 instanceof h) {
                            arrayList.add(obj3);
                        }
                    }
                    h hVar = (h) CollectionsKt.d0(arrayList);
                    if (hVar != null) {
                    }
                    observableInt.f(xVar.V3().size() - 1);
                    observableInt.b();
                }
                u1 u1Var2 = xVar.d2;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                in.swiggy.android.tejas.feature.listing.l lVarA = ((in.swiggy.android.tejas.feature.listing.m) ((in.swiggy.android.tejas.h) fVar).c()).a();
                xVar.C1 = false;
                xVar.Y1 = System.currentTimeMillis();
                List listI = lVarA.i();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : listI) {
                    if (obj4 instanceof in.swiggy.android.tejas.feature.bot.b) {
                        arrayList2.add(obj4);
                    }
                }
                in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) CollectionsKt.firstOrNull(arrayList2);
                if (bVar != null) {
                    xVar.C1 = false;
                    a aVar2 = xVar.U1;
                    if (aVar2 != null) {
                        aVar2.f45623j = true;
                    }
                    xVar.y1.f(bVar);
                    xVar.Z3(true);
                }
                if (lVarA.i().isEmpty()) {
                    xVar.W3();
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(lVarA.i());
                for (Object obj5 : lVarA.i()) {
                    if (((ListingCardEntity) obj5) instanceof in.swiggy.android.tejas.feature.bot.b) {
                        obj2 = obj5;
                        break;
                    }
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                if (listingCardEntity != null) {
                    arrayList3.remove(listingCardEntity);
                }
                xVar.A1 = arrayList3;
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$3", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f45603a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(x xVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f45603a = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass3(this.f45603a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            x xVar = this.f45603a;
            xVar.C1 = false;
            xVar.d4();
            a aVar = xVar.U1;
            if (aVar != null) {
                aVar.f45623j = true;
            }
            xVar.Y1 = System.currentTimeMillis();
            xVar.W3();
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$makeChatApiCall$1$4", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f45604a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(x xVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f45604a = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass4(this.f45604a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            x xVar = this.f45604a;
            xVar.C1 = false;
            xVar.d4();
            xVar.Y1 = System.currentTimeMillis();
            a aVar = xVar.U1;
            if (aVar != null) {
                aVar.f45623j = true;
            }
            xVar.W3();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$makeChatApiCall$1(x xVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
        this.f45600c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$makeChatApiCall$1(this.b, this.f45600c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$makeChatApiCall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0114 A[Catch: Exception -> 0x013b, TimeoutCancellationException -> 0x013d, TryCatch #21 {TimeoutCancellationException -> 0x013d, Exception -> 0x013b, blocks: (B:61:0x0110, B:63:0x0114, B:64:0x0117), top: B:121:0x0110 }] */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01aa, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r2, r3) == r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c0, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r2, r3) == r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0127, code lost:
    
        if (kotlinx.coroutines.n.D(r5, r6, r3) == r1) goto L111;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons;
        String str;
        kotlin.coroutines.d dVar;
        x xVar;
        String str2;
        int i2;
        Object objB;
        String str3;
        ChatBotScreenFragmentViewModel$makeChatApiCall$1 chatBotScreenFragmentViewModel$makeChatApiCall$1 = this;
        x xVar2 = chatBotScreenFragmentViewModel$makeChatApiCall$1.b;
        in.swiggy.android.donetwork.repositories.b bVar = xVar2.f45691m;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a;
        try {
            if (i3 != 0) {
                try {
                    if (i3 == 1) {
                        kotlin.l.b(obj);
                        chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                        coroutineSingletons = coroutineSingletons2;
                        xVar = xVar2;
                        str2 = "ZeusScreenFragment";
                        i2 = 2;
                        objB = obj;
                        try {
                            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objB;
                            xVar2 = xVar;
                            try {
                                if (xVar2.V1) {
                                    xVar2.V1 = false;
                                }
                                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                                kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
                                try {
                                    dVar = null;
                                    try {
                                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(xVar2, fVar, null);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = i2;
                                    } catch (TimeoutCancellationException e2) {
                                        e = e2;
                                        str = str2;
                                        in.swiggy.android.commons.utils.w.l(str, e);
                                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                        kotlinx.coroutines.android.d dVar3 = kotlinx.coroutines.internal.m.f88127a;
                                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(xVar2, dVar);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        str = str2;
                                        in.swiggy.android.commons.utils.w.l(str, e);
                                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                        kotlinx.coroutines.android.d dVar4 = kotlinx.coroutines.internal.m.f88127a;
                                        AnonymousClass4 anonymousClass4 = new AnonymousClass4(xVar2, dVar);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                                    }
                                } catch (TimeoutCancellationException e4) {
                                    e = e4;
                                    dVar = null;
                                    str = str2;
                                    in.swiggy.android.commons.utils.w.l(str, e);
                                    kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar5 = kotlinx.coroutines.internal.m.f88127a;
                                    AnonymousClass3 anonymousClass5 = new AnonymousClass3(xVar2, dVar);
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                                } catch (Exception e5) {
                                    e = e5;
                                    dVar = null;
                                    str = str2;
                                    in.swiggy.android.commons.utils.w.l(str, e);
                                    kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar6 = kotlinx.coroutines.internal.m.f88127a;
                                    AnonymousClass4 anonymousClass6 = new AnonymousClass4(xVar2, dVar);
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                                }
                            } catch (TimeoutCancellationException e6) {
                                e = e6;
                            } catch (Exception e7) {
                                e = e7;
                            }
                        } catch (TimeoutCancellationException e8) {
                            e = e8;
                            xVar2 = xVar;
                            dVar = null;
                            str = str2;
                            in.swiggy.android.commons.utils.w.l(str, e);
                            kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar7 = kotlinx.coroutines.internal.m.f88127a;
                            AnonymousClass3 anonymousClass7 = new AnonymousClass3(xVar2, dVar);
                            chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                        } catch (Exception e9) {
                            e = e9;
                            xVar2 = xVar;
                            dVar = null;
                            str = str2;
                            in.swiggy.android.commons.utils.w.l(str, e);
                            kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar8 = kotlinx.coroutines.internal.m.f88127a;
                            AnonymousClass4 anonymousClass8 = new AnonymousClass4(xVar2, dVar);
                            chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                        }
                    } else {
                        if (i3 != 2 && i3 != 3 && i3 != 4) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                } catch (Exception e10) {
                    e = e10;
                    chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                    coroutineSingletons = coroutineSingletons2;
                    xVar2 = xVar2;
                    str = "ZeusScreenFragment";
                    dVar = null;
                    in.swiggy.android.commons.utils.w.l(str, e);
                    kotlinx.coroutines.scheduling.e eVar8 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar9 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass4 anonymousClass9 = new AnonymousClass4(xVar2, dVar);
                    chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            xVar2.C1 = true;
            xVar2.d2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(xVar2), null, null, new AnonymousClass1(xVar2, null), 3);
            try {
                try {
                    in.swiggy.koordinates.core.e eVar9 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) xVar2.f45688j).f85010f.getValue()).f84864a;
                    xVar2.X1 = System.currentTimeMillis();
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    bVar.getClass();
                    bVar.b = string;
                    String str4 = bVar.b;
                    in.swiggy.android.donetwork.repositories.dochatbot.a aVar = (in.swiggy.android.donetwork.repositories.dochatbot.a) xVar2.y.getF87262a();
                    String str5 = (String) xVar2.e1.getValue();
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = xVar2.u;
                    str = "ZeusScreenFragment";
                    try {
                        String str7 = chatBotScreenFragmentViewModel$makeChatApiCall$1.f45600c;
                        try {
                            in.swiggy.android.repositories.interfaces.a aVar2 = xVar2.f45685g;
                            if (((in.swiggy.android.repositories.saveablecontexts.f) aVar2).T()) {
                                ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t();
                            }
                            double d2 = eVar9.f85061a;
                            try {
                                double d3 = eVar9.b;
                                String str8 = bVar.f47197a;
                                String str9 = bVar.b;
                                AIBotParams aIBotParams = xVar2.p;
                                if (aIBotParams != null) {
                                    try {
                                        str3 = aIBotParams.f45528a;
                                    } catch (TimeoutCancellationException e11) {
                                        e = e11;
                                        coroutineSingletons = coroutineSingletons2;
                                        dVar = null;
                                        in.swiggy.android.commons.utils.w.l(str, e);
                                        kotlinx.coroutines.scheduling.e eVar10 = o0.f88175a;
                                        kotlinx.coroutines.android.d dVar10 = kotlinx.coroutines.internal.m.f88127a;
                                        AnonymousClass3 anonymousClass10 = new AnonymousClass3(xVar2, dVar);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                                    } catch (Exception e12) {
                                        e = e12;
                                        coroutineSingletons = coroutineSingletons2;
                                        dVar = null;
                                        in.swiggy.android.commons.utils.w.l(str, e);
                                        kotlinx.coroutines.scheduling.e eVar11 = o0.f88175a;
                                        kotlinx.coroutines.android.d dVar11 = kotlinx.coroutines.internal.m.f88127a;
                                        AnonymousClass4 anonymousClass11 = new AnonymousClass4(xVar2, dVar);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                                    }
                                } else {
                                    str3 = null;
                                }
                                String str10 = aIBotParams != null ? aIBotParams.b : null;
                                String str11 = aIBotParams != null ? aIBotParams.f45531e : null;
                                String str12 = aIBotParams != null ? aIBotParams.f45532f : null;
                                chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 1;
                                xVar = xVar2;
                                coroutineSingletons = coroutineSingletons2;
                                str2 = str;
                                i2 = 2;
                                try {
                                    objB = aVar.b(str5, str6, str7, d2, d3, str8, str9, str4, str3, str10, str11, str12, chatBotScreenFragmentViewModel$makeChatApiCall$1);
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                                    if (objB != coroutineSingletons) {
                                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objB;
                                        xVar2 = xVar;
                                        if (xVar2.V1) {
                                            xVar2.V1 = false;
                                        }
                                        kotlinx.coroutines.scheduling.e eVar12 = o0.f88175a;
                                        kotlinx.coroutines.android.d dVar12 = kotlinx.coroutines.internal.m.f88127a;
                                        dVar = null;
                                        AnonymousClass2 anonymousClass12 = new AnonymousClass2(xVar2, fVar2, null);
                                        chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = i2;
                                    }
                                } catch (TimeoutCancellationException e13) {
                                    e = e13;
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                                    xVar2 = xVar;
                                    dVar = null;
                                    str = str2;
                                    in.swiggy.android.commons.utils.w.l(str, e);
                                    kotlinx.coroutines.scheduling.e eVar13 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar13 = kotlinx.coroutines.internal.m.f88127a;
                                    AnonymousClass3 anonymousClass13 = new AnonymousClass3(xVar2, dVar);
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                                } catch (Exception e14) {
                                    e = e14;
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                                    xVar2 = xVar;
                                    dVar = null;
                                    str = str2;
                                    in.swiggy.android.commons.utils.w.l(str, e);
                                    kotlinx.coroutines.scheduling.e eVar14 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar14 = kotlinx.coroutines.internal.m.f88127a;
                                    AnonymousClass4 anonymousClass14 = new AnonymousClass4(xVar2, dVar);
                                    chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                                }
                            } catch (TimeoutCancellationException e15) {
                                e = e15;
                                coroutineSingletons = coroutineSingletons2;
                            } catch (Exception e16) {
                                e = e16;
                                coroutineSingletons = coroutineSingletons2;
                            }
                        } catch (TimeoutCancellationException e17) {
                            e = e17;
                            chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                            coroutineSingletons = coroutineSingletons2;
                            xVar2 = xVar2;
                            dVar = null;
                            str2 = str;
                            str = str2;
                            in.swiggy.android.commons.utils.w.l(str, e);
                            kotlinx.coroutines.scheduling.e eVar15 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar15 = kotlinx.coroutines.internal.m.f88127a;
                            AnonymousClass3 anonymousClass15 = new AnonymousClass3(xVar2, dVar);
                            chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 3;
                        } catch (Exception e18) {
                            e = e18;
                            chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                            coroutineSingletons = coroutineSingletons2;
                            xVar2 = xVar2;
                            dVar = null;
                            str2 = str;
                            str = str2;
                            in.swiggy.android.commons.utils.w.l(str, e);
                            kotlinx.coroutines.scheduling.e eVar16 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar16 = kotlinx.coroutines.internal.m.f88127a;
                            AnonymousClass4 anonymousClass16 = new AnonymousClass4(xVar2, dVar);
                            chatBotScreenFragmentViewModel$makeChatApiCall$1.f45599a = 4;
                        }
                    } catch (TimeoutCancellationException e19) {
                        e = e19;
                        chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                        coroutineSingletons = coroutineSingletons2;
                        xVar2 = xVar2;
                        dVar = null;
                    } catch (Exception e20) {
                        e = e20;
                        chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                        coroutineSingletons = coroutineSingletons2;
                        xVar2 = xVar2;
                        dVar = null;
                    }
                } catch (TimeoutCancellationException e21) {
                    e = e21;
                    chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                    coroutineSingletons = coroutineSingletons2;
                    xVar2 = xVar2;
                    str2 = "ZeusScreenFragment";
                    dVar = null;
                }
            } catch (Exception e22) {
                e = e22;
                chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
                coroutineSingletons = coroutineSingletons2;
                xVar2 = xVar2;
                str2 = "ZeusScreenFragment";
                dVar = null;
            }
            return coroutineSingletons;
        } catch (TimeoutCancellationException e23) {
            e = e23;
            chatBotScreenFragmentViewModel$makeChatApiCall$1 = chatBotScreenFragmentViewModel$makeChatApiCall$1;
            coroutineSingletons = coroutineSingletons2;
            xVar2 = xVar2;
            str = "ZeusScreenFragment";
            dVar = null;
        }
    }
}

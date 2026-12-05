package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dochatbot.model.AIBotParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$clearChatHistory$1$1", f = "ChatBotScreenFragmentViewModel.kt", l = {1275}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$clearChatHistory$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45590a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$clearChatHistory$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$clearChatHistory$1$1$1", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f45591a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x xVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f45591a = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f45591a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            x xVar = this.f45591a;
            ObservableArrayList observableArrayListV3 = xVar.V3();
            List list = xVar.p1;
            ObservableField observableField = xVar.x1;
            in.swiggy.android.donetwork.repositories.b bVar = xVar.f45691m;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : observableArrayListV3) {
                if (obj2 instanceof a) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(true);
            }
            xVar.c4();
            xVar.A0 = false;
            xVar.c2 = false;
            xVar.C1 = false;
            xVar.T1 = false;
            xVar.U1 = null;
            u1 u1Var = xVar.d2;
            if (u1Var != null) {
                u1Var.e(null);
            }
            u1 u1Var2 = xVar.e2;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            xVar.J.f(4);
            xVar.K.f(4);
            xVar.W.f("");
            xVar.y1.f(null);
            EmptyList emptyList = EmptyList.f87280a;
            emptyList.getClass();
            xVar.A1 = emptyList;
            xVar.H.f(false);
            xVar.d4();
            xVar.U.setValue(emptyList);
            AIBotParams aIBotParams = xVar.p;
            if (aIBotParams == null) {
                aIBotParams = new AIBotParams();
            }
            String str = aIBotParams.b;
            if (str == null || str.length() == 0) {
                bVar.f47198c = null;
            } else {
                bVar.getClass();
                bVar.f47199d.remove(str);
            }
            xVar.V3().clear();
            String strU3 = xVar.U3(aIBotParams);
            xVar.c1.setValue(strU3);
            LinkedHashMap linkedHashMap = xVar.f45690l.f47196a;
            Object observableArrayList = linkedHashMap.get(strU3);
            if (observableArrayList == null) {
                observableArrayList = new ObservableArrayList();
                linkedHashMap.put(strU3, observableArrayList);
            }
            xVar.I = (ObservableArrayList) observableArrayList;
            xVar.T = new in.swiggy.android.listingkit.f((List) xVar.V3(), (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
            ObservableArrayList observableArrayListV4 = xVar.V3();
            in.swiggy.android.donetwork.repositories.b bVar2 = xVar.f45691m;
            ObservableInt observableInt = xVar.N;
            in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
            String str2 = xVar.f45689k;
            String str3 = xVar.t;
            String str4 = str3 == null ? "" : str3;
            in.swiggy.android.mvvm.services.k kVar = xVar.f45682d;
            in.swiggy.android.commons.utils.contextservice.c cVar = xVar.f45683e;
            BusinessLine businessLine = xVar.v;
            in.swiggy.android.analytics.newrelic.b bVar3 = xVar.n;
            in.swiggy.android.commonsui.utils.dls.j jVar = xVar.D;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.i iVar = xVar.E;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            xVar.W1 = new in.swiggy.android.dochatbot.usecase.a(observableArrayListV4, bVar2, observableInt, fVarT3, str2, str4, kVar, cVar, businessLine, bVar3, jVar, iVar);
            Random.Default r4 = Random.f87473a;
            observableField.f(CollectionsKt.m0(list, r4));
            observableField.f(CollectionsKt.m0(list, r4));
            d0 viewModelScope = ViewModelKt.getViewModelScope(xVar);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new ChatBotScreenFragmentViewModel$callInitialPageApi$1(xVar, null), 2);
            in.swiggy.android.dochatbot.events.f fVarT4 = xVar.T3();
            String str5 = (String) xVar.e1.getValue();
            String str6 = str5 != null ? str5 : "";
            int iCurrentTimeMillis = (int) System.currentTimeMillis();
            switch (fVarT4.f45521a) {
                case 0:
                    String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("conversation_id", str6), new Pair("timestamp", Integer.valueOf(iCurrentTimeMillis)))));
                    string.getClass();
                    fVarT4.b.d(fVarT4.b.i("AI-Chat", "new-chat", "new-chat-click", "-", string, p0.c()));
                    break;
                default:
                    String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("conversation_id", str6), new Pair("timestamp", Integer.valueOf(iCurrentTimeMillis)))));
                    string2.getClass();
                    fVarT4.b.d(fVarT4.b.i("AI-Chat", "new-chat", "new-chat-click", "-", string2, p0.c()));
                    break;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$clearChatHistory$1$1(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$clearChatHistory$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$clearChatHistory$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45590a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                x xVar = this.b;
                if (xVar.V3().isEmpty()) {
                    in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) xVar.p0.getValue();
                    if ((lVar != null ? (ChatBotScreenFragmentViewModel$LogoState) lVar.f32015a : null) == ChatBotScreenFragmentViewModel$LogoState.INITIAL_NO_ANIM) {
                        return Unit.f87273a;
                    }
                }
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(xVar, null);
                this.f45590a = 1;
                if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.f87273a;
    }
}

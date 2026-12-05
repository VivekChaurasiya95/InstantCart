package in.swiggy.android.mvvm.home.viewmodel;

import android.app.Application;
import android.content.Context;
import in.swiggy.android.mvvm.home.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$fireMultiChatApi$1", f = "HomeActivityViewModel.kt", l = {3155}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$fireMultiChatApi$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57714a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f57715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f57716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$fireMultiChatApi$1(w wVar, boolean z, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
        this.f57715c = z;
        this.f57716d = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$fireMultiChatApi$1(this.b, this.f57715c, this.f57716d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$fireMultiChatApi$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57714a;
        w wVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String value = wVar.L4().getValue("chat_manager_init_delay_in_sec");
            if (value == null) {
                value = "0";
            }
            long jS = ((long) com.facebook.appevents.j.S(0, value)) * 1000;
            this.f57714a = 1;
            if (kotlinx.coroutines.n.l(jS, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.feature.chatbubble.v2.manager.b bVar = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
        boolean zBooleanValue = ((Boolean) wVar.q5.getF87262a()).booleanValue();
        f1 f1Var = (f1) wVar.o5.getF87262a();
        dagger.a aVar = wVar.i5;
        if (aVar == null) {
            Intrinsics.l("chatPollingV2Manager");
            throw null;
        }
        f1Var.getClass();
        Context context = this.f57716d;
        context.getClass();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h = zBooleanValue;
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47905c = f1Var;
        Object obj2 = aVar.get();
        obj2.getClass();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47906d = (in.swiggy.android.feature.chatbubble.v2.manager.g) obj2;
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47911i = this.f57715c;
        in.swiggy.android.feature.chatbubble.v2.manager.b.b = (Application) context;
        in.swiggy.android.feature.chatbubble.v2.manager.b.c();
        return Unit.f87273a;
    }
}

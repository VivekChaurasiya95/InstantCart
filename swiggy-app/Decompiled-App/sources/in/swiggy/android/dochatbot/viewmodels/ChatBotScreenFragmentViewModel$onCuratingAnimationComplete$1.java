package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.dochatbot.model.MessageType;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1", f = "ChatBotScreenFragmentViewModel.kt", l = {598}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45606a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45607c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1(x xVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
        this.f45607c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1(this.b, this.f45607c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.bot.a aVarA;
        LabelEntity labelEntityB;
        SearchLabel data;
        SearchLabel data2;
        x xVar = this.b;
        ObservableField observableField = xVar.y1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45606a;
        String text = null;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f45606a = 1;
                if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) observableField.b;
            if (bVar != null) {
                LabelEntity labelEntityB2 = bVar.a().b();
                String text2 = (labelEntityB2 == null || (data2 = labelEntityB2.getData()) == null) ? null : data2.getText();
                if (text2 == null) {
                    text2 = "";
                }
                in.swiggy.android.dochatbot.model.b bVar2 = new in.swiggy.android.dochatbot.model.b(text2, bVar.a().a(), MessageType.RESULT, bVar.a().c());
                boolean z = this.f45607c;
                in.swiggy.android.dochatbot.usecase.a aVar = xVar.W1;
                if (aVar == null) {
                    Intrinsics.l("messageStateUseCase");
                    throw null;
                }
                aVar.a(z, bVar2, new ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1$2$1(0, xVar, x.class, "onTypingAnimationEnded", "onTypingAnimationEnded()V", 0));
            }
            in.swiggy.android.donetwork.repositories.b bVar3 = xVar.f45691m;
            String str = bVar3.f47197a;
            String str2 = bVar3.b;
            in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
            String strValueOf = String.valueOf(xVar.e1.getValue());
            in.swiggy.android.tejas.feature.bot.b bVar4 = (in.swiggy.android.tejas.feature.bot.b) observableField.b;
            if (bVar4 != null && (aVarA = bVar4.a()) != null && (labelEntityB = aVarA.b()) != null && (data = labelEntityB.getData()) != null) {
                text = data.getText();
            }
            String str3 = text == null ? "" : text;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i3 = (int) (xVar.Y1 - xVar.X1);
            String str4 = xVar.f45689k;
            String str5 = xVar.t;
            fVarT3.b(strValueOf, str2, str, str3, jCurrentTimeMillis, i3, str4, str5 == null ? "" : str5, xVar.V3().size() - 1);
        } catch (CancellationException unused) {
        }
        return Unit.f87273a;
    }
}

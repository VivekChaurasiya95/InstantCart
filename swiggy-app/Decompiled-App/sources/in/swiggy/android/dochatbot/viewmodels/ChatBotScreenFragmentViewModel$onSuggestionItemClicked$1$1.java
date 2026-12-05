package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45608a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f45609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45610d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1(x xVar, String str, Integer num, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45608a = xVar;
        this.b = str;
        this.f45609c = num;
        this.f45610d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1(this.f45608a, this.b, this.f45609c, this.f45610d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x xVar = this.f45608a;
        ObservableField observableField = xVar.W;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            String str = (String) observableField.b;
            String str2 = this.b;
            String str3 = "";
            if (str != null && str2 != null) {
                str = str + "" + str2;
            } else if (str == null) {
                str = str2;
            }
            observableField.f(str);
            in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
            String str4 = this.b;
            String strValueOf = String.valueOf(xVar.e1.getValue());
            String str5 = xVar.f45691m.f47197a;
            String str6 = xVar.f45689k;
            Integer num = this.f45609c;
            int iIntValue = num != null ? num.intValue() : 0;
            int i2 = this.f45610d;
            String str7 = xVar.t;
            fVarT3.a(iIntValue, i2, str4, strValueOf, str5, str6, str7 == null ? "" : str7);
            MutableLiveData mutableLiveData = xVar.X;
            String str8 = (String) observableField.b;
            if (str8 != null) {
                str3 = str8;
            }
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dochatbot.events.b(str3)));
        } catch (Exception unused) {
        }
        return Unit.f87273a;
    }
}

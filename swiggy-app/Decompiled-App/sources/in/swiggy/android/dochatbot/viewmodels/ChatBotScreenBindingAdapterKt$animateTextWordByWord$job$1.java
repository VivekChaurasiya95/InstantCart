package in.swiggy.android.dochatbot.viewmodels;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1", f = "ChatBotScreenBindingAdapter.kt", l = {134}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45573a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f45574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f45575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f45576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f45577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f45578g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1(Ref$IntRef ref$IntRef, List list, CharSequence charSequence, TextView textView, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45574c = ref$IntRef;
        this.f45575d = list;
        this.f45576e = charSequence;
        this.f45577f = textView;
        this.f45578g = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1 chatBotScreenBindingAdapterKt$animateTextWordByWord$job$1 = new ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1(this.f45574c, this.f45575d, this.f45576e, this.f45577f, this.f45578g, dVar);
        chatBotScreenBindingAdapterKt$animateTextWordByWord$job$1.b = obj;
        return chatBotScreenBindingAdapterKt$animateTextWordByWord$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        List list = this.f45575d;
        Ref$IntRef ref$IntRef = this.f45574c;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45573a;
        Function0 function0 = this.f45578g;
        TextView textView = this.f45577f;
        CharSequence charSequence = this.f45576e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    kotlin.l.b(obj);
                } catch (Exception e2) {
                    if (d0Var.getClass().isAnonymousClass()) {
                        name = d0Var.getClass().getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = d0Var.getClass().getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, e2);
                }
            }
            while (ref$IntRef.f87427a < list.size()) {
                List listW0 = CollectionsKt.w0(list, ref$IntRef.f87427a + 1);
                int length = CollectionsKt.b0(listW0, " ", null, null, null, 62).length();
                textView.setText((!(charSequence instanceof Spanned) || length > ((Spanned) charSequence).length()) ? CollectionsKt.b0(listW0, " ", null, null, null, 62) : new SpannableStringBuilder(charSequence, 0, length));
                ref$IntRef.f87427a++;
                this.b = d0Var;
                this.f45573a = 1;
                if (kotlinx.coroutines.n.l(100L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            textView.setText(charSequence);
            function0.invoke();
            textView.setText(charSequence);
            function0.invoke();
            return Unit.f87273a;
        } catch (Throwable th) {
            textView.setText(charSequence);
            function0.invoke();
            throw th;
        }
    }
}

package in.swiggy.android.dochatbot.viewmodels;

import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1", f = "ChatBotScreenBindingAdapter.kt", l = {175, 176}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45584a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f45585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f45586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1(a aVar, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f45585c = ref$ObjectRef;
        this.f45586d = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1(this.b, this.f45585c, this.f45586d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:6:0x0012, B:21:0x004a, B:13:0x0024, B:15:0x0028, B:18:0x0033, B:22:0x0055, B:10:0x001d), top: B:26:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:6:0x0012, B:21:0x004a, B:13:0x0024, B:15:0x0028, B:18:0x0033, B:22:0x0055, B:10:0x001d), top: B:26:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: Exception -> 0x005e, TRY_LEAVE, TryCatch #0 {Exception -> 0x005e, blocks: (B:6:0x0012, B:21:0x004a, B:13:0x0024, B:15:0x0028, B:18:0x0033, B:22:0x0055, B:10:0x001d), top: B:26:0x000c }] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (in.swiggy.android.dochatbot.viewmodels.q.a(r6, (in.swiggy.android.dls.textview.DlsTextView) r10, (in.swiggy.android.dls.textview.DlsTextView) r1, r9) == r0) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0047 -> B:21:0x004a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45584a;
        Ref$ObjectRef ref$ObjectRef = this.f45586d;
        Ref$ObjectRef ref$ObjectRef2 = this.f45585c;
        a aVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (aVar.f45623j) {
                    aVar.a(false);
                    aVar.f45615a.invoke();
                    return Unit.f87273a;
                }
                this.f45584a = 1;
                if (kotlinx.coroutines.n.l(1250L, this) == coroutineSingletons) {
                    Object obj2 = ref$ObjectRef2.f87429a;
                    obj2.getClass();
                    Object obj3 = ref$ObjectRef.f87429a;
                    obj3.getClass();
                    this.f45584a = 2;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
                Object obj4 = ref$ObjectRef2.f87429a;
                obj4.getClass();
                Object obj5 = ref$ObjectRef.f87429a;
                obj5.getClass();
                this.f45584a = 2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            DlsTextView dlsTextView = (DlsTextView) ref$ObjectRef2.f87429a;
            ref$ObjectRef2.f87429a = ref$ObjectRef.f87429a;
            ref$ObjectRef.f87429a = dlsTextView;
            if (aVar.f45623j) {
                this.f45584a = 1;
                if (kotlinx.coroutines.n.l(1250L, this) == coroutineSingletons) {
                    Object obj6 = ref$ObjectRef2.f87429a;
                    obj6.getClass();
                    Object obj7 = ref$ObjectRef.f87429a;
                    obj7.getClass();
                    this.f45584a = 2;
                }
                return coroutineSingletons;
            }
            aVar.a(false);
            aVar.f45615a.invoke();
        } catch (Exception unused) {
        }
        return Unit.f87273a;
    }
}

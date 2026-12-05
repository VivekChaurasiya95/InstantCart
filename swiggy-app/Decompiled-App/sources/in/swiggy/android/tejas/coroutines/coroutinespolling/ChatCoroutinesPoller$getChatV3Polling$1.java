package in.swiggy.android.tejas.coroutines.coroutinespolling;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.coroutines.coroutinespolling.ChatCoroutinesPoller$getChatV3Polling$1", f = "ChatCoroutinesPoller.kt", l = {18, 20}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Lin/swiggy/android/tejas/feature/chathead/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/chathead/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class ChatCoroutinesPoller$getChatV3Polling$1 extends SuspendLambda implements Function2<n, d<? super Unit>, Object> {
    final /* synthetic */ long $delay;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCoroutinesPoller$getChatV3Polling$1(b bVar, long j2, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$delay = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ChatCoroutinesPoller$getChatV3Polling$1 chatCoroutinesPoller$getChatV3Polling$1 = new ChatCoroutinesPoller$getChatV3Polling$1(this.this$0, this.$delay, dVar);
        chatCoroutinesPoller$getChatV3Polling$1.L$0 = obj;
        return chatCoroutinesPoller$getChatV3Polling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatCoroutinesPoller$getChatV3Polling$1) create((n) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004a -> B:11:0x001f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:11:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.channels.n r0 = (kotlinx.coroutines.channels.n) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1c
            if (r2 == r4) goto L18
            if (r2 != r3) goto L11
            goto L1c
        L11:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            r9 = 0
            return r9
        L18:
            kotlin.l.b(r10)
            goto L44
        L1c:
            kotlin.l.b(r10)
        L1f:
            r10 = r0
            kotlinx.coroutines.channels.m r10 = (kotlinx.coroutines.channels.m) r10
            kotlinx.coroutines.channels.b r10 = r10.f87766d
            boolean r10 = r10.y()
            if (r10 != 0) goto L57
            in.swiggy.android.tejas.coroutines.coroutinespolling.b r10 = r9.this$0
            in.swiggy.android.tejas.feature.chathead.d r10 = in.swiggy.android.tejas.coroutines.coroutinespolling.b.a(r10)
            in.swiggy.android.tejas.feature.chathead.c r10 = r10.a()
            in.swiggy.android.tejas.coroutines.coroutinespolling.a r2 = new in.swiggy.android.tejas.coroutines.coroutinespolling.a
            r2.<init>(r0)
            r9.L$0 = r0
            r9.label = r4
            java.lang.Object r10 = r10.collect(r2, r9)
            if (r10 != r1) goto L44
            goto L56
        L44:
            long r5 = r9.$delay
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 <= 0) goto L1f
            r9.L$0 = r0
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.n.l(r5, r9)
            if (r10 != r1) goto L1f
        L56:
            return r1
        L57:
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.tejas.coroutines.coroutinespolling.ChatCoroutinesPoller$getChatV3Polling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

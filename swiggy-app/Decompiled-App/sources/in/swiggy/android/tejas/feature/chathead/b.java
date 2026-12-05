package in.swiggy.android.tejas.feature.chathead;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $this_unsafeFlow;

    public b(kotlinx.coroutines.flow.h hVar) {
        this.$this_unsafeFlow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ChatManager$getChatDetails$$inlined$map$1$2$1 chatManager$getChatDetails$$inlined$map$1$2$1;
        Object gVar;
        if (dVar instanceof ChatManager$getChatDetails$$inlined$map$1$2$1) {
            chatManager$getChatDetails$$inlined$map$1$2$1 = (ChatManager$getChatDetails$$inlined$map$1$2$1) dVar;
            int i2 = chatManager$getChatDetails$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatManager$getChatDetails$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                chatManager$getChatDetails$$inlined$map$1$2$1 = new ChatManager$getChatDetails$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            chatManager$getChatDetails$$inlined$map$1$2$1 = new ChatManager$getChatDetails$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = chatManager$getChatDetails$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatManager$getChatDetails$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            l.b(obj2);
            kotlinx.coroutines.flow.h hVar = this.$this_unsafeFlow;
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((Response) obj).body();
            if (aVar != null) {
                Integer statusCode = aVar.getStatusCode();
                Integer num = statusCode != null ? new Integer(statusCode.intValue()) : null;
                if (num != null && num.intValue() == 0) {
                    f.Companion.getClass();
                    gVar = new k(aVar);
                } else if (num != null && num.intValue() == 999) {
                    f.Companion.getClass();
                    gVar = new j(aVar);
                } else {
                    f.Companion.getClass();
                    gVar = new i(aVar);
                }
            } else {
                f.a aVar2 = f.Companion;
                in.swiggy.android.tejas.commons.error.g gVar2 = new in.swiggy.android.tejas.commons.error.g(6, null, "", null);
                aVar2.getClass();
                gVar = new g(gVar2);
            }
            chatManager$getChatDetails$$inlined$map$1$2$1.L$0 = null;
            chatManager$getChatDetails$$inlined$map$1$2$1.L$1 = null;
            chatManager$getChatDetails$$inlined$map$1$2$1.L$2 = null;
            chatManager$getChatDetails$$inlined$map$1$2$1.L$3 = null;
            chatManager$getChatDetails$$inlined$map$1$2$1.I$0 = 0;
            chatManager$getChatDetails$$inlined$map$1$2$1.label = 1;
            if (hVar.emit(gVar, chatManager$getChatDetails$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj2);
        }
        return Unit.f87273a;
    }
}

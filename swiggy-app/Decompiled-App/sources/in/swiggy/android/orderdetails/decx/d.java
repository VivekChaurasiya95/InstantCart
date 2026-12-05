package in.swiggy.android.orderdetails.decx;

import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f61190a;

    public d(g gVar) {
        this.f61190a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        DecxConversationRepository$getChatEntry$1 decxConversationRepository$getChatEntry$1;
        e eVar;
        if (continuationImpl instanceof DecxConversationRepository$getChatEntry$1) {
            decxConversationRepository$getChatEntry$1 = (DecxConversationRepository$getChatEntry$1) continuationImpl;
            int i2 = decxConversationRepository$getChatEntry$1.f61179c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                decxConversationRepository$getChatEntry$1.f61179c = i2 - Integer.MIN_VALUE;
            } else {
                decxConversationRepository$getChatEntry$1 = new DecxConversationRepository$getChatEntry$1(this, continuationImpl);
            }
        } else {
            decxConversationRepository$getChatEntry$1 = new DecxConversationRepository$getChatEntry$1(this, continuationImpl);
        }
        Object objA = decxConversationRepository$getChatEntry$1.f61178a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = decxConversationRepository$getChatEntry$1.f61179c;
        try {
            if (i3 == 0) {
                l.b(objA);
                g gVar = this.f61190a;
                decxConversationRepository$getChatEntry$1.f61179c = 1;
                objA = gVar.a(str, decxConversationRepository$getChatEntry$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            if (!((Response) objA).isSuccessful()) {
                objA = null;
            }
            Response response = (Response) objA;
            if (response == null || (eVar = (e) response.body()) == null) {
                return null;
            }
            return in.swiggy.android.orderdetails.utils.b.i0(eVar);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("DecxConversationRepository", e3);
            return null;
        }
    }
}

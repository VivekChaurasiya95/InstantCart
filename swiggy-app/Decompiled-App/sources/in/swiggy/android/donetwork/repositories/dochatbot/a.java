package in.swiggy.android.donetwork.repositories.dochatbot;

import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.donetwork.api.dochatbot.a f47204a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f47205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f47206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.tejas.commons.transformers.c f47207e;

    public a(in.swiggy.android.donetwork.api.dochatbot.a aVar, in.swiggy.android.commons.utils.a aVar2, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, e eVar) {
        aVar2.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.f47204a = aVar;
        this.b = aVar2;
        this.f47205c = cVar;
        this.f47206d = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(String str, String str2, double d2, double d3, String str3, String str4, String str5, String str6, ContinuationImpl continuationImpl) {
        ChatRepository$getBotHomePageResponse$1 chatRepository$getBotHomePageResponse$1;
        CoroutineSingletons coroutineSingletons;
        Response response;
        if (continuationImpl instanceof ChatRepository$getBotHomePageResponse$1) {
            chatRepository$getBotHomePageResponse$1 = (ChatRepository$getBotHomePageResponse$1) continuationImpl;
            int i2 = chatRepository$getBotHomePageResponse$1.f47201c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatRepository$getBotHomePageResponse$1.f47201c = i2 - Integer.MIN_VALUE;
            } else {
                chatRepository$getBotHomePageResponse$1 = new ChatRepository$getBotHomePageResponse$1(this, continuationImpl);
            }
        } else {
            chatRepository$getBotHomePageResponse$1 = new ChatRepository$getBotHomePageResponse$1(this, continuationImpl);
        }
        Object obj = chatRepository$getBotHomePageResponse$1.f47200a;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatRepository$getBotHomePageResponse$1.f47201c;
        if (i3 == 0) {
            l.b(obj);
            boolean zG = ((d) this.b).g();
            in.swiggy.android.donetwork.api.dochatbot.a aVar = this.f47204a;
            if (zG) {
                ChatBody chatBody = new ChatBody("");
                chatRepository$getBotHomePageResponse$1.f47201c = 1;
                coroutineSingletons = coroutineSingletons2;
                Object objB = aVar.b(d2, d3, 15, str, str2, true, str3, str4, "", "", "", "", str5, str6, chatBody, chatRepository$getBotHomePageResponse$1);
                if (objB != coroutineSingletons) {
                    obj = objB;
                    response = (Response) obj;
                }
            } else {
                ChatRepository$getBotHomePageResponse$1 chatRepository$getBotHomePageResponse$2 = chatRepository$getBotHomePageResponse$1;
                coroutineSingletons = coroutineSingletons2;
                ChatBody chatBody2 = new ChatBody("");
                chatRepository$getBotHomePageResponse$2.f47201c = 2;
                Object objA = aVar.a(d2, d3, 15, str, str2, true, str3, str4, "", "", "", "", str5, str6, chatBody2, chatRepository$getBotHomePageResponse$2);
                if (objA != coroutineSingletons) {
                    obj = objA;
                    response = (Response) obj;
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            l.b(obj);
            response = (Response) obj;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            response = (Response) obj;
        }
        try {
            r rVar = r.INSTANCE;
            c cVar = this.f47205c;
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.f47207e;
            if (cVar2 != null) {
                return rVar.b(response, cVar, cVar2, this.f47206d);
            }
            Intrinsics.l("responseTransformer");
            throw r5;
        } catch (Exception e2) {
            return new g(e.a(e2), 0, r5, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(String str, String str2, String str3, double d2, double d3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ContinuationImpl continuationImpl) {
        ChatRepository$sendMessage$1 chatRepository$sendMessage$1;
        CoroutineSingletons coroutineSingletons;
        Response response;
        if (continuationImpl instanceof ChatRepository$sendMessage$1) {
            chatRepository$sendMessage$1 = (ChatRepository$sendMessage$1) continuationImpl;
            int i2 = chatRepository$sendMessage$1.f47203c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatRepository$sendMessage$1.f47203c = i2 - Integer.MIN_VALUE;
            } else {
                chatRepository$sendMessage$1 = new ChatRepository$sendMessage$1(this, continuationImpl);
            }
        } else {
            chatRepository$sendMessage$1 = new ChatRepository$sendMessage$1(this, continuationImpl);
        }
        Object obj = chatRepository$sendMessage$1.f47202a;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatRepository$sendMessage$1.f47203c;
        if (i3 == 0) {
            l.b(obj);
            boolean zG = ((d) this.b).g();
            in.swiggy.android.donetwork.api.dochatbot.a aVar = this.f47204a;
            if (zG) {
                ChatBody chatBody = new ChatBody(str3);
                chatRepository$sendMessage$1.f47203c = 1;
                coroutineSingletons = coroutineSingletons2;
                Object objB = aVar.b(d2, d3, 15, str, str2, false, str7, str8, str4, str6, str5, str4, str9, str10, chatBody, chatRepository$sendMessage$1);
                if (objB != coroutineSingletons) {
                    obj = objB;
                    response = (Response) obj;
                }
            } else {
                coroutineSingletons = coroutineSingletons2;
                ChatRepository$sendMessage$1 chatRepository$sendMessage$2 = chatRepository$sendMessage$1;
                ChatBody chatBody2 = new ChatBody(str3);
                chatRepository$sendMessage$2.f47203c = 2;
                Object objA = aVar.a(d2, d3, 15, str, str2, false, str7, str8, str4, str6, str5, str4, str9, str10, chatBody2, chatRepository$sendMessage$2);
                if (objA != coroutineSingletons) {
                    obj = objA;
                    response = (Response) obj;
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            l.b(obj);
            response = (Response) obj;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            response = (Response) obj;
        }
        try {
            r rVar = r.INSTANCE;
            c cVar = this.f47205c;
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.f47207e;
            if (cVar2 != null) {
                return rVar.b(response, cVar, cVar2, this.f47206d);
            }
            Intrinsics.l("responseTransformer");
            throw r6;
        } catch (Exception e2) {
            return new g(e.a(e2), 0, r6, 30);
        }
    }
}

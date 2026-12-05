package in.swiggy.android.feature.chatbubble.v2.viewmodel;

import android.media.SoundPool;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.chatbubble.v2.manager.e;
import in.swiggy.android.feature.chatbubble.v2.manager.g;
import in.swiggy.android.mvvm.home.f1;
import in.swiggy.android.tejas.feature.chathead.f;
import in.swiggy.android.tejas.feature.chathead.i;
import in.swiggy.android.tejas.feature.chathead.j;
import in.swiggy.android.tejas.feature.chathead.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.chatbubble.v2.viewmodel.ChatPollingV2ViewModel$pollActiveChats$1", f = "ChatPollingV2ViewModel.kt", l = {36, 38, 40}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatPollingV2ViewModel$pollActiveChats$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47961a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.dynamic.d f47962c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPollingV2ViewModel$pollActiveChats$1(a aVar, com.google.android.gms.dynamic.d dVar, d dVar2) {
        super(2, dVar2);
        this.b = aVar;
        this.f47962c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ChatPollingV2ViewModel$pollActiveChats$1(this.b, this.f47962c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatPollingV2ViewModel$pollActiveChats$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:99|62|(3:64|70|(1:72))(2:67|68)|65|66|69|70|(1:72)) */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113 A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:62:0x010a, B:64:0x0113, B:67:0x012e, B:68:0x0131), top: B:99:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012e A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:62:0x010a, B:64:0x0113, B:67:0x012e, B:68:0x0131), top: B:99:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Code duplicated, block: B:86:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x018f  */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a4, code lost:
    
        if (kotlinx.coroutines.n.l(r4, r24) == r2) goto L97;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01a4 -> B:98:0x01a7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        f fVar;
        g gVar;
        q0 q0Var;
        in.swiggy.android.tejas.feature.chathead.models.v2.c cVar;
        List listB;
        Integer numC;
        a aVar;
        in.swiggy.android.feature.chatbubble.v2.manager.f fVar2;
        List listS0;
        Function0 function0;
        in.swiggy.android.tejas.feature.chathead.models.v2.g gVarF;
        String text;
        Integer numJ;
        int iIntValue;
        boolean z;
        boolean z2;
        in.swiggy.android.feature.chatbubble.v2.manager.d dVar;
        SoundPool soundPool;
        Object failure;
        Throwable thA;
        SoundPool soundPool2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47961a;
        a aVar2 = this.b;
        long j2 = 1000;
        int i3 = 2;
        if (i2 == 0) {
            l.b(obj);
            this.f47961a = 1;
            if (n.l(1000L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            objA = obj;
            fVar = (f) objA;
            gVar = (g) this.f47962c.b;
            q0Var = gVar.f47928d;
            fVar.getClass();
            if (!(fVar instanceof k)) {
                cVar = (in.swiggy.android.tejas.feature.chathead.models.v2.c) ((in.swiggy.android.tejas.commons.api.models.a) ((k) fVar).a()).getData();
                if (cVar != null || (listB = cVar.b()) == null) {
                    listB = EmptyList.f87280a;
                }
                if (cVar != null) {
                    numC = cVar.c();
                } else {
                    numC = null;
                }
                aVar = (a) gVar.b.get();
                aVar.getClass();
                if (numC != null && numC.intValue() > 0) {
                    aVar.b = ((long) numC.intValue()) * j2;
                }
                fVar2 = gVar.f47927c;
                fVar2.getClass();
                listB.getClass();
                listS0 = CollectionsKt.s0(new e(), listB);
                if (!listS0.isEmpty()) {
                    in.swiggy.android.tejas.feature.chathead.models.v2.f fVar3 = (in.swiggy.android.tejas.feature.chathead.models.v2.f) listS0.get(0);
                    fVar2.f47923d = false;
                    gVarF = fVar3.f();
                    if (gVarF != null) {
                        text = gVarF.getText();
                    } else {
                        text = null;
                    }
                    numJ = fVar3.j();
                    if (numJ != null) {
                        iIntValue = numJ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String strC = fVar3.c();
                    if (text != null || iIntValue <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (Intrinsics.e(fVar2.b, text) || !Intrinsics.e(fVar2.f47922c, strC)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && z2) {
                        fVar2.f47923d = true;
                        dVar = (in.swiggy.android.feature.chatbubble.v2.manager.d) fVar2.f47921a.get();
                        soundPool = dVar.f47917c;
                        if (soundPool != null && dVar.f47918d != -1) {
                            kotlin.k kVar = Result.b;
                            soundPool.autoPause();
                            soundPool2 = dVar.f47917c;
                            if (soundPool2 != null) {
                                Intrinsics.l("soundPool");
                                throw null;
                            }
                            failure = Integer.valueOf(soundPool2.play(dVar.f47918d, 1.0f, 1.0f, 1, 0, 1.0f));
                            thA = Result.a(failure);
                            if (thA != null) {
                                w.h("ChatBubbleSoundManager", String.valueOf(thA.getMessage()));
                            }
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                            thA = Result.a(failure);
                            if (thA != null) {
                                w.h("ChatBubbleSoundManager", String.valueOf(thA.getMessage()));
                            }
                        }
                    }
                    fVar2.b = text;
                    fVar2.f47922c = strC;
                }
                fVar2.f47924e.k(listS0);
                if (!f1.f57570f && !listB.isEmpty()) {
                    in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.chatbubble.v2.c.f47888a);
                    q0Var.getClass();
                    q0Var.l(null, lVar);
                }
                if (in.swiggy.android.feature.chatbubble.v2.manager.b.o && in.swiggy.android.feature.chatbubble.v2.manager.b.n && (function0 = in.swiggy.android.feature.chatbubble.v2.manager.b.q) != null) {
                    function0.invoke();
                }
            } else if ((fVar instanceof j) || (fVar instanceof in.swiggy.android.tejas.feature.chathead.g) || (fVar instanceof in.swiggy.android.tejas.feature.chathead.e) || (fVar instanceof i)) {
                in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.chatbubble.v2.b.f47887a);
                q0Var.getClass();
                q0Var.l(null, lVar2);
            }
            long j3 = aVar2.b;
            this.f47961a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        j2 = 1000;
        i3 = 2;
        in.swiggy.android.tejas.feature.chathead.repository.b bVar = aVar2.f47963a;
        this.f47961a = i3;
        objA = bVar.a(this);
        if (objA != coroutineSingletons) {
            fVar = (f) objA;
            gVar = (g) this.f47962c.b;
            q0Var = gVar.f47928d;
            fVar.getClass();
            if (!(fVar instanceof k)) {
                cVar = (in.swiggy.android.tejas.feature.chathead.models.v2.c) ((in.swiggy.android.tejas.commons.api.models.a) ((k) fVar).a()).getData();
                if (cVar != null) {
                    listB = EmptyList.f87280a;
                } else {
                    listB = EmptyList.f87280a;
                }
                if (cVar != null) {
                    numC = cVar.c();
                } else {
                    numC = null;
                }
                aVar = (a) gVar.b.get();
                aVar.getClass();
                if (numC != null) {
                    aVar.b = ((long) numC.intValue()) * j2;
                }
                fVar2 = gVar.f47927c;
                fVar2.getClass();
                listB.getClass();
                listS0 = CollectionsKt.s0(new e(), listB);
                if (!listS0.isEmpty()) {
                    in.swiggy.android.tejas.feature.chathead.models.v2.f fVar4 = (in.swiggy.android.tejas.feature.chathead.models.v2.f) listS0.get(0);
                    fVar2.f47923d = false;
                    gVarF = fVar4.f();
                    if (gVarF != null) {
                        text = gVarF.getText();
                    } else {
                        text = null;
                    }
                    numJ = fVar4.j();
                    if (numJ != null) {
                        iIntValue = numJ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String strC2 = fVar4.c();
                    if (text != null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (Intrinsics.e(fVar2.b, text)) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (z) {
                        fVar2.f47923d = true;
                        dVar = (in.swiggy.android.feature.chatbubble.v2.manager.d) fVar2.f47921a.get();
                        soundPool = dVar.f47917c;
                        if (soundPool != null) {
                            kotlin.k kVar3 = Result.b;
                            soundPool.autoPause();
                            soundPool2 = dVar.f47917c;
                            if (soundPool2 != null) {
                                Intrinsics.l("soundPool");
                                throw null;
                            }
                            failure = Integer.valueOf(soundPool2.play(dVar.f47918d, 1.0f, 1.0f, 1, 0, 1.0f));
                            thA = Result.a(failure);
                            if (thA != null) {
                                w.h("ChatBubbleSoundManager", String.valueOf(thA.getMessage()));
                            }
                            kotlin.k kVar4 = Result.b;
                            failure = new Result.Failure(th);
                            thA = Result.a(failure);
                            if (thA != null) {
                                w.h("ChatBubbleSoundManager", String.valueOf(thA.getMessage()));
                            }
                        }
                    }
                    fVar2.b = text;
                    fVar2.f47922c = strC2;
                }
                fVar2.f47924e.k(listS0);
                if (!f1.f57570f) {
                    in.swiggy.android.commons.utils.l lVar3 = new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.chatbubble.v2.c.f47888a);
                    q0Var.getClass();
                    q0Var.l(null, lVar3);
                }
                if (in.swiggy.android.feature.chatbubble.v2.manager.b.o) {
                    function0.invoke();
                }
            } else if (fVar instanceof j) {
                in.swiggy.android.commons.utils.l lVar4 = new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.chatbubble.v2.b.f47887a);
                q0Var.getClass();
                q0Var.l(null, lVar4);
            } else {
                in.swiggy.android.commons.utils.l lVar5 = new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.chatbubble.v2.b.f47887a);
                q0Var.getClass();
                q0Var.l(null, lVar5);
            }
            long j4 = aVar2.b;
            this.f47961a = 3;
        }
        return coroutineSingletons;
    }
}

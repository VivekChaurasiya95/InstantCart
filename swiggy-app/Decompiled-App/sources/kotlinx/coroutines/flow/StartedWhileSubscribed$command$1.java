package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {175, 177, 179, 180, 182}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/SharingCommand;", "", "count", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;I)V"}, k = 3, mv = {2, 2, 0})
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87933a;
    public /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f87934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f87935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f87935d = o0Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.f87935d, (kotlin.coroutines.d) obj3);
        startedWhileSubscribed$command$1.b = (h) obj;
        startedWhileSubscribed$command$1.f87934c = iIntValue;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r3.emit(r15, r14) == r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r3.emit(r15, r14) == r5) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SharingCommand sharingCommand;
        o0 o0Var = this.f87935d;
        long j2 = o0Var.b;
        h hVar = this.b;
        int i2 = this.f87934c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f87933a;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (i2 > 0) {
                SharingCommand sharingCommand2 = SharingCommand.START;
                this.b = null;
                this.f87934c = i2;
                this.f87933a = 1;
            } else {
                long j3 = o0Var.f88061a;
                this.b = hVar;
                this.f87934c = i2;
                this.f87933a = 2;
                if (kotlinx.coroutines.n.l(j3, this) != coroutineSingletons) {
                    if (j2 > 0) {
                        sharingCommand = SharingCommand.STOP;
                        this.b = hVar;
                        this.f87934c = i2;
                        this.f87933a = 3;
                        if (hVar.emit(sharingCommand, this) != coroutineSingletons) {
                            this.b = hVar;
                            this.f87934c = i2;
                            this.f87933a = 4;
                            if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                                SharingCommand sharingCommand3 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                                this.b = null;
                                this.f87934c = i2;
                                this.f87933a = 5;
                            }
                        }
                    } else {
                        SharingCommand sharingCommand4 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                        this.b = null;
                        this.f87934c = i2;
                        this.f87933a = 5;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(obj);
                if (j2 > 0) {
                    sharingCommand = SharingCommand.STOP;
                    this.b = hVar;
                    this.f87934c = i2;
                    this.f87933a = 3;
                    if (hVar.emit(sharingCommand, this) != coroutineSingletons) {
                        this.b = hVar;
                        this.f87934c = i2;
                        this.f87933a = 4;
                        if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                kotlin.l.b(obj);
                this.b = hVar;
                this.f87934c = i2;
                this.f87933a = 4;
                if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 4) {
                kotlin.l.b(obj);
            } else if (i3 != 5) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            SharingCommand sharingCommand5 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
            this.b = null;
            this.f87934c = i2;
            this.f87933a = 5;
        }
        kotlin.l.b(obj);
        return Unit.f87273a;
    }
}

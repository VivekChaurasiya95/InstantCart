package app.rive;

import androidx.camera.camera2.internal.l;
import app.rive.core.ArtboardHandle;
import app.rive.core.CloseOnce;
import app.rive.core.CommandQueue;
import app.rive.core.FileHandle;
import app.rive.core.StateMachineHandle;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lapp/rive/StateMachine;", "Ljava/lang/AutoCloseable;", "Lapp/rive/core/StateMachineHandle;", "stateMachineHandle", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "Lapp/rive/core/ArtboardHandle;", "artboardHandle", "", "name", "<init>", "(JLapp/rive/core/CommandQueue;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "close", "()V", "Lkotlin/time/f;", "deltaTime", "advance-LRDsOJo", "(J)V", "advance", "J", "getStateMachineHandle-a86gHUU", "()J", "Lapp/rive/core/CommandQueue;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StateMachine implements AutoCloseable {
    private final /* synthetic */ CloseOnce $$delegate_0;
    private final long artboardHandle;
    private final String name;

    @NotNull
    private final CommandQueue riveWorker;
    private final long stateMachineHandle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lapp/rive/StateMachine$Companion;", "", "()V", "fromArtboard", "Lapp/rive/StateMachine;", "artboard", "Lapp/rive/Artboard;", "stateMachineName", "", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StateMachine fromArtboard$default(Companion companion, Artboard artboard, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            return companion.fromArtboard(artboard, str);
        }

        @NotNull
        public final StateMachine fromArtboard(@NotNull final Artboard artboard, String stateMachineName) {
            artboard.getClass();
            final long jM131createStateMachineByNameItmKBmM = stateMachineName != null ? artboard.getRiveWorker().m131createStateMachineByNameItmKBmM(artboard.getArtboardHandle(), stateMachineName) : artboard.getRiveWorker().m130createDefaultStateMachinexY8vNfM(artboard.getArtboardHandle());
            final String strConcat = stateMachineName != null ? "with name ".concat(stateMachineName) : "(default)";
            RiveLog.INSTANCE.getLogger().d("Rive/StateMachine", new Function0<String>() { // from class: app.rive.StateMachine$Companion$fromArtboard$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    String strM222toStringimpl = StateMachineHandle.m222toStringimpl(jM131createStateMachineByNameItmKBmM);
                    String str = strConcat;
                    return l.w(w.w("Created ", strM222toStringimpl, " ", str, " ("), ArtboardHandle.m111toStringimpl(artboard.getArtboardHandle()), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, FileHandle.m198toStringimpl(artboard.getFileHandle()), ")");
                }
            });
            return new StateMachine(jM131createStateMachineByNameItmKBmM, artboard.getRiveWorker(), artboard.getArtboardHandle(), stateMachineName, null);
        }

        private Companion() {
        }
    }

    private StateMachine(final long j2, final CommandQueue commandQueue, final long j3, final String str) {
        commandQueue.getClass();
        this.stateMachineHandle = j2;
        this.riveWorker = commandQueue;
        this.artboardHandle = j3;
        this.name = str;
        this.$$delegate_0 = new CloseOnce(StateMachineHandle.m222toStringimpl(j2), new Function0<Unit>() { // from class: app.rive.StateMachine.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m57invoke() {
                String str2 = str;
                final String strConcat = str2 != null ? "with name ".concat(str2) : "(default)";
                final long j4 = j2;
                final long j5 = j3;
                RiveLog.INSTANCE.getLogger().d("Rive/StateMachine", new Function0<String>() { // from class: app.rive.StateMachine.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        String strM222toStringimpl = StateMachineHandle.m222toStringimpl(j4);
                        String str3 = strConcat;
                        return l.v(w.w("Deleting ", strM222toStringimpl, " ", str3, " ("), ArtboardHandle.m111toStringimpl(j5), ")");
                    }
                });
                commandQueue.m141deleteStateMachineAkTCgDQ(j2);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m57invoke();
                return Unit.f87273a;
            }
        });
    }

    /* JADX INFO: renamed from: advance-LRDsOJo, reason: not valid java name */
    public final void m55advanceLRDsOJo(long deltaTime) {
        this.riveWorker.m125advanceStateMachineDDXDRQI(this.stateMachineHandle, deltaTime);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$$delegate_0.close();
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: getStateMachineHandle-a86gHUU, reason: not valid java name and from getter */
    public final long getStateMachineHandle() {
        return this.stateMachineHandle;
    }

    public /* synthetic */ StateMachine(long j2, CommandQueue commandQueue, long j3, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, commandQueue, j3, str);
    }
}

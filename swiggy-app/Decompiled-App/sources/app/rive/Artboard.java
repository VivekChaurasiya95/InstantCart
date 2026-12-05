package app.rive;

import androidx.camera.camera2.internal.l;
import app.rive.core.ArtboardHandle;
import app.rive.core.CloseOnce;
import app.rive.core.CommandQueue;
import app.rive.core.FileHandle;
import app.rive.core.RiveSurface;
import app.rive.core.SuspendLazy;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u000fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00100$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Lapp/rive/Artboard;", "Ljava/lang/AutoCloseable;", "Lapp/rive/core/ArtboardHandle;", "artboardHandle", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "Lapp/rive/core/FileHandle;", "fileHandle", "", "name", "<init>", "(JLapp/rive/core/CommandQueue;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "close", "()V", "", "getStateMachineNames", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lapp/rive/core/RiveSurface;", "surface", "", "scaleFactor", "resizeArtboard", "(Lapp/rive/core/RiveSurface;F)V", "resetArtboardSize", "J", "getArtboardHandle-nSTdbJo", "()J", "Lapp/rive/core/CommandQueue;", "getRiveWorker$kotlin_release", "()Lapp/rive/core/CommandQueue;", "getFileHandle-ENT3xMk$kotlin_release", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lapp/rive/core/SuspendLazy;", "stateMachineNamesCache", "Lapp/rive/core/SuspendLazy;", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Artboard implements AutoCloseable {
    private final /* synthetic */ CloseOnce $$delegate_0;
    private final long artboardHandle;
    private final long fileHandle;
    private final String name;

    @NotNull
    private final CommandQueue riveWorker;

    @NotNull
    private final SuspendLazy<List<String>> stateMachineNamesCache;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lapp/rive/Artboard$Companion;", "", "()V", "fromFile", "Lapp/rive/Artboard;", "file", "Lapp/rive/RiveFile;", "artboardName", "", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Artboard fromFile$default(Companion companion, RiveFile riveFile, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            return companion.fromFile(riveFile, str);
        }

        @NotNull
        public final Artboard fromFile(@NotNull final RiveFile file, String artboardName) {
            file.getClass();
            final long jM128createArtboardByName2ZIOzHc = artboardName != null ? file.getRiveWorker().m128createArtboardByName2ZIOzHc(file.getFileHandle(), artboardName) : file.getRiveWorker().m129createDefaultArtboard6NrLy0M(file.getFileHandle());
            final String strConcat = artboardName != null ? "with name ".concat(artboardName) : "(default)";
            RiveLog.INSTANCE.getLogger().d("Rive/Artboard", new Function0<String>() { // from class: app.rive.Artboard$Companion$fromFile$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    String strM111toStringimpl = ArtboardHandle.m111toStringimpl(jM128createArtboardByName2ZIOzHc);
                    String str = strConcat;
                    return l.v(w.w("Created ", strM111toStringimpl, " ", str, " ("), FileHandle.m198toStringimpl(file.getFileHandle()), ")");
                }
            });
            return new Artboard(jM128createArtboardByName2ZIOzHc, file.getRiveWorker(), file.getFileHandle(), artboardName, null);
        }

        private Companion() {
        }
    }

    private Artboard(final long j2, final CommandQueue commandQueue, final long j3, final String str) {
        commandQueue.getClass();
        this.artboardHandle = j2;
        this.riveWorker = commandQueue;
        this.fileHandle = j3;
        this.name = str;
        this.$$delegate_0 = new CloseOnce(ArtboardHandle.m111toStringimpl(j2), new Function0<Unit>() { // from class: app.rive.Artboard.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke() {
                String str2 = str;
                final String strConcat = str2 != null ? "with name ".concat(str2) : "(default)";
                final long j4 = j2;
                final long j5 = j3;
                RiveLog.INSTANCE.getLogger().d("Rive/Artboard", new Function0<String>() { // from class: app.rive.Artboard.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        String strM111toStringimpl = ArtboardHandle.m111toStringimpl(j4);
                        String str3 = strConcat;
                        return l.v(w.w("Deleting ", strM111toStringimpl, " ", str3, " ("), FileHandle.m198toStringimpl(j5), ")");
                    }
                });
                commandQueue.m136deleteArtboarduiJWFY8(j2);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m21invoke();
                return Unit.f87273a;
            }
        });
        this.stateMachineNamesCache = new SuspendLazy<>(new Artboard$stateMachineNamesCache$1(this, null));
    }

    public static /* synthetic */ void resizeArtboard$default(Artboard artboard, RiveSurface riveSurface, float f2, int i2, Object obj) throws IllegalStateException {
        if ((i2 & 2) != 0) {
            f2 = 1.0f;
        }
        artboard.resizeArtboard(riveSurface, f2);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$$delegate_0.close();
    }

    /* JADX INFO: renamed from: getArtboardHandle-nSTdbJo, reason: not valid java name and from getter */
    public final long getArtboardHandle() {
        return this.artboardHandle;
    }

    /* JADX INFO: renamed from: getFileHandle-ENT3xMk$kotlin_release, reason: not valid java name and from getter */
    public final long getFileHandle() {
        return this.fileHandle;
    }

    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: getRiveWorker$kotlin_release, reason: from getter */
    public final CommandQueue getRiveWorker() {
        return this.riveWorker;
    }

    public final Object getStateMachineNames(@NotNull d<? super List<String>> dVar) {
        return this.stateMachineNamesCache.await(dVar);
    }

    public final void resetArtboardSize() throws IllegalStateException {
        this.riveWorker.m169resetArtboardSizeuiJWFY8(this.artboardHandle);
    }

    public final void resizeArtboard(@NotNull RiveSurface surface, float scaleFactor) throws IllegalStateException {
        surface.getClass();
        this.riveWorker.m170resizeArtboardVFK_cXo(this.artboardHandle, surface, scaleFactor);
    }

    public /* synthetic */ Artboard(long j2, CommandQueue commandQueue, long j3, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, commandQueue, j3, str);
    }
}

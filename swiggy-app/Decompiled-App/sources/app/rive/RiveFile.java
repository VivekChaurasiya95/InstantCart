package app.rive;

import app.rive.core.CloseOnce;
import app.rive.core.CommandQueue;
import app.rive.core.FileHandle;
import app.rive.core.SuspendLazy;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModel;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import defpackage.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0011\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\fH\u0086@¢\u0006\u0004\b\u0017\u0010\u000fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R,\u0010%\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\u001e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Lapp/rive/RiveFile;", "Ljava/lang/AutoCloseable;", "Lapp/rive/core/FileHandle;", "fileHandle", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "<init>", "(JLapp/rive/core/CommandQueue;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "close", "()V", "", "", "getArtboardNames", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "getViewModelNames", "viewModel", "getViewModelInstanceNames", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lapp/rive/runtime/kotlin/core/ViewModel$Property;", "getViewModelProperties", "Lapp/rive/runtime/kotlin/core/File$Enum;", "getEnums", "J", "getFileHandle-ENT3xMk", "()J", "Lapp/rive/core/CommandQueue;", "getRiveWorker", "()Lapp/rive/core/CommandQueue;", "Lapp/rive/core/SuspendLazy;", "artboardNamesCache", "Lapp/rive/core/SuspendLazy;", "viewModelNamesCache", "", "instanceNamesCache", "Ljava/util/Map;", "propertiesCache", "enumsCache", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveFile implements AutoCloseable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final /* synthetic */ CloseOnce $$delegate_0;

    @NotNull
    private final SuspendLazy<List<String>> artboardNamesCache;

    @NotNull
    private final SuspendLazy<List<File.Enum>> enumsCache;
    private final long fileHandle;

    @NotNull
    private final Map<String, SuspendLazy<List<String>>> instanceNamesCache;

    @NotNull
    private final Map<String, SuspendLazy<List<ViewModel.Property>>> propertiesCache;

    @NotNull
    private final CommandQueue riveWorker;

    @NotNull
    private final SuspendLazy<List<String>> viewModelNamesCache;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lapp/rive/RiveFile$Companion;", "", "<init>", "()V", "Lapp/rive/RiveFileSource;", "source", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "Lapp/rive/Result;", "Lapp/rive/RiveFile;", "fromSource", "(Lapp/rive/RiveFileSource;Lapp/rive/core/CommandQueue;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
        
            if (r6 == r9) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object fromSource(@NotNull final RiveFileSource riveFileSource, @NotNull CommandQueue commandQueue, @NotNull d<? super Result<RiveFile>> dVar) throws Throwable {
            RiveFile$Companion$fromSource$1 riveFile$Companion$fromSource$1;
            byte[] bArrM46unboximpl;
            if (dVar instanceof RiveFile$Companion$fromSource$1) {
                riveFile$Companion$fromSource$1 = (RiveFile$Companion$fromSource$1) dVar;
                int i2 = riveFile$Companion$fromSource$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    riveFile$Companion$fromSource$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    riveFile$Companion$fromSource$1 = new RiveFile$Companion$fromSource$1(this, dVar);
                }
            } else {
                riveFile$Companion$fromSource$1 = new RiveFile$Companion$fromSource$1(this, dVar);
            }
            Object objD = riveFile$Companion$fromSource$1.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = riveFile$Companion$fromSource$1.label;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        commandQueue = (CommandQueue) riveFile$Companion$fromSource$1.L$1;
                        riveFileSource = (RiveFileSource) riveFile$Companion$fromSource$1.L$0;
                        l.b(objD);
                    } else {
                        if (i3 != 2) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        commandQueue = (CommandQueue) riveFile$Companion$fromSource$1.L$1;
                        riveFileSource = (RiveFileSource) riveFile$Companion$fromSource$1.L$0;
                        l.b(objD);
                    }
                    final long jM199unboximpl = ((FileHandle) objD).m199unboximpl();
                    RiveLog.INSTANCE.getLogger().d("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Loaded Rive file from source: " + riveFileSource + ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE + FileHandle.m198toStringimpl(jM199unboximpl);
                        }
                    });
                    return new Result.Success(new RiveFile(jM199unboximpl, commandQueue, defaultConstructorMarker));
                }
                l.b(objD);
                RiveLog.INSTANCE.getLogger().d("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Loading Rive file from source: " + riveFileSource;
                    }
                });
                commandQueue.acquire("Rive/File");
                if (riveFileSource instanceof RiveFileSource.Bytes) {
                    bArrM46unboximpl = ((RiveFileSource.Bytes) riveFileSource).m46unboximpl();
                    RiveLog.INSTANCE.getLogger().v("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$3
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Loaded Rive file bytes from source: " + riveFileSource + "; sending to Rive worker";
                        }
                    });
                    riveFile$Companion$fromSource$1.L$0 = riveFileSource;
                    riveFile$Companion$fromSource$1.L$1 = commandQueue;
                    riveFile$Companion$fromSource$1.label = 2;
                    objD = commandQueue.m159loadFilexVnc2tA(bArrM46unboximpl, riveFile$Companion$fromSource$1);
                } else {
                    if (!(riveFileSource instanceof RiveFileSource.RawRes)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
                    RiveFile$Companion$fromSource$fileBytes$1 riveFile$Companion$fromSource$fileBytes$1 = new RiveFile$Companion$fromSource$fileBytes$1(riveFileSource, null);
                    riveFile$Companion$fromSource$1.L$0 = riveFileSource;
                    riveFile$Companion$fromSource$1.L$1 = commandQueue;
                    riveFile$Companion$fromSource$1.label = 1;
                    objD = n.D(dVar2, riveFile$Companion$fromSource$fileBytes$1, riveFile$Companion$fromSource$1);
                    if (objD == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
                bArrM46unboximpl = (byte[]) objD;
                RiveLog.INSTANCE.getLogger().v("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Loaded Rive file bytes from source: " + riveFileSource + "; sending to Rive worker";
                    }
                });
                riveFile$Companion$fromSource$1.L$0 = riveFileSource;
                riveFile$Companion$fromSource$1.L$1 = commandQueue;
                riveFile$Companion$fromSource$1.label = 2;
                objD = commandQueue.m159loadFilexVnc2tA(bArrM46unboximpl, riveFile$Companion$fromSource$1);
            } catch (CancellationException e2) {
                RiveLog.INSTANCE.getLogger().d("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Rive file loading was cancelled: " + riveFileSource;
                    }
                });
                commandQueue.release("Rive/File", "Cancellation");
                throw e2;
            } catch (Exception e3) {
                RiveLog.INSTANCE.getLogger().e("Rive/File", e3, new Function0<String>() { // from class: app.rive.RiveFile$Companion$fromSource$6
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Error loading Rive file with source: " + riveFileSource;
                    }
                });
                commandQueue.release("Rive/File", "Load error");
                return new Result.Error(e3);
            }
        }

        private Companion() {
        }
    }

    private RiveFile(final long j2, final CommandQueue commandQueue) {
        commandQueue.getClass();
        this.fileHandle = j2;
        this.riveWorker = commandQueue;
        this.$$delegate_0 = new CloseOnce(FileHandle.m198toStringimpl(j2), new Function0<Unit>() { // from class: app.rive.RiveFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m38invoke() {
                final long j3 = j2;
                RiveLog.INSTANCE.getLogger().d("Rive/File", new Function0<String>() { // from class: app.rive.RiveFile.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return w.k("Deleting ", FileHandle.m198toStringimpl(j3));
                    }
                });
                commandQueue.m138deleteFiledJ1Evnk(j2);
                commandQueue.release("Rive/File", "RiveFile closed");
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m38invoke();
                return Unit.f87273a;
            }
        });
        this.artboardNamesCache = new SuspendLazy<>(new RiveFile$artboardNamesCache$1(this, null));
        this.viewModelNamesCache = new SuspendLazy<>(new RiveFile$viewModelNamesCache$1(this, null));
        this.instanceNamesCache = new LinkedHashMap();
        this.propertiesCache = new LinkedHashMap();
        this.enumsCache = new SuspendLazy<>(new RiveFile$enumsCache$1(this, null));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$$delegate_0.close();
    }

    public final Object getArtboardNames(@NotNull d<? super List<String>> dVar) {
        return this.artboardNamesCache.await(dVar);
    }

    public final Object getEnums(@NotNull d<? super List<File.Enum>> dVar) {
        return this.enumsCache.await(dVar);
    }

    /* JADX INFO: renamed from: getFileHandle-ENT3xMk, reason: not valid java name and from getter */
    public final long getFileHandle() {
        return this.fileHandle;
    }

    @NotNull
    public final CommandQueue getRiveWorker() {
        return this.riveWorker;
    }

    public final Object getViewModelInstanceNames(@NotNull String str, @NotNull d<? super List<String>> dVar) {
        SuspendLazy<List<String>> suspendLazy;
        synchronized (this.instanceNamesCache) {
            try {
                Map<String, SuspendLazy<List<String>>> map = this.instanceNamesCache;
                SuspendLazy<List<String>> suspendLazy2 = map.get(str);
                if (suspendLazy2 == null) {
                    suspendLazy2 = new SuspendLazy<>(new RiveFile$getViewModelInstanceNames$2$1$1(this, str, null));
                    map.put(str, suspendLazy2);
                }
                suspendLazy = suspendLazy2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return suspendLazy.await(dVar);
    }

    public final Object getViewModelNames(@NotNull d<? super List<String>> dVar) {
        return this.viewModelNamesCache.await(dVar);
    }

    public final Object getViewModelProperties(@NotNull String str, @NotNull d<? super List<ViewModel.Property>> dVar) {
        SuspendLazy<List<ViewModel.Property>> suspendLazy;
        synchronized (this.propertiesCache) {
            try {
                Map<String, SuspendLazy<List<ViewModel.Property>>> map = this.propertiesCache;
                SuspendLazy<List<ViewModel.Property>> suspendLazy2 = map.get(str);
                if (suspendLazy2 == null) {
                    suspendLazy2 = new SuspendLazy<>(new RiveFile$getViewModelProperties$2$1$1(this, str, null));
                    map.put(str, suspendLazy2);
                }
                suspendLazy = suspendLazy2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return suspendLazy.await(dVar);
    }

    public /* synthetic */ RiveFile(long j2, CommandQueue commandQueue, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, commandQueue);
    }
}

package app.rive;

import androidx.camera.camera2.internal.l;
import app.rive.core.ArtboardHandle;
import app.rive.core.CloseOnce;
import app.rive.core.CommandQueue;
import app.rive.core.FileHandle;
import app.rive.core.ImageHandle;
import app.rive.core.ViewModelInstanceHandle;
import app.rive.runtime.kotlin.core.ViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.e;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.t0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aB%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u008d\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e2(\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u001c\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0016j\b\u0012\u0004\u0012\u00028\u0000`\u00170\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010 \u001a\u00020\u001e\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00028\u00002\u001e\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001e0\u0011H\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010&J\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b)\u0010&J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b*\u0010&J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b,\u0010&J\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b-\u0010&J\u001d\u0010.\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020$¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020(¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b4\u00101J\u001f\u00105\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u001d\u001a\u00020+¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u001d\u0010?\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020+2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\bA\u0010BJ%\u0010E\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010C\u001a\u00020+2\u0006\u0010D\u001a\u00020\u0000¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010D\u001a\u00020\u0000¢\u0006\u0004\bG\u0010HJ\u001d\u0010I\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010C\u001a\u00020+¢\u0006\u0004\bI\u00106J\u001d\u0010J\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010D\u001a\u00020\u0000¢\u0006\u0004\bJ\u0010HJ%\u0010M\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010K\u001a\u00020+2\u0006\u0010L\u001a\u00020+¢\u0006\u0004\bM\u0010NR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010QR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010RR\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001e0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR&\u0010Z\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R&\u0010\\\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010[R&\u0010]\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R&\u0010^\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010[R&\u0010_\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010[R&\u0010`\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010[\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006b"}, d2 = {"Lapp/rive/ViewModelInstance;", "Ljava/lang/AutoCloseable;", "Lapp/rive/core/ViewModelInstanceHandle;", "instanceHandle", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "Lapp/rive/core/FileHandle;", "fileHandle", "<init>", "(JLapp/rive/core/CommandQueue;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "T", "", "propertyPath", "", "Lkotlinx/coroutines/flow/g;", "cache", "Lkotlin/Function3;", "Lkotlin/coroutines/d;", "", "getter", "Lkotlinx/coroutines/flow/g0;", "Lapp/rive/core/CommandQueue$PropertyUpdate;", "Lapp/rive/core/RivePropertyUpdate;", "updateFlow", "Lapp/rive/runtime/kotlin/core/ViewModel$PropertyDataType;", "propertyType", "getPropertyFlow", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/c;Lkotlinx/coroutines/flow/g0;Lapp/rive/runtime/kotlin/core/ViewModel$PropertyDataType;)Lkotlinx/coroutines/flow/g;", "value", "", "setter", "setProperty", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/c;)V", "close", "()V", "", "getNumberFlow", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "getStringFlow", "", "getBooleanFlow", "getEnumFlow", "", "getColorFlow", "getTriggerFlow", "setNumber", "(Ljava/lang/String;F)V", "setString", "(Ljava/lang/String;Ljava/lang/String;)V", "setBoolean", "(Ljava/lang/String;Z)V", "setEnum", "setColor", "(Ljava/lang/String;I)V", "fireTrigger", "(Ljava/lang/String;)V", "Lapp/rive/ImageAsset;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "setImage", "(Ljava/lang/String;Lapp/rive/ImageAsset;)V", "Lapp/rive/Artboard;", "artboard", "setArtboard", "(Ljava/lang/String;Lapp/rive/Artboard;)V", "getListSize", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", FirebaseAnalytics.Param.INDEX, "item", "insertToListAtIndex", "(Ljava/lang/String;ILapp/rive/ViewModelInstance;)V", "appendToList", "(Ljava/lang/String;Lapp/rive/ViewModelInstance;)V", "removeFromListAtIndex", "removeFromList", "indexA", "indexB", "swapListItems", "(Ljava/lang/String;II)V", "J", "getInstanceHandle-VPLto4w", "()J", "Lapp/rive/core/CommandQueue;", "Lkotlinx/coroutines/flow/b0;", "_dirtyFlow", "Lkotlinx/coroutines/flow/b0;", "dirtyFlow", "Lkotlinx/coroutines/flow/g0;", "getDirtyFlow$kotlin_release", "()Lkotlinx/coroutines/flow/g0;", "numberFlows", "Ljava/util/Map;", "stringFlows", "booleanFlows", "enumFlows", "colorFlows", "triggerFlows", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewModelInstance implements AutoCloseable {
    private final /* synthetic */ CloseOnce $$delegate_0;

    @NotNull
    private final b0 _dirtyFlow;

    @NotNull
    private final Map<String, g<Boolean>> booleanFlows;

    @NotNull
    private final Map<String, g<Integer>> colorFlows;

    @NotNull
    private final g0 dirtyFlow;

    @NotNull
    private final Map<String, g<String>> enumFlows;
    private final long fileHandle;
    private final long instanceHandle;

    @NotNull
    private final Map<String, g<Float>> numberFlows;

    @NotNull
    private final CommandQueue riveWorker;

    @NotNull
    private final Map<String, g<String>> stringFlows;

    @NotNull
    private final Map<String, g<Unit>> triggerFlows;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lapp/rive/ViewModelInstance$Companion;", "", "()V", "fromFile", "Lapp/rive/ViewModelInstance;", "file", "Lapp/rive/RiveFile;", "source", "Lapp/rive/ViewModelInstanceSource;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ViewModelInstance fromFile(@NotNull final RiveFile file, @NotNull final ViewModelInstanceSource source) {
            file.getClass();
            source.getClass();
            final long jM132createViewModelInstancej73Dd8U = file.getRiveWorker().m132createViewModelInstancej73Dd8U(file.getFileHandle(), source);
            RiveLog.INSTANCE.getLogger().d(ViewModelInstanceKt.VM_INSTANCE_TAG, new Function0<String>() { // from class: app.rive.ViewModelInstance$Companion$fromFile$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    String strM230toStringimpl = ViewModelInstanceHandle.m230toStringimpl(jM132createViewModelInstancej73Dd8U);
                    ViewModelInstanceSource viewModelInstanceSource = source;
                    String strM198toStringimpl = FileHandle.m198toStringimpl(file.getFileHandle());
                    StringBuilder sb = new StringBuilder("Created ");
                    sb.append(strM230toStringimpl);
                    sb.append(" from source: ");
                    sb.append(viewModelInstanceSource);
                    sb.append(" (");
                    return l.v(sb, strM198toStringimpl, ")");
                }
            });
            return new ViewModelInstance(jM132createViewModelInstancej73Dd8U, file.getRiveWorker(), file.getFileHandle(), null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getBooleanFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01641 extends FunctionReferenceImpl implements c {
        public C01641(Object obj) {
            super(3, obj, CommandQueue.class, "getBooleanProperty", "getBooleanProperty-iFQtAB8(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m60invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (d) obj3);
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final Object m60invokeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Boolean> dVar) {
            return ((CommandQueue) this.receiver).m147getBooleanPropertyiFQtAB8(j2, str, dVar);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getColorFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01651 extends FunctionReferenceImpl implements c {
        public C01651(Object obj) {
            super(3, obj, CommandQueue.class, "getColorProperty", "getColorProperty-iFQtAB8(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m61invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (d) obj3);
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final Object m61invokeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Integer> dVar) {
            return ((CommandQueue) this.receiver).m148getColorPropertyiFQtAB8(j2, str, dVar);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getEnumFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01661 extends FunctionReferenceImpl implements c {
        public C01661(Object obj) {
            super(3, obj, CommandQueue.class, "getEnumProperty", "getEnumProperty-iFQtAB8(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m62invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (d) obj3);
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final Object m62invokeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super String> dVar) {
            return ((CommandQueue) this.receiver).m149getEnumPropertyiFQtAB8(j2, str, dVar);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getNumberFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01671 extends FunctionReferenceImpl implements c {
        public C01671(Object obj) {
            super(3, obj, CommandQueue.class, "getNumberProperty", "getNumberProperty-iFQtAB8(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m63invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (d) obj3);
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final Object m63invokeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Float> dVar) {
            return ((CommandQueue) this.receiver).m152getNumberPropertyiFQtAB8(j2, str, dVar);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getStringFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01681 extends FunctionReferenceImpl implements c {
        public C01681(Object obj) {
            super(3, obj, CommandQueue.class, "getStringProperty", "getStringProperty-iFQtAB8(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m64invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (d) obj3);
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final Object m64invokeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super String> dVar) {
            return ((CommandQueue) this.receiver).m154getStringPropertyiFQtAB8(j2, str, dVar);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setArtboard$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements c {
        public AnonymousClass2(Object obj) {
            super(3, obj, CommandQueue.class, "setArtboardProperty", "setArtboardProperty-d7r-qXY(JLjava/lang/String;J)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m65invoked7rqXY(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, ((ArtboardHandle) obj3).m112unboximpl());
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-d7r-qXY, reason: not valid java name */
        public final void m65invoked7rqXY(long j2, @NotNull String str, long j3) {
            str.getClass();
            ((CommandQueue) this.receiver).m171setArtboardPropertyd7rqXY(j2, str, j3);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setBoolean$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01701 extends FunctionReferenceImpl implements c {
        public C01701(Object obj) {
            super(3, obj, CommandQueue.class, "setBooleanProperty", "setBooleanProperty-iFQtAB8(JLjava/lang/String;Z)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m66invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, ((Boolean) obj3).booleanValue());
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final void m66invokeiFQtAB8(long j2, @NotNull String str, boolean z) {
            str.getClass();
            ((CommandQueue) this.receiver).m172setBooleanPropertyiFQtAB8(j2, str, z);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setColor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01711 extends FunctionReferenceImpl implements c {
        public C01711(Object obj) {
            super(3, obj, CommandQueue.class, "setColorProperty", "setColorProperty-iFQtAB8(JLjava/lang/String;I)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m67invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, ((Number) obj3).intValue());
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final void m67invokeiFQtAB8(long j2, @NotNull String str, int i2) {
            str.getClass();
            ((CommandQueue) this.receiver).m173setColorPropertyiFQtAB8(j2, str, i2);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setEnum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01721 extends FunctionReferenceImpl implements c {
        public C01721(Object obj) {
            super(3, obj, CommandQueue.class, "setEnumProperty", "setEnumProperty-iFQtAB8(JLjava/lang/String;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m68invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (String) obj3);
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final void m68invokeiFQtAB8(long j2, @NotNull String str, @NotNull String str2) {
            str.getClass();
            str2.getClass();
            ((CommandQueue) this.receiver).m174setEnumPropertyiFQtAB8(j2, str, str2);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setImage$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01742 extends FunctionReferenceImpl implements c {
        public C01742(Object obj) {
            super(3, obj, CommandQueue.class, "setImageProperty", "setImageProperty-ugE2Goo(JLjava/lang/String;J)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m69invokeugE2Goo(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, ((ImageHandle) obj3).m213unboximpl());
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-ugE2Goo, reason: not valid java name */
        public final void m69invokeugE2Goo(long j2, @NotNull String str, long j3) {
            str.getClass();
            ((CommandQueue) this.receiver).m175setImagePropertyugE2Goo(j2, str, j3);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setNumber$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01751 extends FunctionReferenceImpl implements c {
        public C01751(Object obj) {
            super(3, obj, CommandQueue.class, "setNumberProperty", "setNumberProperty-iFQtAB8(JLjava/lang/String;F)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m70invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, ((Number) obj3).floatValue());
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final void m70invokeiFQtAB8(long j2, @NotNull String str, float f2) {
            str.getClass();
            ((CommandQueue) this.receiver).m176setNumberPropertyiFQtAB8(j2, str, f2);
        }
    }

    /* JADX INFO: renamed from: app.rive.ViewModelInstance$setString$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C01761 extends FunctionReferenceImpl implements c {
        public C01761(Object obj) {
            super(3, obj, CommandQueue.class, "setStringProperty", "setStringProperty-iFQtAB8(JLjava/lang/String;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m71invokeiFQtAB8(((ViewModelInstanceHandle) obj).m231unboximpl(), (String) obj2, (String) obj3);
            return Unit.f87273a;
        }

        /* JADX INFO: renamed from: invoke-iFQtAB8, reason: not valid java name */
        public final void m71invokeiFQtAB8(long j2, @NotNull String str, @NotNull String str2) {
            str.getClass();
            str2.getClass();
            ((CommandQueue) this.receiver).m177setStringPropertyiFQtAB8(j2, str, str2);
        }
    }

    private ViewModelInstance(final long j2, final CommandQueue commandQueue, final long j3) {
        commandQueue.getClass();
        this.instanceHandle = j2;
        this.riveWorker = commandQueue;
        this.fileHandle = j3;
        this.$$delegate_0 = new CloseOnce(ViewModelInstanceHandle.m230toStringimpl(j2), new Function0<Unit>() { // from class: app.rive.ViewModelInstance.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m59invoke() {
                final long j4 = j2;
                final long j5 = j3;
                RiveLog.INSTANCE.getLogger().d(ViewModelInstanceKt.VM_INSTANCE_TAG, new Function0<String>() { // from class: app.rive.ViewModelInstance.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return l.q("Deleting ", ViewModelInstanceHandle.m230toStringimpl(j4), " (", FileHandle.m198toStringimpl(j5), ")");
                    }
                });
                commandQueue.m142deleteViewModelInstancemBajs_U(j2);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m59invoke();
                return Unit.f87273a;
            }
        });
        j0 j0VarA = k.a(1, 1, BufferOverflow.DROP_OLDEST);
        this._dirtyFlow = j0VarA;
        this.dirtyFlow = j0VarA;
        this.numberFlows = new LinkedHashMap();
        this.stringFlows = new LinkedHashMap();
        this.booleanFlows = new LinkedHashMap();
        this.enumFlows = new LinkedHashMap();
        this.colorFlows = new LinkedHashMap();
        this.triggerFlows = new LinkedHashMap();
    }

    private final <T> g<T> getPropertyFlow(final String propertyPath, Map<String, g<T>> cache, c getter, g0 updateFlow, ViewModel.PropertyDataType propertyType) {
        g<T> gVarI = cache.get(propertyPath);
        if (gVarI == null) {
            final t0 t0Var = new t0(updateFlow, new ViewModelInstance$getPropertyFlow$1$1(this, propertyPath, propertyType, getter, null));
            final g<CommandQueue.PropertyUpdate<T>> gVar = new g<CommandQueue.PropertyUpdate<T>>() { // from class: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$filter$1

                /* JADX INFO: renamed from: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ String $propertyPath$inlined;
                    final /* synthetic */ h $this_unsafeFlow;
                    final /* synthetic */ ViewModelInstance this$0;

                    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$filter$1$2$1, reason: invalid class name */
                    @kotlin.coroutines.jvm.internal.c(c = "app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$filter$1$2", f = "ViewModelInstance.kt", l = {219}, m = "emit")
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(d dVar) {
                            super(dVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(h hVar, ViewModelInstance viewModelInstance, String str) {
                        this.$this_unsafeFlow = hVar;
                        this.this$0 = viewModelInstance;
                        this.$propertyPath$inlined = str;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.h
                    public final Object emit(Object obj, @NotNull d dVar) {
                        AnonymousClass1 anonymousClass1;
                        if (dVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) dVar;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(dVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            kotlin.l.b(obj2);
                            h hVar = this.$this_unsafeFlow;
                            CommandQueue.PropertyUpdate propertyUpdate = (CommandQueue.PropertyUpdate) obj;
                            if (ViewModelInstanceHandle.m228equalsimpl0(propertyUpdate.m183getHandleVPLto4w(), this.this$0.getInstanceHandle()) && Intrinsics.e(propertyUpdate.getPropertyPath(), this.$propertyPath$inlined)) {
                                anonymousClass1.label = 1;
                                if (hVar.emit(obj, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        } else {
                            if (i3 != 1) {
                                e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.l.b(obj2);
                        }
                        return Unit.f87273a;
                    }
                }

                @Override // kotlinx.coroutines.flow.g
                public Object collect(@NotNull h hVar, @NotNull d dVar) {
                    Object objCollect = t0Var.collect(new AnonymousClass2(hVar, this, propertyPath), dVar);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
                }
            };
            gVarI = i.i(new g<T>() { // from class: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$map$1

                /* JADX INFO: renamed from: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ h $this_unsafeFlow;

                    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$map$1$2$1, reason: invalid class name */
                    @kotlin.coroutines.jvm.internal.c(c = "app.rive.ViewModelInstance$getPropertyFlow$lambda$2$$inlined$map$1$2", f = "ViewModelInstance.kt", l = {219}, m = "emit")
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(d dVar) {
                            super(dVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(h hVar) {
                        this.$this_unsafeFlow = hVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.h
                    public final Object emit(Object obj, @NotNull d dVar) {
                        AnonymousClass1 anonymousClass1;
                        if (dVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) dVar;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(dVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            kotlin.l.b(obj2);
                            h hVar = this.$this_unsafeFlow;
                            Object value = ((CommandQueue.PropertyUpdate) obj).getValue();
                            anonymousClass1.label = 1;
                            if (hVar.emit(value, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i3 != 1) {
                                e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.l.b(obj2);
                        }
                        return Unit.f87273a;
                    }
                }

                @Override // kotlinx.coroutines.flow.g
                public Object collect(@NotNull h hVar, @NotNull d dVar) {
                    Object objCollect = gVar.collect(new AnonymousClass2(hVar), dVar);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
                }
            });
            cache.put(propertyPath, gVarI);
        }
        return gVarI;
    }

    private final <T> void setProperty(String propertyPath, T value, c setter) {
        setter.invoke(ViewModelInstanceHandle.m225boximpl(this.instanceHandle), propertyPath, value);
        this._dirtyFlow.a(Unit.f87273a);
    }

    public final void appendToList(@NotNull String propertyPath, @NotNull ViewModelInstance item) {
        propertyPath.getClass();
        item.getClass();
        this.riveWorker.m126appendToListY8k3COA(this.instanceHandle, propertyPath, item.instanceHandle);
        this._dirtyFlow.a(Unit.f87273a);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$$delegate_0.close();
    }

    public final void fireTrigger(@NotNull String propertyPath) {
        propertyPath.getClass();
        this.riveWorker.m145fireTriggerPropertyippgHXQ(this.instanceHandle, propertyPath);
    }

    @NotNull
    public final g<Boolean> getBooleanFlow(@NotNull String propertyPath) {
        propertyPath.getClass();
        return getPropertyFlow(propertyPath, this.booleanFlows, new C01641(this.riveWorker), this.riveWorker.getBooleanPropertyFlow(), ViewModel.PropertyDataType.BOOLEAN);
    }

    @NotNull
    public final g<Integer> getColorFlow(@NotNull String propertyPath) {
        propertyPath.getClass();
        return getPropertyFlow(propertyPath, this.colorFlows, new C01651(this.riveWorker), this.riveWorker.getColorPropertyFlow(), ViewModel.PropertyDataType.COLOR);
    }

    @NotNull
    /* JADX INFO: renamed from: getDirtyFlow$kotlin_release, reason: from getter */
    public final g0 getDirtyFlow() {
        return this.dirtyFlow;
    }

    @NotNull
    public final g<String> getEnumFlow(@NotNull String propertyPath) {
        propertyPath.getClass();
        return getPropertyFlow(propertyPath, this.enumFlows, new C01661(this.riveWorker), this.riveWorker.getEnumPropertyFlow(), ViewModel.PropertyDataType.ENUM);
    }

    /* JADX INFO: renamed from: getInstanceHandle-VPLto4w, reason: not valid java name and from getter */
    public final long getInstanceHandle() {
        return this.instanceHandle;
    }

    public final Object getListSize(@NotNull String str, @NotNull d<? super Integer> dVar) {
        return this.riveWorker.m151getListSizeiFQtAB8(this.instanceHandle, str, dVar);
    }

    @NotNull
    public final g<Float> getNumberFlow(@NotNull String propertyPath) {
        propertyPath.getClass();
        return getPropertyFlow(propertyPath, this.numberFlows, new C01671(this.riveWorker), this.riveWorker.getNumberPropertyFlow(), ViewModel.PropertyDataType.NUMBER);
    }

    @NotNull
    public final g<String> getStringFlow(@NotNull String propertyPath) {
        propertyPath.getClass();
        return getPropertyFlow(propertyPath, this.stringFlows, new C01681(this.riveWorker), this.riveWorker.getStringPropertyFlow(), ViewModel.PropertyDataType.STRING);
    }

    @NotNull
    public final g<Unit> getTriggerFlow(@NotNull final String propertyPath) {
        propertyPath.getClass();
        Map<String, g<Unit>> map = this.triggerFlows;
        g<Unit> gVarE = map.get(propertyPath);
        if (gVarE == null) {
            final t0 t0Var = new t0(this.riveWorker.getTriggerPropertyFlow(), new ViewModelInstance$getTriggerFlow$1$1(this, propertyPath, null));
            final g<CommandQueue.PropertyUpdate<Unit>> gVar = new g<CommandQueue.PropertyUpdate<Unit>>() { // from class: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$filter$1

                /* JADX INFO: renamed from: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ String $propertyPath$inlined;
                    final /* synthetic */ h $this_unsafeFlow;
                    final /* synthetic */ ViewModelInstance this$0;

                    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$filter$1$2$1, reason: invalid class name */
                    @kotlin.coroutines.jvm.internal.c(c = "app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$filter$1$2", f = "ViewModelInstance.kt", l = {219}, m = "emit")
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(d dVar) {
                            super(dVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(h hVar, ViewModelInstance viewModelInstance, String str) {
                        this.$this_unsafeFlow = hVar;
                        this.this$0 = viewModelInstance;
                        this.$propertyPath$inlined = str;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.h
                    public final Object emit(Object obj, @NotNull d dVar) {
                        AnonymousClass1 anonymousClass1;
                        if (dVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) dVar;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(dVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            kotlin.l.b(obj2);
                            h hVar = this.$this_unsafeFlow;
                            CommandQueue.PropertyUpdate propertyUpdate = (CommandQueue.PropertyUpdate) obj;
                            if (ViewModelInstanceHandle.m228equalsimpl0(propertyUpdate.m183getHandleVPLto4w(), this.this$0.getInstanceHandle()) && Intrinsics.e(propertyUpdate.getPropertyPath(), this.$propertyPath$inlined)) {
                                anonymousClass1.label = 1;
                                if (hVar.emit(obj, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        } else {
                            if (i3 != 1) {
                                e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.l.b(obj2);
                        }
                        return Unit.f87273a;
                    }
                }

                @Override // kotlinx.coroutines.flow.g
                public Object collect(@NotNull h hVar, @NotNull d dVar) {
                    Object objCollect = t0Var.collect(new AnonymousClass2(hVar, this, propertyPath), dVar);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
                }
            };
            gVarE = i.e(new g<Unit>() { // from class: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$map$1

                /* JADX INFO: renamed from: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ h $this_unsafeFlow;

                    /* JADX INFO: renamed from: app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$map$1$2$1, reason: invalid class name */
                    @kotlin.coroutines.jvm.internal.c(c = "app.rive.ViewModelInstance$getTriggerFlow$lambda$5$$inlined$map$1$2", f = "ViewModelInstance.kt", l = {219}, m = "emit")
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(d dVar) {
                            super(dVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(h hVar) {
                        this.$this_unsafeFlow = hVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.h
                    public final Object emit(Object obj, @NotNull d dVar) {
                        AnonymousClass1 anonymousClass1;
                        if (dVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) dVar;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(dVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            kotlin.l.b(obj2);
                            h hVar = this.$this_unsafeFlow;
                            Unit unit = Unit.f87273a;
                            anonymousClass1.label = 1;
                            if (hVar.emit(unit, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i3 != 1) {
                                e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.l.b(obj2);
                        }
                        return Unit.f87273a;
                    }
                }

                @Override // kotlinx.coroutines.flow.g
                public Object collect(@NotNull h hVar, @NotNull d dVar) {
                    Object objCollect = gVar.collect(new AnonymousClass2(hVar), dVar);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
                }
            }, 32, BufferOverflow.DROP_OLDEST);
            map.put(propertyPath, gVarE);
        }
        return gVarE;
    }

    public final void insertToListAtIndex(@NotNull String propertyPath, int index, @NotNull ViewModelInstance item) {
        propertyPath.getClass();
        item.getClass();
        this.riveWorker.m158insertToListAtIndex4ua1WBo(this.instanceHandle, propertyPath, index, item.instanceHandle);
        this._dirtyFlow.a(Unit.f87273a);
    }

    public final void removeFromList(@NotNull String propertyPath, @NotNull ViewModelInstance item) {
        propertyPath.getClass();
        item.getClass();
        this.riveWorker.m167removeFromListY8k3COA(this.instanceHandle, propertyPath, item.instanceHandle);
        this._dirtyFlow.a(Unit.f87273a);
    }

    public final void removeFromListAtIndex(@NotNull String propertyPath, int index) {
        propertyPath.getClass();
        this.riveWorker.m168removeFromListAtIndexiFQtAB8(this.instanceHandle, propertyPath, index);
        this._dirtyFlow.a(Unit.f87273a);
    }

    public final void setArtboard(@NotNull final String propertyPath, @NotNull final Artboard artboard) {
        propertyPath.getClass();
        artboard.getClass();
        RiveLog.INSTANCE.getLogger().d(ViewModelInstanceKt.VM_INSTANCE_TAG, new Function0<String>() { // from class: app.rive.ViewModelInstance.setArtboard.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Artboard artboard2 = artboard;
                String str = propertyPath;
                String strM198toStringimpl = FileHandle.m198toStringimpl(this.fileHandle);
                StringBuilder sb = new StringBuilder("Assigning ");
                sb.append(artboard2);
                sb.append(" to ");
                sb.append(str);
                sb.append(" (");
                return l.v(sb, strM198toStringimpl, ")");
            }
        });
        setProperty(propertyPath, ArtboardHandle.m106boximpl(artboard.getArtboardHandle()), new AnonymousClass2(this.riveWorker));
    }

    public final void setBoolean(@NotNull String propertyPath, boolean value) {
        propertyPath.getClass();
        setProperty(propertyPath, Boolean.valueOf(value), new C01701(this.riveWorker));
    }

    public final void setColor(@NotNull String propertyPath, int value) {
        propertyPath.getClass();
        setProperty(propertyPath, Integer.valueOf(value), new C01711(this.riveWorker));
    }

    public final void setEnum(@NotNull String propertyPath, @NotNull String value) {
        propertyPath.getClass();
        value.getClass();
        setProperty(propertyPath, value, new C01721(this.riveWorker));
    }

    public final void setImage(@NotNull final String propertyPath, @NotNull final ImageAsset image) {
        propertyPath.getClass();
        image.getClass();
        RiveLog.INSTANCE.getLogger().d(ViewModelInstanceKt.VM_INSTANCE_TAG, new Function0<String>() { // from class: app.rive.ViewModelInstance.setImage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ImageAsset imageAsset = image;
                String str = propertyPath;
                String strM198toStringimpl = FileHandle.m198toStringimpl(this.fileHandle);
                StringBuilder sb = new StringBuilder("Assigning ");
                sb.append(imageAsset);
                sb.append(" to ");
                sb.append(str);
                sb.append(" (");
                return l.v(sb, strM198toStringimpl, ")");
            }
        });
        setProperty(propertyPath, image.getHandle(), new C01742(this.riveWorker));
    }

    public final void setNumber(@NotNull String propertyPath, float value) {
        propertyPath.getClass();
        setProperty(propertyPath, Float.valueOf(value), new C01751(this.riveWorker));
    }

    public final void setString(@NotNull String propertyPath, @NotNull String value) {
        propertyPath.getClass();
        value.getClass();
        setProperty(propertyPath, value, new C01761(this.riveWorker));
    }

    public final void swapListItems(@NotNull String propertyPath, int indexA, int indexB) {
        propertyPath.getClass();
        this.riveWorker.m179swapListItemsC5vwGj0(this.instanceHandle, propertyPath, indexA, indexB);
        this._dirtyFlow.a(Unit.f87273a);
    }

    public /* synthetic */ ViewModelInstance(long j2, CommandQueue commandQueue, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, commandQueue, j3);
    }
}

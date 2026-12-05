package in.swiggy.android.commonsui.view.video;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0001;BW\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b$\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R!\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u0010\u0014\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b\u0014\u00101R)\u00106\u001a\u0010\u0012\f\u0012\n 3*\u0004\u0018\u000102020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-R)\u0010:\u001a\u0010\u0012\f\u0012\n 3*\u0004\u0018\u000107070(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-¨\u0006<"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerHandler;", "", "Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "exoPlayerData", "Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;", "exoPlayerEventData", "Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;", "exoPlayerEventHandler", "", "muteVideo", "Lkotlin/Function0;", "", "fullScreenClickAction", "completedEventAction", "<init>", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerData;Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onAppeared", "()V", "onDisappeared", "onDismiss", "isVideoCompleted", "()Z", "Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "getExoPlayerData", "()Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;", "getExoPlayerEventData", "()Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;", "Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;", "getExoPlayerEventHandler", "()Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;", "Z", "getMuteVideo", "Lkotlin/jvm/functions/Function0;", "getFullScreenClickAction", "()Lkotlin/jvm/functions/Function0;", "getCompletedEventAction", "Lio/reactivex/disposables/b;", "disposable", "Lio/reactivex/disposables/b;", "Landroidx/databinding/ObservableField;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "sealedEventHandler$delegate", "Lkotlin/Lazy;", "getSealedEventHandler", "()Landroidx/databinding/ObservableField;", "sealedEventHandler", "Landroidx/databinding/ObservableBoolean;", "isVideoCompleted$delegate", "()Landroidx/databinding/ObservableBoolean;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "kotlin.jvm.PlatformType", "exoPlayerCustomVideoModel$delegate", "getExoPlayerCustomVideoModel", "exoPlayerCustomVideoModel", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "onExoPlayerCustomVideoViewState$delegate", "getOnExoPlayerCustomVideoViewState", "onExoPlayerCustomVideoViewState", "Companion", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExoPlayerHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Unit> completedEventAction;
    private io.reactivex.disposables.b disposable;

    /* JADX INFO: renamed from: exoPlayerCustomVideoModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy exoPlayerCustomVideoModel;

    @NotNull
    private final ExoPlayerData exoPlayerData;
    private final ExoPlayerEventData exoPlayerEventData;
    private final IExoPlayerEventHandler exoPlayerEventHandler;
    private final Function0<Unit> fullScreenClickAction;

    /* JADX INFO: renamed from: isVideoCompleted$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isVideoCompleted;
    private final boolean muteVideo;

    /* JADX INFO: renamed from: onExoPlayerCustomVideoViewState$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy onExoPlayerCustomVideoViewState;

    /* JADX INFO: renamed from: sealedEventHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sealedEventHandler;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007Jj\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00060\u00060\u00140\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007Jj\u0010\u0016\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00060\u00060\u00170\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerHandler$Companion;", "", "<init>", "()V", CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "Lkotlin/Lazy;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerHandler;", "exoPlayerData", "Lin/swiggy/android/commonsui/view/video/ExoPlayerData;", "exoPlayerEventData", "Lin/swiggy/android/commonsui/view/video/ExoPlayerEventData;", "exoPlayerEventHandler", "Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;", "muteVideo", "", "fullScreenClickAction", "Lkotlin/Function0;", "", "completedEventAction", "createLiveData", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "createObservable", "Landroidx/databinding/ObservableField;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Lazy create$default(Companion companion, ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                exoPlayerEventData = null;
            }
            if ((i2 & 4) != 0) {
                iExoPlayerEventHandler = null;
            }
            if ((i2 & 8) != 0) {
                z = true;
            }
            if ((i2 & 16) != 0) {
                function0 = null;
            }
            if ((i2 & 32) != 0) {
                function1 = null;
            }
            return companion.create(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ExoPlayerHandler create$lambda$0(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1) {
            return new ExoPlayerHandler(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Lazy createLiveData$default(Companion companion, ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                exoPlayerEventData = null;
            }
            if ((i2 & 4) != 0) {
                iExoPlayerEventHandler = null;
            }
            if ((i2 & 8) != 0) {
                z = true;
            }
            if ((i2 & 16) != 0) {
                function0 = null;
            }
            if ((i2 & 32) != 0) {
                function1 = null;
            }
            return companion.createLiveData(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MutableLiveData createLiveData$lambda$0(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1) {
            return new MutableLiveData(new ExoPlayerHandler(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Lazy createObservable$default(Companion companion, ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                exoPlayerEventData = null;
            }
            if ((i2 & 4) != 0) {
                iExoPlayerEventHandler = null;
            }
            if ((i2 & 8) != 0) {
                z = true;
            }
            if ((i2 & 16) != 0) {
                function0 = null;
            }
            if ((i2 & 32) != 0) {
                function1 = null;
            }
            return companion.createObservable(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ObservableField createObservable$lambda$0(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1) {
            return new ObservableField(new ExoPlayerHandler(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1, null));
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler exoPlayerEventHandler, boolean muteVideo, Function0<Unit> fullScreenClickAction, Function0<Unit> completedEventAction) {
            exoPlayerData.getClass();
            return LazyKt.lazy(new a(exoPlayerData, exoPlayerEventData, exoPlayerEventHandler, muteVideo, fullScreenClickAction, completedEventAction, 2));
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler exoPlayerEventHandler, boolean muteVideo, Function0<Unit> fullScreenClickAction, Function0<Unit> completedEventAction) {
            exoPlayerData.getClass();
            return LazyKt.lazy(new a(exoPlayerData, exoPlayerEventData, exoPlayerEventHandler, muteVideo, fullScreenClickAction, completedEventAction, 1));
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler exoPlayerEventHandler, boolean muteVideo, Function0<Unit> fullScreenClickAction, Function0<Unit> completedEventAction) {
            exoPlayerData.getClass();
            return LazyKt.lazy(new a(exoPlayerData, exoPlayerEventData, exoPlayerEventHandler, muteVideo, fullScreenClickAction, completedEventAction, 0));
        }

        private Companion() {
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
            exoPlayerData.getClass();
            return create$default(this, exoPlayerData, exoPlayerEventData, null, false, null, null, 60, null);
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
            exoPlayerData.getClass();
            return createLiveData$default(this, exoPlayerData, exoPlayerEventData, null, false, null, null, 60, null);
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
            exoPlayerData.getClass();
            return createObservable$default(this, exoPlayerData, exoPlayerEventData, null, false, null, null, 60, null);
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
            exoPlayerData.getClass();
            return create$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, false, null, null, 56, null);
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
            exoPlayerData.getClass();
            return createLiveData$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, false, null, null, 56, null);
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
            exoPlayerData.getClass();
            return createObservable$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, false, null, null, 56, null);
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
            exoPlayerData.getClass();
            return create$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, null, null, 48, null);
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
            exoPlayerData.getClass();
            return createLiveData$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, null, null, 48, null);
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
            exoPlayerData.getClass();
            return createObservable$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, null, null, 48, null);
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
            exoPlayerData.getClass();
            return create$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, null, 32, null);
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
            exoPlayerData.getClass();
            return createLiveData$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, null, 32, null);
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
            exoPlayerData.getClass();
            return createObservable$default(this, exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, null, 32, null);
        }

        @NotNull
        public final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData) {
            exoPlayerData.getClass();
            return create$default(this, exoPlayerData, null, null, false, null, null, 62, null);
        }

        @NotNull
        public final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData) {
            exoPlayerData.getClass();
            return createLiveData$default(this, exoPlayerData, null, null, false, null, null, 62, null);
        }

        @NotNull
        public final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData) {
            exoPlayerData.getClass();
            return createObservable$default(this, exoPlayerData, null, null, false, null, null, 62, null);
        }
    }

    private ExoPlayerHandler(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0, Function0<Unit> function1) {
        this.exoPlayerData = exoPlayerData;
        this.exoPlayerEventData = exoPlayerEventData;
        this.exoPlayerEventHandler = iExoPlayerEventHandler;
        this.muteVideo = z;
        this.fullScreenClickAction = function0;
        this.completedEventAction = function1;
        in.swiggy.android.commonsui.view.illustration.g gVar = new in.swiggy.android.commonsui.view.illustration.g(9);
        Lazy lazy = p.f32020a;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.sealedEventHandler = LazyKt.lazy(lazyThreadSafetyMode, (Function0) gVar);
        this.isVideoCompleted = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(10));
        this.exoPlayerCustomVideoModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h(this, 1));
        this.disposable = p.a(getSealedEventHandler(), new d(this, 2));
        this.onExoPlayerCustomVideoViewState = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ExoPlayerHandler exoPlayerHandler, ObservableField observableField) {
        String name;
        String strValueOf;
        GenericEventData genericEventData;
        GenericEventData genericEventData2;
        IExoPlayerEventHandler iExoPlayerEventHandler;
        GenericEventData genericEventData3;
        GenericEventData genericEventData4;
        GenericEventData genericEventData5;
        GenericEventData genericEventData6;
        observableField.getClass();
        SealedExoPlayerEvents sealedExoPlayerEvents = (SealedExoPlayerEvents) observableField.e();
        GenericEventData genericEventData7 = null;
        if (Intrinsics.e(sealedExoPlayerEvents, SealedExoPlayerEvents.PlayEvent.INSTANCE)) {
            IExoPlayerEventHandler iExoPlayerEventHandler2 = exoPlayerHandler.exoPlayerEventHandler;
            if (iExoPlayerEventHandler2 != null) {
                ExoPlayerEventData exoPlayerEventData = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData != null && (genericEventData6 = exoPlayerEventData.getGenericEventData()) != null) {
                    genericEventData6.setObjectName(exoPlayerHandler.exoPlayerEventData.getPlayEvent());
                    genericEventData7 = genericEventData6;
                }
                iExoPlayerEventHandler2.handleOnClickEvent(genericEventData7);
            }
        } else if (Intrinsics.e(sealedExoPlayerEvents, SealedExoPlayerEvents.CompletedEvent.INSTANCE)) {
            exoPlayerHandler.isVideoCompleted().f(true);
            IExoPlayerEventHandler iExoPlayerEventHandler3 = exoPlayerHandler.exoPlayerEventHandler;
            if (iExoPlayerEventHandler3 != null) {
                ExoPlayerEventData exoPlayerEventData2 = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData2 != null && (genericEventData5 = exoPlayerEventData2.getGenericEventData()) != null) {
                    genericEventData5.setObjectName(exoPlayerHandler.exoPlayerEventData.getCompletedEvent());
                    genericEventData7 = genericEventData5;
                }
                iExoPlayerEventHandler3.handleImpressionEvent(genericEventData7);
            }
            Function0<Unit> function0 = exoPlayerHandler.completedEventAction;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (Intrinsics.e(sealedExoPlayerEvents, SealedExoPlayerEvents.FullScreenEvent.INSTANCE)) {
            IExoPlayerEventHandler iExoPlayerEventHandler4 = exoPlayerHandler.exoPlayerEventHandler;
            if (iExoPlayerEventHandler4 != null) {
                ExoPlayerEventData exoPlayerEventData3 = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData3 != null && (genericEventData4 = exoPlayerEventData3.getGenericEventData()) != null) {
                    genericEventData4.setObjectName(exoPlayerHandler.exoPlayerEventData.getFullScreenEvent());
                    genericEventData7 = genericEventData4;
                }
                iExoPlayerEventHandler4.handleOnClickEvent(genericEventData7);
            }
            Function0<Unit> function1 = exoPlayerHandler.fullScreenClickAction;
            if (function1 != null) {
                function1.invoke();
            }
        } else if (Intrinsics.e(sealedExoPlayerEvents, SealedExoPlayerEvents.DismissEvent.INSTANCE)) {
            if (!exoPlayerHandler.m273isVideoCompleted() && (iExoPlayerEventHandler = exoPlayerHandler.exoPlayerEventHandler) != null) {
                ExoPlayerEventData exoPlayerEventData4 = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData4 == null || (genericEventData3 = exoPlayerEventData4.getGenericEventData()) == null) {
                    genericEventData3 = null;
                } else {
                    genericEventData3.setObjectName(exoPlayerHandler.exoPlayerEventData.getInCompleteEvent());
                }
                iExoPlayerEventHandler.handleImpressionEvent(genericEventData3);
            }
            io.reactivex.disposables.b bVar = exoPlayerHandler.disposable;
            if (bVar != null) {
                bVar.dispose();
            }
            exoPlayerHandler.disposable = null;
        } else if (sealedExoPlayerEvents instanceof SealedExoPlayerEvents.MuteEvent) {
            IExoPlayerEventHandler iExoPlayerEventHandler5 = exoPlayerHandler.exoPlayerEventHandler;
            if (iExoPlayerEventHandler5 != null) {
                ExoPlayerEventData exoPlayerEventData5 = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData5 != null && (genericEventData2 = exoPlayerEventData5.getGenericEventData()) != null) {
                    genericEventData2.setObjectName(exoPlayerHandler.exoPlayerEventData.getMuteEvent());
                    genericEventData7 = genericEventData2;
                }
                iExoPlayerEventHandler5.handleOnClickEvent(genericEventData7);
            }
        } else if (sealedExoPlayerEvents instanceof SealedExoPlayerEvents.TimePlayedEvent) {
            Object objE = observableField.e();
            objE.getClass();
            Long duration = ((SealedExoPlayerEvents.TimePlayedEvent) objE).getDuration();
            if (duration == null || (strValueOf = String.valueOf(duration.longValue())) == null) {
                strValueOf = "-";
            }
            IExoPlayerEventHandler iExoPlayerEventHandler6 = exoPlayerHandler.exoPlayerEventHandler;
            if (iExoPlayerEventHandler6 != null) {
                ExoPlayerEventData exoPlayerEventData6 = exoPlayerHandler.exoPlayerEventData;
                if (exoPlayerEventData6 != null && (genericEventData = exoPlayerEventData6.getGenericEventData()) != null) {
                    genericEventData.setObjectName(exoPlayerHandler.exoPlayerEventData.getSendTimeEvent());
                    genericEventData.setObjectValue(strValueOf);
                    genericEventData7 = genericEventData;
                }
                iExoPlayerEventHandler6.handleImpressionEvent(genericEventData7);
            }
        } else if (Intrinsics.e(sealedExoPlayerEvents, SealedExoPlayerEvents.PauseEvent.INSTANCE)) {
            if (exoPlayerHandler.getClass().isAnonymousClass()) {
                name = ExoPlayerHandler.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "ExoPlayerHandler";
            }
            w.e(name, "PauseEvent");
        }
        return Unit.f87273a;
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0, Function0<Unit> function1) {
        return INSTANCE.create(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0, Function0<Unit> function1) {
        return INSTANCE.createLiveData(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0, Function0<Unit> function1) {
        return INSTANCE.createObservable(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableField exoPlayerCustomVideoModel_delegate$lambda$0(ExoPlayerHandler exoPlayerHandler) {
        ExoPlayerData exoPlayerData = exoPlayerHandler.exoPlayerData;
        return new ObservableField(new ExoPlayerCustomVideoModel(exoPlayerData.getVideoId(), exoPlayerData.getThumbnailId(), exoPlayerData.getPlayWhenReady(), exoPlayerData.getShouldLoop(), exoPlayerData.getHideControls(), exoPlayerData.getDelayInitialization(), exoPlayerHandler.getSealedEventHandler(), exoPlayerHandler.muteVideo, exoPlayerHandler.fullScreenClickAction, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 7680, null));
    }

    private final ObservableBoolean isVideoCompleted() {
        return (ObservableBoolean) this.isVideoCompleted.getF87262a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableBoolean isVideoCompleted_delegate$lambda$0() {
        return new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableField onExoPlayerCustomVideoViewState_delegate$lambda$0() {
        return new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableField sealedEventHandler_delegate$lambda$0() {
        return new ObservableField();
    }

    public final Function0<Unit> getCompletedEventAction() {
        return this.completedEventAction;
    }

    @NotNull
    public final ObservableField<ExoPlayerCustomVideoModel> getExoPlayerCustomVideoModel() {
        return (ObservableField) this.exoPlayerCustomVideoModel.getF87262a();
    }

    @NotNull
    public final ExoPlayerData getExoPlayerData() {
        return this.exoPlayerData;
    }

    public final ExoPlayerEventData getExoPlayerEventData() {
        return this.exoPlayerEventData;
    }

    public final IExoPlayerEventHandler getExoPlayerEventHandler() {
        return this.exoPlayerEventHandler;
    }

    public final Function0<Unit> getFullScreenClickAction() {
        return this.fullScreenClickAction;
    }

    public final boolean getMuteVideo() {
        return this.muteVideo;
    }

    @NotNull
    public final ObservableField<LifeCycleVideoViewConstants> getOnExoPlayerCustomVideoViewState() {
        return (ObservableField) this.onExoPlayerCustomVideoViewState.getF87262a();
    }

    @NotNull
    public final ObservableField<SealedExoPlayerEvents> getSealedEventHandler() {
        return (ObservableField) this.sealedEventHandler.getF87262a();
    }

    public final void onAppeared() {
        getOnExoPlayerCustomVideoViewState().f(LifeCycleVideoViewConstants.ON_APPEARED);
    }

    public final void onDisappeared() {
        getOnExoPlayerCustomVideoViewState().f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }

    public final void onDismiss() {
        getSealedEventHandler().f(SealedExoPlayerEvents.DismissEvent.INSTANCE);
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
        return INSTANCE.create(exoPlayerData, exoPlayerEventData);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
        return INSTANCE.createLiveData(exoPlayerData, exoPlayerEventData);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData) {
        return INSTANCE.createObservable(exoPlayerData, exoPlayerEventData);
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
        return INSTANCE.create(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
        return INSTANCE.createLiveData(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler) {
        return INSTANCE.createObservable(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler);
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
        return INSTANCE.create(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
        return INSTANCE.createLiveData(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z) {
        return INSTANCE.createObservable(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z);
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
        return INSTANCE.create(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
        return INSTANCE.createLiveData(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0<Unit> function0) {
        return INSTANCE.createObservable(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0);
    }

    @NotNull
    public static final Lazy<ExoPlayerHandler> create(@NotNull ExoPlayerData exoPlayerData) {
        return INSTANCE.create(exoPlayerData);
    }

    @NotNull
    public static final Lazy<MutableLiveData<ExoPlayerHandler>> createLiveData(@NotNull ExoPlayerData exoPlayerData) {
        return INSTANCE.createLiveData(exoPlayerData);
    }

    @NotNull
    public static final Lazy<ObservableField<ExoPlayerHandler>> createObservable(@NotNull ExoPlayerData exoPlayerData) {
        return INSTANCE.createObservable(exoPlayerData);
    }

    /* JADX INFO: renamed from: isVideoCompleted, reason: collision with other method in class */
    public final boolean m273isVideoCompleted() {
        return isVideoCompleted().b;
    }

    public /* synthetic */ ExoPlayerHandler(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(exoPlayerData, exoPlayerEventData, iExoPlayerEventHandler, z, function0, function1);
    }

    public /* synthetic */ ExoPlayerHandler(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(exoPlayerData, (i2 & 2) != 0 ? null : exoPlayerEventData, (i2 & 4) != 0 ? null : iExoPlayerEventHandler, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? null : function0, (i2 & 32) != 0 ? null : function1);
    }
}

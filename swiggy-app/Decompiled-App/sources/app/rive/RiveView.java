package app.rive;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import app.rive.core.ArtboardHandle;
import app.rive.core.CommandQueue;
import app.rive.core.RiveSurface;
import app.rive.core.StateMachineHandle;
import defpackage.e;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0014J&\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Lapp/rive/RiveView;", "Landroid/widget/FrameLayout;", LogCategory.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "artboardHandle", "Lapp/rive/core/ArtboardHandle;", "riveFile", "Lapp/rive/RiveFile;", "value", "Lapp/rive/core/RiveSurface;", "riveSurface", "setRiveSurface", "(Lapp/rive/core/RiveSurface;)V", "stateMachineHandle", "Lapp/rive/core/StateMachineHandle;", "surfaceHeight", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "surfaceWidth", "textureView", "Landroid/view/TextureView;", "getTextureView", "()Landroid/view/TextureView;", "onAttachedToWindow", "", "onDetachedFromWindow", "setRiveFile", "file", "artboard", "Lapp/rive/Artboard;", "stateMachineName", "", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveView extends FrameLayout {
    public static final int $stable = 8;
    private ArtboardHandle artboardHandle;
    private RiveFile riveFile;
    private RiveSurface riveSurface;
    private StateMachineHandle stateMachineHandle;
    private int surfaceHeight;
    private SurfaceTexture surfaceTexture;
    private int surfaceWidth;

    @NotNull
    private final TextureView textureView;

    /* JADX INFO: renamed from: app.rive.RiveView$onAttachedToWindow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.RiveView$onAttachedToWindow$1", f = "RiveView.kt", l = {54}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
        final /* synthetic */ LifecycleOwner $owner;
        int label;
        final /* synthetic */ RiveView this$0;

        /* JADX INFO: renamed from: app.rive.RiveView$onAttachedToWindow$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
        @c(c = "app.rive.RiveView$onAttachedToWindow$1$1", f = "RiveView.kt", l = {57}, m = "invokeSuspend")
        public static final class C00171 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ RiveView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00171(RiveView riveView, d<? super C00171> dVar) {
                super(2, dVar);
                this.this$0 = riveView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C00171 c00171 = new C00171(this.this$0, dVar);
                c00171.L$0 = obj;
                return c00171;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
                return ((C00171) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0042  */
            /* JADX WARN: Code duplicated, block: B:13:0x0053 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:17:0x0061  */
            /* JADX WARN: Code duplicated, block: B:19:0x006d  */
            /* JADX WARN: Code duplicated, block: B:21:0x0079  */
            /* JADX WARN: Code duplicated, block: B:24:0x0086  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0051 -> B:14:0x0054). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
                /*
                    r20 = this;
                    r0 = r20
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L20
                    if (r2 != r4) goto L1a
                    java.lang.Object r2 = r0.L$1
                    kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref$LongRef) r2
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.d0 r5 = (kotlinx.coroutines.d0) r5
                    kotlin.l.b(r21)
                    r6 = r21
                    goto L54
                L1a:
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.e.f(r0)
                    return r3
                L20:
                    kotlin.l.b(r21)
                    java.lang.Object r2 = r0.L$0
                    kotlinx.coroutines.d0 r2 = (kotlinx.coroutines.d0) r2
                    kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
                    r5.<init>()
                    kotlin.time.e r6 = kotlin.time.f.b
                    r6 = 0
                    kotlin.time.DurationUnit r7 = kotlin.time.DurationUnit.NANOSECONDS
                    long r6 = com.google.android.play.core.appupdate.b.J0(r6, r7)
                    r5.f87428a = r6
                    r19 = r5
                    r5 = r2
                    r2 = r19
                L3c:
                    boolean r6 = kotlinx.coroutines.n.u(r5)
                    if (r6 == 0) goto L98
                    app.rive.RiveView$onAttachedToWindow$1$1$deltaTime$1 r6 = new app.rive.RiveView$onAttachedToWindow$1$1$deltaTime$1
                    r6.<init>()
                    r0.L$0 = r5
                    r0.L$1 = r2
                    r0.label = r4
                    java.lang.Object r6 = app.rive.core.FrameTickerKt.withFrameNanosChoreographer(r6, r0)
                    if (r6 != r1) goto L54
                    return r1
                L54:
                    kotlin.time.f r6 = (kotlin.time.f) r6
                    long r6 = r6.f87579a
                    app.rive.RiveView r8 = r0.this$0
                    app.rive.RiveFile r8 = app.rive.RiveView.access$getRiveFile$p(r8)
                    if (r8 != 0) goto L61
                    goto L98
                L61:
                    app.rive.core.CommandQueue r9 = r8.getRiveWorker()
                    app.rive.RiveView r8 = r0.this$0
                    app.rive.core.ArtboardHandle r8 = app.rive.RiveView.access$getArtboardHandle$p(r8)
                    if (r8 == 0) goto L98
                    long r10 = r8.m112unboximpl()
                    app.rive.RiveView r8 = r0.this$0
                    app.rive.core.StateMachineHandle r8 = app.rive.RiveView.access$getStateMachineHandle$p(r8)
                    if (r8 == 0) goto L98
                    long r12 = r8.m223unboximpl()
                    app.rive.RiveView r8 = r0.this$0
                    app.rive.core.RiveSurface r14 = app.rive.RiveView.access$getRiveSurface$p(r8)
                    if (r14 != 0) goto L86
                    goto L98
                L86:
                    r9.m125advanceStateMachineDDXDRQI(r12, r6)
                    app.rive.Fit$Contain r15 = new app.rive.Fit$Contain
                    r15.<init>(r3, r4, r3)
                    r17 = 16
                    r18 = 0
                    r16 = 0
                    app.rive.core.CommandQueue.m120drawOcc3x_Y$default(r9, r10, r12, r14, r15, r16, r17, r18)
                    goto L3c
                L98:
                    kotlin.Unit r0 = kotlin.Unit.f87273a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: app.rive.RiveView.AnonymousClass1.C00171.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LifecycleOwner lifecycleOwner, RiveView riveView, d<? super AnonymousClass1> dVar) {
            super(2, dVar);
            this.$owner = lifecycleOwner;
            this.this$0 = riveView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new AnonymousClass1(this.$owner, this.this$0, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle lifecycle = this.$owner.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C00171 c00171 = new C00171(this.this$0, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00171, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveView(@NotNull Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        TextureView textureView = new TextureView(context);
        textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: app.rive.RiveView$textureView$1$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(@NotNull SurfaceTexture newSurfaceTexture, int width, int height) {
                newSurfaceTexture.getClass();
                this.this$0.surfaceTexture = newSurfaceTexture;
                this.this$0.surfaceWidth = width;
                this.this$0.surfaceHeight = height;
                RiveFile riveFile = this.this$0.riveFile;
                if (riveFile != null) {
                    this.this$0.setRiveSurface(riveFile.getRiveWorker().createRiveSurface(newSurfaceTexture));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture destroyedSurfaceTexture) {
                destroyedSurfaceTexture.getClass();
                this.this$0.setRiveSurface(null);
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surfaceTexture, int width, int height) {
                surfaceTexture.getClass();
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surfaceTexture) {
                surfaceTexture.getClass();
            }
        });
        this.textureView = textureView;
        addView(textureView, new FrameLayout.LayoutParams(-1, -1));
    }

    public static /* synthetic */ void setRiveFile$default(RiveView riveView, RiveFile riveFile, Artboard artboard, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            artboard = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        riveView.setRiveFile(riveFile, artboard, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRiveSurface(RiveSurface riveSurface) {
        RiveSurface riveSurface2 = this.riveSurface;
        if (riveSurface2 != null && riveSurface2 != null) {
            riveSurface2.close();
        }
        this.riveSurface = riveSurface;
    }

    @NotNull
    public final TextureView getTextureView() {
        return this.textureView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        CommandQueue riveWorker;
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner == null) {
            e.f("RiveView must be hosted under a LifecycleOwner.");
            return;
        }
        RiveFile riveFile = this.riveFile;
        if (riveFile != null && (riveWorker = riveFile.getRiveWorker()) != null) {
            riveWorker.acquire("RiveView");
        }
        n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(lifecycleOwner, this, null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        CommandQueue riveWorker;
        super.onDetachedFromWindow();
        RiveFile riveFile = this.riveFile;
        if (riveFile == null || (riveWorker = riveFile.getRiveWorker()) == null) {
            return;
        }
        riveWorker.release("RiveView", "Detached from window");
    }

    public final void setRiveFile(@NotNull RiveFile file, Artboard artboard, String stateMachineName) {
        StateMachineHandle stateMachineHandleM217boximpl;
        file.getClass();
        this.riveFile = file;
        this.artboardHandle = ArtboardHandle.m106boximpl(artboard != null ? artboard.getArtboardHandle() : file.getRiveWorker().m129createDefaultArtboard6NrLy0M(file.getFileHandle()));
        if (stateMachineName != null) {
            CommandQueue riveWorker = file.getRiveWorker();
            ArtboardHandle artboardHandle = this.artboardHandle;
            artboardHandle.getClass();
            stateMachineHandleM217boximpl = StateMachineHandle.m217boximpl(riveWorker.m131createStateMachineByNameItmKBmM(artboardHandle.m112unboximpl(), stateMachineName));
        } else {
            CommandQueue riveWorker2 = file.getRiveWorker();
            ArtboardHandle artboardHandle2 = this.artboardHandle;
            artboardHandle2.getClass();
            stateMachineHandleM217boximpl = StateMachineHandle.m217boximpl(riveWorker2.m130createDefaultStateMachinexY8vNfM(artboardHandle2.m112unboximpl()));
        }
        this.stateMachineHandle = stateMachineHandleM217boximpl;
        if (this.surfaceTexture == null || this.riveSurface != null) {
            return;
        }
        CommandQueue riveWorker3 = file.getRiveWorker();
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        surfaceTexture.getClass();
        setRiveSurface(riveWorker3.createRiveSurface(surfaceTexture));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiveView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ RiveView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiveView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}

package in.juspay.hyperqr;

import android.content.Context;
import android.util.Size;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.camera.core.f0;
import androidx.camera.core.g1;
import androidx.camera.core.i0;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v0;
import androidx.camera.core.l;
import androidx.camera.core.q;
import androidx.camera.lifecycle.g;
import androidx.camera.lifecycle.h;
import androidx.camera.view.PreviewView$ImplementationMode;
import androidx.lifecycle.LifecycleOwner;
import com.appsflyer.internal.i;
import com.google.common.util.concurrent.j;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.JuspayLogger;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lin/juspay/hyperqr/CameraStreamScanner;", "", "Landroid/view/ViewGroup;", "container", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroid/content/Context;", LogCategory.CONTEXT, "Lkotlin/Function1;", "", "", "callback", "<init>", "(Landroid/view/ViewGroup;Landroidx/lifecycle/LifecycleOwner;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "createUI", "()V", "startCamera", "scanWithCamera", "releaseCameraResources", "", "toggleFlashlight", "()Z", "Landroid/view/ViewGroup;", "Landroidx/lifecycle/LifecycleOwner;", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", "Landroidx/camera/view/h;", "previewView", "Landroidx/camera/view/h;", "Landroid/widget/RelativeLayout;", "relativeLayout", "Landroid/widget/RelativeLayout;", "Ljava/util/concurrent/ExecutorService;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "Landroidx/camera/lifecycle/h;", "cameraProvider", "Landroidx/camera/lifecycle/h;", "Landroidx/camera/core/l;", "camera", "Landroidx/camera/core/l;", "hyper-qr_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CameraStreamScanner {

    @NotNull
    private final Function1<String, Unit> callback;
    private l camera;
    private ExecutorService cameraExecutor;
    private h cameraProvider;

    @NotNull
    private final ViewGroup container;

    @NotNull
    private final Context context;

    @NotNull
    private final LifecycleOwner owner;
    private androidx.camera.view.h previewView;
    private RelativeLayout relativeLayout;

    /* JADX WARN: Multi-variable type inference failed */
    public CameraStreamScanner(@NotNull ViewGroup viewGroup, @NotNull LifecycleOwner lifecycleOwner, @NotNull Context context, @NotNull Function1<? super String, Unit> function1) {
        viewGroup.getClass();
        lifecycleOwner.getClass();
        context.getClass();
        function1.getClass();
        this.container = viewGroup;
        this.owner = lifecycleOwner;
        this.context = context;
        this.callback = function1;
    }

    private final void createUI() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.cameraExecutor = executorServiceNewSingleThreadExecutor;
        RelativeLayout relativeLayout = new RelativeLayout(this.context);
        this.relativeLayout = relativeLayout;
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        androidx.camera.view.h hVar = new androidx.camera.view.h(this.context);
        hVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        hVar.setVisibility(0);
        this.previewView = hVar;
        hVar.setImplementationMode(PreviewView$ImplementationMode.COMPATIBLE);
        ViewGroup viewGroup = this.container;
        RelativeLayout relativeLayout2 = this.relativeLayout;
        if (relativeLayout2 != null) {
            viewGroup.addView(relativeLayout2);
        } else {
            Intrinsics.l("relativeLayout");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseCameraResources$lambda$5(CameraStreamScanner cameraStreamScanner) {
        cameraStreamScanner.getClass();
        h hVar = cameraStreamScanner.cameraProvider;
        if (hVar == null) {
            Intrinsics.l("cameraProvider");
            throw null;
        }
        hVar.g();
        ExecutorService executorService = cameraStreamScanner.cameraExecutor;
        if (executorService != null) {
            executorService.shutdown();
        } else {
            Intrinsics.l("cameraExecutor");
            throw null;
        }
    }

    private final void startCamera() {
        Context context = this.context;
        h hVar = h.f1969g;
        androidx.camera.core.impl.utils.futures.b bVarA = g.a(context);
        bVarA.addListener(new com.moengage.campaigns.core.internal.ulink.d(8, this, bVarA), androidx.compose.ui.graphics.b.d(this.context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCamera$lambda$4(final CameraStreamScanner cameraStreamScanner, j jVar) throws ExecutionException, InterruptedException {
        cameraStreamScanner.getClass();
        jVar.getClass();
        Object obj = jVar.get();
        obj.getClass();
        cameraStreamScanner.cameraProvider = (h) obj;
        g1 g1VarC = new f0(1).c();
        androidx.camera.view.h hVar = cameraStreamScanner.previewView;
        if (hVar == null) {
            Intrinsics.l("previewView");
            throw null;
        }
        g1VarC.E(hVar.getSurfaceProvider());
        f0 f0Var = new f0(0);
        Size size = new Size(2560, 1440);
        androidx.camera.core.impl.c cVar = p0.o0;
        v0 v0Var = f0Var.b;
        v0Var.r(cVar, size);
        v0Var.r(m0.b, 0);
        m0 m0Var = new m0(a1.b(v0Var));
        p0.n(m0Var);
        i0 i0Var = new i0(m0Var);
        QRCodeAnalyzer qRCodeAnalyzer = new QRCodeAnalyzer(new Function1<String, Unit>() { // from class: in.juspay.hyperqr.CameraStreamScanner$startCamera$1$imageAnalyzer$1$analyzer$1
            {
                super(1);
            }

            public final void invoke(@NotNull String str) {
                str.getClass();
                this.this$0.callback.invoke(str);
                this.this$0.releaseCameraResources();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return Unit.f87273a;
            }
        });
        ExecutorService executorService = cameraStreamScanner.cameraExecutor;
        if (executorService == null) {
            Intrinsics.l("cameraExecutor");
            throw null;
        }
        i0Var.F(executorService, qRCodeAnalyzer);
        q qVar = q.f1851c;
        qVar.getClass();
        try {
            ExecutorManager.runOnMainThread(new androidx.camera.camera2.internal.compat.c(cameraStreamScanner, qVar, g1VarC, i0Var, 12));
        } catch (Exception e2) {
            JuspayLogger.e("FirebaseQrScanner", "camera binding failed", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCamera$lambda$4$lambda$3(CameraStreamScanner cameraStreamScanner, q qVar, g1 g1Var, i0 i0Var) {
        cameraStreamScanner.getClass();
        qVar.getClass();
        g1Var.getClass();
        i0Var.getClass();
        h hVar = cameraStreamScanner.cameraProvider;
        if (hVar == null) {
            Intrinsics.l("cameraProvider");
            throw null;
        }
        hVar.g();
        h hVar2 = cameraStreamScanner.cameraProvider;
        if (hVar2 == null) {
            Intrinsics.l("cameraProvider");
            throw null;
        }
        cameraStreamScanner.camera = hVar2.c(cameraStreamScanner.owner, qVar, g1Var, i0Var);
        RelativeLayout relativeLayout = cameraStreamScanner.relativeLayout;
        if (relativeLayout == null) {
            Intrinsics.l("relativeLayout");
            throw null;
        }
        androidx.camera.view.h hVar3 = cameraStreamScanner.previewView;
        if (hVar3 != null) {
            relativeLayout.addView(hVar3, 0);
        } else {
            Intrinsics.l("previewView");
            throw null;
        }
    }

    public final void releaseCameraResources() {
        try {
            ExecutorManager.runOnMainThread(new i(this, 24));
        } catch (Exception e2) {
            JuspayLogger.e("FirebaseQrScanner", "camera resource release failed", e2);
        }
    }

    public final void scanWithCamera() {
        try {
            createUI();
            startCamera();
        } catch (Exception e2) {
            JuspayLogger.e("FirebaseQrScanner", "setting ui and starting camera failed", e2);
            releaseCameraResources();
        }
    }

    public final boolean toggleFlashlight() {
        l lVar = this.camera;
        boolean z = false;
        if (lVar == null) {
            return false;
        }
        t tVarA = lVar.a();
        tVarA.getClass();
        l lVar2 = this.camera;
        if (lVar2 == null) {
            Intrinsics.l("camera");
            throw null;
        }
        Integer num = (Integer) lVar2.b().g().getValue();
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        boolean z2 = !z;
        tVarA.d(z2);
        return z2;
    }
}

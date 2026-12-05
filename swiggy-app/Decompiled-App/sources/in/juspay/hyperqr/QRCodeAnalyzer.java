package in.juspay.hyperqr;

import android.graphics.Matrix;
import android.media.Image;
import android.util.Base64;
import android.util.Size;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.d0;
import androidx.camera.core.x0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.q;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import in.juspay.hyper.core.JuspayLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/juspay/hyperqr/QRCodeAnalyzer;", "Landroidx/camera/core/d0;", "Lkotlin/Function1;", "", "", "onQrCodeDetected", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "degrees", "degreesToFirebaseRotation", "(I)I", "Landroidx/camera/core/x0;", "imageProxy", "analyze", "(Landroidx/camera/core/x0;)V", "Landroid/util/Size;", "getDefaultTargetResolution", "()Landroid/util/Size;", "Lkotlin/jvm/functions/Function1;", "Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "options", "Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "getOptions", "()Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "scanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "hyper-qr_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class QRCodeAnalyzer implements d0 {

    @NotNull
    private final Function1<String, Unit> onQrCodeDetected;

    @NotNull
    private final BarcodeScannerOptions options;

    @NotNull
    private final BarcodeScanner scanner;

    /* JADX WARN: Multi-variable type inference failed */
    public QRCodeAnalyzer(@NotNull Function1<? super String, Unit> function1) {
        function1.getClass();
        this.onQrCodeDetected = function1;
        BarcodeScannerOptions barcodeScannerOptionsBuild = new BarcodeScannerOptions.Builder().setBarcodeFormats(256, new int[0]).build();
        barcodeScannerOptionsBuild.getClass();
        this.options = barcodeScannerOptionsBuild;
        BarcodeScanner client = BarcodeScanning.getClient(barcodeScannerOptionsBuild);
        client.getClass();
        this.scanner = client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void analyze$lambda$0(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void analyze$lambda$1(Exception exc) {
        exc.getClass();
        JuspayLogger.e("FirebaseQrScanner", "QR Code detection failed", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void analyze$lambda$2(x0 x0Var, Task task) throws Exception {
        x0Var.getClass();
        task.getClass();
        x0Var.close();
    }

    private final int degreesToFirebaseRotation(int degrees) {
        if (degrees == 0) {
            return 0;
        }
        if (degrees == 90) {
            return 90;
        }
        if (degrees == 180) {
            return 180;
        }
        if (degrees == 270) {
            return 270;
        }
        com.google.gson.internal.c.t(l.i(degrees, "Unsupported rotation degrees: "));
        return 0;
    }

    @Override // androidx.camera.core.d0
    public void analyze(@NotNull x0 imageProxy) throws Exception {
        imageProxy.getClass();
        Image image = imageProxy.getImage();
        if (image == null) {
            imageProxy.close();
            return;
        }
        InputImage inputImageFromMediaImage = InputImage.fromMediaImage(image, degreesToFirebaseRotation(imageProxy.T0().c()));
        inputImageFromMediaImage.getClass();
        q qVarG = this.scanner.process(inputImageFromMediaImage).g(new app.rive.runtime.kotlin.a(2, new Function1<List<Barcode>, Unit>() { // from class: in.juspay.hyperqr.QRCodeAnalyzer.analyze.1
            {
                super(1);
            }

            public final void invoke(List<Barcode> list) {
                for (Barcode barcode : list) {
                    int valueType = barcode.getValueType();
                    if (valueType != 7) {
                        if (valueType == 8 && barcode.getRawValue() != null) {
                            Function1 function1 = QRCodeAnalyzer.this.onQrCodeDetected;
                            String rawValue = barcode.getRawValue();
                            rawValue.getClass();
                            byte[] bytes = rawValue.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            String strEncodeToString = Base64.encodeToString(bytes, 2);
                            strEncodeToString.getClass();
                            function1.invoke(strEncodeToString);
                            return;
                        }
                    } else if (barcode.getRawValue() != null) {
                        Function1 function2 = QRCodeAnalyzer.this.onQrCodeDetected;
                        String rawValue2 = barcode.getRawValue();
                        rawValue2.getClass();
                        byte[] bytes2 = rawValue2.getBytes(Charsets.UTF_8);
                        bytes2.getClass();
                        String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
                        strEncodeToString2.getClass();
                        function2.invoke(strEncodeToString2);
                        return;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Barcode>) obj);
                return Unit.f87273a;
            }
        }));
        qVarG.e(j.f21803a, new com.squareup.wire.a(3));
        qVarG.addOnCompleteListener(new com.google.firebase.crashlytics.internal.concurrency.b(imageProxy, 5));
    }

    @Override // androidx.camera.core.d0
    @NotNull
    public Size getDefaultTargetResolution() {
        return new Size(2560, 1440);
    }

    @NotNull
    public final BarcodeScannerOptions getOptions() {
        return this.options;
    }

    public /* bridge */ /* synthetic */ int getTargetCoordinateSystem() {
        return 0;
    }

    public /* bridge */ /* synthetic */ void updateTransform(Matrix matrix) {
    }
}

package in.juspay.hyperqr;

import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import in.juspay.hyper.core.JuspayLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lin/juspay/hyperqr/InputImageScanner;", "", "successCallback", "Lkotlin/Function1;", "", "", "failureCallback", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "scanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "releaseResources", "scanImage", "inputImage", "Lcom/google/mlkit/vision/common/InputImage;", "hyper-qr_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InputImageScanner {

    @NotNull
    private final Function1<String, Unit> failureCallback;
    private BarcodeScanner scanner;

    @NotNull
    private final Function1<String, Unit> successCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public InputImageScanner(@NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function2) {
        function1.getClass();
        function2.getClass();
        this.successCallback = function1;
        this.failureCallback = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanImage$lambda$0(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanImage$lambda$1(InputImageScanner inputImageScanner, Exception exc) {
        inputImageScanner.getClass();
        exc.getClass();
        inputImageScanner.failureCallback.invoke("exception on scanning image " + exc);
        JuspayLogger.e("FirebaseQrScanner", "exception on scanning gallery image", exc);
    }

    public final void releaseResources() {
        BarcodeScanner barcodeScanner = this.scanner;
        if (barcodeScanner != null) {
            barcodeScanner.close();
        } else {
            Intrinsics.l("scanner");
            throw null;
        }
    }

    public final void scanImage(@NotNull InputImage inputImage) {
        inputImage.getClass();
        BarcodeScanner client = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(256, 4096).build());
        client.getClass();
        this.scanner = client;
        client.process(inputImage).g(new app.rive.runtime.kotlin.a(1, new Function1<List<Barcode>, Unit>() { // from class: in.juspay.hyperqr.InputImageScanner.scanImage.1
            {
                super(1);
            }

            public final void invoke(List<Barcode> list) throws UnsupportedEncodingException {
                for (Barcode barcode : list) {
                    int valueType = barcode.getValueType();
                    if (valueType != 7) {
                        if (valueType == 8 && barcode.getRawValue() != null) {
                            Function1 function1 = InputImageScanner.this.successCallback;
                            String strEncode = URLEncoder.encode(barcode.getRawValue(), "UTF-8");
                            strEncode.getClass();
                            function1.invoke(x.t(strEncode, "+", "%20", false));
                            return;
                        }
                    } else if (barcode.getRawValue() != null) {
                        Function1 function2 = InputImageScanner.this.successCallback;
                        String strEncode2 = URLEncoder.encode(barcode.getRawValue(), "UTF-8");
                        strEncode2.getClass();
                        function2.invoke(x.t(strEncode2, "+", "%20", false));
                        return;
                    }
                }
                InputImageScanner.this.failureCallback.invoke("Could not able to find any qr in image");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws UnsupportedEncodingException {
                invoke((List<Barcode>) obj);
                return Unit.f87273a;
            }
        })).d(new com.google.firebase.crashlytics.internal.concurrency.b(this, 4));
    }
}

package in.juspay.hyperqr;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.ImageView;
import androidx.camera.core.e1;
import androidx.camera.core.g0;
import androidx.camera.core.g1;
import androidx.camera.core.i0;
import androidx.camera.core.p0;
import androidx.camera.core.q;
import androidx.camera.core.u0;
import androidx.camera.lifecycle.h;
import androidx.camera.view.PreviewView$ImplementationMode;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LifecycleOwner;
import com.appsflyer.internal.i;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hyper.bridge.HyperBridge;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.CallbackInvoker;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.FragmentHooks;
import in.juspay.hyper.core.JuspayLogger;
import in.juspay.hyper.core.ResultAwaitingDuiHook;
import in.juspay.widget.qrscanner.com.google.zxing.BarcodeFormat;
import in.juspay.widget.qrscanner.com.google.zxing.BinaryBitmap;
import in.juspay.widget.qrscanner.com.google.zxing.DecodeHintType;
import in.juspay.widget.qrscanner.com.google.zxing.EncodeHintType;
import in.juspay.widget.qrscanner.com.google.zxing.MultiFormatReader;
import in.juspay.widget.qrscanner.com.google.zxing.RGBLuminanceSource;
import in.juspay.widget.qrscanner.com.google.zxing.Reader;
import in.juspay.widget.qrscanner.com.google.zxing.ResultPoint;
import in.juspay.widget.qrscanner.com.google.zxing.common.BitMatrix;
import in.juspay.widget.qrscanner.com.google.zxing.common.HybridBinarizer;
import in.juspay.widget.qrscanner.com.google.zxing.qrcode.QRCodeWriter;
import in.juspay.widget.qrscanner.com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeCallback;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeResult;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.CaptureManager;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.DecoratedBarcodeView;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 N2\u00020\u0001:\u0001NB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u000eH\u0007J@\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0007J6\u0010%\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0007J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0013H\u0002J\u0014\u0010)\u001a\u0004\u0018\u00010\u00162\b\u0010*\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013H\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013H\u0002J\"\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"2\b\u0010\u001f\u001a\u0004\u0018\u000101H\u0016J\u001a\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002J+\u00104\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\"2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0013062\u0006\u00107\u001a\u000208H\u0016¢\u0006\u0002\u00109J\u001a\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002J\u001a\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010>\u001a\u00020\u001eH\u0016J.\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\"2\b\u0010A\u001a\u0004\u0018\u00010\u00132\b\u0010B\u001a\u0004\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010C\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0007J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020FH\u0002J.\u0010G\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\"2\b\u0010H\u001a\u0004\u0018\u00010\u00132\b\u0010,\u001a\u0004\u0018\u00010\u00132\b\u0010I\u001a\u0004\u0018\u00010\u0013H\u0007J\u001c\u0010J\u001a\u00020\u001e2\b\u0010K\u001a\u0004\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0007J\b\u0010L\u001a\u00020\u001eH\u0007J\u0010\u0010M\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0013H\u0007R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lin/juspay/hyperqr/QrBridge;", "Lin/juspay/hyper/bridge/HyperBridge;", "bridgeComponents", "Lin/juspay/hyper/core/BridgeComponents;", "(Lin/juspay/hyper/core/BridgeComponents;)V", "barcodeView", "Lin/juspay/widget/qrscanner/com/journeyapps/barcodescanner/DecoratedBarcodeView;", "captureManager", "Lin/juspay/widget/qrscanner/com/journeyapps/barcodescanner/CaptureManager;", "firebaseScanner", "Lin/juspay/hyperqr/CameraStreamScanner;", "imageScanner", "Lin/juspay/hyperqr/InputImageScanner;", "isFlashOn", "", "isPermissionGranted", "()Z", "listenerMap", "", "", "", "addLogoToQrCode", "Landroid/graphics/Bitmap;", "qrBitmap", "logoBitmap", "configs", "Lorg/json/JSONObject;", "checkFirebaseScanner", "checkQRScannerLibrary", "generateCustomQRCode", "", "data", "parent", "qrSize", "", "margin", "callback", "generateQRCode", "getErrorCorrectionLevel", "Lin/juspay/widget/qrscanner/com/google/zxing/qrcode/decoder/ErrorCorrectionLevel;", "levelStr", "getLogoBitmap", "imageUrl", "makeFailureData", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "makeSuccessData", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onNullParam", "paramName", "onRequestPermissionResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)Z", "openQRScanner", "viewGrp", "readQRFromBitmap", "bMap", "reset", "saveImage", "viewId", "imageName", "imageDescription", "scanQRFromGallery", "screenShot", "view", "Landroid/view/View;", "shareImage", "subject", "intentHeading", "startQRScanner", "parentId", "stopScanning", "toggleFlash", "Companion", "hyper-qr_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class QrBridge extends HyperBridge {

    @NotNull
    public static final String GALLERY = "GALLERY";
    private static final int GALLERY_KITKAT_INTENT_CALLED = 118;

    @NotNull
    private static final String LOG_TAG = "QRBridge";

    @NotNull
    public static final String REQUEST_PERMISSION_PREFIX = "ReqPermi";
    private static final int SELECT_PHOTO = 117;

    @NotNull
    public static final String SHARE_IMAGE = "SHARE_IMAGE";
    private static final int SHARE_IMAGE_INTENT_CALLED = 119;
    private DecoratedBarcodeView barcodeView;
    private CaptureManager captureManager;
    private CameraStreamScanner firebaseScanner;
    private InputImageScanner imageScanner;
    private boolean isFlashOn;

    @NotNull
    private final Map<String, Object> listenerMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrBridge(@NotNull BridgeComponents bridgeComponents) {
        super(bridgeComponents);
        bridgeComponents.getClass();
        this.listenerMap = new HashMap();
    }

    private final Bitmap addLogoToQrCode(Bitmap qrBitmap, Bitmap logoBitmap, JSONObject configs) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(qrBitmap.getWidth(), qrBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(qrBitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
        int width = qrBitmap.getWidth();
        int iOptInt = configs.optInt("centerImagePercent", 0);
        if (iOptInt > 30) {
            iOptInt = 30;
        }
        int iOptInt2 = configs.optInt("centerImageHorizontalPercent", 0);
        int i2 = iOptInt2 <= 30 ? iOptInt2 : 30;
        if (i2 <= 0) {
            i2 = iOptInt;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(logoBitmap, (i2 * width) / 100, (width * iOptInt) / 100, false);
        bitmapCreateScaledBitmap.getClass();
        float width2 = (qrBitmap.getWidth() - bitmapCreateScaledBitmap.getWidth()) / 2.0f;
        float height = (qrBitmap.getHeight() - bitmapCreateScaledBitmap.getHeight()) / 2.0f;
        float width3 = bitmapCreateScaledBitmap.getWidth() + width2;
        float height2 = bitmapCreateScaledBitmap.getHeight() + height;
        float fOptInt = configs.optInt("imagePadding", 0);
        Paint paint = new Paint();
        paint.setColor(-1);
        canvas.drawRect(width2 - fOptInt, height - fOptInt, width3 + fOptInt, height2 + fOptInt, paint);
        canvas.drawBitmap(bitmapCreateScaledBitmap, width2, height, (Paint) null);
        return bitmapCreateBitmap;
    }

    private final boolean checkFirebaseScanner() {
        try {
            q qVar = q.b;
            g0 g0Var = i0.u;
            p0 p0Var = u0.z;
            e1 e1Var = g1.v;
            h hVar = h.f1969g;
            PreviewView$ImplementationMode previewView$ImplementationMode = androidx.camera.view.h.f1992m;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093 A[Catch: Exception -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x002f, blocks: (B:8:0x0028, B:16:0x0044, B:25:0x0093), top: B:43:0x0028 }] */
    public static final void generateCustomQRCode$lambda$11(String str, QrBridge qrBridge, String str2, int i2, String str3, int i3, String str4) {
        QrBridge qrBridge2;
        String str5;
        Exception exc;
        String strOptString;
        Bitmap bitMapFromBitMatrix;
        Bitmap logoBitmap;
        qrBridge.getClass();
        try {
            int i4 = Integer.parseInt(str);
            Activity activity = qrBridge.getBridgeComponents().getActivity();
            if (activity == null) {
                return;
            }
            View viewFindViewById = activity.findViewById(i4);
            viewFindViewById.getClass();
            ImageView imageView = (ImageView) viewFindViewById;
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString2 = jSONObject.optString("colorDark");
            if (strOptString2 == null) {
                strOptString2 = "#000000";
                int color = Color.parseColor(strOptString2);
                strOptString = jSONObject.optString("errorCorrectionLevel");
                if (strOptString != null) {
                    strOptString = "M";
                } else {
                    strOptString = "M";
                }
                ErrorCorrectionLevel errorCorrectionLevel = qrBridge.getErrorCorrectionLevel(strOptString);
                String string = jSONObject.getString("centerImageSize");
                BitMatrix bitMatrixEncode = new QRCodeWriter().encode(str3, BarcodeFormat.QR_CODE, i3, i3, kotlin.collections.p0.g(new Pair(EncodeHintType.MARGIN, Integer.valueOf(i2)), new Pair(EncodeHintType.ERROR_CORRECTION, errorCorrectionLevel)));
                bitMatrixEncode.getClass();
                bitMapFromBitMatrix = QrHelper.getBitMapFromBitMatrix(bitMatrixEncode.getWidth(), bitMatrixEncode.getHeight(), color, bitMatrixEncode);
                logoBitmap = qrBridge.getLogoBitmap(string);
                if (logoBitmap != null) {
                    bitMapFromBitMatrix.getClass();
                    bitMapFromBitMatrix = qrBridge.addLogoToQrCode(bitMapFromBitMatrix, logoBitmap, jSONObject);
                }
                qrBridge2 = qrBridge;
                str5 = str4;
                ExecutorManager.runOnMainThread(new androidx.camera.camera2.internal.compat.c(imageView, bitMapFromBitMatrix, qrBridge2, str5, 13));
                return;
            }
            try {
                if (strOptString2.length() == 0) {
                    strOptString2 = "#000000";
                }
                int color2 = Color.parseColor(strOptString2);
                strOptString = jSONObject.optString("errorCorrectionLevel");
                if (strOptString != null || strOptString.length() == 0) {
                    strOptString = "M";
                }
                ErrorCorrectionLevel errorCorrectionLevel2 = qrBridge.getErrorCorrectionLevel(strOptString);
                String string2 = jSONObject.getString("centerImageSize");
                try {
                    BitMatrix bitMatrixEncode2 = new QRCodeWriter().encode(str3, BarcodeFormat.QR_CODE, i3, i3, kotlin.collections.p0.g(new Pair(EncodeHintType.MARGIN, Integer.valueOf(i2)), new Pair(EncodeHintType.ERROR_CORRECTION, errorCorrectionLevel2)));
                    bitMatrixEncode2.getClass();
                    bitMapFromBitMatrix = QrHelper.getBitMapFromBitMatrix(bitMatrixEncode2.getWidth(), bitMatrixEncode2.getHeight(), color2, bitMatrixEncode2);
                    logoBitmap = qrBridge.getLogoBitmap(string2);
                    if (logoBitmap != null) {
                        bitMapFromBitMatrix.getClass();
                        bitMapFromBitMatrix = qrBridge.addLogoToQrCode(bitMapFromBitMatrix, logoBitmap, jSONObject);
                    }
                    qrBridge2 = qrBridge;
                    try {
                        str5 = str4;
                        try {
                            ExecutorManager.runOnMainThread(new androidx.camera.camera2.internal.compat.c(imageView, bitMapFromBitMatrix, qrBridge2, str5, 13));
                            return;
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str5 = str4;
                    }
                } catch (Exception e4) {
                    e = e4;
                    qrBridge2 = qrBridge;
                    str5 = str4;
                }
            } catch (Exception e5) {
                exc = e5;
                qrBridge2 = qrBridge;
                str5 = str4;
            }
            qrBridge2.getBridgeComponents().getTrackerInterface().trackAndLogException(LOG_TAG, "action", "system", Labels.System.JBRIDGE, "Exception while generating customQR Code", exc);
            qrBridge2.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str5, APIConstants.FAILURE);
        } catch (Exception e6) {
            e = e6;
            qrBridge2 = qrBridge;
        }
        str5 = str4;
        exc = e;
        qrBridge2.getBridgeComponents().getTrackerInterface().trackAndLogException(LOG_TAG, "action", "system", Labels.System.JBRIDGE, "Exception while generating customQR Code", exc);
        qrBridge2.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str5, APIConstants.FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateCustomQRCode$lambda$11$lambda$10(ImageView imageView, Bitmap bitmap, QrBridge qrBridge, String str) {
        imageView.getClass();
        qrBridge.getClass();
        imageView.setImageBitmap(bitmap);
        qrBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, "SUCCESS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateQRCode$lambda$9(ImageView imageView, int i2, int i3, BitMatrix bitMatrix, QrBridge qrBridge, String str) {
        imageView.getClass();
        bitMatrix.getClass();
        qrBridge.getClass();
        imageView.setImageBitmap(QrHelper.getBitMapFromBitMatrix(i2, i3, -16777216, bitMatrix));
        qrBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, "SUCCESS");
    }

    private final ErrorCorrectionLevel getErrorCorrectionLevel(String levelStr) {
        int iHashCode = levelStr.hashCode();
        if (iHashCode != 72) {
            if (iHashCode != 81) {
                if (iHashCode != 76) {
                    if (iHashCode == 77 && levelStr.equals("M")) {
                        return ErrorCorrectionLevel.M;
                    }
                } else if (levelStr.equals("L")) {
                    return ErrorCorrectionLevel.L;
                }
            } else if (levelStr.equals("Q")) {
                return ErrorCorrectionLevel.Q;
            }
        } else if (levelStr.equals("H")) {
            return ErrorCorrectionLevel.H;
        }
        return ErrorCorrectionLevel.L;
    }

    private final Bitmap getLogoBitmap(String imageUrl) {
        if (imageUrl != null) {
            try {
                if (imageUrl.length() != 0) {
                    return BitmapFactoryInstrumentation.decodeStream(URLConnectionInstrumentation.openConnection(new URL(imageUrl).openConnection()).getInputStream());
                }
            } catch (Exception e2) {
                getBridgeComponents().getTrackerInterface().trackAndLogException(LOG_TAG, "action", "system", Labels.System.JBRIDGE, "Exception while fetching custom logo", e2);
            }
        }
        return null;
    }

    private final boolean isPermissionGranted() {
        return androidx.compose.ui.graphics.b.a(getBridgeComponents().getContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String makeFailureData(String text) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", "true");
        jSONObject.put("data", text);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String makeSuccessData(String text) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        jSONObject.put("data", text);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    private final void onNullParam(String paramName, String callback) {
        JuspayLogger.d(LOG_TAG, "'" + paramName + "' is null, returning.");
        CallbackInvoker callbackInvoker = getBridgeComponents().getCallbackInvoker();
        byte[] bytes = w.D("'", paramName, "' NOT PROVIDED").getBytes(Charsets.UTF_8);
        bytes.getClass();
        callbackInvoker.invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
    }

    private final void openQRScanner(String viewGrp, String callback) {
        if (getBridgeComponents().getActivity() == null || TextUtils.isEmpty(viewGrp)) {
            JuspayLogger.e(LOG_TAG, "ERROR: Frame ID null!");
            return;
        }
        int i2 = Integer.parseInt(viewGrp);
        JuspayLogger.d(LOG_TAG, "Opening QR Scanner inside Frame with ID :" + i2);
        ExecutorManager.runOnMainThread(new androidx.activity.q(this, i2, callback, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openQRScanner$lambda$5(final QrBridge qrBridge, int i2, final String str) {
        qrBridge.getClass();
        Activity activity = qrBridge.getBridgeComponents().getActivity();
        if (activity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(i2);
        if (viewGroup == null) {
            JuspayLogger.e(LOG_TAG, "Couldn't find view for frameId: " + i2 + FilenameUtils.EXTENSION_SEPARATOR);
            qrBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, qrBridge.makeFailureData("bad_view_id"));
            return;
        }
        if (qrBridge.checkFirebaseScanner()) {
            JuspayLogger.d(LOG_TAG, "Using Firebase Scanner");
            Context context = qrBridge.getBridgeComponents().getContext();
            ComponentCallbacks2 activity2 = qrBridge.getBridgeComponents().getActivity();
            activity2.getClass();
            CameraStreamScanner cameraStreamScanner = new CameraStreamScanner(viewGroup, (LifecycleOwner) activity2, context, new Function1<String, Unit>() { // from class: in.juspay.hyperqr.QrBridge$openQRScanner$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull String str2) {
                    str2.getClass();
                    this.this$0.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, this.this$0.makeSuccessData(str2));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f87273a;
                }
            });
            qrBridge.firebaseScanner = cameraStreamScanner;
            cameraStreamScanner.scanWithCamera();
            return;
        }
        JuspayLogger.d(LOG_TAG, "Using Zxing Scanner");
        qrBridge.barcodeView = new DecoratedBarcodeView(qrBridge.getBridgeComponents().getActivity());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        DecoratedBarcodeView decoratedBarcodeView = qrBridge.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.setLayoutParams(layoutParams);
        }
        viewGroup.addView((View) qrBridge.barcodeView);
        CaptureManager captureManager = new CaptureManager(activity, qrBridge.barcodeView);
        qrBridge.captureManager = captureManager;
        captureManager.setBarcodeCallBack(new BarcodeCallback() { // from class: in.juspay.hyperqr.QrBridge$openQRScanner$1$2
            public void barcodeResult(@NotNull BarcodeResult barcodeResult) {
                barcodeResult.getClass();
                try {
                    JuspayLogger.d("QRBridge", "Scanned QR Result: " + barcodeResult);
                    CallbackInvoker callbackInvoker = this.this$0.getBridgeComponents().getCallbackInvoker();
                    String str2 = str;
                    QrBridge qrBridge2 = this.this$0;
                    String string = barcodeResult.toString();
                    string.getClass();
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    String strEncodeToString = Base64.encodeToString(bytes, 2);
                    strEncodeToString.getClass();
                    callbackInvoker.invokeCallbackInDUIWebview(str2, qrBridge2.makeSuccessData(strEncodeToString));
                } catch (Exception unused) {
                    CallbackInvoker callbackInvoker2 = this.this$0.getBridgeComponents().getCallbackInvoker();
                    String str3 = str;
                    byte[] bytes2 = "unknown_error".getBytes(Charsets.UTF_8);
                    bytes2.getClass();
                    callbackInvoker2.invokeCallbackInDUIWebview(str3, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes2, 2)}, 1)));
                }
            }

            public void possibleResultPoints(@NotNull List<? extends ResultPoint> list) {
                list.getClass();
            }
        });
        CaptureManager captureManager2 = qrBridge.captureManager;
        if (captureManager2 != null) {
            captureManager2.onResume();
        }
        CaptureManager captureManager3 = qrBridge.captureManager;
        if (captureManager3 != null) {
            captureManager3.decode();
        }
    }

    private final void readQRFromBitmap(Bitmap bMap, String callback) {
        try {
            int[] iArr = new int[bMap.getWidth() * bMap.getHeight()];
            bMap.getPixels(iArr, 0, bMap.getWidth(), 0, 0, bMap.getWidth(), bMap.getHeight());
            BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(bMap.getWidth(), bMap.getHeight(), iArr)));
            Reader multiFormatReader = new MultiFormatReader();
            DecodeHintType decodeHintType = DecodeHintType.TRY_HARDER;
            Boolean bool = Boolean.TRUE;
            String text = multiFormatReader.decode(binaryBitmap, kotlin.collections.p0.g(new Pair(decodeHintType, bool), new Pair(DecodeHintType.ALSO_INVERTED, bool))).getText();
            JuspayLogger.d(LOG_TAG, "Scanned QR Result: " + text);
            CallbackInvoker callbackInvoker = getBridgeComponents().getCallbackInvoker();
            String strEncode = URLEncoder.encode(text, "UTF-8");
            strEncode.getClass();
            callbackInvoker.invokeCallbackInDUIWebview(callback, makeSuccessData(x.t(strEncode, "+", "%20", false)));
        } catch (Exception e2) {
            CallbackInvoker callbackInvoker2 = getBridgeComponents().getCallbackInvoker();
            byte[] bytes = ("unknown_error::" + e2).getBytes(Charsets.UTF_8);
            bytes.getClass();
            callbackInvoker2.invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scanQRFromGallery$lambda$1(final QrBridge qrBridge, final String str, int i2, int i3, Intent intent) {
        qrBridge.getClass();
        try {
            if (intent == null) {
                CallbackInvoker callbackInvoker = qrBridge.getBridgeComponents().getCallbackInvoker();
                byte[] bytes = "NO IMAGE SELECTED".getBytes(Charsets.UTF_8);
                bytes.getClass();
                callbackInvoker.invokeCallbackInDUIWebview(str, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
                return false;
            }
            if (GALLERY_KITKAT_INTENT_CALLED != i2 && SELECT_PHOTO != i2) {
                return false;
            }
            if (qrBridge.checkFirebaseScanner()) {
                try {
                    Uri data = intent.getData();
                    if (data != null) {
                        InputImage inputImageFromFilePath = InputImage.fromFilePath(qrBridge.getBridgeComponents().getContext(), data);
                        inputImageFromFilePath.getClass();
                        InputImageScanner inputImageScanner = new InputImageScanner(new Function1<String, Unit>() { // from class: in.juspay.hyperqr.QrBridge$scanQRFromGallery$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull String str2) {
                                str2.getClass();
                                this.this$0.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, this.this$0.makeSuccessData(str2));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return Unit.f87273a;
                            }
                        }, new Function1<String, Unit>() { // from class: in.juspay.hyperqr.QrBridge$scanQRFromGallery$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull String str2) {
                                str2.getClass();
                                this.this$0.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, this.this$0.makeFailureData(str2));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return Unit.f87273a;
                            }
                        });
                        qrBridge.imageScanner = inputImageScanner;
                        inputImageScanner.scanImage(inputImageFromFilePath);
                    } else {
                        qrBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, qrBridge.makeFailureData("Selected image uri is null"));
                    }
                    return true;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
            InputStream inputStreamOpenInputStream = null;
            try {
                Uri data2 = intent.getData();
                if (data2 != null) {
                    inputStreamOpenInputStream = qrBridge.getBridgeComponents().getContext().getContentResolver().openInputStream(data2);
                }
            } catch (FileNotFoundException e3) {
                JuspayLogger.d(LOG_TAG, "Exception in scanning the QR code :" + e3);
            }
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new BufferedInputStream(inputStreamOpenInputStream));
            bitmapDecodeStream.getClass();
            qrBridge.readQRFromBitmap(bitmapDecodeStream, str);
            qrBridge.listenerMap.remove(GALLERY);
            return true;
            JuspayLogger.d(LOG_TAG, "Exception in scanning the QR code :" + e);
            return false;
        } catch (Exception e4) {
            JuspayLogger.d(LOG_TAG, "Exception in scanning the QR code :" + e4);
            return false;
        }
    }

    private final Bitmap screenShot(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shareImage$lambda$4(File file, QrBridge qrBridge, int i2, int i3, Intent intent) {
        file.getClass();
        qrBridge.getClass();
        if (i2 != SHARE_IMAGE_INTENT_CALLED) {
            return false;
        }
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e2) {
                JuspayLogger.d(LOG_TAG, "Failed to delete cached image: " + e2.getMessage());
            }
            return true;
        } finally {
            qrBridge.listenerMap.remove(SHARE_IMAGE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startQRScanner$lambda$6(QrBridge qrBridge, String str, String str2, Message message) {
        qrBridge.getClass();
        message.getClass();
        if (qrBridge.isPermissionGranted()) {
            qrBridge.openQRScanner(str, str2);
            return false;
        }
        CallbackInvoker callbackInvoker = qrBridge.getBridgeComponents().getCallbackInvoker();
        byte[] bytes = "permission_denied".getBytes(Charsets.UTF_8);
        bytes.getClass();
        callbackInvoker.invokeCallbackInDUIWebview(str2, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopScanning$lambda$8(QrBridge qrBridge) {
        qrBridge.getClass();
        CameraStreamScanner cameraStreamScanner = qrBridge.firebaseScanner;
        if (cameraStreamScanner != null) {
            cameraStreamScanner.releaseCameraResources();
        }
        CaptureManager captureManager = qrBridge.captureManager;
        if (captureManager != null) {
            captureManager.onPause();
            captureManager.onDestroy();
            qrBridge.captureManager = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleFlash$lambda$12(QrBridge qrBridge, String str) {
        qrBridge.getClass();
        str.getClass();
        if (qrBridge.isFlashOn) {
            qrBridge.isFlashOn = false;
            DecoratedBarcodeView decoratedBarcodeView = qrBridge.barcodeView;
            if (decoratedBarcodeView != null) {
                decoratedBarcodeView.setTorchOff();
            }
        } else {
            qrBridge.isFlashOn = true;
            DecoratedBarcodeView decoratedBarcodeView2 = qrBridge.barcodeView;
            if (decoratedBarcodeView2 != null) {
                decoratedBarcodeView2.setTorchOn();
            }
        }
        qrBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, "{\"status\":" + qrBridge.isFlashOn + '}');
    }

    @JavascriptInterface
    public final boolean checkQRScannerLibrary() {
        try {
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.BarcodeFormat");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.EncodeHintType");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.ResultPoint");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.common.BitMatrix");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.qrcode.QRCodeWriter");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeCallback");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeResult");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.CaptureManager");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.DecoratedBarcodeView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public final void generateCustomQRCode(final String data, final String parent, final int qrSize, final int margin, final String configs, final String callback) {
        if (data == null) {
            onNullParam("data", callback);
        } else if (parent == null) {
            onNullParam("parent", callback);
        } else {
            System.out.println("selvam: reach1");
            ExecutorManager.runOnBackgroundThread(new Runnable() { // from class: in.juspay.hyperqr.d
                @Override // java.lang.Runnable
                public final void run() {
                    QrBridge.generateCustomQRCode$lambda$11(parent, this, configs, margin, data, qrSize, callback);
                }
            });
        }
    }

    @JavascriptInterface
    public final void generateQRCode(String data, String parent, int qrSize, int margin, final String callback) {
        if (data == null) {
            onNullParam("data", callback);
            return;
        }
        if (parent == null) {
            onNullParam("parent", callback);
            return;
        }
        try {
            int i2 = Integer.parseInt(parent);
            Activity activity = getBridgeComponents().getActivity();
            if (activity == null) {
                return;
            }
            View viewFindViewById = activity.findViewById(i2);
            viewFindViewById.getClass();
            final ImageView imageView = (ImageView) viewFindViewById;
            final BitMatrix bitMatrixEncode = new QRCodeWriter().encode(data, BarcodeFormat.QR_CODE, qrSize, qrSize, o0.b(new Pair(EncodeHintType.MARGIN, Integer.valueOf(margin))));
            bitMatrixEncode.getClass();
            final int width = bitMatrixEncode.getWidth();
            final int height = bitMatrixEncode.getHeight();
            ExecutorManager.runOnMainThread(new Runnable() { // from class: in.juspay.hyperqr.c
                @Override // java.lang.Runnable
                public final void run() {
                    QrBridge.generateQRCode$lambda$9(imageView, width, height, bitMatrixEncode, this, callback);
                }
            });
        } catch (Exception e2) {
            getBridgeComponents().getTrackerInterface().trackAndLogException(LOG_TAG, "action", "system", Labels.System.JBRIDGE, "Exception while generating QR Code", e2);
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, APIConstants.FAILURE);
        }
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        for (Object obj : this.listenerMap.values()) {
            if ((obj instanceof ResultAwaitingDuiHook) && ((ResultAwaitingDuiHook) obj).onActivityResult(requestCode, resultCode, data)) {
                getBridgeComponents().getTrackerInterface().trackAction("system", "info", Labels.System.JBRIDGE, Labels.Android.ON_ACTIVITY_RESULT, "Result consumed by ResultAwaitingDuiHook ".concat(obj.getClass().getName()));
                return true;
            }
        }
        return false;
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    public boolean onRequestPermissionResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        permissions.getClass();
        grantResults.getClass();
        Object obj = this.listenerMap.get("ReqPermi" + requestCode);
        if (!(obj instanceof Handler.Callback)) {
            return false;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = grantResults;
        ((Handler.Callback) obj).handleMessage(messageObtain);
        return true;
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    public void reset() {
        this.listenerMap.clear();
    }

    @JavascriptInterface
    public final void saveImage(int viewId, String imageName, String imageDescription, String callback) {
        Activity activity = getBridgeComponents().getActivity();
        if (activity == null) {
            return;
        }
        try {
            View viewFindViewById = activity.findViewById(viewId);
            viewFindViewById.getClass();
            String strInsertImage = MediaStore.Images.Media.insertImage(getBridgeComponents().getContext().getContentResolver(), screenShot(viewFindViewById), imageName, imageDescription);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            jSONObject.put("data", strInsertImage);
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception e2) {
            JuspayLogger.d(LOG_TAG, "Exception in download qr :" + e2);
            CallbackInvoker callbackInvoker = getBridgeComponents().getCallbackInvoker();
            byte[] bytes = ("unknown_error::" + e2).getBytes(Charsets.UTF_8);
            bytes.getClass();
            callbackInvoker.invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
        }
    }

    @JavascriptInterface
    public final void scanQRFromGallery(String callback) {
        this.listenerMap.put(GALLERY, new a(this, callback));
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        getBridgeComponents().getFragmentHooks().startActivityForResult(intent, GALLERY_KITKAT_INTENT_CALLED, null);
    }

    @JavascriptInterface
    public final void shareImage(int viewId, String subject, String text, String intentHeading) {
        Activity activity = getBridgeComponents().getActivity();
        if (activity == null) {
            return;
        }
        try {
            View viewFindViewById = activity.findViewById(viewId);
            viewFindViewById.getClass();
            Bitmap bitmapScreenShot = screenShot(viewFindViewById);
            File file = new File(activity.getCacheDir(), (intentHeading == null ? "shared_image" : intentHeading).concat(".jpg"));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapScreenShot.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
                Uri uriForFile = FileProvider.getUriForFile(activity, "in." + activity.getPackageName() + ".hyperqr.fileprovider", file);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("image/jpeg");
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
                intent.putExtra("android.intent.extra.TEXT", text);
                intent.putExtra("android.intent.extra.SUBJECT", subject);
                intent.setClipData(ClipData.newUri(activity.getContentResolver(), intentHeading == null ? "ShareImage" : intentHeading, uriForFile));
                intent.addFlags(1);
                FragmentHooks fragmentHooks = getBridgeComponents().getFragmentHooks();
                Intent intentCreateChooser = Intent.createChooser(intent, intentHeading);
                intentCreateChooser.getClass();
                fragmentHooks.startActivityForResult(intentCreateChooser, SHARE_IMAGE_INTENT_CALLED, null);
                this.listenerMap.put(SHARE_IMAGE, new a(file, this));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            JuspayLogger.d(LOG_TAG, "Error sharing image: " + e2.getMessage());
        }
    }

    @JavascriptInterface
    public final void startQRScanner(final String parentId, final String callback) {
        if (parentId == null) {
            onNullParam("parentId", callback);
        } else if (isPermissionGranted()) {
            openQRScanner(parentId, callback);
        } else {
            getBridgeComponents().getFragmentHooks().requestPermission(new String[]{"android.permission.CAMERA"}, 101);
            this.listenerMap.put("ReqPermi101", new Handler.Callback() { // from class: in.juspay.hyperqr.b
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return QrBridge.startQRScanner$lambda$6(this.f27533a, parentId, callback, message);
                }
            });
        }
    }

    @JavascriptInterface
    public final void stopScanning() {
        InputImageScanner inputImageScanner = this.imageScanner;
        if (inputImageScanner != null) {
            inputImageScanner.releaseResources();
        }
        ExecutorManager.runOnMainThread(new i(this, 25));
    }

    @JavascriptInterface
    public final void toggleFlash(@NotNull String callback) {
        CameraStreamScanner cameraStreamScanner;
        callback.getClass();
        try {
            if (this.barcodeView != null) {
                ExecutorManager.runOnMainThread(new com.moengage.campaigns.core.internal.ulink.d(9, this, callback));
                return;
            }
            if (!checkFirebaseScanner() || (cameraStreamScanner = this.firebaseScanner) == null) {
                return;
            }
            this.isFlashOn = cameraStreamScanner.toggleFlashlight();
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"status\":" + this.isFlashOn + '}');
        } catch (Exception e2) {
            JuspayLogger.d(LOG_TAG, "Exception in toggle flash: " + e2);
        }
    }
}

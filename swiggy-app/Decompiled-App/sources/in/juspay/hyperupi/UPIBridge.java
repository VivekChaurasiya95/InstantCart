package in.juspay.hyperupi;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.AssetFileDescriptor;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.Log;
import android.webkit.JavascriptInterface;
import androidx.appcompat.widget.a1;
import androidx.biometric.BiometricManager;
import androidx.camera.camera2.internal.l;
import androidx.transition.h;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.text.cea.i;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.p000authapi.zbap;
import com.google.android.gms.tasks.q;
import com.google.android.play.core.integrity.m;
import com.google.android.play.core.integrity.v;
import com.google.android.play.core.integrity.y;
import com.google.android.play.core.integrity.z;
import com.google.android.play.integrity.internal.as;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.campaigns.core.internal.ulink.d;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.juspay.hyper.bridge.HyperBridge;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.BridgeProcessResponse;
import in.juspay.hyper.core.CallbackInvoker;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.FragmentHooks;
import in.juspay.hyper.core.JuspayLogger;
import in.juspay.hyper.core.TrackerInterface;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.u;
import kotlin.collections.x;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import org.npci.upi.security.services.CLServices;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\bT\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 ¤\u00012\u00020\u0001:\u0006¤\u0001¥\u0001¦\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J7\u0010$\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010%JI\u0010$\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010&2\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010)J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b*\u0010\u001eJ\u0017\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u0015H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0007¢\u0006\u0004\b.\u0010/J9\u00103\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b3\u00104J%\u00106\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0007¢\u0006\u0004\b8\u0010/J\u0019\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b:\u0010;J-\u0010=\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b=\u0010>J?\u0010A\u001a\u00020\t2\b\u0010?\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010@\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\bA\u0010BJi\u0010J\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010\u00062\b\u0010D\u001a\u0004\u0018\u00010\u00062\b\u0010E\u001a\u0004\u0018\u00010\u00062\b\u0010F\u001a\u0004\u0018\u00010\u00062\b\u0010G\u001a\u0004\u0018\u00010\u00062\b\u0010H\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010I\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bJ\u0010KJ7\u0010M\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bM\u0010%J\u000f\u0010N\u001a\u00020\u0006H\u0007¢\u0006\u0004\bN\u0010/J\u0019\u0010O\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bO\u0010\u001eJ7\u0010P\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bP\u0010%JA\u0010R\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bR\u0010BJA\u0010T\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bT\u0010BJ7\u0010U\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bU\u0010%J\u0017\u0010V\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\bV\u0010\u001eJ\u0019\u0010W\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bW\u0010\u001eJA\u0010X\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bX\u0010BJA\u0010Y\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bY\u0010BJ7\u0010Z\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bZ\u0010%J7\u0010[\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b[\u0010%J7\u0010]\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b]\u0010BJ\u001f\u0010_\u001a\u00020\t2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b_\u0010\u000bJ\u001f\u0010`\u001a\u00020\t2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b`\u0010\u000bJ\u0017\u0010a\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\ba\u0010\u001eJ\u001f\u0010b\u001a\u00020\t2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\bb\u0010\u000bJ\u001f\u0010c\u001a\u00020\t2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\bc\u0010\u000bJ\u000f\u0010d\u001a\u00020\u001aH\u0007¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0006H\u0007¢\u0006\u0004\bf\u0010/J#\u0010h\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bh\u0010\u000bJ\u0019\u0010i\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010;J\u001f\u0010l\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u00107J\u0017\u0010n\u001a\u00020\u00062\u0006\u0010m\u001a\u00020\u000eH\u0002¢\u0006\u0004\bn\u0010oJ;\u0010t\u001a\u00020\t2\u0006\u0010p\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020\u000e2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0010H\u0002¢\u0006\u0004\bt\u0010uJU\u0010y\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u00062\u0006\u0010x\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u000e2\b\u0010r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0010H\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\t2\u0006\u0010\b\u001a\u00020{H\u0002¢\u0006\u0004\b|\u0010}J$\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u0010\u007f\u001a\u00020~2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u001a2\u0007\u0010\u0084\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J2\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u0088\u00012\u0006\u0010^\u001a\u00020\u00062\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u001aH\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u0099\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010\u009b\u0001\u001a\u00020\u00158\u0002X\u0082D¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0013\u0010\u009d\u0001\u001a\u00020\u001a8G¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010eR\u0013\u0010\u009e\u0001\u001a\u00020\u001a8G¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010eR\u0013\u0010 \u0001\u001a\u00020\u00068G¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010/R\u0013\u0010¢\u0001\u001a\u00020\u00068G¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010/R\u0013\u0010£\u0001\u001a\u00020\u001a8G¢\u0006\u0007\u001a\u0005\b£\u0001\u0010e¨\u0006§\u0001"}, d2 = {"Lin/juspay/hyperupi/UPIBridge;", "Lin/juspay/hyper/bridge/HyperBridge;", "Lin/juspay/hyper/core/BridgeComponents;", "bridgeComponents", "<init>", "(Lin/juspay/hyper/core/BridgeComponents;)V", "", "requestHash", "callback", "", "requestIntegrityToken", "(Ljava/lang/String;Ljava/lang/String;)V", "cloudProjectNumber", "prepareIntegrityTokenProvider", "Lorg/json/JSONObject;", PaymentConstants.PAYLOAD, "Lkotlin/Function1;", "merchantCallback", "Lin/juspay/hyper/core/BridgeProcessResponse;", Labels.HyperSdk.PROCESS, "(Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;)Lin/juspay/hyper/core/BridgeProcessResponse;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "startPhoneNumberHint", "(Ljava/lang/String;)V", "reset", "()V", "simSlot", "mobileNumber", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "sendSMS", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "mobileNumbersInput", "tries", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationDetails", FirebaseAnalytics.Param.INDEX, "isSimActive", "(I)Z", "checkConnection", "()Ljava/lang/String;", "appId", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, CLConstants.SALT_FIELD_DEVICE_ID, "populateHMAC", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CLConstants.INPUT_TRUST, "generateTrustCred", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "generateRandom", "npciXmlKeys", "decodeNPCIXmlKeys", "(Ljava/lang/String;)Ljava/lang/String;", "type", "getChallenge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "hmac", "registerApp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", CLConstants.INPUT_CODE, "listKeyPayload", "credAllowed", CLConstants.INPUT_CONFIGURATION, CLConstants.INPUT_SALT, CLConstants.INPUT_PAY_INFO, CLConstants.INPUT_LANGUAGE_PREFERENCE, "getCredentials", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "accountReferenceId", "unBindDevice", "getCLVersion", "isUpiLiteSupported", "isUpiLiteBound", "xmlPayload", "registerUPILiteOnboarding", "riskParams", "registerUPILiteState", "getUPILiteBalance", "getVersionFromCL", "isDeviceSupported", "registerVaultOnboarding", "registerState", "getBalance", "isBound", "bioAuthRef", "removeBioAuthData", "keyAlias", "checkForSecureEnvironment", "deleteSecureKey", "isBiometricSupported", "storeBiometricState", "verifyBiometricState", "checkCLLibrary", "()Z", "getContactList", "sound", "playSound", "getSHA256Hash", "password", "cipherText", "aesDecrypt", "innerPayload", "extractHashFromRequest", "(Lorg/json/JSONObject;)Ljava/lang/String;", LoggingConstants.THREE_DS_EVENT, "reqPayload", "respPayload", "onEvent", "notifyMerchantSuccess", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;)V", CLConstants.FIELD_ERROR_CODE, "errorMessage", "error", "notifyMerchant", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;)Lorg/json/JSONObject;", "Lin/juspay/hyperupi/UPIBridge$PhoneNumberRetrievedCallback;", "getPhoneNumber", "(Lin/juspay/hyperupi/UPIBridge$PhoneNumberRetrievedCallback;)V", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/location/Location;", FirebaseAnalytics.Param.LOCATION, "fetchAddress", "(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;", Labels.System.PERMISSION, "isPermissionGranted", "(Ljava/lang/String;)Z", "linkToBiometricState", "Lkotlin/Pair;", "generateSecureKey", "(Ljava/lang/String;Z)Lkotlin/Pair;", "Lin/juspay/hyperupi/UPIUtils;", "upiInterface", "Lin/juspay/hyperupi/UPIUtils;", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "clInterface", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "Ljava/util/Queue;", "Lin/juspay/hyperupi/ResetCallback;", "resetCallbackQueue", "Ljava/util/Queue;", "phoneNumberCallback", "Lin/juspay/hyperupi/UPIBridge$PhoneNumberRetrievedCallback;", "errorInNativeDecode", "Z", "ANDROID_KEYSTORE", "Ljava/lang/String;", "apiLevelForBiometricKeys", "I", "isSimSupport", "isDualSIM", CLConstants.FIELD_GET_DEVICE_DETAILS, "deviceDetails", "getSIMOperators", "sIMOperators", "isAirplaneModeOn", "Companion", "HardwareSecurityLevel", "PhoneNumberRetrievedCallback", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class UPIBridge extends HyperBridge {
    private static final float BEEP_VOLUME = 0.1f;
    private static final String LOG_TAG = "UPIBridge";
    private static final int REQUEST_CODE_PHONE_NUMBER_HINT = 1001;
    private static com.google.android.play.core.integrity.b integrityTokenProvider;

    @NotNull
    private final String ANDROID_KEYSTORE;
    private final int apiLevelForBiometricKeys;

    @NotNull
    private final CLInterface clInterface;
    private boolean errorInNativeDecode;
    private PhoneNumberRetrievedCallback phoneNumberCallback;

    @NotNull
    private final Queue<ResetCallback> resetCallbackQueue;

    @NotNull
    private final UPIUtils upiInterface;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/juspay/hyperupi/UPIBridge$HardwareSecurityLevel;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "SOFTWARE", "TEE", "STRONGBOX", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum HardwareSecurityLevel {
        UNKNOWN,
        SOFTWARE,
        TEE,
        STRONGBOX
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lin/juspay/hyperupi/UPIBridge$PhoneNumberRetrievedCallback;", "", "onPhoneNumberRetrievalFailed", "", "errorMessage", "", "onPhoneNumberRetrieved", "phoneNumber", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface PhoneNumberRetrievedCallback {
        void onPhoneNumberRetrievalFailed(@NotNull String errorMessage);

        void onPhoneNumberRetrieved(@NotNull String phoneNumber);
    }

    /* JADX INFO: renamed from: in.juspay.hyperupi.UPIBridge$sendSMS$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class C02141 implements OnRegisterCallback, j {
        final /* synthetic */ Queue<ResetCallback> $tmp0;

        public C02141(Queue<ResetCallback> queue) {
            this.$tmp0 = queue;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof OnRegisterCallback) && (obj instanceof j)) {
                return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.j
        @NotNull
        public final f getFunctionDelegate() {
            return new AdaptedFunctionReference(1, this.$tmp0, Queue.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // in.juspay.hyperupi.OnRegisterCallback
        public final void onRegistered(ResetCallback resetCallback) {
            this.$tmp0.add(resetCallback);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPIBridge(@NotNull BridgeComponents bridgeComponents) {
        super(bridgeComponents);
        bridgeComponents.getClass();
        this.upiInterface = new UPIUtils(bridgeComponents);
        this.clInterface = new CLServicesFactory(bridgeComponents).createInstance();
        this.resetCallbackQueue = new LinkedList();
        this.ANDROID_KEYSTORE = "AndroidKeyStore";
        this.apiLevelForBiometricKeys = 24;
        JSONObject jSONObjectOptJSONObject = bridgeComponents.getSdkConfig().optJSONObject(PaymentConstants.WIDGET_UPI);
        boolean zOptBoolean = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("enableRegisterService", false) : false;
        this.errorInNativeDecode = false;
        if (zOptBoolean) {
            bridgeComponents.registerService("in.juspay.hyperapi", this);
        }
    }

    private final String aesDecrypt(String password, String cipherText) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(cipherText, 2);
        bArrDecode.getClass();
        byte[] bArrJ = u.j(0, bArrDecode, 16);
        byte[] bArrJ2 = u.j(16, bArrDecode, 32);
        byte[] bArrJ3 = u.j(32, bArrDecode, bArrDecode.length);
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        char[] charArray = password.toCharArray();
        charArray.getClass();
        SecretKey secretKeyGenerateSecret = secretKeyFactory.generateSecret(new PBEKeySpec(charArray, bArrJ, 10000, 256));
        secretKeyGenerateSecret.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyGenerateSecret.getEncoded(), CLConstants.AES_KEY_VAULT_KEY);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrJ2);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArrJ3);
        bArrDoFinal.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArrDoFinal, charset);
    }

    private final String extractHashFromRequest(JSONObject innerPayload) throws JSONException {
        String string;
        String strOptString = innerPayload.optString(PaymentConstants.SIGNATURE_PAYLOAD_CAMEL);
        String strOptString2 = innerPayload.optString("protected");
        if (Intrinsics.e(strOptString, "")) {
            string = innerPayload.optString("customerId");
            string.getClass();
        } else if (Intrinsics.e(strOptString2, "")) {
            string = new JSONObject(strOptString).getString(PaymentConstants.CUSTOMER_ID);
            string.getClass();
        } else {
            byte[] bArrDecode = Base64.decode(strOptString, 2);
            bArrDecode.getClass();
            string = new JSONObject(new String(bArrDecode, Charsets.UTF_8)).getString("merchantCustomerId");
            string.getClass();
        }
        if (Intrinsics.e(string, "")) {
            String fromSharedPreference = getBridgeComponents().getWorkspace().getFromSharedPreference("CUSTOMER_ID", "");
            string = (fromSharedPreference == null || fromSharedPreference.equals("")) ? "" : w.f(1, 1, fromSharedPreference);
        }
        String fromSharedPreference2 = getBridgeComponents().getWorkspace().getFromSharedPreference("BOUND_DEVICE_ID", "");
        String sHA256Hash = getSHA256Hash(l.o((fromSharedPreference2 == null || fromSharedPreference2.equals("")) ? getBridgeComponents().getSessionInfoInterface().getDeviceId() : w.f(1, 1, fromSharedPreference2), string));
        String strI = sHA256Hash != null ? b0.I(35, sHA256Hash) : null;
        return strI == null ? "" : strI;
    }

    private final String fetchAddress(Context context, Location location) {
        Address address;
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            String addressLine = (fromLocation == null || (address = fromLocation.get(0)) == null) ? null : address.getAddressLine(0);
            return addressLine == null ? "DEFAULT" : addressLine;
        } catch (Exception e2) {
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "FetchAddress Exception", e2);
            return "DEFAULT";
        }
    }

    @SuppressLint({"DefaultLocale"})
    private final Pair<Boolean, String> generateSecureKey(String keyAlias, boolean linkToBiometricState) {
        if (linkToBiometricState) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                int i3 = this.apiLevelForBiometricKeys;
                if (i2 < i3) {
                    if (!linkToBiometricState) {
                        i3 = 23;
                    }
                    String str = String.format("Android version below api level %d is not supported", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
                    getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "Error in generateSecureKey", str);
                    return new Pair<>(Boolean.TRUE, str);
                }
            } catch (Exception e2) {
                TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
                String str2 = LOG_TAG;
                str2.getClass();
                trackerInterface.trackAndLogException(str2, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "GENERATE_SECURE_KEY", "Failed to generate secure key for alias: " + keyAlias, e2);
                Boolean bool = Boolean.TRUE;
                String message = e2.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                return new Pair<>(bool, message);
            }
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", this.ANDROID_KEYSTORE);
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(keyAlias, 12);
        builder.setDigests("SHA-256", "SHA-512");
        builder.setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"));
        if (linkToBiometricState) {
            builder.setUserAuthenticationRequired(true);
            builder.setInvalidatedByBiometricEnrollment(true);
        }
        keyPairGenerator.initialize(builder.build());
        keyPairGenerator.generateKeyPair();
        getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "GENERATE_SECURE_KEY", "Secure key generated successfully for alias: " + keyAlias + " (biometric-linked: " + linkToBiometricState + ')');
        return new Pair<>(Boolean.FALSE, RegionUtil.REGION_STRING_NA);
    }

    public static /* synthetic */ Pair generateSecureKey$default(UPIBridge uPIBridge, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return uPIBridge.generateSecureKey(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.location.LocationManager] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [in.juspay.hyper.bridge.HyperBridge] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [in.juspay.hyper.bridge.HyperBridge] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void getLocationDetails$lambda$13(UPIBridge uPIBridge, String str) throws JSONException {
        ?? r9;
        uPIBridge.getClass();
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lat", "00.000000");
            jSONObject.put("long", "00.000000");
            jSONObject.put("addr", "DEFAULT");
            jSONObject.put("error", true);
            if (androidx.compose.ui.graphics.b.a(uPIBridge.getBridgeComponents().getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || androidx.compose.ui.graphics.b.a(uPIBridge.getBridgeComponents().getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                ?? r8 = (LocationManager) uPIBridge.getBridgeComponents().getContext().getSystemService(FirebaseAnalytics.Param.LOCATION);
                r9 = Build.VERSION.SDK_INT >= 31 ? new String[]{"fused", "gps", "network", "passive"} : new String[]{"gps", "network", "passive"};
                Location lastKnownLocation = null;
                for (?? r14 : r9) {
                    if (r8 != 0 && r8.isProviderEnabled(r14) && (lastKnownLocation = r8.getLastKnownLocation(r14)) != null) {
                        break;
                    }
                }
                try {
                    if (lastKnownLocation != null) {
                        UPIBridge uPIBridge2 = uPIBridge;
                        String strFetchAddress = uPIBridge2.fetchAddress(uPIBridge.getBridgeComponents().getContext(), lastKnownLocation);
                        jSONObject.put("lat", String.format(Locale.getDefault(), "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(lastKnownLocation.getLatitude())}, 1)));
                        jSONObject.put("long", String.format(Locale.getDefault(), "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(lastKnownLocation.getLongitude())}, 1)));
                        jSONObject.put("addr", strFetchAddress);
                        jSONObject.put("error", false);
                        r9 = uPIBridge2;
                    } else {
                        r9 = uPIBridge;
                        jSONObject.put("errorMsg", "Could not fetch location from any provider");
                    }
                } catch (Exception e2) {
                    e = e2;
                    r9 = r9;
                    Exception exc = e;
                    TrackerInterface trackerInterface = r9.getBridgeComponents().getTrackerInterface();
                    String str2 = LOG_TAG;
                    str2.getClass();
                    trackerInterface.trackAndLogException(str2, "action", "system", Labels.System.UPI_UTILS, "Get Geocode Exception", exc);
                    jSONObject.put("errorMsg", exc.getMessage());
                }
            } else {
                jSONObject.put("errorMsg", "No location permission given");
                r9 = uPIBridge;
            }
        } catch (Exception e3) {
            e = e3;
            r9 = uPIBridge;
        }
        r9.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, JSONObjectInstrumentation.toString(jSONObject));
    }

    private final void getPhoneNumber(final PhoneNumberRetrievedCallback callback) {
        this.phoneNumberCallback = callback;
        GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest = new GetPhoneNumberHintIntentRequest(0);
        Context context = getBridgeComponents().getContext();
        c0.i(context);
        new zbap(context, new com.google.android.gms.auth.api.identity.j()).getPhoneNumberHintIntent(getPhoneNumberHintIntentRequest).g(new app.rive.runtime.kotlin.a(6, new Function1<PendingIntent, Unit>() { // from class: in.juspay.hyperupi.UPIBridge.getPhoneNumber.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(PendingIntent pendingIntent) {
                try {
                    FragmentHooks fragmentHooks = UPIBridge.this.getBridgeComponents().getFragmentHooks();
                    IntentSender intentSender = pendingIntent.getIntentSender();
                    intentSender.getClass();
                    fragmentHooks.startIntentSenderForResult(intentSender, UPIBridge.REQUEST_CODE_PHONE_NUMBER_HINT, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e2) {
                    TrackerInterface trackerInterface = UPIBridge.this.getBridgeComponents().getTrackerInterface();
                    String str = UPIBridge.LOG_TAG;
                    str.getClass();
                    trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UTIL, "Google intent Exception : ", e2);
                    callback.onPhoneNumberRetrievalFailed("GOOGLE_INTENT_FAILURE");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PendingIntent) obj);
                return Unit.f87273a;
            }
        })).d(new com.phonepe.intent.sdk.api.c(2, this, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPhoneNumber$lambda$8(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPhoneNumber$lambda$9(UPIBridge uPIBridge, PhoneNumberRetrievedCallback phoneNumberRetrievedCallback, Exception exc) {
        uPIBridge.getClass();
        phoneNumberRetrievedCallback.getClass();
        exc.getClass();
        TrackerInterface trackerInterface = uPIBridge.getBridgeComponents().getTrackerInterface();
        String str = LOG_TAG;
        str.getClass();
        trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UTIL, "Phone Number Hint request failed : ", exc);
        phoneNumberRetrievedCallback.onPhoneNumberRetrievalFailed("GOOGLE_INTENT_FAILURE");
    }

    private final String getSHA256Hash(String data) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.getClass();
            byte[] bytes = data.getBytes(Charsets.UTF_8);
            bytes.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            bArrDigest.getClass();
            return getSHA256Hash$bytesToHexString(bArrDigest);
        } catch (Exception unused) {
            return null;
        }
    }

    private static final String getSHA256Hash$bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private final boolean isPermissionGranted(String permission) {
        return androidx.compose.ui.graphics.b.a(getBridgeComponents().getContext(), permission) == 0;
    }

    private final JSONObject notifyMerchant(String errorCode, String errorMessage, boolean error, String event, JSONObject reqPayload, JSONObject respPayload, Function1<? super JSONObject, Unit> onEvent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("requestId", reqPayload.optString("requestId", ""));
            jSONObject.put(PaymentConstants.SERVICE, reqPayload.optString(PaymentConstants.SERVICE, PaymentConstants.SERVICE));
            jSONObject.put("error", error);
            jSONObject.put(CLConstants.FIELD_ERROR_CODE, errorCode);
            jSONObject.put("errorMessage", errorMessage);
            jSONObject.put(LoggingConstants.THREE_DS_EVENT, event);
            if (respPayload == null) {
                respPayload = new JSONObject();
            }
            jSONObject.put(PaymentConstants.PAYLOAD, respPayload);
            onEvent.invoke(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private final void notifyMerchantSuccess(String event, JSONObject reqPayload, JSONObject respPayload, Function1<? super JSONObject, Unit> onEvent) {
        notifyMerchant("", "", false, event, reqPayload, respPayload, onEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playSound$lambda$15(MediaPlayer mediaPlayer) {
        mediaPlayer.getClass();
        mediaPlayer.stop();
        mediaPlayer.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playSound$lambda$16(UPIBridge uPIBridge, MediaPlayer mediaPlayer, int i2, int i3) {
        uPIBridge.getClass();
        mediaPlayer.getClass();
        LogInstrumentation.w(LOG_TAG, "Failed to play sound " + i2 + ", " + i3);
        uPIBridge.getBridgeComponents().getTrackerInterface().trackAction("system", "error", Labels.System.PLAY_AUDIO, "Failed to play sound", i2 + ", " + i3);
        mediaPlayer.stop();
        mediaPlayer.release();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareIntegrityTokenProvider$lambda$2(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareIntegrityTokenProvider$lambda$3(UPIBridge uPIBridge, String str, Exception exc) {
        uPIBridge.getClass();
        str.getClass();
        exc.getClass();
        TrackerInterface trackerInterface = uPIBridge.getBridgeComponents().getTrackerInterface();
        String str2 = LOG_TAG;
        str2.getClass();
        trackerInterface.trackAndLogException(str2, "action", "system", "IntegrityCheck", "Failed to prepare Integrity Token: " + exc.getMessage(), exc);
        uPIBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, "{\"error\":\"true\",\"data\":\"INTEGRITY_TOKEN_PROVIDER_FAILED\"}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$5(UPIBridge uPIBridge, String str, String str2, JSONObject jSONObject, Function1 function1) {
        uPIBridge.getClass();
        str.getClass();
        jSONObject.getClass();
        function1.getClass();
        try {
            ExecutorManager.runOnMainThread(new androidx.camera.camera2.internal.compat.c(uPIBridge, jSONObject, new JSONObject(uPIBridge.aesDecrypt(str, str2)), function1, 15));
        } catch (Exception e2) {
            uPIBridge.getBridgeComponents().getTrackerInterface().trackAction("system", "error", Labels.System.UPI_UTILS, "Error Decoding GST CACHE", e2.toString());
            uPIBridge.errorInNativeDecode = true;
            uPIBridge.notifyMerchant("JP_001", "SDK internal error", true, "process_result", jSONObject, k.p("action", "upiGetSessionToken"), function1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$5$lambda$4(UPIBridge uPIBridge, JSONObject jSONObject, JSONObject jSONObject2, Function1 function1) {
        uPIBridge.getClass();
        jSONObject.getClass();
        jSONObject2.getClass();
        function1.getClass();
        uPIBridge.notifyMerchantSuccess("process_result", jSONObject, jSONObject2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestIntegrityToken$lambda$0(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestIntegrityToken$lambda$1(UPIBridge uPIBridge, String str, Exception exc) {
        uPIBridge.getClass();
        str.getClass();
        exc.getClass();
        TrackerInterface trackerInterface = uPIBridge.getBridgeComponents().getTrackerInterface();
        String str2 = LOG_TAG;
        str2.getClass();
        trackerInterface.trackAndLogException(str2, "action", "system", "IntegrityCheck", "Integrity Token request failed: " + exc.getMessage(), exc);
        uPIBridge.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(str, "{\"error\":\"true\",\"data\":\"INTEGRITY_TOKEN_GENERATION_FAILED\"}");
    }

    @JavascriptInterface
    public final boolean checkCLLibrary() {
        try {
            int i2 = CLRemoteResultReceiver.f90809a;
            int i3 = CLServices.f90810a;
            return true;
        } catch (Exception e2) {
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.CL_ELIGIBILITY, "Inapp Eligibility Exception", e2);
            getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.CL_ELIGIBILITY, "Inapp Eligibility", "False : CL Dependencies are missing.");
            return false;
        }
    }

    @JavascriptInterface
    @NotNull
    public final String checkConnection() {
        Context context = getBridgeComponents().getContext();
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        Object systemService2 = context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
        if (connectivityManager == null) {
            return UPIConstants.NETWORK_UNAVAILABLE;
        }
        if (!isPermissionGranted("android.permission.ACCESS_NETWORK_STATE")) {
            return UPIConstants.NETWORK_PERMISSION_DENIED;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return UPIConstants.NETWORK_UNAVAILABLE;
        }
        if (activeNetworkInfo.getType() != 1) {
            return activeNetworkInfo.getType() == 0 ? UPIConstants.MOBILE_DATA : UPIConstants.NETWORK_UNAVAILABLE;
        }
        boolean zIsDataEnabled = false;
        boolean z = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0;
        if (Build.VERSION.SDK_INT >= 29) {
            if (telephonyManager != null) {
                zIsDataEnabled = telephonyManager.isDataEnabled();
            }
        } else if (telephonyManager != null && telephonyManager.getSimState() == 5) {
            zIsDataEnabled = Settings.Global.getInt(context.getContentResolver(), "mobile_data", 1) == 1;
        }
        return (zIsDataEnabled && z) ? UPIConstants.MOBILE_DATA_AND_WIFI : UPIConstants.WIFI;
    }

    @JavascriptInterface
    @SuppressLint({"DefaultLocale"})
    public final void checkForSecureEnvironment(@NotNull String keyAlias, @NotNull String callback) throws JSONException {
        Exception exc;
        String str;
        boolean z;
        keyAlias.getClass();
        callback.getClass();
        HardwareSecurityLevel hardwareSecurityLevel = HardwareSecurityLevel.UNKNOWN;
        boolean z2 = false;
        try {
            KeyStore keyStore = KeyStore.getInstance(this.ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(keyAlias)) {
                str = RegionUtil.REGION_STRING_NA;
                z = false;
            } else {
                Pair pairGenerateSecureKey$default = generateSecureKey$default(this, keyAlias, false, 2, null);
                boolean zBooleanValue = ((Boolean) pairGenerateSecureKey$default.f87263a).booleanValue();
                String str2 = (String) pairGenerateSecureKey$default.b;
                boolean z3 = !zBooleanValue;
                if (!zBooleanValue) {
                    str2 = RegionUtil.REGION_STRING_NA;
                }
                String str3 = str2;
                z = z3;
                z2 = zBooleanValue;
                str = str3;
            }
            try {
                if (keyStore.containsAlias(keyAlias)) {
                    try {
                        KeyStore.Entry entry = keyStore.getEntry(keyAlias, null);
                        if (entry instanceof KeyStore.PrivateKeyEntry) {
                            PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
                            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), this.ANDROID_KEYSTORE).getKeySpec(privateKey, KeyInfo.class);
                            boolean zIsInsideSecureHardware = keyInfo.isInsideSecureHardware();
                            if (Build.VERSION.SDK_INT >= 31) {
                                int securityLevel = keyInfo.getSecurityLevel();
                                if (securityLevel == 0) {
                                    hardwareSecurityLevel = HardwareSecurityLevel.SOFTWARE;
                                } else if (securityLevel == 1) {
                                    hardwareSecurityLevel = HardwareSecurityLevel.TEE;
                                } else if (securityLevel == 2) {
                                    hardwareSecurityLevel = HardwareSecurityLevel.STRONGBOX;
                                }
                            } else {
                                hardwareSecurityLevel = zIsInsideSecureHardware ? HardwareSecurityLevel.TEE : HardwareSecurityLevel.SOFTWARE;
                            }
                            getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "CHECK_SECURE_ENVIRONMENT", "TEE verification complete for alias: " + keyAlias + " - securityLevel: " + hardwareSecurityLevel);
                        } else {
                            str = "Key entry is not a PrivateKeyEntry";
                        }
                    } catch (Exception e2) {
                        TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
                        String str4 = LOG_TAG;
                        str4.getClass();
                        trackerInterface.trackAndLogException(str4, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "CHECK_SECURE_ENVIRONMENT", "Failed to verify TEE key security properties for alias: " + keyAlias, e2);
                        str = "Failed to verify key: " + e2.getMessage();
                    }
                } else if (!z2) {
                    str = "Key not found for alias: " + keyAlias;
                }
            } catch (Exception e3) {
                exc = e3;
                z2 = z;
                TrackerInterface trackerInterface2 = getBridgeComponents().getTrackerInterface();
                String str5 = LOG_TAG;
                str5.getClass();
                trackerInterface2.trackAndLogException(str5, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "CHECK_SECURE_ENVIRONMENT", "Exception in checkForSecureEnvironment for alias: " + keyAlias, exc);
                str = "Exception: " + exc.getMessage();
                z = z2;
            }
        } catch (Exception e4) {
            exc = e4;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNewKeyGenerated", z);
        jSONObject.put("securityLevel", hardwareSecurityLevel);
        jSONObject.put("securityLevelCode", hardwareSecurityLevel.ordinal());
        jSONObject.put("error", !Intrinsics.e(str, RegionUtil.REGION_STRING_NA));
        byte[] bytes = a1.o(jSONObject, jSONObject, "errorMessage", str).getBytes(Charsets.UTF_8);
        bytes.getClass();
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes, 2));
    }

    @JavascriptInterface
    @NotNull
    public final String decodeNPCIXmlKeys(String npciXmlKeys) {
        return this.clInterface.decodeNPCIXmlKeys(npciXmlKeys);
    }

    @JavascriptInterface
    @SuppressLint({"DefaultLocale"})
    public final void deleteSecureKey(@NotNull String keyAlias, @NotNull String callback) throws JSONException {
        boolean z;
        keyAlias.getClass();
        callback.getClass();
        try {
            KeyStore keyStore = KeyStore.getInstance(this.ANDROID_KEYSTORE);
            keyStore.load(null);
            z = false;
            if (keyStore.containsAlias(keyAlias)) {
                keyStore.deleteEntry(keyAlias);
                getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "DELETE_SECURE_KEY", "Successfully deleted key: " + keyAlias);
                keyAlias = RegionUtil.REGION_STRING_NA;
            } else {
                getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "DELETE_SECURE_KEY", "Key alias not found: " + keyAlias);
                keyAlias = "KEY_NOT_FOUND";
            }
        } catch (Exception e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "DELETE_SECURE_KEY", "Exception in deleteSecureKey for alias: " + keyAlias, e2);
            z = true;
            keyAlias = strValueOf;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", z);
        jSONObject.put("errorMessage", keyAlias);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes, 2));
    }

    @JavascriptInterface
    @NotNull
    public final String generateRandom() {
        return this.clInterface.generateRandom();
    }

    @JavascriptInterface
    public final String generateTrustCred(String trust, String token) {
        return this.clInterface.generateTrustCred(trust, token);
    }

    @JavascriptInterface
    public final void getBalance(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        this.clInterface.getBalance(mobileNumber, deviceId, accountReferenceId, callback);
    }

    @JavascriptInterface
    @NotNull
    public final String getCLVersion() {
        return this.clInterface.getCLVersion();
    }

    @JavascriptInterface
    public final void getChallenge(String type, String deviceId, String callback) {
        this.clInterface.getChallenge(type, deviceId, callback);
    }

    @JavascriptInterface
    @NotNull
    public final String getContactList() {
        return isPermissionGranted("android.permission.READ_CONTACTS") ? this.upiInterface.getContactList() : "{\"error\":\"true\",\"payload\":\"PERMISSION_DENIED\"}";
    }

    @JavascriptInterface
    public final void getCredentials(String keyCode, String listKeyPayload, String credAllowed, String configuration, String salt, String payInfo, String trust, String languagePref, String callback) {
        this.clInterface.getCredentials(keyCode, listKeyPayload, credAllowed, configuration, salt, payInfo, trust, languagePref, callback);
    }

    @JavascriptInterface
    @NotNull
    public final String getDeviceDetails() {
        byte[] bytes = this.upiInterface.getDeviceDetails().getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @JavascriptInterface
    @SuppressLint({"MissingPermission"})
    public final void getLocationDetails(@NotNull String callback) {
        callback.getClass();
        ExecutorManager.runOnBackgroundThread(new d(21, this, callback));
    }

    @JavascriptInterface
    @NotNull
    public final String getSIMOperators() {
        byte[] bytes;
        String simOperators = this.upiInterface.getSimOperators();
        if (simOperators != null) {
            bytes = simOperators.getBytes(Charsets.UTF_8);
            bytes.getClass();
        } else {
            bytes = null;
        }
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @JavascriptInterface
    public final void getUPILiteBalance(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        this.clInterface.getUPILiteBalance(mobileNumber, deviceId, accountReferenceId, callback);
    }

    @JavascriptInterface
    public final void getVersionFromCL(@NotNull String callback) {
        callback.getClass();
        this.clInterface.getVersionFromCL(callback);
    }

    @JavascriptInterface
    public final boolean isAirplaneModeOn() {
        return this.upiInterface.isAirplaneModeOn();
    }

    @JavascriptInterface
    @SuppressLint({"DefaultLocale"})
    public final void isBiometricSupported(@NotNull String callback) throws JSONException {
        String str;
        callback.getClass();
        String str2 = "UNKNOWN";
        boolean z = true;
        try {
            int i2 = Build.VERSION.SDK_INT;
            int i3 = this.apiLevelForBiometricKeys;
            if (i2 < i3) {
                str = String.format("Android version below api level %d is not supported", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
                getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "Error in isBiometricSupported", str);
            } else {
                Class.forName("androidx.biometric.BiometricManager");
                BiometricManager biometricManagerFrom = BiometricManager.from(getBridgeComponents().getContext());
                biometricManagerFrom.getClass();
                int iCanAuthenticate = biometricManagerFrom.canAuthenticate(15);
                if (iCanAuthenticate == 0) {
                    str2 = "ENROLLED";
                } else if (iCanAuthenticate == 11) {
                    str2 = "NOT_ENROLLED";
                } else if (iCanAuthenticate == 12) {
                    str2 = "NOT_SUPPORTED";
                }
                getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "BIOMETRIC_SUPPORTED", "{\"status\": \"" + str2 + "\",\"biometricManagerStatus\": \"" + iCanAuthenticate + "\"}");
                z = false;
                str = RegionUtil.REGION_STRING_NA;
            }
        } catch (ClassNotFoundException e2) {
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str3 = LOG_TAG;
            str3.getClass();
            trackerInterface.trackAndLogException(str3, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "BIOMETRIC_SUPPORTED", "Exception in isBiometricSupported", e2);
            str = "Biometric Manager dependency is missing";
        } catch (Exception e3) {
            TrackerInterface trackerInterface2 = getBridgeComponents().getTrackerInterface();
            String str4 = LOG_TAG;
            str4.getClass();
            trackerInterface2.trackAndLogException(str4, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "BIOMETRIC_SUPPORTED", "Exception in isBiometricSupported", e3);
            str = "Exception while checking for class-3 biometric support";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", str2);
        jSONObject.put("error", z);
        byte[] bytes = a1.o(jSONObject, jSONObject, "errorMessage", str).getBytes(Charsets.UTF_8);
        bytes.getClass();
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes, 2));
    }

    @JavascriptInterface
    public final void isBound(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        this.clInterface.isBound(mobileNumber, deviceId, accountReferenceId, callback);
    }

    @JavascriptInterface
    public final void isDeviceSupported(String callback) {
        this.clInterface.isDeviceSupported(callback);
    }

    @JavascriptInterface
    public final boolean isDualSIM() {
        return SimUtils.INSTANCE.isDualSim(getBridgeComponents().getContext());
    }

    @JavascriptInterface
    public final boolean isSimActive(int index) {
        return this.upiInterface.isSimActive(index);
    }

    @JavascriptInterface
    public final boolean isSimSupport() {
        return SimUtils.INSTANCE.isSimSupport(getBridgeComponents().getContext());
    }

    @JavascriptInterface
    public final void isUpiLiteBound(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        this.clInterface.isUpiLiteBound(mobileNumber, deviceId, accountReferenceId, callback);
    }

    @JavascriptInterface
    public final void isUpiLiteSupported(String callback) {
        this.clInterface.isUpiLiteSupported(callback);
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        PhoneNumberRetrievedCallback phoneNumberRetrievedCallback;
        PhoneNumberRetrievedCallback phoneNumberRetrievedCallback2;
        if (requestCode != REQUEST_CODE_PHONE_NUMBER_HINT) {
            return false;
        }
        if (resultCode != -1 || data == null) {
            getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.CL_ELIGIBILITY, "ResultCode", "Result code didn't match or data is null");
            PhoneNumberRetrievedCallback phoneNumberRetrievedCallback3 = this.phoneNumberCallback;
            if (phoneNumberRetrievedCallback3 != null) {
                phoneNumberRetrievedCallback3.onPhoneNumberRetrievalFailed("BACKPRESSED");
            }
        } else {
            try {
                Context context = getBridgeComponents().getContext();
                c0.i(context);
                String phoneNumberFromIntent = new zbap(context, new com.google.android.gms.auth.api.identity.j()).getPhoneNumberFromIntent(data);
                phoneNumberFromIntent.getClass();
                String strReplace = new Regex("\\D+").replace(phoneNumberFromIntent, "");
                Unit unit = null;
                if ((strReplace.length() == 10 ? strReplace : null) == null) {
                    String strJ = b0.J(10, strReplace);
                    if (strJ.length() != 10) {
                        strJ = null;
                    }
                    if (strJ != null && (phoneNumberRetrievedCallback2 = this.phoneNumberCallback) != null) {
                        phoneNumberRetrievedCallback2.onPhoneNumberRetrieved(strJ);
                        unit = Unit.f87273a;
                    }
                    if (unit == null && (phoneNumberRetrievedCallback = this.phoneNumberCallback) != null) {
                        phoneNumberRetrievedCallback.onPhoneNumberRetrievalFailed("INVALID_PHONE_NUMBER");
                        return true;
                    }
                }
            } catch (Exception e2) {
                TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
                String str = LOG_TAG;
                str.getClass();
                trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UTIL, "onActivityResult exception : ", e2);
                PhoneNumberRetrievedCallback phoneNumberRetrievedCallback4 = this.phoneNumberCallback;
                if (phoneNumberRetrievedCallback4 != null) {
                    phoneNumberRetrievedCallback4.onPhoneNumberRetrievalFailed("ACTIVITY_FAILURE");
                }
            }
        }
        return true;
    }

    @JavascriptInterface
    public final void playSound(String sound, String callback) {
        if (sound == null) {
            String str = LOG_TAG;
            str.getClass();
            JuspayLogger.d(str, "sound is null, returning.");
            CallbackInvoker callbackInvoker = getBridgeComponents().getCallbackInvoker();
            byte[] bytes = "sound NOT PROVIDED".getBytes(Charsets.UTF_8);
            bytes.getClass();
            callbackInvoker.invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(new b());
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: in.juspay.hyperupi.c
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                return UPIBridge.playSound$lambda$16(this.f27736a, mediaPlayer2, i2, i3);
            }
        });
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = getBridgeComponents().getContext().getResources().getAssets().openFd(sound);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
                mediaPlayer.setVolume(BEEP_VOLUME, BEEP_VOLUME);
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(assetFileDescriptorOpenFd, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            String str2 = LOG_TAG;
            Log.w(str2, e2);
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            str2.getClass();
            trackerInterface.trackAndLogException(str2, "action", "system", Labels.System.PLAY_AUDIO, "PlaySound Exception", e2);
            mediaPlayer.release();
        }
    }

    @JavascriptInterface
    public final String populateHMAC(String appId, String mobile, String token, String deviceId) {
        return this.clInterface.populateHMAC(appId, mobile, token, deviceId);
    }

    @JavascriptInterface
    public final void prepareIntegrityTokenProvider(@NotNull String cloudProjectNumber, @NotNull final String callback) {
        i iVar;
        cloudProjectNumber.getClass();
        callback.getClass();
        try {
            Long lS0 = StringsKt.s0(10, cloudProjectNumber);
            if (lS0 != null && lS0.longValue() != 0) {
                Context context = getBridgeComponents().getContext();
                synchronized (h.class) {
                    try {
                        if (h.f12100c == null) {
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            h.f12100c = new i(context);
                        }
                        iVar = h.f12100c;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                m mVar = (m) ((com.google.android.play.integrity.internal.h) iVar.b).a();
                mVar.getClass();
                q qVar = (q) mVar.a(new y(lS0.longValue()));
                qVar.h(com.google.android.gms.tasks.j.f21803a, new app.rive.runtime.kotlin.a(5, new Function1<com.google.android.play.core.integrity.b, Unit>() { // from class: in.juspay.hyperupi.UPIBridge.prepareIntegrityTokenProvider.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(com.google.android.play.core.integrity.b bVar) {
                        UPIBridge.integrityTokenProvider = bVar;
                        UPIBridge.this.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"success\":\"true\"}");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((com.google.android.play.core.integrity.b) obj);
                        return Unit.f87273a;
                    }
                }));
                qVar.d(new a(this, callback, 0));
                return;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid cloud project number: ".concat(cloudProjectNumber));
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", "IntegrityCheck", "Invalid cloud project number: ".concat(cloudProjectNumber), illegalArgumentException);
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"error\":\"true\",\"data\":\"INVALID_CLOUD_PROJECT_NUMBER\"}");
        } catch (Exception e2) {
            TrackerInterface trackerInterface2 = getBridgeComponents().getTrackerInterface();
            String str2 = LOG_TAG;
            str2.getClass();
            trackerInterface2.trackAndLogException(str2, "action", "system", "IntegrityCheck", "Prepare Integrity Token exception: " + e2.getMessage(), e2);
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"error\":\"true\",\"data\":\"INTEGRITY_TOKEN_PROVIDER_FAILED\"}");
        }
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    @NotNull
    public BridgeProcessResponse process(@NotNull JSONObject payload, @NotNull Function1<? super JSONObject, Unit> merchantCallback) throws JSONException {
        JSONObject jSONObject;
        payload.getClass();
        merchantCallback.getClass();
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(PaymentConstants.PAYLOAD);
        if (Intrinsics.e(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("action") : null, "upiGetSessionToken")) {
            String fromSharedPreference = getBridgeComponents().getWorkspace().getFromSharedPreference("GST_NATIVE_RESP", "");
            String fromSharedPreference2 = getBridgeComponents().getWorkspace().getFromSharedPreference("GST_NATIVE_RESP_ENC", "");
            if (!Intrinsics.e(fromSharedPreference, "") && fromSharedPreference != null) {
                notifyMerchantSuccess("process_result", payload, new JSONObject(fromSharedPreference), merchantCallback);
                jSONObjectOptJSONObject.put("skipResponse", true);
            } else if (fromSharedPreference2 != null && !fromSharedPreference2.equals("") && !this.errorInNativeDecode) {
                jSONObjectOptJSONObject.getClass();
                jSONObject = payload;
                ExecutorManager.runOnBackgroundThread(new in.juspay.hypersdk.safe.a(this, extractHashFromRequest(jSONObjectOptJSONObject), fromSharedPreference2, jSONObject, merchantCallback));
                jSONObjectOptJSONObject.put("skipResponse", true);
            }
            jSONObject = payload;
        } else {
            jSONObject = payload;
        }
        return new BridgeProcessResponse(false, jSONObject);
    }

    @JavascriptInterface
    public final void registerApp(String appName, String mobileNumber, String deviceId, String hmac, @NotNull String callback) {
        callback.getClass();
        this.clInterface.registerApp(appName, mobileNumber, deviceId, hmac, callback);
    }

    @JavascriptInterface
    public final void registerState(String mobileNumber, String deviceId, String accountReferenceId, String riskParams, String callback) {
        this.clInterface.registerState(mobileNumber, deviceId, accountReferenceId, riskParams, callback);
    }

    @JavascriptInterface
    public final void registerUPILiteOnboarding(String mobileNumber, String deviceId, String accountReferenceId, String xmlPayload, String callback) {
        this.clInterface.registerUPILiteOnboarding(mobileNumber, deviceId, accountReferenceId, xmlPayload, callback);
    }

    @JavascriptInterface
    public final void registerUPILiteState(String mobileNumber, String deviceId, String accountReferenceId, String riskParams, String callback) {
        this.clInterface.registerUPILiteState(mobileNumber, deviceId, accountReferenceId, riskParams, callback);
    }

    @JavascriptInterface
    public final void registerVaultOnboarding(String mobileNumber, String deviceId, String accountReferenceId, String xmlPayload, String callback) {
        this.clInterface.registerVaultOnboarding(mobileNumber, deviceId, accountReferenceId, xmlPayload, callback);
    }

    @JavascriptInterface
    public final void removeBioAuthData(@NotNull String mobileNumber, @NotNull String deviceId, @NotNull String appName, @NotNull String bioAuthRef, @NotNull String callback) {
        androidx.compose.ui.unit.a.w(mobileNumber, deviceId, appName, bioAuthRef, callback);
        this.clInterface.removeBioAuthData(mobileNumber, deviceId, appName, bioAuthRef, callback);
    }

    @JavascriptInterface
    public final void requestIntegrityToken(@NotNull String requestHash, @NotNull final String callback) {
        requestHash.getClass();
        callback.getClass();
        try {
            com.google.android.play.core.integrity.b bVar = integrityTokenProvider;
            if (bVar == null) {
                getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"error\":\"true\",\"data\":\"INTEGRITY_TOKEN_PROVIDER_NULL\"}");
                return;
            }
            as asVarF = as.f();
            if (asVarF == null) {
                throw new NullPointerException("Null verdictOptOut");
            }
            q qVarA = ((com.google.android.play.core.integrity.w) bVar).a(new z(requestHash, asVarF));
            app.rive.runtime.kotlin.a aVar = new app.rive.runtime.kotlin.a(7, new Function1<com.google.android.play.core.integrity.a, Unit>() { // from class: in.juspay.hyperupi.UPIBridge.requestIntegrityToken.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull com.google.android.play.core.integrity.a aVar2) {
                    aVar2.getClass();
                    UPIBridge.this.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"success\":\"true\",\"data\":\"" + ((v) aVar2).f22716a + "\"}");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.google.android.play.core.integrity.a) obj);
                    return Unit.f87273a;
                }
            });
            qVarA.getClass();
            qVarA.h(com.google.android.gms.tasks.j.f21803a, aVar);
            qVarA.d(new a(this, callback, 1));
        } catch (Exception e2) {
            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", "IntegrityCheck", "Request Integrity Token exception: " + e2.getMessage(), e2);
            getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, "{\"error\":\"true\",\"data\":\"INTEGRITY_TOKEN_GENERATION_FAILED\"}");
        }
    }

    @Override // in.juspay.hyper.bridge.HyperBridge
    public void reset() {
        while (this.resetCallbackQueue.peek() != null) {
            ResetCallback resetCallbackPoll = this.resetCallbackQueue.poll();
            if (resetCallbackPoll != null) {
                resetCallbackPoll.reset();
            }
        }
    }

    @JavascriptInterface
    public final void sendSMS(String simSlot, String[] mobileNumbersInput, String token, String tries, String callback) {
        String[] strArr;
        if (mobileNumbersInput == null || (strArr = (String[]) x.v(mobileNumbersInput).toArray(new String[0])) == null) {
            strArr = new String[0];
        }
        String[] strArr2 = strArr;
        UPIUtils uPIUtils = this.upiInterface;
        if (simSlot == null) {
            simSlot = "0";
        }
        String str = simSlot;
        if (tries == null) {
            tries = "1";
        }
        uPIUtils.sendSms(str, strArr2, token, tries, callback, new C02141(this.resetCallbackQueue));
    }

    @JavascriptInterface
    public final void startPhoneNumberHint(@NotNull final String callback) {
        callback.getClass();
        getPhoneNumber(new PhoneNumberRetrievedCallback() { // from class: in.juspay.hyperupi.UPIBridge.startPhoneNumberHint.1
            @Override // in.juspay.hyperupi.UPIBridge.PhoneNumberRetrievedCallback
            public void onPhoneNumberRetrievalFailed(@NotNull String errorMessage) {
                errorMessage.getClass();
                UPIBridge.this.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{errorMessage}, 1)));
            }

            @Override // in.juspay.hyperupi.UPIBridge.PhoneNumberRetrievedCallback
            public void onPhoneNumberRetrieved(@NotNull String phoneNumber) {
                phoneNumber.getClass();
                UPIBridge.this.getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, phoneNumber);
            }
        });
    }

    @JavascriptInterface
    @SuppressLint({"DefaultLocale"})
    public final void storeBiometricState(@NotNull String keyAlias, @NotNull String callback) throws JSONException {
        String str;
        keyAlias.getClass();
        callback.getClass();
        int i2 = Build.VERSION.SDK_INT;
        int i3 = this.apiLevelForBiometricKeys;
        boolean zBooleanValue = true;
        if (i2 < i3) {
            str = String.format("Android version below api level %d is not supported", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
            getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "Error in storeBiometricState", str);
        } else {
            Pair<Boolean, String> pairGenerateSecureKey = generateSecureKey(keyAlias, true);
            zBooleanValue = ((Boolean) pairGenerateSecureKey.f87263a).booleanValue();
            str = (String) pairGenerateSecureKey.b;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", zBooleanValue);
        jSONObject.put("errorMessage", str);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes, 2));
    }

    @JavascriptInterface
    public final void unBindDevice(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        this.clInterface.unBindDevice(mobileNumber, deviceId, accountReferenceId, callback);
    }

    @JavascriptInterface
    @SuppressLint({"DefaultLocale"})
    public final void verifyBiometricState(@NotNull String keyAlias, @NotNull String callback) throws JSONException {
        String strValueOf;
        String str;
        String str2;
        String str3 = "EXCEPTION";
        keyAlias.getClass();
        callback.getClass();
        boolean z = true;
        boolean z2 = false;
        try {
            int i2 = Build.VERSION.SDK_INT;
            int i3 = this.apiLevelForBiometricKeys;
            if (i2 >= i3) {
                KeyStore keyStore = KeyStore.getInstance(this.ANDROID_KEYSTORE);
                keyStore.load(null);
                if (keyStore.containsAlias(keyAlias)) {
                    try {
                        KeyStore.Entry entry = keyStore.getEntry(keyAlias, null);
                        if (entry instanceof KeyStore.PrivateKeyEntry) {
                            Signature.getInstance("SHA256withECDSA").initSign(((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
                            str3 = RegionUtil.REGION_STRING_NA;
                            strValueOf = RegionUtil.REGION_STRING_NA;
                        } else {
                            strValueOf = "Key entry is not a PrivateKeyEntry";
                        }
                    } catch (Exception e2) {
                        if (e2 instanceof KeyPermanentlyInvalidatedException) {
                            str = "PERMANENTLY_INVALIDATED_KEY";
                            str2 = "Key permanently invalidated due to biometric changes";
                        } else if (e2 instanceof UnrecoverableKeyException) {
                            str = "UNRECOVERABLE_KEY";
                            str2 = "Key is unrecoverable";
                        } else {
                            if (e2 instanceof InvalidKeyException) {
                                str = "INVALID_KEY";
                                str2 = "Invalid key";
                            } else {
                                strValueOf = "Generic exception encountered";
                                str = "EXCEPTION";
                            }
                            TrackerInterface trackerInterface = getBridgeComponents().getTrackerInterface();
                            String str4 = LOG_TAG;
                            str4.getClass();
                            trackerInterface.trackAndLogException(str4, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "VERIFY_BIOMETRIC_STATE", strValueOf + " for alias: " + keyAlias, e2);
                            z2 = true;
                            z = false;
                            str3 = str;
                        }
                        strValueOf = str2;
                        TrackerInterface trackerInterface2 = getBridgeComponents().getTrackerInterface();
                        String str5 = LOG_TAG;
                        str5.getClass();
                        trackerInterface2.trackAndLogException(str5, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "VERIFY_BIOMETRIC_STATE", strValueOf + " for alias: " + keyAlias, e2);
                        z2 = true;
                        z = false;
                        str3 = str;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("verified", z);
                    jSONObject.put("error", z2);
                    jSONObject.put(CLConstants.FIELD_ERROR_CODE, str3);
                    byte[] bytes = a1.o(jSONObject, jSONObject, "errorMessage", strValueOf).getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes, 2));
                }
                strValueOf = "Key not found for alias: " + keyAlias;
                z2 = true;
                z = false;
                str3 = "KEY_NOT_FOUND";
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("verified", z);
                jSONObject2.put("error", z2);
                jSONObject2.put(CLConstants.FIELD_ERROR_CODE, str3);
                byte[] bytes2 = a1.o(jSONObject2, jSONObject2, "errorMessage", strValueOf).getBytes(Charsets.UTF_8);
                bytes2.getClass();
                getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes2, 2));
            }
            str = "UNSUPPORTED_API_LEVEL";
            strValueOf = String.format("Android version below api level %d is not supported", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
            getBridgeComponents().getTrackerInterface().trackAction("system", "debug", Labels.System.UPI_UTILS, "Error in verifyBiometricState", strValueOf);
            z2 = true;
            z = false;
            str3 = str;
        } catch (Exception e3) {
            strValueOf = String.valueOf(e3.getMessage());
            TrackerInterface trackerInterface3 = getBridgeComponents().getTrackerInterface();
            String str6 = LOG_TAG;
            str6.getClass();
            trackerInterface3.trackAndLogException(str6, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "VERIFY_BIOMETRIC_STATE", "Exception in verifyBiometricState for alias: " + keyAlias, e3);
            z2 = true;
            z = false;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("verified", z);
        jSONObject3.put("error", z2);
        jSONObject3.put(CLConstants.FIELD_ERROR_CODE, str3);
        byte[] bytes3 = a1.o(jSONObject3, jSONObject3, "errorMessage", strValueOf).getBytes(Charsets.UTF_8);
        bytes3.getClass();
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, Base64.encodeToString(bytes3, 2));
    }

    @JavascriptInterface
    public final void sendSMS(String simSlot, String mobileNumber, String token, String callback) {
        sendSMS(simSlot, new String[]{simSlot}, token, "1", callback);
    }
}

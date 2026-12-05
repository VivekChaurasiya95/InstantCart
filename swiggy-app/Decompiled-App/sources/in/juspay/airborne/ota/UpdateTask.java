package in.juspay.airborne.ota;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.airborne.LazyDownloadCallback;
import in.juspay.airborne.R;
import in.juspay.airborne.TrackerCallback;
import in.juspay.airborne.network.NetUtils;
import in.juspay.airborne.services.FileProviderService;
import in.juspay.airborne.services.TempWriter;
import in.juspay.airborne.utils.OTAUtils;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hyperutil.constants.LogSubCategory;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000b\b\u0000\u0018\u0000 Ý\u00012\u00020\u0001:\u000eÝ\u0001Þ\u0001ß\u0001à\u0001á\u0001â\u0001ã\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010 \u001a\u00020\u00182\u001c\u0010\u001f\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001bj\u0002`\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u000f\u0010&\u001a\u00020\u0018H\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u001aJE\u00103\u001a\u00020\u00182\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010'2\u0010\b\u0002\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`1H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u0010%J\u001f\u0010:\u001a\u00020\u00112\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u0010<\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00182\u0006\u0010?\u001a\u000206H\u0002¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bB\u0010CJ'\u0010G\u001a\u00020\u00112\u0006\u0010E\u001a\u00020D2\u0006\u0010/\u001a\u00020'2\u0006\u0010F\u001a\u000208H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020I2\u0006\u0010/\u001a\u00020'2\u0006\u0010F\u001a\u000208H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010E\u001a\u00020D2\u0006\u0010/\u001a\u00020'H\u0002¢\u0006\u0004\bM\u0010NJ/\u0010S\u001a\u00020\u00182\u0006\u0010P\u001a\u00020O2\u0006\u0010/\u001a\u00020'2\u0006\u0010Q\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010TJ)\u0010V\u001a\u00020\u00182\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010/\u001a\u00020'2\u0006\u0010U\u001a\u00020\u0011H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u0002H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b[\u0010\\J\u001b\u0010_\u001a\u00020\u00112\n\u0010^\u001a\u00060'j\u0002`]H\u0002¢\u0006\u0004\b_\u0010`J\u001b\u0010b\u001a\u00020D2\n\u0010a\u001a\u00060'j\u0002`]H\u0002¢\u0006\u0004\bb\u0010cJG\u0010g\u001a\u00020D2\n\u0010a\u001a\u00060'j\u0002`]2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010I2\u001e\u0010f\u001a\u001a\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180eH\u0002¢\u0006\u0004\bg\u0010hJ'\u0010k\u001a\u00020\u00112\u0006\u0010d\u001a\u00020I2\u0006\u0010i\u001a\u00020\u00022\u0006\u0010j\u001a\u00020\u0002H\u0002¢\u0006\u0004\bk\u0010lJ\u001f\u0010m\u001a\u00020\u00112\u0006\u0010d\u001a\u00020I2\u0006\u0010j\u001a\u00020\u0002H\u0002¢\u0006\u0004\bm\u0010nJ\u001f\u0010q\u001a\u00020\u00112\u0006\u0010o\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u0002H\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u001dH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u00182\u0006\u0010u\u001a\u00020\u001dH\u0002¢\u0006\u0004\bv\u0010wJ\u0019\u0010z\u001a\u0004\u0018\u00010\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u001f\u0010}\u001a\u00020\u00182\u0006\u0010y\u001a\u00020x2\u0006\u0010|\u001a\u00020\u001dH\u0002¢\u0006\u0004\b}\u0010~J\u0018\u0010\u007f\u001a\u00020\u00182\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J4\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0084\u00012\u0006\u0010d\u001a\u00020I2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JX\u0010\u008f\u0001\u001a\u001d\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0005\u0012\u00030\u008d\u00010\u008b\u00010\u0084\u0001j\u0003`\u008e\u00012\u0007\u0010\u0082\u0001\u001a\u00020\u00022\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u00112\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u00112\n\b\u0002\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J>\u0010\u0092\u0001\u001a\u00020\u00182\"\u0010\u0091\u0001\u001a\u001d\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0005\u0012\u00030\u008d\u00010\u008b\u00010\u0084\u0001j\u0003`\u008e\u00012\u0006\u0010F\u001a\u000208H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J*\u0010\u0095\u0001\u001a\u00020\u00182\u000e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0084\u00012\u0006\u0010F\u001a\u000208H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0093\u0001J)\u0010\u0099\u0001\u001a\u00020\u00182\u0006\u0010o\u001a\u00020\u00022\r\u0010\u0098\u0001\u001a\b0\u0096\u0001j\u0003`\u0097\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\u00182\b\u0010\u009b\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J%\u0010\u009f\u0001\u001a\u00020\u00182\u0007\u0010\u0082\u0001\u001a\u00020\u00022\b\u0010\u0098\u0001\u001a\u00030\u009e\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J3\u0010¡\u0001\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u00022\r\u0010\u0098\u0001\u001a\b0\u0096\u0001j\u0003`\u0097\u00012\b\b\u0002\u0010|\u001a\u00020\u001dH\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\"\u0010£\u0001\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u001dH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b¥\u0001\u0010%J\u0011\u0010¦\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b¦\u0001\u0010%J\"\u0010§\u0001\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u001dH\u0002¢\u0006\u0006\b§\u0001\u0010¤\u0001J+\u0010©\u0001\u001a\u00020\u00182\u0007\u0010¨\u0001\u001a\u00020\u00022\u0006\u0010y\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u001dH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J'\u0010¬\u0001\u001a\u00020\u00182\u0006\u0010F\u001a\u0002082\u000b\b\u0002\u0010«\u0001\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010®\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¯\u0001R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0007\u0010°\u0001R\u0015\u0010\b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010±\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010²\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010³\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010´\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010µ\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010¶\u0001R\u001c\u0010·\u0001\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010®\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u001e\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020\t0º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R,\u0010¿\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030¾\u0001\u0012\u0004\u0012\u0002060\u008b\u00010½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Á\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Å\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Ä\u0001R\u0019\u0010Æ\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ä\u0001R\u001a\u0010È\u0001\u001a\u00030Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\"\u0010Ë\u0001\u001a\u000b\u0012\u0004\u0012\u00020D\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R \u0010Î\u0001\u001a\t\u0018\u00010Í\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001a\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0019\u0010Ó\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ä\u0001R\u0019\u0010Ô\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R1\u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001bj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010Ö\u0001R\u0018\u0010×\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R(\u0010Ú\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020Ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\"\u0010Ü\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ì\u0001¨\u0006ä\u0001"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask;", "", "", "releaseConfigUrl", "Lin/juspay/airborne/services/FileProviderService;", "fileProviderService", "Lin/juspay/airborne/ota/ReleaseConfig;", "localReleaseConfig", "fileLock", "Lin/juspay/airborne/TrackerCallback;", "tracker", "Lin/juspay/airborne/network/NetUtils;", "netUtils", "", "rcHeaders", "Lin/juspay/airborne/LazyDownloadCallback;", "lazyDownloadCallback", "", "fromAirborne", "Landroid/content/Context;", "ctx", "<init>", "(Ljava/lang/String;Lin/juspay/airborne/services/FileProviderService;Lin/juspay/airborne/ota/ReleaseConfig;Ljava/lang/Object;Lin/juspay/airborne/TrackerCallback;Lin/juspay/airborne/network/NetUtils;Ljava/util/Map;Lin/juspay/airborne/LazyDownloadCallback;ZLandroid/content/Context;)V", "newConfig", "", "updateReleaseConfig", "(Lin/juspay/airborne/ota/ReleaseConfig;)V", "Lkotlin/Function2;", "Lin/juspay/airborne/ota/UpdateResult;", "Lorg/json/JSONObject;", "Lin/juspay/airborne/ota/OnFinishCallback;", "onFinish", "run", "(Lkotlin/jvm/functions/Function2;)V", "await", "(Lin/juspay/airborne/TrackerCallback;)Lin/juspay/airborne/ota/UpdateResult;", "awaitOnFinish$airborne_release", "()V", "awaitOnFinish", "Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "copyTempPkg", "()Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "fetchedReleaseConfig", "updateTimeouts", LoggingConstants.VERSION_KEY, "Lin/juspay/airborne/ota/ReleaseConfig$Config;", PaymentConstants.Category.CONFIG, "pkg", "Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "Lin/juspay/airborne/ota/Resources;", Constants.RESOURCES_DIR_NAME, "setCurrentResult", "(Ljava/lang/String;Lin/juspay/airborne/ota/ReleaseConfig$Config;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;)V", "runInternal", "Lin/juspay/airborne/ota/UpdateTask$Stage;", "stage", "", "timeout", "waitForStage", "(Lin/juspay/airborne/ota/UpdateTask$Stage;J)Z", "timeoutMillis", "awaitCompletion", "(Lin/juspay/airborne/ota/UpdateTask$Stage;J)V", "completedStage", "onComplete", "(Lin/juspay/airborne/ota/UpdateTask$Stage;)V", "fetchReleaseConfig", "()Lin/juspay/airborne/ota/ReleaseConfig;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "update", "startTime", "installPackageUpdate", "(Lin/juspay/airborne/ota/UpdateTask$Update$Package;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;J)Z", "Lin/juspay/airborne/services/TempWriter;", "tw", "movePackageUpdate", "(Lin/juspay/airborne/services/TempWriter;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;J)Z", "saveDownloadedPackages", "(Lin/juspay/airborne/ota/UpdateTask$Update$Package;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "count", "filePath", "downloadResult", "incrementLazyDownloadCount", "(Ljava/util/concurrent/atomic/AtomicInteger;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;Ljava/lang/String;Z)V", "pkgLoaded", "downloadLazySplits", "(Lin/juspay/airborne/services/TempWriter;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;Z)V", "rcVersion", "writeRCVersion", "(Ljava/lang/String;)Z", "writeConfig", "(Lin/juspay/airborne/ota/ReleaseConfig$Config;)Z", "Lin/juspay/airborne/ota/Package;", "packageManifest", "writePackageManifest", "(Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;)Z", "fetched", "downloadPackageUpdate", "(Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;)Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "tempWriter", "Lkotlin/Function3;", "downloadCallback", "downloadLazyPackageUpdate", "(Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;Lin/juspay/airborne/services/TempWriter;Lkotlin/jvm/functions/c;)Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "source", "dest", "copyFile", "(Lin/juspay/airborne/services/TempWriter;Ljava/lang/String;Ljava/lang/String;)Z", "copyFilesAsync", "(Lin/juspay/airborne/services/TempWriter;Ljava/lang/String;)Z", HexAttribute.HEX_ATTR_FILENAME, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "writeManifest", "(Ljava/lang/String;Ljava/lang/String;)Z", "loadPersistentState", "()Lorg/json/JSONObject;", "state", "savePersistentState", "(Lorg/json/JSONObject;)V", "Lin/juspay/airborne/ota/ApplicationManager$StateKey;", PayU3DS2Constants.KEY, "readPersistentState", "(Lin/juspay/airborne/ota/ApplicationManager$StateKey;)Lorg/json/JSONObject;", "value", "setInPersistentState", "(Lin/juspay/airborne/ota/ApplicationManager$StateKey;Lorg/json/JSONObject;)V", "removeFromPersistentState", "(Lin/juspay/airborne/ota/ApplicationManager$StateKey;)V", "Ljava/net/URL;", PaymentConstants.URL, "filePathToSaveIn", "Lin/juspay/airborne/ota/UpdateTask$Result;", "downloadFile", "(Lin/juspay/airborne/services/TempWriter;Ljava/net/URL;Ljava/lang/String;)Lin/juspay/airborne/ota/UpdateTask$Result;", "retryEnabled", "noCache", "", "tryCnt", "Lkotlin/Pair;", "Lokhttp3/Response;", "Lokhttp3/ResponseBody;", "Lin/juspay/airborne/ota/FetchResult;", RemoteConfigComponent.FETCH_FILE_NAME, "(Ljava/lang/String;ZZI)Lin/juspay/airborne/ota/UpdateTask$Result;", "fetchResult", "trackReleaseConfigFetchResult", "(Lin/juspay/airborne/ota/UpdateTask$Result;J)V", "updateResult", "trackPackageUpdateResult", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "trackFileWriteError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "response", "trackFetchHttpError", "(Lokhttp3/Response;)V", "Ljava/io/IOException;", "trackFetchIOError", "(Ljava/lang/String;Ljava/io/IOException;)V", "trackException", "(Ljava/lang/String;Ljava/lang/Exception;Lorg/json/JSONObject;)V", "trackError", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "trackInit", "trackEnd", "trackInfo", FirebaseAnalytics.Param.LEVEL, "trackGeneric", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", com.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL, "logTimeTaken", "(JLjava/lang/String;)V", "Ljava/lang/String;", "Lin/juspay/airborne/services/FileProviderService;", "Lin/juspay/airborne/ota/ReleaseConfig;", "Ljava/lang/Object;", "Lin/juspay/airborne/TrackerCallback;", "Lin/juspay/airborne/network/NetUtils;", "Lin/juspay/airborne/LazyDownloadCallback;", "Z", "Landroid/content/Context;", "updateUUID", "getUpdateUUID", "()Ljava/lang/String;", "", "trackers", "Ljava/util/List;", "Ljava/util/Queue;", "Lin/juspay/airborne/ota/WaitTask;", "waitQueue", "Ljava/util/Queue;", "currentStage", "Lin/juspay/airborne/ota/UpdateTask$Stage;", "currentStageStartTime", "J", "releaseConfigTimeout", "initTime", "Ljava/util/concurrent/atomic/AtomicBoolean;", "updateTimedOut", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/Future;", "packageUpdate", "Ljava/util/concurrent/Future;", "Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateTask;", "resourceUpdate", "Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateTask;", "Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateStatus;", "resourceDownloadStatus", "Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateStatus;", "packageTimeout", "currentResult", "Lin/juspay/airborne/ota/UpdateResult;", "Lkotlin/jvm/functions/Function2;", "onFinishWaitTask", "Lin/juspay/airborne/ota/WaitTask;", "", "defaultHeaders", "Ljava/util/Map;", "resourceSaveFuture", "Companion", "LogKey", "ResourceUpdateStatus", "ResourceUpdateTask", "Result", "Stage", "Update", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class UpdateTask {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LABEL = "ota_update";
    public static final int RETRY_LIMIT = 1;

    @NotNull
    public static final String TAG = "UpdateTask";

    @NotNull
    private final Context ctx;

    @NotNull
    private volatile UpdateResult currentResult;

    @NotNull
    private volatile Stage currentStage;
    private long currentStageStartTime;

    @NotNull
    private Map<String, String> defaultHeaders;

    @NotNull
    private final Object fileLock;

    @NotNull
    private final FileProviderService fileProviderService;
    private final boolean fromAirborne;
    private long initTime;
    private final LazyDownloadCallback lazyDownloadCallback;
    private ReleaseConfig localReleaseConfig;

    @NotNull
    private final NetUtils netUtils;
    private Function2<? super UpdateResult, ? super JSONObject, Unit> onFinish;

    @NotNull
    private final WaitTask onFinishWaitTask;
    private volatile long packageTimeout;
    private Future<Update.Package> packageUpdate;
    private long releaseConfigTimeout;

    @NotNull
    private final String releaseConfigUrl;

    @NotNull
    private ResourceUpdateStatus resourceDownloadStatus;
    private Future<Unit> resourceSaveFuture;
    private ResourceUpdateTask resourceUpdate;

    @NotNull
    private final TrackerCallback tracker;

    @NotNull
    private final List<TrackerCallback> trackers;

    @NotNull
    private AtomicBoolean updateTimedOut;

    @NotNull
    private final String updateUUID;

    @NotNull
    private final Queue<Pair<WaitTask, Stage>> waitQueue;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J0\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\n0\u0011\"\u0004\b\u0000\u0010\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\n0\u0011H\u0002J\n\u0010\u0014\u001a\u00020\u0015*\u00020\u0016J\n\u0010\u0017\u001a\u00020\u0004*\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Companion;", "", "()V", "LABEL", "", "RETRY_LIMIT", "", "TAG", "doAsync", "Ljava/util/concurrent/Future;", "V", "callable", "Ljava/util/concurrent/Callable;", "getSDKVersion", "ctx", "Landroid/content/Context;", "setDifference", "", "a", "b", "closeQuietly", "", "Ljava/io/Closeable;", "utf8", "Ljava/io/InputStream;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <V> Future<V> doAsync(Callable<V> callable) {
            return OTAUtils.INSTANCE.doAsync(callable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getSDKVersion(Context ctx) {
            String string = ctx.getString(R.string.airborne_version);
            return string == null ? "undefined" : string;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <V> List<V> setDifference(List<? extends V> a2, List<? extends V> b) {
            return CollectionsKt.E0(z0.h(CollectionsKt.I0(a2), CollectionsKt.I0(b)));
        }

        public final void closeQuietly(@NotNull Closeable closeable) {
            closeable.getClass();
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }

        @NotNull
        public final String utf8(@NotNull InputStream inputStream) throws IOException {
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            try {
                String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                bufferedReader.close();
                return strS;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(bufferedReader, th);
                    throw th2;
                }
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$LogKey;", "", "()V", "PACKAGE_UPDATE_RESULT", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LogKey {

        @NotNull
        public static final LogKey INSTANCE = new LogKey();

        @NotNull
        public static final String PACKAGE_UPDATE_RESULT = "package_update_result";

        private LogKey() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateStatus;", "", "(Ljava/lang/String;I)V", "RESOURCES_DOWNLOADING", "RESOURCES_INSTALLING", "RESOURCES_TIMEDOUT", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum ResourceUpdateStatus {
        RESOURCES_DOWNLOADING,
        RESOURCES_INSTALLING,
        RESOURCES_TIMEDOUT
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0006J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J \u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00152\u0006\u0010.\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u001a\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0018\u00010\u0017H\u0002J\u000e\u00100\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004J\u0006\u00101\u001a\u00020+J\u0006\u00102\u001a\u00020+J\u0014\u00103\u001a\u00020\u001c2\n\u00104\u001a\u00060\u0003j\u0002`\u0004H\u0002R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R8\u0010\u0014\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00150\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0015\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR#\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u0011\u0010'\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00065"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$ResourceUpdateTask;", "", "currentResourceManifest", "Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "Lin/juspay/airborne/ota/Resources;", "newResourceManifest", "(Lin/juspay/airborne/ota/UpdateTask;Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;)V", "commonResources", "", "Lin/juspay/airborne/ota/ReleaseConfig$Split;", "getCommonResources", "()Ljava/util/Set;", "copied", "", "getCopied", "()Ljava/util/List;", "setCopied", "(Ljava/util/List;)V", "getCurrentResourceManifest", "()Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "futures", "Ljava/util/concurrent/Future;", "Lin/juspay/airborne/ota/UpdateTask$Result;", "Lkotlin/Pair;", "Lin/juspay/airborne/services/TempWriter;", "getFutures", "setFutures", "isDone", "", "()Z", "getNewResourceManifest", "newResources", "getNewResources", "savedResourcesInfo", "getSavedResourcesInfo", "()Lkotlin/Pair;", "skipped", "getSkipped", "setSkipped", "tempWriter", "getTempWriter", "()Lin/juspay/airborne/services/TempWriter;", "awaitResourceUpdates", "", "completeResourceDownload", "copyResource", "resource", "findSavedResources", "installDownloadedResources", "saveDownloadedResources", "start", "writeResourceManifest", "resourceManifest", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public final class ResourceUpdateTask {

        @NotNull
        private final Set<ReleaseConfig.Split> commonResources;
        public List<ReleaseConfig.Split> copied;
        private final ReleaseConfig.ResourceManifest currentResourceManifest;
        public List<? extends Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> futures;

        @NotNull
        private final ReleaseConfig.ResourceManifest newResourceManifest;

        @NotNull
        private final List<ReleaseConfig.Split> newResources;
        private final Pair<TempWriter, ReleaseConfig.ResourceManifest> savedResourcesInfo;
        public List<ReleaseConfig.Split> skipped;

        @NotNull
        private final TempWriter tempWriter;
        final /* synthetic */ UpdateTask this$0;

        public ResourceUpdateTask(UpdateTask updateTask, @NotNull ReleaseConfig.ResourceManifest resourceManifest, ReleaseConfig.ResourceManifest resourceManifest2) {
            resourceManifest2.getClass();
            this.this$0 = updateTask;
            this.currentResourceManifest = resourceManifest;
            this.newResourceManifest = resourceManifest2;
            TempWriter tempWriterNewTempWriter = updateTask.fileProviderService.newTempWriter(Constants.RESOURCES_DIR_NAME);
            tempWriterNewTempWriter.getClass();
            this.tempWriter = tempWriterNewTempWriter;
            Set<ReleaseConfig.Split> setY = resourceManifest != null ? CollectionsKt.Y(resourceManifest, CollectionsKt.I0(resourceManifest2)) : EmptySet.f87282a;
            this.commonResources = setY;
            this.newResources = CollectionsKt.i0(resourceManifest2, setY);
            this.savedResourcesInfo = findSavedResources();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit completeResourceDownload$lambda$13(ResourceUpdateTask resourceUpdateTask) throws JSONException {
            resourceUpdateTask.getClass();
            resourceUpdateTask.saveDownloadedResources();
            return Unit.f87273a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void completeResourceDownload$lambda$14(UpdateTask updateTask) throws JSONException {
            updateTask.getClass();
            updateTask.removeFromPersistentState(ApplicationManager.StateKey.SAVED_RESOURCE_UPDATE);
        }

        private final Future<ReleaseConfig.Split> copyResource(ReleaseConfig.Split resource, TempWriter tempWriter) {
            return UpdateTask.INSTANCE.doAsync(new e(this.this$0, tempWriter, resource));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReleaseConfig.Split copyResource$lambda$19(UpdateTask updateTask, TempWriter tempWriter, ReleaseConfig.Split split) {
            updateTask.getClass();
            tempWriter.getClass();
            split.getClass();
            if (tempWriter.copyToMain(split.getFilePath(), updateTask.fromAirborne ? "app/package" : "app/resources")) {
                return split;
            }
            LogInstrumentation.e(UpdateTask.TAG, "Failed to copy resource: " + split.getFilePath());
            return null;
        }

        private final Pair<TempWriter, ReleaseConfig.ResourceManifest> findSavedResources() throws JSONException {
            JSONObject persistentState = this.this$0.readPersistentState(ApplicationManager.StateKey.SAVED_RESOURCE_UPDATE);
            if (persistentState == null) {
                return null;
            }
            UpdateTask updateTask = this.this$0;
            LogInstrumentation.d(UpdateTask.TAG, "Found saved resources " + persistentState + FilenameUtils.EXTENSION_SEPARATOR);
            try {
                TempWriter tempWriterReOpenTempWriter = updateTask.fileProviderService.reOpenTempWriter(persistentState.getString("dir"));
                ReleaseConfig.Companion companion = ReleaseConfig.INSTANCE;
                JSONArray jSONArray = persistentState.getJSONArray("resource_manifest");
                jSONArray.getClass();
                ReleaseConfig.ResourceManifest resourceManifestResourcesFromJSON = companion.resourcesFromJSON(jSONArray);
                if (resourceManifestResourcesFromJSON.isEmpty()) {
                    return null;
                }
                return new Pair<>(tempWriterReOpenTempWriter, resourceManifestResourcesFromJSON);
            } catch (Exception e2) {
                updateTask.removeFromPersistentState(ApplicationManager.StateKey.SAVED_RESOURCE_UPDATE);
                UpdateTask.trackException$default(updateTask, "saved_resources_corrupted", e2, null, 4, null);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Result start$lambda$2$lambda$1(ResourceUpdateTask resourceUpdateTask, ReleaseConfig.Split split, UpdateTask updateTask) {
            resourceUpdateTask.getClass();
            split.getClass();
            updateTask.getClass();
            Pair<TempWriter, ReleaseConfig.ResourceManifest> pair = resourceUpdateTask.savedResourcesInfo;
            if (pair == null || !((ReleaseConfig.ResourceManifest) pair.b).contains((Object) split)) {
                LogInstrumentation.d(UpdateTask.TAG, "Downloading resource: " + split.getFilePath());
                return updateTask.downloadFile(resourceUpdateTask.tempWriter, split.getUrl(), split.getFilePath()) instanceof Result.Ok ? new Result.Ok(new Pair(split, resourceUpdateTask.tempWriter)) : new Result.Error();
            }
            LogInstrumentation.d(UpdateTask.TAG, "Skipping download of saved resource: " + split.getFilePath());
            return new Result.Ok(new Pair(split, resourceUpdateTask.savedResourcesInfo.f87263a));
        }

        private final boolean writeResourceManifest(ReleaseConfig.ResourceManifest resourceManifest) {
            JSONArray json = resourceManifest.toJSON();
            UpdateTask updateTask = this.this$0;
            String string = json == null ? json.toString() : JSONArrayInstrumentation.toString(json);
            string.getClass();
            return updateTask.writeManifest(Constants.RESOURCES_FILE_NAME, string);
        }

        public final void awaitResourceUpdates() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LogInstrumentation.d(UpdateTask.TAG, "awaitDownloads: Starting wait.");
            while (this.this$0.resourceDownloadStatus == ResourceUpdateStatus.RESOURCES_DOWNLOADING && !this.this$0.updateTimedOut.get() && !isDone()) {
                LockSupport.parkNanos(1000L);
            }
            if (!this.this$0.updateTimedOut.get()) {
                LogInstrumentation.d(UpdateTask.TAG, "awaitResources: Timeout.");
            }
            this.this$0.logTimeTaken(jCurrentTimeMillis, "awaitDownloads: Wait ended.");
        }

        public final void completeResourceDownload() throws JSONException {
            if (getSkipped().isEmpty()) {
                if (this.savedResourcesInfo != null) {
                    OTAUtils oTAUtils = OTAUtils.INSTANCE;
                    final UpdateTask updateTask = this.this$0;
                    oTAUtils.runOnBackgroundThread(new Runnable() { // from class: in.juspay.airborne.ota.g
                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            UpdateTask.ResourceUpdateTask.completeResourceDownload$lambda$14(updateTask);
                        }
                    });
                }
                LogInstrumentation.d(UpdateTask.TAG, "No resources skipped!");
                return;
            }
            LogInstrumentation.d(UpdateTask.TAG, "Skipped resources " + getSkipped());
            UpdateTask updateTask2 = this.this$0;
            JSONObject jSONObject = new JSONObject();
            List<ReleaseConfig.Split> skipped = getSkipped();
            ArrayList arrayList = new ArrayList(b0.q(skipped, 10));
            Iterator<T> it = skipped.iterator();
            while (it.hasNext()) {
                arrayList.add(((ReleaseConfig.Split) it.next()).toJSON());
            }
            JSONObject jSONObjectPut = jSONObject.put(Constants.RESOURCES_DIR_NAME, arrayList);
            jSONObjectPut.getClass();
            updateTask2.trackInfo("skipped_resources", jSONObjectPut);
            this.this$0.resourceSaveFuture = UpdateTask.INSTANCE.doAsync(new f(this, 0));
        }

        @NotNull
        public final Set<ReleaseConfig.Split> getCommonResources() {
            return this.commonResources;
        }

        @NotNull
        public final List<ReleaseConfig.Split> getCopied() {
            List<ReleaseConfig.Split> list = this.copied;
            if (list != null) {
                return list;
            }
            Intrinsics.l("copied");
            throw null;
        }

        public final ReleaseConfig.ResourceManifest getCurrentResourceManifest() {
            return this.currentResourceManifest;
        }

        @NotNull
        public final List<Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> getFutures() {
            List list = this.futures;
            if (list != null) {
                return list;
            }
            Intrinsics.l("futures");
            throw null;
        }

        @NotNull
        public final ReleaseConfig.ResourceManifest getNewResourceManifest() {
            return this.newResourceManifest;
        }

        @NotNull
        public final List<ReleaseConfig.Split> getNewResources() {
            return this.newResources;
        }

        public final Pair<TempWriter, ReleaseConfig.ResourceManifest> getSavedResourcesInfo() {
            return this.savedResourcesInfo;
        }

        @NotNull
        public final List<ReleaseConfig.Split> getSkipped() {
            List<ReleaseConfig.Split> list = this.skipped;
            if (list != null) {
                return list;
            }
            Intrinsics.l("skipped");
            throw null;
        }

        @NotNull
        public final TempWriter getTempWriter() {
            return this.tempWriter;
        }

        public final ReleaseConfig.ResourceManifest installDownloadedResources() throws JSONException {
            boolean z;
            UpdateTask updateTask = this.this$0;
            synchronized (this) {
                ResourceUpdateStatus resourceUpdateStatus = updateTask.resourceDownloadStatus;
                ResourceUpdateStatus resourceUpdateStatus2 = ResourceUpdateStatus.RESOURCES_INSTALLING;
                if (resourceUpdateStatus != resourceUpdateStatus2) {
                    updateTask.resourceDownloadStatus = resourceUpdateStatus2;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                return null;
            }
            List<Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> futures = getFutures();
            ArrayList arrayList = new ArrayList();
            for (Object obj : futures) {
                if (((Future) obj).isDone()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((Result) ((Future) it.next()).get());
            }
            ArrayList<Result.Ok> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (obj2 instanceof Result.Ok) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
            for (Result.Ok ok : arrayList3) {
                arrayList4.add(copyResource((ReleaseConfig.Split) ((Pair) ok.getV()).f87263a, (TempWriter) ((Pair) ok.getV()).b));
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                ReleaseConfig.Split split = (ReleaseConfig.Split) ((Future) it2.next()).get();
                if (split != null) {
                    arrayList5.add(split);
                }
            }
            setCopied(arrayList5);
            UpdateTask updateTask2 = this.this$0;
            JSONObject jSONObject = new JSONObject();
            List<ReleaseConfig.Split> copied = getCopied();
            ArrayList arrayList6 = new ArrayList(b0.q(copied, 10));
            Iterator<T> it3 = copied.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((ReleaseConfig.Split) it3.next()).toJSON());
            }
            JSONObject jSONObjectPut = jSONObject.put(Constants.RESOURCES_DIR_NAME, arrayList6);
            jSONObjectPut.getClass();
            updateTask2.trackInfo("updated_resources", jSONObjectPut);
            List<ReleaseConfig.Split> list = this.newResources;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list) {
                if (!getCopied().contains((ReleaseConfig.Split) obj3)) {
                    arrayList7.add(obj3);
                }
            }
            setSkipped(arrayList7);
            if (getCopied().isEmpty()) {
                LogInstrumentation.d(UpdateTask.TAG, "No new resources to install.");
                return null;
            }
            Iterable iterable = this.currentResourceManifest;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : iterable) {
                if (getSkipped().contains((ReleaseConfig.Split) obj4)) {
                    arrayList8.add(obj4);
                }
            }
            ReleaseConfig.ResourceManifest resourceManifest = this.newResourceManifest;
            ArrayList arrayList9 = new ArrayList();
            for (ReleaseConfig.Split split2 : resourceManifest) {
                if (getCopied().contains(split2)) {
                    arrayList9.add(split2);
                }
            }
            LogInstrumentation.d(UpdateTask.TAG, "Retaining outdated resources: " + arrayList8);
            LogInstrumentation.d(UpdateTask.TAG, "Retaining common resources: " + this.commonResources);
            LogInstrumentation.d(UpdateTask.TAG, "Latest resources installed: " + arrayList9);
            ReleaseConfig.ResourceManifest resourceManifest2 = new ReleaseConfig.ResourceManifest(CollectionsKt.j0(CollectionsKt.E0(this.commonResources), CollectionsKt.j0(arrayList9, arrayList8)));
            writeResourceManifest(resourceManifest2);
            return resourceManifest2;
        }

        public final boolean isDone() {
            List<Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> futures = getFutures();
            if ((futures instanceof Collection) && futures.isEmpty()) {
                return true;
            }
            Iterator<T> it = futures.iterator();
            while (it.hasNext()) {
                if (!((Future) it.next()).isDone()) {
                    return false;
                }
            }
            return true;
        }

        public final void saveDownloadedResources() throws JSONException {
            List<Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> futures = getFutures();
            ArrayList arrayList = new ArrayList(b0.q(futures, 10));
            Iterator<T> it = futures.iterator();
            while (it.hasNext()) {
                arrayList.add((Result) ((Future) it.next()).get());
            }
            if (arrayList.isEmpty()) {
                LogInstrumentation.d(UpdateTask.TAG, "No resources to save.");
                return;
            }
            LogInstrumentation.d(UpdateTask.TAG, "Download results: " + arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof Result.Ok) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (Intrinsics.e(((TempWriter) ((Pair) ((Result.Ok) obj2).getV()).b).getDirName(), this.tempWriter.getDirName())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add((ReleaseConfig.Split) ((Pair) ((Result.Ok) it2.next()).getV()).f87263a);
            }
            ReleaseConfig.ResourceManifest resourceManifest = this.newResourceManifest;
            ArrayList arrayList5 = new ArrayList();
            for (ReleaseConfig.Split split : resourceManifest) {
                ReleaseConfig.Split split2 = split;
                if (arrayList4.contains(split2) && getSkipped().contains(split2)) {
                    arrayList5.add(split);
                }
            }
            JSONObject jSONObject = new JSONObject(p0.g(new Pair("dir", this.tempWriter.getDirName()), new Pair("resource_manifest", new ReleaseConfig.ResourceManifest(arrayList5).toJSON())));
            LogInstrumentation.d(UpdateTask.TAG, "Saved resources " + arrayList5);
            this.this$0.setInPersistentState(ApplicationManager.StateKey.SAVED_RESOURCE_UPDATE, jSONObject);
        }

        public final void setCopied(@NotNull List<ReleaseConfig.Split> list) {
            list.getClass();
            this.copied = list;
        }

        public final void setFutures(@NotNull List<? extends Future<Result<Pair<ReleaseConfig.Split, TempWriter>>>> list) {
            list.getClass();
            this.futures = list;
        }

        public final void setSkipped(@NotNull List<ReleaseConfig.Split> list) {
            list.getClass();
            this.skipped = list;
        }

        public final void start() {
            LogInstrumentation.d(UpdateTask.TAG, "Starting resource update task with resources " + this.newResources);
            List<ReleaseConfig.Split> list = this.newResources;
            UpdateTask updateTask = this.this$0;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(UpdateTask.INSTANCE.doAsync(new d(0, this, (ReleaseConfig.Split) it.next(), updateTask)));
            }
            setFutures(arrayList);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result;", "V", "", "Error", "Ok", "Lin/juspay/airborne/ota/UpdateTask$Result$Error;", "Lin/juspay/airborne/ota/UpdateTask$Result$Ok;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Result<V> {

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004\u0004\u0005\u0006\u0007B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Error;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result;", "()V", "CustomError", "HttpError", "HttpNoBody", "ParseError", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static class Error<V> implements Result<V> {

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Error$CustomError;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result$Error;", APIConstants.BIN_INFO_ERROR_MESSAGE, "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class CustomError<V> extends Error<V> {

                @NotNull
                private final String msg;

                public CustomError(@NotNull String str) {
                    str.getClass();
                    this.msg = str;
                }

                public static /* synthetic */ CustomError copy$default(CustomError customError, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = customError.msg;
                    }
                    return customError.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMsg() {
                    return this.msg;
                }

                @NotNull
                public final CustomError<V> copy(@NotNull String msg) {
                    msg.getClass();
                    return new CustomError<>(msg);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof CustomError) && Intrinsics.e(this.msg, ((CustomError) other).msg);
                }

                @NotNull
                public final String getMsg() {
                    return this.msg;
                }

                public int hashCode() {
                    return this.msg.hashCode();
                }

                @NotNull
                public String toString() {
                    return l.t(new StringBuilder("CustomError(msg="), this.msg, ')');
                }
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Error$HttpError;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result$Error;", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "getResponse", "()Lokhttp3/Response;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class HttpError<V> extends Error<V> {

                @NotNull
                private final Response response;

                public HttpError(@NotNull Response response) {
                    response.getClass();
                    this.response = response;
                }

                public static /* synthetic */ HttpError copy$default(HttpError httpError, Response response, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        response = httpError.response;
                    }
                    return httpError.copy(response);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Response getResponse() {
                    return this.response;
                }

                @NotNull
                public final HttpError<V> copy(@NotNull Response response) {
                    response.getClass();
                    return new HttpError<>(response);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof HttpError) && Intrinsics.e(this.response, ((HttpError) other).response);
                }

                @NotNull
                public final Response getResponse() {
                    return this.response;
                }

                public int hashCode() {
                    return this.response.hashCode();
                }

                @NotNull
                public String toString() {
                    return "HttpError(response=" + this.response + ')';
                }
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Error$HttpNoBody;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result$Error;", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "getResponse", "()Lokhttp3/Response;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class HttpNoBody<V> extends Error<V> {

                @NotNull
                private final Response response;

                public HttpNoBody(@NotNull Response response) {
                    response.getClass();
                    this.response = response;
                }

                public static /* synthetic */ HttpNoBody copy$default(HttpNoBody httpNoBody, Response response, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        response = httpNoBody.response;
                    }
                    return httpNoBody.copy(response);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Response getResponse() {
                    return this.response;
                }

                @NotNull
                public final HttpNoBody<V> copy(@NotNull Response response) {
                    response.getClass();
                    return new HttpNoBody<>(response);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof HttpNoBody) && Intrinsics.e(this.response, ((HttpNoBody) other).response);
                }

                @NotNull
                public final Response getResponse() {
                    return this.response;
                }

                public int hashCode() {
                    return this.response.hashCode();
                }

                @NotNull
                public String toString() {
                    return "HttpNoBody(response=" + this.response + ')';
                }
            }

            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\t\u001a\u00060\u0004j\u0002`\u0005HÆ\u0003J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Error$ParseError;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result$Error;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getE", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ParseError<V> extends Error<V> {

                @NotNull
                private final Exception e;

                public ParseError(@NotNull Exception exc) {
                    exc.getClass();
                    this.e = exc;
                }

                public static /* synthetic */ ParseError copy$default(ParseError parseError, Exception exc, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        exc = parseError.e;
                    }
                    return parseError.copy(exc);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Exception getE() {
                    return this.e;
                }

                @NotNull
                public final ParseError<V> copy(@NotNull Exception e2) {
                    e2.getClass();
                    return new ParseError<>(e2);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ParseError) && Intrinsics.e(this.e, ((ParseError) other).e);
                }

                @NotNull
                public final Exception getE() {
                    return this.e;
                }

                public int hashCode() {
                    return this.e.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ParseError(e=" + this.e + ')';
                }
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Result$Ok;", "V", "Lin/juspay/airborne/ota/UpdateTask$Result;", "v", "(Ljava/lang/Object;)V", "getV", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lin/juspay/airborne/ota/UpdateTask$Result$Ok;", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Ok<V> implements Result<V> {
            private final V v;

            public Ok(V v) {
                this.v = v;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ok copy$default(Ok ok, Object obj, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    obj = ok.v;
                }
                return ok.copy(obj);
            }

            public final V component1() {
                return this.v;
            }

            @NotNull
            public final Ok<V> copy(V v) {
                return new Ok<>(v);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ok) && Intrinsics.e(this.v, ((Ok) other).v);
            }

            public final V getV() {
                return this.v;
            }

            public int hashCode() {
                V v = this.v;
                if (v == null) {
                    return 0;
                }
                return v.hashCode();
            }

            @NotNull
            public String toString() {
                return l.s(new StringBuilder("Ok(v="), this.v, ')');
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Stage;", "", "(Ljava/lang/String;I)V", "INITIALIZING", "FETCHING_RC", "DOWNLOADING_UPDATES", "INSTALLING", "LAZY_DOWNLOADING", "FINISHED", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Stage {
        INITIALIZING,
        FETCHING_RC,
        DOWNLOADING_UPDATES,
        INSTALLING,
        LAZY_DOWNLOADING,
        FINISHED
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update;", "", "Error", "Package", "Lin/juspay/airborne/ota/UpdateTask$Update$Error;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Update {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update$Error;", "Lin/juspay/airborne/ota/UpdateTask$Update;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Error implements Update {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "Lin/juspay/airborne/ota/UpdateTask$Update;", "Failed", "Finished", RegionUtil.REGION_STRING_NA, "Lin/juspay/airborne/ota/UpdateTask$Update$Package$Failed;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package$Finished;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package$NA;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public interface Package extends Update {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update$Package$Failed;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Failed implements Package {

                @NotNull
                public static final Failed INSTANCE = new Failed();

                private Failed() {
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update$Package$Finished;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "tempWriter", "Lin/juspay/airborne/services/TempWriter;", "(Lin/juspay/airborne/services/TempWriter;)V", "getTempWriter", "()Lin/juspay/airborne/services/TempWriter;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Finished implements Package {

                @NotNull
                private final TempWriter tempWriter;

                public Finished(@NotNull TempWriter tempWriter) {
                    tempWriter.getClass();
                    this.tempWriter = tempWriter;
                }

                @NotNull
                public final TempWriter getTempWriter() {
                    return this.tempWriter;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateTask$Update$Package$NA;", "Lin/juspay/airborne/ota/UpdateTask$Update$Package;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class NA implements Package {

                @NotNull
                public static final NA INSTANCE = new NA();

                private NA() {
                }
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Stage.values().length];
            try {
                iArr[Stage.INITIALIZING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Stage.FETCHING_RC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Stage.DOWNLOADING_UPDATES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Stage.INSTALLING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Stage.LAZY_DOWNLOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Stage.FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UpdateTask(@NotNull String str, @NotNull FileProviderService fileProviderService, ReleaseConfig releaseConfig, @NotNull Object obj, @NotNull TrackerCallback trackerCallback, @NotNull NetUtils netUtils, Map<String, String> map, LazyDownloadCallback lazyDownloadCallback, boolean z, @NotNull Context context) {
        ReleaseConfig.Config config;
        ReleaseConfig.PackageManifest pkg;
        ReleaseConfig.Config config2;
        ReleaseConfig.Config config3;
        str.getClass();
        fileProviderService.getClass();
        obj.getClass();
        trackerCallback.getClass();
        netUtils.getClass();
        context.getClass();
        this.releaseConfigUrl = str;
        this.fileProviderService = fileProviderService;
        this.localReleaseConfig = releaseConfig;
        this.fileLock = obj;
        this.tracker = trackerCallback;
        this.netUtils = netUtils;
        this.lazyDownloadCallback = lazyDownloadCallback;
        this.fromAirborne = z;
        this.ctx = context;
        this.updateUUID = androidx.compose.ui.unit.a.g();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.trackers = copyOnWriteArrayList;
        this.waitQueue = new ArrayBlockingQueue(256);
        this.currentStage = Stage.INITIALIZING;
        this.currentStageStartTime = System.currentTimeMillis();
        ReleaseConfig releaseConfig2 = this.localReleaseConfig;
        this.releaseConfigTimeout = ((releaseConfig2 == null || (config3 = releaseConfig2.getConfig()) == null) ? Constants.INSTANCE.getDEFAULT_CONFIG() : config3).getReleaseConfigTimeout();
        this.initTime = System.currentTimeMillis();
        this.updateTimedOut = new AtomicBoolean(false);
        this.resourceDownloadStatus = ResourceUpdateStatus.RESOURCES_DOWNLOADING;
        ReleaseConfig releaseConfig3 = this.localReleaseConfig;
        this.packageTimeout = ((releaseConfig3 == null || (config2 = releaseConfig3.getConfig()) == null) ? Constants.INSTANCE.getDEFAULT_CONFIG() : config2).getBootTimeout();
        this.currentResult = UpdateResult.NA.INSTANCE;
        this.onFinishWaitTask = new WaitTask();
        Pair pair = new Pair("x-os-version", Build.VERSION.RELEASE);
        Pair pair2 = new Pair("x-airborne-version", INSTANCE.getSDKVersion(context));
        ReleaseConfig releaseConfig4 = this.localReleaseConfig;
        String version = null;
        Pair pair3 = new Pair("x-release-config-version", String.valueOf(releaseConfig4 != null ? releaseConfig4.getVersion() : null));
        ReleaseConfig releaseConfig5 = this.localReleaseConfig;
        Pair pair4 = new Pair("x-package-version", (releaseConfig5 == null || (pkg = releaseConfig5.getPkg()) == null) ? null : pkg.getVersion());
        ReleaseConfig releaseConfig6 = this.localReleaseConfig;
        if (releaseConfig6 != null && (config = releaseConfig6.getConfig()) != null) {
            version = config.getVersion();
        }
        this.defaultHeaders = p0.i(pair, pair2, pair3, pair4, new Pair("x-config-version", version));
        copyOnWriteArrayList.add(trackerCallback);
        Set setEntrySet = new TreeMap(map == null ? p0.c() : map).entrySet();
        setEntrySet.getClass();
        this.defaultHeaders.put("x-dimension", CollectionsKt.b0(setEntrySet, ";", null, null, new Function1<Map.Entry<String, String>, CharSequence>() { // from class: in.juspay.airborne.ota.UpdateTask$headersString$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull Map.Entry<String, String> entry) {
                entry.getClass();
                return entry.getKey() + '=' + entry.getValue();
            }
        }, 30));
    }

    private final void awaitCompletion(Stage stage, long timeoutMillis) throws ExecutionException, InterruptedException, TimeoutException {
        UpdateTask updateTask;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogInstrumentation.d(TAG, "awaitCompletion: awaiting " + stage.name() + " for " + timeoutMillis + "ms");
        WaitTask waitTask = new WaitTask();
        Pair<WaitTask, Stage> pair = new Pair<>(waitTask, stage);
        boolean zOffer = this.waitQueue.offer(pair);
        if (!zOffer) {
            LogInstrumentation.e(TAG, "Failed to enqueue!");
        }
        if (this.currentStage.ordinal() > stage.ordinal() || this.currentStage == Stage.FINISHED) {
            if (zOffer) {
                this.waitQueue.remove(pair);
            }
            waitTask.complete();
        }
        try {
            waitTask.get(timeoutMillis, TimeUnit.MILLISECONDS);
            updateTask = this;
        } catch (TimeoutException e2) {
            if (stage != Stage.DOWNLOADING_UPDATES) {
                throw e2;
            }
            this.resourceDownloadStatus = ResourceUpdateStatus.RESOURCES_TIMEDOUT;
            ResourceUpdateTask resourceUpdateTask = this.resourceUpdate;
            updateTask = this;
            setCurrentResult$default(updateTask, null, null, null, resourceUpdateTask != null ? resourceUpdateTask.installDownloadedResources() : null, 7, null);
            Future<Update.Package> future = updateTask.packageUpdate;
            if (future == null || !future.isDone()) {
                throw e2;
            }
        }
        updateTask.logTimeTaken(jCurrentTimeMillis, "awaitCompletion: " + stage.name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean copyFile(TempWriter tempWriter, String source, String dest) {
        return tempWriter.copyToMain(source, dest);
    }

    private final boolean copyFilesAsync(TempWriter tempWriter, String dest) {
        String[] list = tempWriter.list();
        if (list != null) {
            if (list.length == 0) {
                return true;
            }
            ArrayList arrayList = new ArrayList(list.length);
            for (String str : list) {
                arrayList.add(INSTANCE.doAsync(new d(2, tempWriter, str, dest)));
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((Boolean) ((Future) it.next()).get());
            }
            if (arrayList2.isEmpty()) {
                return true;
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.e((Boolean) it2.next(), Boolean.TRUE)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean copyFilesAsync$lambda$28$lambda$25$lambda$24(TempWriter tempWriter, String str, String str2) {
        tempWriter.getClass();
        str.getClass();
        str2.getClass();
        return Boolean.valueOf(tempWriter.copyToMain(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<Unit> downloadFile(TempWriter tempWriter, URL url, String filePathToSaveIn) throws JSONException {
        Result<Unit> error;
        LogInstrumentation.d(TAG, "downloadFile " + url);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = url.toString();
        string.getClass();
        Result resultFetch$default = fetch$default(this, string, true, false, 0, 12, null);
        if (resultFetch$default instanceof Result.Ok) {
            try {
                ResponseBody responseBody = (ResponseBody) ((Pair) ((Result.Ok) resultFetch$default).getV()).b;
                if (Thread.interrupted()) {
                    LogInstrumentation.d(TAG, "Cancelled before writing: " + filePathToSaveIn);
                    return new Result.Error();
                }
                byte[] bArrBytes = responseBody.bytes();
                if (this.fromAirborne) {
                    bArrBytes.getClass();
                } else {
                    byte[] bArrVerifyFileForHyperSDK = this.fileProviderService.getHyperFileUtil().verifyFileForHyperSDK(bArrBytes, filePathToSaveIn);
                    if (bArrVerifyFileForHyperSDK != null) {
                        bArrBytes = bArrVerifyFileForHyperSDK;
                    }
                    bArrBytes.getClass();
                }
                if (tempWriter.write(filePathToSaveIn, bArrBytes)) {
                    LogInstrumentation.d(TAG, "File " + filePathToSaveIn + " written to disk");
                    error = new Result.Ok<>(Unit.f87273a);
                } else {
                    LogInstrumentation.e(TAG, "Write to disk failed while downloading: " + filePathToSaveIn);
                    error = new Result.Error<>();
                }
            } catch (Exception e2) {
                LogInstrumentation.e(TAG, "Error downloading file " + filePathToSaveIn, e2);
                INSTANCE.closeQuietly((Closeable) ((Pair) ((Result.Ok) resultFetch$default).getV()).f87263a);
                trackFileWriteError(filePathToSaveIn, e2);
                error = new Result.Error<>();
            }
        } else {
            error = new Result.Error<>();
        }
        logTimeTaken(jCurrentTimeMillis, filePathToSaveIn);
        return error;
    }

    private final Update.Package downloadLazyPackageUpdate(ReleaseConfig.PackageManifest fetched, TempWriter tempWriter, kotlin.jvm.functions.c downloadCallback) throws JSONException {
        ReleaseConfig releaseConfig = this.localReleaseConfig;
        ReleaseConfig.PackageManifest pkg = releaseConfig != null ? releaseConfig.getPkg() : null;
        if (!fetched.getLazy().isEmpty()) {
            List<ReleaseConfig.Split> lazy = fetched.getLazy();
            if (!(lazy instanceof Collection) || !lazy.isEmpty()) {
                Iterator<T> it = lazy.iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.e(((ReleaseConfig.Split) it.next()).isDownloaded(), Boolean.TRUE)) {
                        JSONObject jSONObjectPut = new JSONObject().put("package_version", fetched.getVersion());
                        jSONObjectPut.getClass();
                        trackInfo("lazy_package_update_download_started", jSONObjectPut);
                        LogInstrumentation.d(TAG, "Trying to download lazy splits of the new app version " + fetched.getVersion() + FilenameUtils.EXTENSION_SEPARATOR);
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            List<ReleaseConfig.Split> importantSplits = pkg != null ? pkg.getImportantSplits() : null;
                            if (importantSplits == null) {
                                importantSplits = EmptyList.f87280a;
                            }
                            List<ReleaseConfig.Split> list = importantSplits;
                            List<ReleaseConfig.Split> lazy2 = pkg != null ? pkg.getLazy() : null;
                            if (lazy2 == null) {
                                lazy2 = EmptyList.f87280a;
                            }
                            ArrayList arrayListJ0 = CollectionsKt.j0(lazy2, list);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : arrayListJ0) {
                                if (Intrinsics.e(((ReleaseConfig.Split) obj).isDownloaded(), Boolean.TRUE)) {
                                    arrayList.add(obj);
                                }
                            }
                            List difference = INSTANCE.setDifference(fetched.getLazy(), arrayList);
                            LogInstrumentation.d(TAG, "Downloading lazy splits: " + difference);
                            TempWriter tempWriterNewTempWriter = tempWriter == null ? this.fileProviderService.newTempWriter(Constants.PACKAGE_DIR_NAME) : tempWriter;
                            for (ReleaseConfig.Split split : CollectionsKt.Y(fetched.getLazy(), CollectionsKt.I0(arrayList))) {
                                Boolean bool = Boolean.TRUE;
                                split.setDownloaded(bool);
                                tempWriterNewTempWriter.getClass();
                                downloadCallback.invoke(tempWriterNewTempWriter, split.getFilePath(), bool);
                            }
                            if (difference.isEmpty()) {
                                JSONObject jSONObjectPut2 = new JSONObject().put("lazy_package_splits_download", "lazy no new splits available");
                                jSONObjectPut2.getClass();
                                trackInfo("lazy_package_update_info", jSONObjectPut2);
                            } else {
                                LogInstrumentation.d(TAG, "Starting lazy split downloads.");
                                List list2 = difference;
                                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(INSTANCE.doAsync(new c((ReleaseConfig.Split) it2.next(), this, tempWriterNewTempWriter, downloadCallback, 0)));
                                }
                                LogInstrumentation.d(TAG, "Awaiting split downloads.");
                                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    arrayList3.add((Result) ((Future) it3.next()).get());
                                }
                                if (!arrayList3.isEmpty()) {
                                    Iterator it4 = arrayList3.iterator();
                                    while (it4.hasNext()) {
                                        if (((Result) it4.next()) instanceof Result.Error) {
                                            LogInstrumentation.d(TAG, "Failed to download some lazy splits.");
                                            JSONObject jSONObjectPut3 = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, APIConstants.FAILURE).put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "Failed to download some lazy splits");
                                            jSONObjectPut3.getClass();
                                            trackInfo("lazy_package_download_result", jSONObjectPut3);
                                            return Update.Package.Failed.INSTANCE;
                                        }
                                    }
                                }
                                JSONObject jSONObjectPut4 = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, "SUCCESS").put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "lazy");
                                jSONObjectPut4.getClass();
                                trackInfo("lazy_package_download_result", jSONObjectPut4);
                                logTimeTaken(jCurrentTimeMillis, "Downloaded new lazy package splits");
                            }
                            tempWriterNewTempWriter.getClass();
                            return new Update.Package.Finished(tempWriterNewTempWriter);
                        } catch (Exception e2) {
                            LogInstrumentation.d(TAG, "An exception occurred during lazy package update.");
                            trackException$default(this, "lazy_package_update_error", e2, null, 4, null);
                            return Update.Package.Failed.INSTANCE;
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectPut5 = new JSONObject().put("package_splits_download", "No updates in app");
        jSONObjectPut5.getClass();
        trackInfo("lazy_package_update_info", jSONObjectPut5);
        LogInstrumentation.d(TAG, "No updates in app for lazy.");
        return Update.Package.NA.INSTANCE;
    }

    public static /* synthetic */ Update.Package downloadLazyPackageUpdate$default(UpdateTask updateTask, ReleaseConfig.PackageManifest packageManifest, TempWriter tempWriter, kotlin.jvm.functions.c cVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            tempWriter = null;
        }
        return updateTask.downloadLazyPackageUpdate(packageManifest, tempWriter, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result downloadLazyPackageUpdate$lambda$21$lambda$20(ReleaseConfig.Split split, UpdateTask updateTask, TempWriter tempWriter, kotlin.jvm.functions.c cVar) throws JSONException {
        Result<Unit> resultDownloadFile;
        split.getClass();
        updateTask.getClass();
        cVar.getClass();
        if (Intrinsics.e(split.isDownloaded(), Boolean.TRUE)) {
            resultDownloadFile = new Result.Ok<>(Unit.f87273a);
        } else {
            tempWriter.getClass();
            resultDownloadFile = updateTask.downloadFile(tempWriter, split.getUrl(), split.getFilePath());
        }
        tempWriter.getClass();
        cVar.invoke(tempWriter, split.getFilePath(), Boolean.valueOf(resultDownloadFile instanceof Result.Ok));
        return resultDownloadFile;
    }

    private final void downloadLazySplits(TempWriter tw, final ReleaseConfig.PackageManifest pkg, final boolean pkgLoaded) throws JSONException {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Update.Package packageDownloadLazyPackageUpdate = downloadLazyPackageUpdate(pkg, tw, new kotlin.jvm.functions.c() { // from class: in.juspay.airborne.ota.UpdateTask$downloadLazySplits$updateResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public final void invoke(@NotNull TempWriter tempWriter, @NotNull String str, boolean z) {
                Object next;
                tempWriter.getClass();
                str.getClass();
                if (pkgLoaded) {
                    Iterator<T> it = pkg.getLazy().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.e(((ReleaseConfig.Split) next).getFilePath(), str));
                    ReleaseConfig.Split split = (ReleaseConfig.Split) next;
                    boolean z2 = false;
                    if (split != null ? Intrinsics.e(split.isDownloaded(), Boolean.TRUE) : false) {
                        this.incrementLazyDownloadCount(atomicInteger, pkg, str, true);
                    } else {
                        if (z && this.copyFile(tempWriter, str, "app/package")) {
                            z2 = true;
                        }
                        if (z2 && split != null) {
                            split.setDownloaded(Boolean.TRUE);
                        }
                        this.incrementLazyDownloadCount(atomicInteger, pkg, str, z2);
                    }
                    if (atomicInteger.get() % 5 == 0) {
                        this.writePackageManifest(pkg);
                    }
                }
            }

            @Override // kotlin.jvm.functions.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((TempWriter) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                return Unit.f87273a;
            }
        });
        if (pkgLoaded && (packageDownloadLazyPackageUpdate instanceof Update.Package.Finished)) {
            writePackageManifest(pkg);
            trackPackageUpdateResult(new Result.Ok(pkg.getVersion()), jCurrentTimeMillis);
        }
        if (pkgLoaded) {
            return;
        }
        if ((packageDownloadLazyPackageUpdate instanceof Update.Package.Finished) || (packageDownloadLazyPackageUpdate instanceof Update.Package.NA)) {
            saveDownloadedPackages(packageDownloadLazyPackageUpdate, pkg);
        }
    }

    private final Update.Package downloadPackageUpdate(ReleaseConfig.PackageManifest fetched) throws JSONException {
        List<ReleaseConfig.Split> importantSplits;
        ReleaseConfig releaseConfig = this.localReleaseConfig;
        ReleaseConfig.PackageManifest pkg = releaseConfig != null ? releaseConfig.getPkg() : null;
        if (Intrinsics.e(pkg != null ? pkg.getVersion() : null, fetched.getVersion())) {
            JSONObject jSONObjectPut = new JSONObject().put("package_splits_download", "No updates in app");
            jSONObjectPut.getClass();
            trackInfo("important_package_update_info", jSONObjectPut);
            LogInstrumentation.d(TAG, "No updates in app.");
            return Update.Package.NA.INSTANCE;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("package_version", fetched.getVersion());
        jSONObjectPut2.getClass();
        trackInfo("package_update_download_started", jSONObjectPut2);
        LogInstrumentation.d(TAG, "New app version " + fetched.getVersion() + " available, trying to download update.");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Companion companion = INSTANCE;
            List<ReleaseConfig.Split> importantSplits2 = fetched.getImportantSplits();
            if (pkg == null || (importantSplits = pkg.getImportantSplits()) == null) {
                importantSplits = EmptyList.f87280a;
            }
            List difference = companion.setDifference(importantSplits2, importantSplits);
            LogInstrumentation.d(TAG, "Downloading important splits: " + difference);
            TempWriter tempWriterNewTempWriter = this.fileProviderService.newTempWriter(Constants.PACKAGE_DIR_NAME);
            if (difference.isEmpty()) {
                JSONObject jSONObjectPut3 = new JSONObject().put("important_package_splits_download", "important no new splits available");
                jSONObjectPut3.getClass();
                trackInfo("important_package_update_info", jSONObjectPut3);
            } else {
                LogInstrumentation.d(TAG, "Starting important split downloads.");
                List list = difference;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(INSTANCE.doAsync(new e((ReleaseConfig.Split) it.next(), this, tempWriterNewTempWriter)));
                }
                LogInstrumentation.d(TAG, "Awaiting split downloads.");
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((Result) ((Future) it2.next()).get());
                }
                if (!arrayList2.isEmpty()) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        if (((Result) it3.next()) instanceof Result.Error) {
                            LogInstrumentation.d(TAG, "Failed to download some important splits.");
                            JSONObject jSONObjectPut4 = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, APIConstants.FAILURE).put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "Failed to download some important splits");
                            jSONObjectPut4.getClass();
                            trackInfo("important_package_download_result", jSONObjectPut4);
                            return Update.Package.Failed.INSTANCE;
                        }
                    }
                }
                JSONObject jSONObjectPut5 = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, "SUCCESS").put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "important");
                jSONObjectPut5.getClass();
                trackInfo("important_package_download_result", jSONObjectPut5);
                logTimeTaken(jCurrentTimeMillis, "Downloaded new important package splits");
            }
            tempWriterNewTempWriter.getClass();
            return new Update.Package.Finished(tempWriterNewTempWriter);
        } catch (Exception e2) {
            LogInstrumentation.d(TAG, "An exception occurred during important package update.");
            trackException$default(this, "important_package_update_error", e2, null, 4, null);
            return Update.Package.Failed.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result downloadPackageUpdate$lambda$14$lambda$13(ReleaseConfig.Split split, UpdateTask updateTask, TempWriter tempWriter) {
        split.getClass();
        updateTask.getClass();
        if (Intrinsics.e(split.isDownloaded(), Boolean.TRUE)) {
            return new Result.Ok(Unit.f87273a);
        }
        tempWriter.getClass();
        return updateTask.downloadFile(tempWriter, split.getUrl(), split.getFilePath());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    private final Result<Pair<Response, ResponseBody>> fetch(String url, boolean retryEnabled, boolean noCache, int tryCnt) throws JSONException {
        String str;
        Map<String, String> map = this.defaultHeaders;
        if (noCache) {
            try {
                map.put("cache-control", "no-cache");
            } catch (IOException e2) {
                e = e2;
                str = url;
                LogInstrumentation.e(TAG, "Error in fetch " + str, e);
                if (e instanceof InterruptedIOException) {
                    return new Result.Error();
                }
                trackFetchIOError(str, e);
                return (tryCnt < 1 || !retryEnabled) ? new Result.Error() : fetch(str, true, noCache, tryCnt + 1);
            }
        }
        str = url;
        try {
            Response responseDoGet = this.netUtils.doGet(str, map, null, null, null);
            int iCode = responseDoGet.getCode();
            ResponseBody responseBodyBody = responseDoGet.getBody();
            if (iCode != 200) {
                LogInstrumentation.e(TAG, "Error in fetch " + str + " code = " + iCode);
                trackFetchHttpError(responseDoGet);
                responseDoGet.close();
                return new Result.Error.HttpError(responseDoGet);
            }
            if (responseBodyBody != null) {
                return new Result.Ok(new Pair(responseDoGet, responseBodyBody));
            }
            LogInstrumentation.e(TAG, "Error in fetch " + str + " body = null");
            trackFetchHttpError(responseDoGet);
            responseDoGet.close();
            return new Result.Error.HttpNoBody(responseDoGet);
        } catch (IOException e3) {
            e = e3;
            LogInstrumentation.e(TAG, "Error in fetch " + str, e);
            if (e instanceof InterruptedIOException) {
                return new Result.Error();
            }
            trackFetchIOError(str, e);
            if (tryCnt < 1) {
            }
        }
    }

    public static /* synthetic */ Result fetch$default(UpdateTask updateTask, String str, boolean z, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return updateTask.fetch(str, z, z2, i2);
    }

    private final ReleaseConfig fetchReleaseConfig() throws JSONException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Result<Pair<Response, ResponseBody>> resultFetch$default = fetch$default(this, this.releaseConfigUrl, false, true, 0, 10, null);
        if (!(resultFetch$default instanceof Result.Ok)) {
            if (resultFetch$default instanceof Result.Error) {
                trackReleaseConfigFetchResult(resultFetch$default, jCurrentTimeMillis);
                return null;
            }
            p.j();
            return null;
        }
        byte[] bArrBytes = ((ResponseBody) ((Pair) ((Result.Ok) resultFetch$default).getV()).b).bytes();
        bArrBytes.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        try {
            Object objM268deSerializeIoAF18A = ReleaseConfig.INSTANCE.m268deSerializeIoAF18A(new String(bArrBytes, charset));
            kotlin.l.b(objM268deSerializeIoAF18A);
            ReleaseConfig releaseConfig = (ReleaseConfig) objM268deSerializeIoAF18A;
            trackReleaseConfigFetchResult(resultFetch$default, jCurrentTimeMillis);
            return releaseConfig;
        } catch (Exception e2) {
            LogInstrumentation.e(TAG, "Failed to parse release config " + Log.getStackTraceString(e2));
            trackReleaseConfigFetchResult(new Result.Error.ParseError(e2), jCurrentTimeMillis);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLazyDownloadCount(AtomicInteger count, ReleaseConfig.PackageManifest pkg, String filePath, boolean downloadResult) {
        LazyDownloadCallback lazyDownloadCallback;
        LazyDownloadCallback lazyDownloadCallback2 = this.lazyDownloadCallback;
        if (downloadResult) {
            if (lazyDownloadCallback2 != null) {
                lazyDownloadCallback2.fileInstalled(filePath, true);
            }
            if (count.incrementAndGet() != pkg.getLazy().size() || (lazyDownloadCallback = this.lazyDownloadCallback) == null) {
                return;
            }
            lazyDownloadCallback.lazySplitsInstalled(true);
            return;
        }
        if (lazyDownloadCallback2 != null) {
            lazyDownloadCallback2.fileInstalled(filePath, false);
        }
        LazyDownloadCallback lazyDownloadCallback3 = this.lazyDownloadCallback;
        if (lazyDownloadCallback3 != null) {
            lazyDownloadCallback3.lazySplitsInstalled(false);
        }
        count.set(pkg.getLazy().size() + 1);
    }

    private final boolean installPackageUpdate(Update.Package update, ReleaseConfig.PackageManifest pkg, long startTime) throws JSONException {
        if (Intrinsics.e(update, Update.Package.Failed.INSTANCE)) {
            trackPackageUpdateResult(new Result.Error(), startTime);
            return false;
        }
        if (Intrinsics.e(update, Update.Package.NA.INSTANCE)) {
            JSONObject jSONObjectPut = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, "No package update available").put("time_taken", System.currentTimeMillis() - startTime);
            jSONObjectPut.getClass();
            trackInfo(LogKey.PACKAGE_UPDATE_RESULT, jSONObjectPut);
            LogInstrumentation.d(TAG, "Application is up to-date!");
            return false;
        }
        if (!(update instanceof Update.Package.Finished)) {
            p.j();
            return false;
        }
        Iterator<T> it = pkg.getLazy().iterator();
        while (it.hasNext()) {
            ((ReleaseConfig.Split) it.next()).setDownloaded(Boolean.FALSE);
        }
        return movePackageUpdate(((Update.Package.Finished) update).getTempWriter(), pkg, startTime);
    }

    private final JSONObject loadPersistentState() throws JSONException {
        try {
            String fromFile = this.fileProviderService.readFromFile("app/state.json");
            fromFile.getClass();
            return fromFile.length() == 0 ? new JSONObject() : new JSONObject(fromFile);
        } catch (JSONException e2) {
            trackException$default(this, "persistent_state_load_failed", e2, null, 4, null);
            savePersistentState(new JSONObject());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTimeTaken(long startTime, String label) {
    }

    public static /* synthetic */ void logTimeTaken$default(UpdateTask updateTask, long j2, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        updateTask.logTimeTaken(j2, str);
    }

    private final boolean movePackageUpdate(TempWriter tw, ReleaseConfig.PackageManifest pkg, long startTime) throws JSONException {
        boolean zWritePackageManifest;
        boolean zCopyFilesAsync = copyFilesAsync(tw, "app/package");
        if (zCopyFilesAsync) {
            LogInstrumentation.d(TAG, "Copied important splits.");
        }
        boolean z = false;
        if (zCopyFilesAsync) {
            Iterator<T> it = pkg.getImportant().iterator();
            while (it.hasNext()) {
                ((ReleaseConfig.Split) it.next()).setDownloaded(Boolean.TRUE);
            }
            zWritePackageManifest = writePackageManifest(pkg);
        } else {
            zWritePackageManifest = false;
        }
        if (zWritePackageManifest) {
            LogInstrumentation.d(TAG, "Wrote package manifest.");
        }
        if (zCopyFilesAsync && zWritePackageManifest) {
            z = true;
        }
        if (!z) {
            LogInstrumentation.e(TAG, "An error occurred while installing the important package splits.");
            trackPackageUpdateResult(new Result.Error.CustomError(!zCopyFilesAsync ? "important splits package copy failed" : "release config write failed"), startTime);
            return z;
        }
        LogInstrumentation.d(TAG, "Installed new important package version: " + pkg.getVersion());
        trackPackageUpdateResult(new Result.Ok(pkg.getVersion()), startTime);
        return z;
    }

    private final void onComplete(Stage completedStage) throws ExecutionException, JSONException, InterruptedException {
        if (completedStage.ordinal() >= this.currentStage.ordinal()) {
            Stage stage = this.currentStage;
            Stage stage2 = Stage.FINISHED;
            if (stage != stage2) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.currentStageStartTime;
                this.currentStageStartTime = System.currentTimeMillis();
                LogInstrumentation.d(TAG, "Ended stage: " + completedStage.name() + SafeJsonPrimitive.NULL_CHAR + jCurrentTimeMillis + "ms");
                switch (WhenMappings.$EnumSwitchMapping$0[completedStage.ordinal()]) {
                    case 1:
                        stage2 = Stage.FETCHING_RC;
                        break;
                    case 2:
                        stage2 = Stage.DOWNLOADING_UPDATES;
                        break;
                    case 3:
                        stage2 = Stage.INSTALLING;
                        break;
                    case 4:
                        stage2 = Stage.LAZY_DOWNLOADING;
                        break;
                    case 5:
                    case 6:
                        break;
                    default:
                        p.j();
                        return;
                }
                this.currentStage = stage2;
                LogInstrumentation.d(TAG, "Reached stage: " + this.currentStage.name());
                int size = this.waitQueue.size();
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        if (this.currentStage == Stage.FINISHED) {
                            while (!this.waitQueue.isEmpty()) {
                                Pair<WaitTask, Stage> pairPoll = this.waitQueue.poll();
                                if (pairPoll != null) {
                                    ((WaitTask) pairPoll.f87263a).complete();
                                }
                            }
                            trackEnd();
                            JSONObject jSONObjectLoadPersistentState = loadPersistentState();
                            Function2<? super UpdateResult, ? super JSONObject, Unit> function2 = this.onFinish;
                            if (function2 != null) {
                                function2.invoke(this.currentResult, jSONObjectLoadPersistentState);
                            }
                            this.onFinishWaitTask.complete();
                            Future<Unit> future = this.resourceSaveFuture;
                            if (future == null) {
                                return;
                            }
                            future.get();
                            return;
                        }
                        return;
                    }
                    Pair<WaitTask, Stage> pairPoll2 = this.waitQueue.poll();
                    if (pairPoll2 != null) {
                        WaitTask waitTask = (WaitTask) pairPoll2.f87263a;
                        if (((Stage) pairPoll2.b).ordinal() <= completedStage.ordinal()) {
                            waitTask.complete();
                        } else {
                            this.waitQueue.offer(pairPoll2);
                        }
                    }
                    size = i2;
                }
            }
        }
        LogInstrumentation.d(TAG, "Received completion of stage " + completedStage.name() + " even though current stage is" + this.currentStage.name() + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject readPersistentState(ApplicationManager.StateKey key) {
        LogInstrumentation.d(TAG, "readPersistentState: " + key.name());
        JSONObject jSONObjectOptJSONObject = loadPersistentState().optJSONObject(key.name());
        LogInstrumentation.d(TAG, "readPersistentState exit");
        return jSONObjectOptJSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeFromPersistentState(ApplicationManager.StateKey key) throws JSONException {
        JSONObject jSONObjectLoadPersistentState = loadPersistentState();
        jSONObjectLoadPersistentState.remove(key.name());
        savePersistentState(jSONObjectLoadPersistentState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1(UpdateTask updateTask) throws ExecutionException, JSONException, InterruptedException, IOException {
        updateTask.getClass();
        updateTask.runInternal();
        return Unit.f87273a;
    }

    private final void runInternal() throws ExecutionException, JSONException, InterruptedException, IOException {
        ReleaseConfig.Config config;
        final ReleaseConfig releaseConfig;
        ReleaseConfig.PackageManifest pkg;
        boolean zBooleanValue;
        ReleaseConfig.Config config2;
        ReleaseConfig.PackageManifest pkg2;
        ReleaseConfig.PackageManifest pkg3;
        UpdateTask updateTask = this;
        ReleaseConfig releaseConfigFetchReleaseConfig = updateTask.fetchReleaseConfig();
        boolean z = false;
        if (releaseConfigFetchReleaseConfig == null) {
            updateTask.currentResult = UpdateResult.Error.RCFetchError.INSTANCE;
            updateTask.onComplete(Stage.INSTALLING);
        } else {
            updateTask.updateTimeouts(releaseConfigFetchReleaseConfig);
            updateTask.onComplete(Stage.FETCHING_RC);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Companion companion = INSTANCE;
            updateTask.packageUpdate = companion.doAsync(new com.airbnb.lottie.e(4, updateTask, releaseConfigFetchReleaseConfig));
            ReleaseConfig releaseConfig2 = updateTask.localReleaseConfig;
            ResourceUpdateTask resourceUpdateTask = new ResourceUpdateTask(updateTask, releaseConfig2 != null ? releaseConfig2.getResources() : null, releaseConfigFetchReleaseConfig.getResources());
            updateTask.resourceUpdate = resourceUpdateTask;
            resourceUpdateTask.start();
            String version = releaseConfigFetchReleaseConfig.getVersion();
            ReleaseConfig releaseConfig3 = updateTask.localReleaseConfig;
            if (!Intrinsics.e(version, releaseConfig3 != null ? releaseConfig3.getVersion() : null) && updateTask.writeRCVersion(releaseConfigFetchReleaseConfig.getVersion())) {
                JSONObject jSONObjectPut = new JSONObject().put("new_rc_version", releaseConfigFetchReleaseConfig.getVersion());
                jSONObjectPut.getClass();
                updateTask.trackInfo("rc_version_updated", jSONObjectPut);
                LogInstrumentation.d(TAG, "RC Version updated.");
            }
            String version2 = releaseConfigFetchReleaseConfig.getConfig().getVersion();
            ReleaseConfig releaseConfig4 = updateTask.localReleaseConfig;
            if (Intrinsics.e(version2, (releaseConfig4 == null || (config2 = releaseConfig4.getConfig()) == null) ? null : config2.getVersion()) || !updateTask.writeConfig(releaseConfigFetchReleaseConfig.getConfig())) {
                config = null;
            } else {
                ReleaseConfig.Config config3 = releaseConfigFetchReleaseConfig.getConfig();
                setCurrentResult$default(updateTask, releaseConfigFetchReleaseConfig.getVersion(), config3, null, null, 12, null);
                JSONObject jSONObjectPut2 = new JSONObject().put("new_config_version", releaseConfigFetchReleaseConfig.getConfig().getVersion());
                jSONObjectPut2.getClass();
                updateTask.trackInfo("config_updated", jSONObjectPut2);
                LogInstrumentation.d(TAG, "Config updated.");
                config = config3;
            }
            Future<Update.Package> future = updateTask.packageUpdate;
            final Update.Package r1 = future != null ? future.get() : null;
            ResourceUpdateTask resourceUpdateTask2 = updateTask.resourceUpdate;
            if (resourceUpdateTask2 != null) {
                resourceUpdateTask2.awaitResourceUpdates();
            }
            updateTask.onComplete(Stage.DOWNLOADING_UPDATES);
            if (updateTask.updateTimedOut.get()) {
                releaseConfig = releaseConfigFetchReleaseConfig;
                if (r1 != null && releaseConfig.getPkg().getLazy().isEmpty()) {
                    updateTask.saveDownloadedPackages(r1, releaseConfig.getPkg());
                }
                pkg = null;
                zBooleanValue = false;
            } else {
                LogInstrumentation.d(TAG, "Installing package as updateTimedout is false");
                releaseConfig = releaseConfigFetchReleaseConfig;
                updateTask = this;
                Object obj = companion.doAsync(new Callable() { // from class: in.juspay.airborne.ota.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return UpdateTask.runInternal$lambda$4(r1, this, releaseConfig, jCurrentTimeMillis);
                    }
                }).get();
                obj.getClass();
                zBooleanValue = ((Boolean) obj).booleanValue();
                pkg = zBooleanValue ? releaseConfig.getPkg() : null;
            }
            ResourceUpdateTask resourceUpdateTask3 = updateTask.resourceUpdate;
            ReleaseConfig.ResourceManifest resourceManifestInstallDownloadedResources = resourceUpdateTask3 != null ? resourceUpdateTask3.installDownloadedResources() : null;
            ResourceUpdateTask resourceUpdateTask4 = updateTask.resourceUpdate;
            if (resourceUpdateTask4 != null) {
                resourceUpdateTask4.completeResourceDownload();
            }
            updateTask.onComplete(Stage.INSTALLING);
            updateTask.setCurrentResult(releaseConfig.getVersion(), config, pkg, resourceManifestInstallDownloadedResources);
            z = updateTask.updateTimedOut.get() || !zBooleanValue;
            if (r1 instanceof Update.Package.Finished) {
                LogInstrumentation.d(TAG, "Starting lazy splits download of new pkg version " + releaseConfig.getPkg().getVersion());
                updateTask.downloadLazySplits(((Update.Package.Finished) r1).getTempWriter(), releaseConfig.getPkg(), z ^ true);
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder("Starting lazy splits download of current pkg version ");
            ReleaseConfig releaseConfig5 = updateTask.localReleaseConfig;
            sb.append((releaseConfig5 == null || (pkg3 = releaseConfig5.getPkg()) == null) ? null : pkg3.getVersion());
            LogInstrumentation.d(TAG, sb.toString());
            ReleaseConfig releaseConfig6 = updateTask.localReleaseConfig;
            if (releaseConfig6 != null && (pkg2 = releaseConfig6.getPkg()) != null) {
                updateTask.downloadLazySplits(null, pkg2, true);
            }
        }
        updateTask.onComplete(Stage.LAZY_DOWNLOADING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Update.Package runInternal$lambda$2(UpdateTask updateTask, ReleaseConfig releaseConfig) {
        updateTask.getClass();
        return updateTask.downloadPackageUpdate(releaseConfig.getPkg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean runInternal$lambda$4(Update.Package r0, UpdateTask updateTask, ReleaseConfig releaseConfig, long j2) {
        updateTask.getClass();
        if (r0 != null) {
            return Boolean.valueOf(updateTask.installPackageUpdate(r0, releaseConfig.getPkg(), j2));
        }
        return null;
    }

    private final void saveDownloadedPackages(Update.Package update, ReleaseConfig.PackageManifest pkg) throws JSONException {
        if (update instanceof Update.Package.Finished) {
            Iterator<T> it = pkg.getLazy().iterator();
            while (it.hasNext()) {
                ((ReleaseConfig.Split) it.next()).setDownloaded(Boolean.TRUE);
            }
            JSONObject jSONObject = new JSONObject(p0.g(new Pair("dir", ((Update.Package.Finished) update).getTempWriter().getDirName()), new Pair("package_manifest", pkg.toJSON())));
            LogInstrumentation.d(TAG, "Saved resources " + pkg);
            setInPersistentState(ApplicationManager.StateKey.SAVED_PACKAGE_UPDATE, jSONObject);
        }
    }

    private final void savePersistentState(JSONObject state) throws JSONException {
        try {
            FileProviderService fileProviderService = this.fileProviderService;
            Context context = this.ctx;
            String string = state == null ? state.toString() : JSONObjectInstrumentation.toString(state);
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileProviderService.updateFile(context, "app/state.json", bytes);
        } catch (Exception e2) {
            JSONObject jSONObjectPut = new JSONObject().put("state", state);
            jSONObjectPut.getClass();
            trackException("persistent_state_save_failed", e2, jSONObjectPut);
        }
    }

    private final void setCurrentResult(String version, ReleaseConfig.Config config, ReleaseConfig.PackageManifest pkg, ReleaseConfig.ResourceManifest resources) {
        ReleaseConfig releaseConfig;
        ReleaseConfig releaseConfig2;
        ReleaseConfig releaseConfig3;
        if (config == null && pkg == null && resources == null) {
            return;
        }
        try {
            UpdateResult updateResult = this.currentResult;
            UpdateResult.Ok ok = updateResult instanceof UpdateResult.Ok ? (UpdateResult.Ok) updateResult : null;
            ReleaseConfig releaseConfig4 = ok != null ? ok.getReleaseConfig() : null;
            if (version == null) {
                version = releaseConfig4 != null ? releaseConfig4.getVersion() : null;
                if (version == null && ((releaseConfig3 = this.localReleaseConfig) == null || (version = releaseConfig3.getVersion()) == null)) {
                    version = "1";
                }
            }
            if (config == null) {
                config = releaseConfig4 != null ? releaseConfig4.getConfig() : null;
                if (config == null && ((releaseConfig2 = this.localReleaseConfig) == null || (config = releaseConfig2.getConfig()) == null)) {
                    config = Constants.INSTANCE.getDEFAULT_CONFIG();
                }
            }
            if (pkg == null) {
                pkg = releaseConfig4 != null ? releaseConfig4.getPkg() : null;
                if (pkg == null) {
                    ReleaseConfig releaseConfig5 = this.localReleaseConfig;
                    pkg = releaseConfig5 != null ? releaseConfig5.getPkg() : null;
                    pkg.getClass();
                }
            }
            if (resources == null) {
                resources = releaseConfig4 != null ? releaseConfig4.getResources() : null;
                if (resources == null && ((releaseConfig = this.localReleaseConfig) == null || (resources = releaseConfig.getResources()) == null)) {
                    resources = Constants.INSTANCE.getDEFAULT_RESOURCES();
                }
            }
            this.currentResult = new UpdateResult.Ok(new ReleaseConfig(version, config, pkg, resources));
        } catch (NullPointerException unused) {
            this.currentResult = UpdateResult.Error.Unknown.INSTANCE;
        }
    }

    public static /* synthetic */ void setCurrentResult$default(UpdateTask updateTask, String str, ReleaseConfig.Config config, ReleaseConfig.PackageManifest packageManifest, ReleaseConfig.ResourceManifest resourceManifest, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            config = null;
        }
        if ((i2 & 4) != 0) {
            packageManifest = null;
        }
        if ((i2 & 8) != 0) {
            resourceManifest = null;
        }
        updateTask.setCurrentResult(str, config, packageManifest, resourceManifest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInPersistentState(ApplicationManager.StateKey key, JSONObject value) throws JSONException {
        JSONObject jSONObjectLoadPersistentState = loadPersistentState();
        try {
            jSONObjectLoadPersistentState.put(key.name(), value);
            savePersistentState(jSONObjectLoadPersistentState);
        } catch (JSONException e2) {
            LogInstrumentation.e("Update Task", "Persistent state write failed " + jSONObjectLoadPersistentState);
            JSONObject jSONObjectPut = new JSONObject().put(PayU3DS2Constants.KEY, key).put("value", value);
            jSONObjectPut.getClass();
            trackException("persistent_state_set_failed", e2, jSONObjectPut);
        }
    }

    private final void trackEnd() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("time_taken", System.currentTimeMillis() - this.initTime);
        jSONObjectPut.getClass();
        trackInfo("end", jSONObjectPut);
    }

    private final void trackError(String key, JSONObject value) throws JSONException {
        trackGeneric("error", key, value);
    }

    private final void trackException(String key, Exception e2, JSONObject value) throws JSONException {
        JSONObject jSONObjectPut = value.put("error", e2.getMessage()).put("stack_trace", Log.getStackTraceString(e2));
        jSONObjectPut.getClass();
        trackError(key, jSONObjectPut);
    }

    public static /* synthetic */ void trackException$default(UpdateTask updateTask, String str, Exception exc, JSONObject jSONObject, int i2, Object obj) throws JSONException {
        if ((i2 & 4) != 0) {
            jSONObject = new JSONObject();
        }
        updateTask.trackException(str, exc, jSONObject);
    }

    private final void trackFetchHttpError(Response response) throws JSONException {
        String strUtf8;
        InputStream inputStreamByteStream;
        ResponseBody responseBodyBody = response.getBody();
        if (responseBodyBody == null || (inputStreamByteStream = responseBodyBody.byteStream()) == null || (strUtf8 = INSTANCE.utf8(inputStreamByteStream)) == null) {
            strUtf8 = "null";
        }
        JSONObject jSONObjectPut = new JSONObject().put(PaymentConstants.URL, response.getRequest().getUrl().getUrl()).put("status", response.getCode()).put(com.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY, strUtf8);
        jSONObjectPut.getClass();
        trackError("fetch_failed", jSONObjectPut);
    }

    private final void trackFetchIOError(String url, IOException e2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(PaymentConstants.URL, url);
        jSONObjectPut.getClass();
        trackException("fetch_failed", e2, jSONObjectPut);
    }

    private final void trackFileWriteError(String fileName, Exception e2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("file_name", fileName);
        jSONObjectPut.getClass();
        trackException("file_write_failed", e2, jSONObjectPut);
    }

    private final void trackGeneric(String level, String key, JSONObject value) throws JSONException {
        for (TrackerCallback trackerCallback : this.trackers) {
            JSONObject jSONObjectPut = value.put("app_update_id", this.updateUUID);
            jSONObjectPut.getClass();
            trackerCallback.track("lifecycle", LogSubCategory.LifeCycle.HYPER_OTA, level, LABEL, key, jSONObjectPut);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackInfo(String key, JSONObject value) throws JSONException {
        trackGeneric("info", key, value);
    }

    private final void trackInit() throws JSONException {
        ReleaseConfig.PackageManifest pkg;
        ReleaseConfig.Config config;
        JSONObject jSONObject = new JSONObject();
        ReleaseConfig releaseConfig = this.localReleaseConfig;
        String version = null;
        JSONObject jSONObjectPut = jSONObject.put("config_version", (releaseConfig == null || (config = releaseConfig.getConfig()) == null) ? null : config.getVersion());
        ReleaseConfig releaseConfig2 = this.localReleaseConfig;
        if (releaseConfig2 != null && (pkg = releaseConfig2.getPkg()) != null) {
            version = pkg.getVersion();
        }
        jSONObjectPut.put("package_version", version);
        trackInfo("init with local config versions", jSONObject);
    }

    private final void trackPackageUpdateResult(Result<String> updateResult, long startTime) throws JSONException {
        Pair pair;
        if (updateResult instanceof Result.Ok) {
            pair = new Pair(((Result.Ok) updateResult).getV(), null);
        } else {
            pair = updateResult instanceof Result.Error.CustomError ? new Pair(null, ((Result.Error.CustomError) updateResult).getMsg()) : new Pair(null, "Reason unknown");
        }
        JSONObject jSONObject = new JSONObject();
        Object obj = pair.f87263a;
        if (obj != null) {
            jSONObject.put(APIConstants.PAYMENT_API_RESULT, "SUCCESS").put("package_version", obj);
        } else {
            jSONObject.put(APIConstants.PAYMENT_API_RESULT, "FAILED");
        }
        Object obj2 = pair.b;
        if (((String) obj2) != null) {
            jSONObject.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, obj2);
        }
        JSONObject jSONObjectPut = jSONObject.put("time_taken", System.currentTimeMillis() - startTime);
        jSONObjectPut.getClass();
        trackInfo(LogKey.PACKAGE_UPDATE_RESULT, jSONObjectPut);
    }

    private final void trackReleaseConfigFetchResult(Result<Pair<Response, ResponseBody>> fetchResult, long startTime) throws JSONException {
        Object objValueOf;
        String message;
        if (fetchResult instanceof Result.Ok) {
            objValueOf = Integer.valueOf(((Response) ((Pair) ((Result.Ok) fetchResult).getV()).f87263a).getCode());
        } else if (fetchResult instanceof Result.Error.HttpError) {
            objValueOf = Integer.valueOf(((Result.Error.HttpError) fetchResult).getResponse().getCode());
        } else {
            objValueOf = fetchResult instanceof Result.Error.HttpNoBody ? Integer.valueOf(((Result.Error.HttpNoBody) fetchResult).getResponse().getCode()) : "-1";
        }
        if (fetchResult instanceof Result.Error.HttpError) {
            message = ((Result.Error.HttpError) fetchResult).getResponse().getMessage();
        } else if (fetchResult instanceof Result.Error.HttpNoBody) {
            message = "HTTP_NO_BODY";
        } else {
            message = fetchResult instanceof Result.Error.ParseError ? ((Result.Error.ParseError) fetchResult).getE().getMessage() : null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("release_config_url", this.releaseConfigUrl).put("status", objValueOf).put("time_taken", System.currentTimeMillis() - startTime);
        if (message != null) {
            jSONObjectPut.put("error", message);
        }
        if (fetchResult instanceof Result.Error.ParseError) {
            jSONObjectPut.put("stack_trace", Log.getStackTraceString(((Result.Error.ParseError) fetchResult).getE()));
        }
        jSONObjectPut.getClass();
        trackInfo("release_config_fetch", jSONObjectPut);
    }

    private final void updateTimeouts(ReleaseConfig fetchedReleaseConfig) {
        this.releaseConfigTimeout = fetchedReleaseConfig.getConfig().getReleaseConfigTimeout();
        this.packageTimeout = fetchedReleaseConfig.getConfig().getBootTimeout();
    }

    private final boolean waitForStage(Stage stage, long timeout) throws ExecutionException, InterruptedException {
        try {
            awaitCompletion(stage, timeout);
        } catch (TimeoutException unused) {
            if (this.currentStage.ordinal() < stage.ordinal() + 1) {
                this.updateTimedOut.set(true);
                LogInstrumentation.d(TAG, "Timeout waiting for " + stage.name());
                return false;
            }
        }
        return true;
    }

    private final boolean writeConfig(ReleaseConfig.Config config) {
        JSONObject json = config.toJSON();
        String string = json == null ? json.toString() : JSONObjectInstrumentation.toString(json);
        string.getClass();
        return writeManifest(Constants.CONFIG_FILE_NAME, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean writeManifest(String fileName, String text) {
        boolean zUpdateFile;
        LogInstrumentation.d(TAG, "writing manifest " + fileName);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.fileLock) {
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            bytes.getClass();
            zUpdateFile = this.fileProviderService.updateFile(this.ctx, "app/" + fileName, bytes);
        }
        logTimeTaken(jCurrentTimeMillis, w.k("writeManifest ", fileName));
        return zUpdateFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean writePackageManifest(ReleaseConfig.PackageManifest packageManifest) {
        JSONObject json = packageManifest.toJSON();
        String string = json == null ? json.toString() : JSONObjectInstrumentation.toString(json);
        string.getClass();
        return writeManifest(Constants.PACKAGE_MANIFEST_FILE_NAME, string);
    }

    private final boolean writeRCVersion(String rcVersion) {
        return writeManifest(Constants.RC_VERSION_FILE_NAME, rcVersion);
    }

    @NotNull
    public final UpdateResult await(@NotNull TrackerCallback tracker) {
        tracker.getClass();
        if (!this.trackers.contains(tracker)) {
            this.trackers.add(tracker);
        }
        if (!waitForStage(Stage.FETCHING_RC, this.releaseConfigTimeout)) {
            return UpdateResult.ReleaseConfigFetchTimeout.INSTANCE;
        }
        if (waitForStage(Stage.DOWNLOADING_UPDATES, this.packageTimeout)) {
            return !waitForStage(Stage.INSTALLING, 10000L) ? UpdateResult.Error.Unknown.INSTANCE : this.currentResult;
        }
        UpdateResult updateResult = this.currentResult;
        return new UpdateResult.PackageUpdateTimeout(updateResult instanceof UpdateResult.Ok ? ((UpdateResult.Ok) updateResult).getReleaseConfig() : null);
    }

    public final void awaitOnFinish$airborne_release() throws ExecutionException, InterruptedException {
        this.onFinishWaitTask.get();
    }

    public final ReleaseConfig.PackageManifest copyTempPkg() throws JSONException {
        ApplicationManager.StateKey stateKey = ApplicationManager.StateKey.SAVED_PACKAGE_UPDATE;
        JSONObject persistentState = readPersistentState(stateKey);
        if (persistentState != null) {
            LogInstrumentation.d(TAG, "Found saved pkg " + persistentState + FilenameUtils.EXTENSION_SEPARATOR);
            try {
                TempWriter tempWriterReOpenTempWriter = this.fileProviderService.reOpenTempWriter(persistentState.getString("dir"));
                ReleaseConfig.Companion companion = ReleaseConfig.INSTANCE;
                JSONObject jSONObject = persistentState.getJSONObject("package_manifest");
                jSONObject.getClass();
                ReleaseConfig.PackageManifest packageManifestPackageFromJSON = companion.packageFromJSON(jSONObject);
                tempWriterReOpenTempWriter.getClass();
                if (!movePackageUpdate(tempWriterReOpenTempWriter, packageManifestPackageFromJSON, System.currentTimeMillis())) {
                    return null;
                }
                removeFromPersistentState(stateKey);
                return packageManifestPackageFromJSON;
            } catch (Exception e2) {
                removeFromPersistentState(ApplicationManager.StateKey.SAVED_RESOURCE_UPDATE);
                trackException$default(this, "saved_resources_corrupted", e2, null, 4, null);
            }
        }
        return null;
    }

    @NotNull
    public final String getUpdateUUID() {
        return this.updateUUID;
    }

    public final void run(@NotNull Function2<? super UpdateResult, ? super JSONObject, Unit> onFinish) throws ExecutionException, JSONException, InterruptedException {
        onFinish.getClass();
        trackInit();
        Stage stage = this.currentStage;
        Stage stage2 = Stage.INITIALIZING;
        if (stage == stage2) {
            this.onFinish = onFinish;
            this.initTime = System.currentTimeMillis();
            onComplete(stage2);
            INSTANCE.doAsync(new f(this, 1));
        }
    }

    public final void updateReleaseConfig(ReleaseConfig newConfig) {
        if (newConfig != null) {
            this.localReleaseConfig = newConfig;
            this.releaseConfigTimeout = newConfig.getConfig().getReleaseConfigTimeout();
            this.packageTimeout = newConfig.getConfig().getBootTimeout();
            this.defaultHeaders.put("x-release-config-version", newConfig.getVersion());
            this.defaultHeaders.put("x-package-version", newConfig.getPkg().getVersion());
            this.defaultHeaders.put("x-config-version", newConfig.getConfig().getVersion());
        }
    }

    public /* synthetic */ UpdateTask(String str, FileProviderService fileProviderService, ReleaseConfig releaseConfig, Object obj, TrackerCallback trackerCallback, NetUtils netUtils, Map map, LazyDownloadCallback lazyDownloadCallback, boolean z, Context context, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fileProviderService, releaseConfig, obj, trackerCallback, netUtils, (i2 & 64) != 0 ? null : map, lazyDownloadCallback, (i2 & 256) != 0 ? true : z, context);
    }
}

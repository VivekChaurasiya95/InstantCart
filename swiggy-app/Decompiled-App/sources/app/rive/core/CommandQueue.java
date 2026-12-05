package app.rive.core;

import android.graphics.SurfaceTexture;
import androidx.annotation.Keep;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import app.rive.Fit;
import app.rive.RiveDrawToBufferException;
import app.rive.RiveFileException;
import app.rive.RiveLog;
import app.rive.ViewModelInstanceSource;
import app.rive.ViewModelSource;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import defpackage.w;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.f;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 É\u00022\u00020\u0001:\u0004É\u0002Ê\u0002B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u001f¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0004\b1\u00100J\u001f\u00102\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0004\b2\u00100J\u001f\u00103\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0004\b3\u00100J\u001e\u00109\u001a\u0002062\u0006\u00105\u001a\u000204H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010:\u001a\u000206H\u0001¢\u0006\u0004\b;\u0010<J\u0018\u0010?\u001a\u00020\n2\u0006\u0010:\u001a\u000206ø\u0001\u0001¢\u0006\u0004\b=\u0010>J!\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0@2\u0006\u0010:\u001a\u000206H\u0086@ø\u0001\u0001¢\u0006\u0004\bA\u0010BJ%\u0010E\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0@H\u0001¢\u0006\u0004\bE\u0010FJ!\u0010J\u001a\b\u0012\u0004\u0012\u00020\b0@2\u0006\u0010H\u001a\u00020GH\u0086@ø\u0001\u0001¢\u0006\u0004\bI\u0010BJ%\u0010K\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0@H\u0001¢\u0006\u0004\bK\u0010FJ!\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0@2\u0006\u0010:\u001a\u000206H\u0086@ø\u0001\u0001¢\u0006\u0004\bL\u0010BJ%\u0010N\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0@H\u0001¢\u0006\u0004\bN\u0010FJ)\u0010R\u001a\b\u0012\u0004\u0012\u00020\b0@2\u0006\u0010:\u001a\u0002062\u0006\u0010O\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0004\bP\u0010QJ%\u0010S\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0@H\u0001¢\u0006\u0004\bS\u0010FJ)\u0010V\u001a\b\u0012\u0004\u0012\u00020T0@2\u0006\u0010:\u001a\u0002062\u0006\u0010O\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0004\bU\u0010QJ%\u0010X\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020T0@H\u0001¢\u0006\u0004\bX\u0010FJ!\u0010[\u001a\b\u0012\u0004\u0012\u00020Y0@2\u0006\u0010:\u001a\u000206H\u0086@ø\u0001\u0001¢\u0006\u0004\bZ\u0010BJ%\u0010]\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020Y0@H\u0001¢\u0006\u0004\b]\u0010FJ\u0018\u0010`\u001a\u00020G2\u0006\u0010:\u001a\u000206ø\u0001\u0001¢\u0006\u0004\b^\u0010_J \u0010d\u001a\u00020G2\u0006\u0010:\u001a\u0002062\u0006\u0010a\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\bb\u0010cJ\u0018\u0010f\u001a\u00020\n2\u0006\u0010H\u001a\u00020Gø\u0001\u0001¢\u0006\u0004\be\u0010>J\u0018\u0010i\u001a\u00020g2\u0006\u0010H\u001a\u00020Gø\u0001\u0001¢\u0006\u0004\bh\u0010_J \u0010k\u001a\u00020g2\u0006\u0010H\u001a\u00020G2\u0006\u0010a\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\bj\u0010cJ\u0018\u0010n\u001a\u00020\n2\u0006\u0010l\u001a\u00020gø\u0001\u0001¢\u0006\u0004\bm\u0010>J \u0010r\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\u0006\u0010p\u001a\u00020oø\u0001\u0001¢\u0006\u0004\bq\u0010<J\u0017\u0010s\u001a\u00020\n2\u0006\u0010l\u001a\u00020gH\u0001¢\u0006\u0004\bs\u0010>J \u0010x\u001a\u00020u2\u0006\u0010:\u001a\u0002062\u0006\u0010\t\u001a\u00020tø\u0001\u0001¢\u0006\u0004\bv\u0010wJ\u0018\u0010{\u001a\u00020\n2\u0006\u0010y\u001a\u00020uø\u0001\u0001¢\u0006\u0004\bz\u0010>J \u0010}\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\u0006\u0010y\u001a\u00020uø\u0001\u0001¢\u0006\u0004\b|\u0010<J,\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0085\u0001\u001a\u00020\u007f2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b\u0084\u0001\u0010QJ4\u0010\u0087\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J,\u0010\u008b\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\bø\u0001\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J%\u0010\u008d\u0001\u001a\u00020\b2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b\u008c\u0001\u0010QJ4\u0010\u008e\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\bH\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J-\u0010\u0093\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\b\u0010\u0080\u0001\u001a\u00030\u0090\u0001ø\u0001\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J&\u0010\u0095\u0001\u001a\u00030\u0090\u00012\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b\u0094\u0001\u0010QJ5\u0010\u0096\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\b\u0010\u0080\u0001\u001a\u00030\u0090\u0001H\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J,\u0010\u0099\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\bø\u0001\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u008a\u0001J%\u0010\u009b\u0001\u001a\u00020\b2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b\u009a\u0001\u0010QJ4\u0010\u009c\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\bH\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u008f\u0001J.\u0010\u009f\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\t\b\u0001\u0010\u0080\u0001\u001a\u00020\"ø\u0001\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J%\u0010¡\u0001\u001a\u00020\"2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b \u0001\u0010QJ6\u0010¢\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0080\u0001\u001a\u00020\"H\u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001J\"\u0010¥\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bø\u0001\u0001¢\u0006\u0005\b¤\u0001\u00100J+\u0010¦\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\bH\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¬\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\b\u0010©\u0001\u001a\u00030¨\u0001ø\u0001\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001J-\u0010±\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\b\u0010®\u0001\u001a\u00030\u00ad\u0001ø\u0001\u0001¢\u0006\u0006\b¯\u0001\u0010°\u0001J+\u0010³\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0006\u0010H\u001a\u00020Gø\u0001\u0001¢\u0006\u0006\b²\u0001\u0010°\u0001J%\u0010µ\u0001\u001a\u00020\"2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\bH\u0086@ø\u0001\u0001¢\u0006\u0005\b´\u0001\u0010QJ#\u0010·\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0007\u0010¶\u0001\u001a\u00020\"H\u0001¢\u0006\u0006\b·\u0001\u0010¸\u0001J5\u0010½\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\"2\u0007\u0010º\u0001\u001a\u00020uø\u0001\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J,\u0010¿\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010º\u0001\u001a\u00020uø\u0001\u0001¢\u0006\u0006\b¾\u0001\u0010°\u0001J,\u0010Á\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\"ø\u0001\u0001¢\u0006\u0006\bÀ\u0001\u0010\u009e\u0001J,\u0010Ã\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010º\u0001\u001a\u00020uø\u0001\u0001¢\u0006\u0006\bÂ\u0001\u0010°\u0001J5\u0010È\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020u2\u0006\u0010~\u001a\u00020\b2\u0007\u0010Ä\u0001\u001a\u00020\"2\u0007\u0010Å\u0001\u001a\u00020\"ø\u0001\u0001¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J!\u0010Ê\u0001\u001a\u00030\u00ad\u00012\u0006\u00105\u001a\u000204H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\bÉ\u0001\u00108J#\u0010Ë\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0001¢\u0006\u0005\bË\u0001\u0010<J!\u0010Ì\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0005\bÌ\u0001\u00100J\u001c\u0010Î\u0001\u001a\u00020\n2\b\u0010®\u0001\u001a\u00030\u00ad\u0001ø\u0001\u0001¢\u0006\u0005\bÍ\u0001\u0010>J%\u0010Ñ\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b2\b\u0010®\u0001\u001a\u00030\u00ad\u0001ø\u0001\u0001¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0017\u0010Ò\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b¢\u0006\u0005\bÒ\u0001\u0010\fJ!\u0010Õ\u0001\u001a\u00030Ó\u00012\u0006\u00105\u001a\u000204H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\bÔ\u0001\u00108J#\u0010×\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\b\u0010Ö\u0001\u001a\u00030Ó\u0001H\u0001¢\u0006\u0005\b×\u0001\u0010<J!\u0010Ø\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0005\bØ\u0001\u00100J\u001c\u0010Ú\u0001\u001a\u00020\n2\b\u0010Ö\u0001\u001a\u00030Ó\u0001ø\u0001\u0001¢\u0006\u0005\bÙ\u0001\u0010>J%\u0010Ü\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b2\b\u0010Ö\u0001\u001a\u00030Ó\u0001ø\u0001\u0001¢\u0006\u0006\bÛ\u0001\u0010Ð\u0001J\u0017\u0010Ý\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b¢\u0006\u0005\bÝ\u0001\u0010\fJ!\u0010à\u0001\u001a\u00030Þ\u00012\u0006\u00105\u001a\u000204H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\bß\u0001\u00108J#\u0010â\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\b\u0010á\u0001\u001a\u00030Þ\u0001H\u0001¢\u0006\u0005\bâ\u0001\u0010<J!\u0010ã\u0001\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\bH\u0001¢\u0006\u0005\bã\u0001\u00100J\u001c\u0010å\u0001\u001a\u00020\n2\b\u0010á\u0001\u001a\u00030Þ\u0001ø\u0001\u0001¢\u0006\u0005\bä\u0001\u0010>J%\u0010ç\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b2\b\u0010á\u0001\u001a\u00030Þ\u0001ø\u0001\u0001¢\u0006\u0006\bæ\u0001\u0010Ð\u0001J\u0017\u0010è\u0001\u001a\u00020\n2\u0006\u0010a\u001a\u00020\b¢\u0006\u0005\bè\u0001\u0010\fJR\u0010ò\u0001\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\b\u0010ê\u0001\u001a\u00030é\u00012\u0007\u0010ë\u0001\u001a\u00020\u007f2\u0007\u0010ì\u0001\u001a\u00020\u007f2\u0007\u0010í\u0001\u001a\u00020\"2\u0007\u0010î\u0001\u001a\u00020\u007f2\u0007\u0010ï\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\bð\u0001\u0010ñ\u0001JR\u0010ô\u0001\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\b\u0010ê\u0001\u001a\u00030é\u00012\u0007\u0010ë\u0001\u001a\u00020\u007f2\u0007\u0010ì\u0001\u001a\u00020\u007f2\u0007\u0010í\u0001\u001a\u00020\"2\u0007\u0010î\u0001\u001a\u00020\u007f2\u0007\u0010ï\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\bó\u0001\u0010ñ\u0001JR\u0010ö\u0001\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\b\u0010ê\u0001\u001a\u00030é\u00012\u0007\u0010ë\u0001\u001a\u00020\u007f2\u0007\u0010ì\u0001\u001a\u00020\u007f2\u0007\u0010í\u0001\u001a\u00020\"2\u0007\u0010î\u0001\u001a\u00020\u007f2\u0007\u0010ï\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\bõ\u0001\u0010ñ\u0001JR\u0010ø\u0001\u001a\u00020\n2\u0006\u0010l\u001a\u00020g2\b\u0010ê\u0001\u001a\u00030é\u00012\u0007\u0010ë\u0001\u001a\u00020\u007f2\u0007\u0010ì\u0001\u001a\u00020\u007f2\u0007\u0010í\u0001\u001a\u00020\"2\u0007\u0010î\u0001\u001a\u00020\u007f2\u0007\u0010ï\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\b÷\u0001\u0010ñ\u0001J.\u0010ü\u0001\u001a\u00020\n2\u0006\u0010H\u001a\u00020G2\u0006\u0010'\u001a\u00020\u001f2\t\b\u0002\u0010ù\u0001\u001a\u00020\u007fø\u0001\u0001¢\u0006\u0006\bú\u0001\u0010û\u0001J\u001a\u0010þ\u0001\u001a\u00020\n2\u0006\u0010H\u001a\u00020Gø\u0001\u0001¢\u0006\u0005\bý\u0001\u0010>J@\u0010\u0082\u0002\u001a\u00020\n2\u0006\u0010H\u001a\u00020G2\u0006\u0010l\u001a\u00020g2\u0006\u0010'\u001a\u00020\u001f2\b\u0010ê\u0001\u001a\u00030é\u00012\t\b\u0002\u0010ÿ\u0001\u001a\u00020\"ø\u0001\u0001¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J[\u0010\u0086\u0002\u001a\u00020\n2\u0006\u0010H\u001a\u00020G2\u0006\u0010l\u001a\u00020g2\u0006\u0010'\u001a\u00020\u001f2\u0007\u0010\u0083\u0002\u001a\u0002042\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\n\b\u0002\u0010ê\u0001\u001a\u00030é\u00012\t\b\u0002\u0010ÿ\u0001\u001a\u00020\"ø\u0001\u0001¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J\u001a\u0010\u0088\u0002\u001a\u00020\n2\u0007\u0010\u0087\u0002\u001a\u00020*H\u0002¢\u0006\u0005\b\u0088\u0002\u0010>J\u0019\u0010\u008c\u0002\u001a\u00030\u0089\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002JU\u0010\u0093\u0002\u001a\u00020\n\"\u0005\b\u0000\u0010\u008d\u00022\u0006\u0010-\u001a\u00020*2\u0006\u0010y\u001a\u00020u2\u0007\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00028\u00002\u0015\u0010\u0090\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008f\u00020\u008e\u0002H\u0002ø\u0001\u0001¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\"\u0010\u0096\u0002\u001a\u00020\n2\u000e\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020\n0\u0094\u0002H\u0002¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J4\u0010\u009a\u0002\u001a\u00028\u0000\"\u0007\b\u0000\u0010\u008d\u0002\u0018\u00012\u0016\b\u0004\u0010\u0099\u0002\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0\u0098\u0002H\u0082H¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009c\u0002R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u009d\u0002R\u0018\u0010\u0087\u0002\u001a\u00030\u009e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u009f\u0002R\u001a\u0010¡\u0002\u001a\u00030 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001e\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020g0\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R#\u0010¦\u0002\u001a\t\u0012\u0004\u0012\u00020g0¥\u00028\u0006¢\u0006\u0010\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002R%\u0010ª\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u007f0\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010¤\u0002R*\u0010«\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u007f0\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\b«\u0002\u0010§\u0002\u001a\u0006\b¬\u0002\u0010©\u0002R%\u0010\u00ad\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010¤\u0002R*\u0010®\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\b®\u0002\u0010§\u0002\u001a\u0006\b¯\u0002\u0010©\u0002R&\u0010°\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0090\u00010\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010¤\u0002R+\u0010±\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0090\u00010\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\b±\u0002\u0010§\u0002\u001a\u0006\b²\u0002\u0010©\u0002R%\u0010³\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010¤\u0002R*\u0010´\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\b´\u0002\u0010§\u0002\u001a\u0006\bµ\u0002\u0010©\u0002R%\u0010¶\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\"0\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010¤\u0002R*\u0010·\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\"0\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\b·\u0002\u0010§\u0002\u001a\u0006\b¸\u0002\u0010©\u0002R%\u0010¹\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\n0\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010¤\u0002R*\u0010º\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\n0\u008f\u00020¥\u00028\u0006¢\u0006\u0010\n\u0006\bº\u0002\u0010§\u0002\u001a\u0006\b»\u0002\u0010©\u0002R,\u0010¿\u0002\u001a\u0017\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0005\u0012\u00030¾\u00020½\u00020¼\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u0018\u0010Â\u0002\u001a\u00030Á\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0002\u0010Ã\u0002R\u0017\u0010Æ\u0002\u001a\u00020\"8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Å\u0002R\u0018\u0010Ç\u0002\u001a\u00030\u0090\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0002\u0010È\u0002\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006Ë\u0002"}, d2 = {"Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RefCounted;", "Lapp/rive/core/RenderContext;", "renderContext", "Lapp/rive/core/CommandQueueBridge;", "bridge", "<init>", "(Lapp/rive/core/RenderContext;Lapp/rive/core/CommandQueueBridge;)V", "", "source", "", "acquire", "(Ljava/lang/String;)V", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "release", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ljava/lang/AutoCloseable;", "withLifecycle", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lapp/rive/core/FrameTicker;", "ticker", "beginPolling", "(Landroidx/lifecycle/Lifecycle;Lapp/rive/core/FrameTicker;Lkotlin/coroutines/d;)Ljava/lang/Object;", "pollMessages", "()V", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Lapp/rive/core/RiveSurface;", "createRiveSurface", "(Landroid/graphics/SurfaceTexture;)Lapp/rive/core/RiveSurface;", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "createImageSurface", "(II)Lapp/rive/core/RiveSurface;", "surface", "destroyRiveSurface", "(Lapp/rive/core/RiveSurface;)V", "", "createRiveRenderTarget", "(II)J", "requestID", "error", "onFileError", "(JLjava/lang/String;)V", "onArtboardError", "onStateMachineError", "onViewModelInstanceError", "", "bytes", "Lapp/rive/core/FileHandle;", "loadFile-xVnc2tA", "([BLkotlin/coroutines/d;)Ljava/lang/Object;", "loadFile", "fileHandle", "onFileLoaded", "(JJ)V", "deleteFile-dJ1Evnk", "(J)V", "deleteFile", "", "getArtboardNames-evklBmw", "(JLkotlin/coroutines/d;)Ljava/lang/Object;", "getArtboardNames", "names", "onArtboardsListed", "(JLjava/util/List;)V", "Lapp/rive/core/ArtboardHandle;", "artboardHandle", "getStateMachineNames-b88yb0A", "getStateMachineNames", "onStateMachinesListed", "getViewModelNames-evklBmw", "getViewModelNames", "onViewModelsListed", "viewModelName", "getViewModelInstanceNames-mgMojzc", "(JLjava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getViewModelInstanceNames", "onViewModelInstancesListed", "Lapp/rive/runtime/kotlin/core/ViewModel$Property;", "getViewModelProperties-mgMojzc", "getViewModelProperties", "properties", "onViewModelPropertiesListed", "Lapp/rive/runtime/kotlin/core/File$Enum;", "getEnums-evklBmw", "getEnums", "enums", "onEnumsListed", "createDefaultArtboard-6NrLy0M", "(J)J", "createDefaultArtboard", "name", "createArtboardByName-2ZIOzHc", "(JLjava/lang/String;)J", "createArtboardByName", "deleteArtboard-uiJWFY8", "deleteArtboard", "Lapp/rive/core/StateMachineHandle;", "createDefaultStateMachine-xY8vNfM", "createDefaultStateMachine", "createStateMachineByName-ItmKBmM", "createStateMachineByName", "stateMachineHandle", "deleteStateMachine-AkTCgDQ", "deleteStateMachine", "Lkotlin/time/f;", "deltaTime", "advanceStateMachine-DDXDRQI", "advanceStateMachine", "onStateMachineSettled", "Lapp/rive/ViewModelInstanceSource;", "Lapp/rive/core/ViewModelInstanceHandle;", "createViewModelInstance-j73Dd8U", "(JLapp/rive/ViewModelInstanceSource;)J", "createViewModelInstance", "viewModelInstanceHandle", "deleteViewModelInstance-mBajs_U", "deleteViewModelInstance", "bindViewModelInstance-ei-yHz8", "bindViewModelInstance", "propertyPath", "", "value", "setNumberProperty-iFQtAB8", "(JLjava/lang/String;F)V", "setNumberProperty", "getNumberProperty-iFQtAB8", "getNumberProperty", "propertyName", "onNumberPropertyUpdated", "(JJLjava/lang/String;F)V", "setStringProperty-iFQtAB8", "(JLjava/lang/String;Ljava/lang/String;)V", "setStringProperty", "getStringProperty-iFQtAB8", "getStringProperty", "onStringPropertyUpdated", "(JJLjava/lang/String;Ljava/lang/String;)V", "", "setBooleanProperty-iFQtAB8", "(JLjava/lang/String;Z)V", "setBooleanProperty", "getBooleanProperty-iFQtAB8", "getBooleanProperty", "onBooleanPropertyUpdated", "(JJLjava/lang/String;Z)V", "setEnumProperty-iFQtAB8", "setEnumProperty", "getEnumProperty-iFQtAB8", "getEnumProperty", "onEnumPropertyUpdated", "setColorProperty-iFQtAB8", "(JLjava/lang/String;I)V", "setColorProperty", "getColorProperty-iFQtAB8", "getColorProperty", "onColorPropertyUpdated", "(JJLjava/lang/String;I)V", "fireTriggerProperty-ippgHXQ", "fireTriggerProperty", "onTriggerPropertyUpdated", "(JJLjava/lang/String;)V", "Lapp/rive/runtime/kotlin/core/ViewModel$PropertyDataType;", "propertyType", "subscribeToProperty-iFQtAB8", "(JLjava/lang/String;Lapp/rive/runtime/kotlin/core/ViewModel$PropertyDataType;)V", "subscribeToProperty", "Lapp/rive/core/ImageHandle;", "imageHandle", "setImageProperty-ugE2Goo", "(JLjava/lang/String;J)V", "setImageProperty", "setArtboardProperty-d7r-qXY", "setArtboardProperty", "getListSize-iFQtAB8", "getListSize", "size", "onViewModelListSizeReceived", "(JI)V", FirebaseAnalytics.Param.INDEX, "itemHandle", "insertToListAtIndex-4ua1WBo", "(JLjava/lang/String;IJ)V", "insertToListAtIndex", "appendToList-Y8k3COA", "appendToList", "removeFromListAtIndex-iFQtAB8", "removeFromListAtIndex", "removeFromList-Y8k3COA", "removeFromList", "indexA", "indexB", "swapListItems-C5vwGj0", "(JLjava/lang/String;II)V", "swapListItems", "decodeImage-f0BlWSU", "decodeImage", "onImageDecoded", "onImageError", "deleteImage-JwfOFvA", "deleteImage", "registerImage-QieQ09U", "(Ljava/lang/String;J)V", "registerImage", "unregisterImage", "Lapp/rive/core/AudioHandle;", "decodeAudio-WLIIakE", "decodeAudio", "audioHandle", "onAudioDecoded", "onAudioError", "deleteAudio-QAnvCWo", "deleteAudio", "registerAudio-4kKS7jM", "registerAudio", "unregisterAudio", "Lapp/rive/core/FontHandle;", "decodeFont-sOckvAc", "decodeFont", "fontHandle", "onFontDecoded", "onFontError", "deleteFont-wK5q9OY", "deleteFont", "registerFont-8-RWjZU", "registerFont", "unregisterFont", "Lapp/rive/Fit;", "fit", "surfaceWidth", "surfaceHeight", "pointerID", "pointerX", "pointerY", "pointerMove-iHGrxBs", "(JLapp/rive/Fit;FFIFF)V", "pointerMove", "pointerDown-iHGrxBs", "pointerDown", "pointerUp-iHGrxBs", "pointerUp", "pointerExit-iHGrxBs", "pointerExit", "scaleFactor", "resizeArtboard-VFK_cXo", "(JLapp/rive/core/RiveSurface;F)V", "resizeArtboard", "resetArtboardSize-uiJWFY8", "resetArtboardSize", "clearColor", "draw-Occ3x_Y", "(JJLapp/rive/core/RiveSurface;Lapp/rive/Fit;I)V", "draw", "buffer", "drawToBuffer-fS7xHJs", "(JJLapp/rive/core/RiveSurface;[BIILapp/rive/Fit;I)V", "drawToBuffer", "cppPointer", "dispose", "Lapp/rive/core/DrawKey;", "nextDrawKey-DhFih_o", "()J", "nextDrawKey", "T", "Lkotlinx/coroutines/flow/b0;", "Lapp/rive/core/CommandQueue$PropertyUpdate;", "flow", "onPropertyUpdated-UrmHyfM", "(JJLjava/lang/String;Ljava/lang/Object;Lkotlinx/coroutines/flow/b0;)V", "onPropertyUpdated", "Lkotlin/Function0;", Destination.CUSTOMER_WORK, "runOnCommandServer", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "nativeFn", "suspendNativeRequest", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lapp/rive/core/RenderContext;", "Lapp/rive/core/CommandQueueBridge;", "Lapp/rive/core/RCPointer;", "Lapp/rive/core/RCPointer;", "Lapp/rive/core/Listeners;", "listeners", "Lapp/rive/core/Listeners;", "_settledFlow", "Lkotlinx/coroutines/flow/b0;", "Lkotlinx/coroutines/flow/g0;", "settledFlow", "Lkotlinx/coroutines/flow/g0;", "getSettledFlow", "()Lkotlinx/coroutines/flow/g0;", "_numberPropertyFlow", "numberPropertyFlow", "getNumberPropertyFlow", "_stringPropertyFlow", "stringPropertyFlow", "getStringPropertyFlow", "_booleanPropertyFlow", "booleanPropertyFlow", "getBooleanPropertyFlow", "_enumPropertyFlow", "enumPropertyFlow", "getEnumPropertyFlow", "_colorPropertyFlow", "colorPropertyFlow", "getColorPropertyFlow", "_triggerPropertyFlow", "triggerPropertyFlow", "getTriggerPropertyFlow", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/l;", "", "pendingContinuations", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicLong;", "nextRequestID", "Ljava/util/concurrent/atomic/AtomicLong;", "getRefCount", "()I", "refCount", "isDisposed", "()Z", "Companion", "PropertyUpdate", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CommandQueue implements RefCounted {
    public static final int MAX_CONCURRENT_SUBSCRIBERS = 32;

    @NotNull
    private final b0 _booleanPropertyFlow;

    @NotNull
    private final b0 _colorPropertyFlow;

    @NotNull
    private final b0 _enumPropertyFlow;

    @NotNull
    private final b0 _numberPropertyFlow;

    @NotNull
    private final b0 _settledFlow;

    @NotNull
    private final b0 _stringPropertyFlow;

    @NotNull
    private final b0 _triggerPropertyFlow;

    @NotNull
    private final g0 booleanPropertyFlow;

    @NotNull
    private final CommandQueueBridge bridge;

    @NotNull
    private final g0 colorPropertyFlow;

    @NotNull
    private final RCPointer cppPointer;

    @NotNull
    private final g0 enumPropertyFlow;

    @NotNull
    private Listeners listeners;

    @NotNull
    private final AtomicLong nextRequestID;

    @NotNull
    private final g0 numberPropertyFlow;

    @NotNull
    private final ConcurrentHashMap<Long, l> pendingContinuations;

    @NotNull
    private final RenderContext renderContext;

    @NotNull
    private final g0 settledFlow;

    @NotNull
    private final g0 stringPropertyFlow;

    @NotNull
    private final g0 triggerPropertyFlow;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: app.rive.core.CommandQueue$beginPolling$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.core.CommandQueue$beginPolling$2", f = "CommandQueue.kt", l = {310}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
        final /* synthetic */ FrameTicker $ticker;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CommandQueue this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FrameTicker frameTicker, CommandQueue commandQueue, d<? super AnonymousClass2> dVar) {
            super(2, dVar);
            this.$ticker = frameTicker;
            this.this$0 = commandQueue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ticker, this.this$0, dVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
            return ((AnonymousClass2) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            d0 d0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.l.b(obj);
                d0 d0Var2 = (d0) this.L$0;
                RiveLog.INSTANCE.getLogger().d(CommandQueueKt.COMMAND_QUEUE_TAG, new Function0<String>() { // from class: app.rive.core.CommandQueue.beginPolling.2.1
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Starting command queue polling";
                    }
                });
                d0Var = d0Var2;
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d0Var = (d0) this.L$0;
                kotlin.l.b(obj);
            }
            while (n.u(d0Var)) {
                FrameTicker frameTicker = this.$ticker;
                final CommandQueue commandQueue = this.this$0;
                Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: app.rive.core.CommandQueue.beginPolling.2.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).longValue());
                        return Unit.f87273a;
                    }

                    public final void invoke(long j2) {
                        commandQueue.pollMessages();
                    }
                };
                this.L$0 = d0Var;
                this.label = 1;
                if (frameTicker.withFrame(function1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            RiveLog.INSTANCE.getLogger().d(CommandQueueKt.COMMAND_QUEUE_TAG, new Function0<String>() { // from class: app.rive.core.CommandQueue.beginPolling.2.3
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Stopping command queue polling";
                }
            });
            return Unit.f87273a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: app.rive.core.CommandQueue$suspendNativeRequest$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.core.CommandQueue$suspendNativeRequest$2", f = "CommandQueue.kt", l = {2402}, m = "invokeSuspend")
    public static final class C01832<T> extends SuspendLambda implements Function2<d0, d<? super T>, Object> {
        final /* synthetic */ Function1<Long, Unit> $nativeFn;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01832(Function1<? super Long, Unit> function1, d<? super C01832> dVar) {
            super(2, dVar);
            this.$nativeFn = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            Intrinsics.k();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull d0 d0Var, d<? super T> dVar) {
            return ((C01832) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                return obj;
            }
            kotlin.l.b(obj);
            CommandQueue commandQueue = CommandQueue.this;
            Function1<Long, Unit> function1 = this.$nativeFn;
            this.L$0 = commandQueue;
            this.L$1 = function1;
            this.label = 1;
            m mVar = new m(1, a.c(this));
            mVar.t();
            long andIncrement = commandQueue.nextRequestID.getAndIncrement();
            commandQueue.pendingContinuations.put(new Long(andIncrement), mVar);
            mVar.v(new CommandQueue$suspendNativeRequest$2$1$1(commandQueue, andIncrement));
            function1.invoke(new Long(andIncrement));
            Object objS = mVar.s();
            return objS == coroutineSingletons ? coroutineSingletons : objS;
        }

        public final Object invokeSuspend$$forInline(@NotNull Object obj) {
            CommandQueue commandQueue = CommandQueue.this;
            Function1<Long, Unit> function1 = this.$nativeFn;
            m mVar = new m(1, a.c(this));
            mVar.t();
            long andIncrement = commandQueue.nextRequestID.getAndIncrement();
            commandQueue.pendingContinuations.put(Long.valueOf(andIncrement), mVar);
            mVar.v(new CommandQueue$suspendNativeRequest$2$1$1(commandQueue, andIncrement));
            function1.invoke(Long.valueOf(andIncrement));
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS;
        }
    }

    public CommandQueue(@NotNull RenderContext renderContext, @NotNull CommandQueueBridge commandQueueBridge) {
        renderContext.getClass();
        commandQueueBridge.getClass();
        this.renderContext = renderContext;
        this.bridge = commandQueueBridge;
        RCPointer rCPointer = new RCPointer(commandQueueBridge.cppConstructor(renderContext.getNativeObjectPointer()), CommandQueueKt.COMMAND_QUEUE_TAG, new CommandQueue$cppPointer$1(this));
        this.cppPointer = rCPointer;
        this.listeners = commandQueueBridge.cppCreateListeners(rCPointer.getPointer(), this);
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        j0 j0VarA = k.a(0, 32, bufferOverflow);
        this._settledFlow = j0VarA;
        this.settledFlow = j0VarA;
        j0 j0VarA2 = k.a(0, 32, bufferOverflow);
        this._numberPropertyFlow = j0VarA2;
        this.numberPropertyFlow = j0VarA2;
        j0 j0VarA3 = k.a(0, 32, bufferOverflow);
        this._stringPropertyFlow = j0VarA3;
        this.stringPropertyFlow = j0VarA3;
        j0 j0VarA4 = k.a(0, 32, bufferOverflow);
        this._booleanPropertyFlow = j0VarA4;
        this.booleanPropertyFlow = j0VarA4;
        j0 j0VarA5 = k.a(0, 32, bufferOverflow);
        this._enumPropertyFlow = j0VarA5;
        this.enumPropertyFlow = j0VarA5;
        j0 j0VarA6 = k.a(0, 32, bufferOverflow);
        this._colorPropertyFlow = j0VarA6;
        this.colorPropertyFlow = j0VarA6;
        j0 j0VarA7 = k.a(0, 32, bufferOverflow);
        this._triggerPropertyFlow = j0VarA7;
        this.triggerPropertyFlow = j0VarA7;
        RiveLog.INSTANCE.getLogger().d(CommandQueueKt.COMMAND_QUEUE_TAG, new Function0<String>() { // from class: app.rive.core.CommandQueue.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Creating command queue";
            }
        });
        this.pendingContinuations = new ConcurrentHashMap<>();
        this.nextRequestID = new AtomicLong();
    }

    public static /* synthetic */ Object beginPolling$default(CommandQueue commandQueue, Lifecycle lifecycle, FrameTicker frameTicker, d dVar, int i2, Object obj) throws IllegalStateException {
        if ((i2 & 2) != 0) {
            frameTicker = FrameTickerKt.getChoreographerFrameTicker();
        }
        return commandQueue.beginPolling(lifecycle, frameTicker, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispose(long cppPointer) {
        this.bridge.cppDelete(cppPointer);
        this.listeners.close();
        this.renderContext.close();
        Collection<l> collectionValues = this.pendingContinuations.values();
        collectionValues.getClass();
        Iterator it = CollectionsKt.E0(collectionValues).iterator();
        while (it.hasNext()) {
            ((l) it.next()).b(new CancellationException("CommandQueue was released before operation could complete."));
        }
        this.pendingContinuations.clear();
    }

    /* JADX INFO: renamed from: nextDrawKey-DhFih_o, reason: not valid java name */
    private final long m122nextDrawKeyDhFih_o() {
        return DrawKey.m187constructorimpl(this.bridge.cppCreateDrawKey(this.cppPointer.getPointer()));
    }

    /* JADX INFO: renamed from: onPropertyUpdated-UrmHyfM, reason: not valid java name */
    private final <T> void m123onPropertyUpdatedUrmHyfM(long requestID, long viewModelInstanceHandle, String propertyName, T value, b0 flow) {
        flow.a(new PropertyUpdate(viewModelInstanceHandle, propertyName, value, null));
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        if (lVarRemove != null) {
            kotlin.k kVar = Result.b;
            value.getClass();
            lVarRemove.resumeWith(value);
        }
    }

    /* JADX INFO: renamed from: resizeArtboard-VFK_cXo$default, reason: not valid java name */
    public static /* synthetic */ void m124resizeArtboardVFK_cXo$default(CommandQueue commandQueue, long j2, RiveSurface riveSurface, float f2, int i2, Object obj) throws IllegalStateException {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        commandQueue.m170resizeArtboardVFK_cXo(j2, riveSurface, f2);
    }

    private final void runOnCommandServer(Function0<Unit> work) throws IllegalStateException {
        this.bridge.cppRunOnCommandServer(this.cppPointer.getPointer(), work);
    }

    private final <T> Object suspendNativeRequest(Function1<? super Long, Unit> function1, d<? super T> dVar) throws CancellationException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a.f87714d;
        Intrinsics.k();
        throw null;
    }

    @Override // app.rive.core.RefCounted
    public void acquire(@NotNull String source) {
        source.getClass();
        this.cppPointer.acquire(source);
    }

    /* JADX INFO: renamed from: advanceStateMachine-DDXDRQI, reason: not valid java name */
    public final void m125advanceStateMachineDDXDRQI(long stateMachineHandle, long deltaTime) throws RuntimeException {
        this.bridge.cppAdvanceStateMachine(this.cppPointer.getPointer(), stateMachineHandle, f.f(deltaTime));
    }

    /* JADX INFO: renamed from: appendToList-Y8k3COA, reason: not valid java name */
    public final void m126appendToListY8k3COA(long viewModelInstanceHandle, @NotNull String propertyPath, long itemHandle) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppAppendToList(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, itemHandle);
    }

    public final Object beginPolling(@NotNull Lifecycle lifecycle, @NotNull FrameTicker frameTicker, @NotNull d<? super Unit> dVar) throws IllegalStateException {
        Object objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, Lifecycle.State.RESUMED, new AnonymousClass2(frameTicker, this, null), dVar);
        return objRepeatOnLifecycle == CoroutineSingletons.COROUTINE_SUSPENDED ? objRepeatOnLifecycle : Unit.f87273a;
    }

    /* JADX INFO: renamed from: bindViewModelInstance-ei-yHz8, reason: not valid java name */
    public final void m127bindViewModelInstanceeiyHz8(long stateMachineHandle, long viewModelInstanceHandle) throws RuntimeException {
        this.bridge.cppBindViewModelInstance(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), stateMachineHandle, viewModelInstanceHandle);
    }

    /* JADX INFO: renamed from: createArtboardByName-2ZIOzHc, reason: not valid java name */
    public final long m128createArtboardByName2ZIOzHc(long fileHandle, @NotNull String name) throws IllegalStateException {
        name.getClass();
        return ArtboardHandle.m107constructorimpl(this.bridge.cppCreateArtboardByName(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, name));
    }

    /* JADX INFO: renamed from: createDefaultArtboard-6NrLy0M, reason: not valid java name */
    public final long m129createDefaultArtboard6NrLy0M(long fileHandle) throws IllegalStateException {
        return ArtboardHandle.m107constructorimpl(this.bridge.cppCreateDefaultArtboard(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle));
    }

    /* JADX INFO: renamed from: createDefaultStateMachine-xY8vNfM, reason: not valid java name */
    public final long m130createDefaultStateMachinexY8vNfM(long artboardHandle) throws IllegalStateException {
        return StateMachineHandle.m218constructorimpl(this.bridge.cppCreateDefaultStateMachine(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), artboardHandle));
    }

    @NotNull
    public final RiveSurface createImageSurface(int width, int height) throws RuntimeException {
        return this.renderContext.mo214createImageSurfacei4dAsZ4(width, height, m122nextDrawKeyDhFih_o(), this);
    }

    public final long createRiveRenderTarget(int width, int height) throws IllegalStateException {
        RiveLog.INSTANCE.getLogger().d(RenderContextGL.TAG, new Function0<String>() { // from class: app.rive.core.CommandQueue.createRiveRenderTarget.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Creating Rive render target on command server thread";
            }
        });
        return this.bridge.cppCreateRiveRenderTarget(this.cppPointer.getPointer(), width, height);
    }

    @NotNull
    public final RiveSurface createRiveSurface(@NotNull SurfaceTexture surfaceTexture) throws RuntimeException {
        surfaceTexture.getClass();
        return this.renderContext.mo215createSurfacemDlYe8U(surfaceTexture, m122nextDrawKeyDhFih_o(), this);
    }

    /* JADX INFO: renamed from: createStateMachineByName-ItmKBmM, reason: not valid java name */
    public final long m131createStateMachineByNameItmKBmM(long artboardHandle, @NotNull String name) throws IllegalStateException {
        name.getClass();
        return StateMachineHandle.m218constructorimpl(this.bridge.cppCreateStateMachineByName(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), artboardHandle, name));
    }

    /* JADX INFO: renamed from: createViewModelInstance-j73Dd8U, reason: not valid java name */
    public final long m132createViewModelInstancej73Dd8U(long fileHandle, @NotNull ViewModelInstanceSource source) throws IllegalStateException {
        source.getClass();
        if (source instanceof ViewModelInstanceSource.Blank) {
            ViewModelSource viewModelSourceM78unboximpl = ((ViewModelInstanceSource.Blank) source).m78unboximpl();
            if (viewModelSourceM78unboximpl instanceof ViewModelSource.Named) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppNamedVMCreateBlankVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.Named) viewModelSourceM78unboximpl).m105unboximpl()));
            }
            if (viewModelSourceM78unboximpl instanceof ViewModelSource.DefaultForArtboard) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppDefaultVMCreateBlankVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.DefaultForArtboard) viewModelSourceM78unboximpl).m95unboximpl().getArtboardHandle()));
            }
            p.j();
            return 0L;
        }
        if (source instanceof ViewModelInstanceSource.Default) {
            ViewModelSource viewModelSourceM85unboximpl = ((ViewModelInstanceSource.Default) source).m85unboximpl();
            if (viewModelSourceM85unboximpl instanceof ViewModelSource.Named) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppNamedVMCreateDefaultVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.Named) viewModelSourceM85unboximpl).m105unboximpl()));
            }
            if (viewModelSourceM85unboximpl instanceof ViewModelSource.DefaultForArtboard) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppDefaultVMCreateDefaultVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.DefaultForArtboard) viewModelSourceM85unboximpl).m95unboximpl().getArtboardHandle()));
            }
            p.j();
            return 0L;
        }
        if (source instanceof ViewModelInstanceSource.Named) {
            ViewModelInstanceSource.Named named = (ViewModelInstanceSource.Named) source;
            ViewModelSource vmSource = named.getVmSource();
            if (vmSource instanceof ViewModelSource.Named) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppNamedVMCreateNamedVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.Named) vmSource).m105unboximpl(), named.getInstanceName()));
            }
            if (vmSource instanceof ViewModelSource.DefaultForArtboard) {
                return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppDefaultVMCreateNamedVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle, ((ViewModelSource.DefaultForArtboard) vmSource).m95unboximpl().getArtboardHandle(), named.getInstanceName()));
            }
            p.j();
            return 0L;
        }
        if (source instanceof ViewModelInstanceSource.Reference) {
            ViewModelInstanceSource.Reference reference = (ViewModelInstanceSource.Reference) source;
            return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppReferenceNestedVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), reference.getParentInstance().getInstanceHandle(), reference.getPath()));
        }
        if (source instanceof ViewModelInstanceSource.ReferenceListItem) {
            ViewModelInstanceSource.ReferenceListItem referenceListItem = (ViewModelInstanceSource.ReferenceListItem) source;
            return ViewModelInstanceHandle.m226constructorimpl(this.bridge.cppReferenceListItemVMI(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), referenceListItem.getParentInstance().getInstanceHandle(), referenceListItem.getPathToList(), referenceListItem.getIndex()));
        }
        p.j();
        return 0L;
    }

    /* JADX INFO: renamed from: decodeAudio-WLIIakE, reason: not valid java name */
    public final Object m133decodeAudioWLIIakE(@NotNull byte[] bArr, @NotNull d<? super AudioHandle> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$decodeAudioWLIIakE$$inlined$suspendNativeRequest$1(this, null, this, bArr), dVar);
    }

    /* JADX INFO: renamed from: decodeFont-sOckvAc, reason: not valid java name */
    public final Object m134decodeFontsOckvAc(@NotNull byte[] bArr, @NotNull d<? super FontHandle> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$decodeFontsOckvAc$$inlined$suspendNativeRequest$1(this, null, this, bArr), dVar);
    }

    /* JADX INFO: renamed from: decodeImage-f0BlWSU, reason: not valid java name */
    public final Object m135decodeImagef0BlWSU(@NotNull byte[] bArr, @NotNull d<? super ImageHandle> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$decodeImagef0BlWSU$$inlined$suspendNativeRequest$1(this, null, this, bArr), dVar);
    }

    /* JADX INFO: renamed from: deleteArtboard-uiJWFY8, reason: not valid java name */
    public final void m136deleteArtboarduiJWFY8(long artboardHandle) throws IllegalStateException {
        this.bridge.cppDeleteArtboard(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), artboardHandle);
    }

    /* JADX INFO: renamed from: deleteAudio-QAnvCWo, reason: not valid java name */
    public final void m137deleteAudioQAnvCWo(long audioHandle) throws IllegalStateException {
        this.bridge.cppDeleteAudio(this.cppPointer.getPointer(), audioHandle);
    }

    /* JADX INFO: renamed from: deleteFile-dJ1Evnk, reason: not valid java name */
    public final void m138deleteFiledJ1Evnk(long fileHandle) throws IllegalStateException {
        this.bridge.cppDeleteFile(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), fileHandle);
    }

    /* JADX INFO: renamed from: deleteFont-wK5q9OY, reason: not valid java name */
    public final void m139deleteFontwK5q9OY(long fontHandle) throws IllegalStateException {
        this.bridge.cppDeleteFont(this.cppPointer.getPointer(), fontHandle);
    }

    /* JADX INFO: renamed from: deleteImage-JwfOFvA, reason: not valid java name */
    public final void m140deleteImageJwfOFvA(long imageHandle) throws IllegalStateException {
        this.bridge.cppDeleteImage(this.cppPointer.getPointer(), imageHandle);
    }

    /* JADX INFO: renamed from: deleteStateMachine-AkTCgDQ, reason: not valid java name */
    public final void m141deleteStateMachineAkTCgDQ(long stateMachineHandle) throws IllegalStateException {
        this.bridge.cppDeleteStateMachine(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), stateMachineHandle);
    }

    /* JADX INFO: renamed from: deleteViewModelInstance-mBajs_U, reason: not valid java name */
    public final void m142deleteViewModelInstancemBajs_U(long viewModelInstanceHandle) throws IllegalStateException {
        this.bridge.cppDeleteViewModelInstance(this.cppPointer.getPointer(), this.nextRequestID.getAndIncrement(), viewModelInstanceHandle);
    }

    public final void destroyRiveSurface(@NotNull final RiveSurface surface) throws IllegalStateException {
        surface.getClass();
        runOnCommandServer(new Function0<Unit>() { // from class: app.rive.core.CommandQueue.destroyRiveSurface.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m184invoke();
                return Unit.f87273a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m184invoke() {
                surface.close();
            }
        });
    }

    /* JADX INFO: renamed from: draw-Occ3x_Y, reason: not valid java name */
    public final void m143drawOcc3x_Y(long artboardHandle, long stateMachineHandle, @NotNull RiveSurface surface, @NotNull Fit fit, int clearColor) throws IllegalStateException {
        surface.getClass();
        fit.getClass();
        this.bridge.cppDraw(this.cppPointer.getPointer(), this.renderContext.getNativeObjectPointer(), surface.getSurfaceNativePointer(), surface.getDrawKey(), artboardHandle, stateMachineHandle, surface.getRenderTargetPointer().getPointer(), surface.getWidth(), surface.getHeight(), fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), clearColor);
    }

    /* JADX INFO: renamed from: drawToBuffer-fS7xHJs, reason: not valid java name */
    public final void m144drawToBufferfS7xHJs(long artboardHandle, long stateMachineHandle, @NotNull RiveSurface surface, @NotNull byte[] buffer, int width, int height, @NotNull Fit fit, int clearColor) throws IllegalStateException, RiveDrawToBufferException {
        surface.getClass();
        buffer.getClass();
        fit.getClass();
        this.bridge.cppDrawToBuffer(this.cppPointer.getPointer(), this.renderContext.getNativeObjectPointer(), surface.getSurfaceNativePointer(), surface.getDrawKey(), artboardHandle, stateMachineHandle, surface.getRenderTargetPointer().getPointer(), width, height, fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), clearColor, buffer);
    }

    /* JADX INFO: renamed from: fireTriggerProperty-ippgHXQ, reason: not valid java name */
    public final void m145fireTriggerPropertyippgHXQ(long viewModelInstanceHandle, @NotNull String propertyPath) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppFireTriggerProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath);
    }

    /* JADX INFO: renamed from: getArtboardNames-evklBmw, reason: not valid java name */
    public final Object m146getArtboardNamesevklBmw(long j2, @NotNull d<? super List<String>> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getArtboardNamesevklBmw$$inlined$suspendNativeRequest$1(this, null, this, j2), dVar);
    }

    /* JADX INFO: renamed from: getBooleanProperty-iFQtAB8, reason: not valid java name */
    public final Object m147getBooleanPropertyiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Boolean> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getBooleanPropertyiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    @NotNull
    public final g0 getBooleanPropertyFlow() {
        return this.booleanPropertyFlow;
    }

    /* JADX INFO: renamed from: getColorProperty-iFQtAB8, reason: not valid java name */
    public final Object m148getColorPropertyiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Integer> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getColorPropertyiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    @NotNull
    public final g0 getColorPropertyFlow() {
        return this.colorPropertyFlow;
    }

    /* JADX INFO: renamed from: getEnumProperty-iFQtAB8, reason: not valid java name */
    public final Object m149getEnumPropertyiFQtAB8(long j2, @NotNull String str, @NotNull d<? super String> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getEnumPropertyiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    @NotNull
    public final g0 getEnumPropertyFlow() {
        return this.enumPropertyFlow;
    }

    /* JADX INFO: renamed from: getEnums-evklBmw, reason: not valid java name */
    public final Object m150getEnumsevklBmw(long j2, @NotNull d<? super List<File.Enum>> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getEnumsevklBmw$$inlined$suspendNativeRequest$1(this, null, this, j2), dVar);
    }

    /* JADX INFO: renamed from: getListSize-iFQtAB8, reason: not valid java name */
    public final Object m151getListSizeiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Integer> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getListSizeiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    /* JADX INFO: renamed from: getNumberProperty-iFQtAB8, reason: not valid java name */
    public final Object m152getNumberPropertyiFQtAB8(long j2, @NotNull String str, @NotNull d<? super Float> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getNumberPropertyiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    @NotNull
    public final g0 getNumberPropertyFlow() {
        return this.numberPropertyFlow;
    }

    @Override // app.rive.core.RefCounted
    public int getRefCount() {
        return this.cppPointer.getRefCount();
    }

    @NotNull
    public final g0 getSettledFlow() {
        return this.settledFlow;
    }

    /* JADX INFO: renamed from: getStateMachineNames-b88yb0A, reason: not valid java name */
    public final Object m153getStateMachineNamesb88yb0A(long j2, @NotNull d<? super List<String>> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getStateMachineNamesb88yb0A$$inlined$suspendNativeRequest$1(this, null, this, j2), dVar);
    }

    /* JADX INFO: renamed from: getStringProperty-iFQtAB8, reason: not valid java name */
    public final Object m154getStringPropertyiFQtAB8(long j2, @NotNull String str, @NotNull d<? super String> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getStringPropertyiFQtAB8$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    @NotNull
    public final g0 getStringPropertyFlow() {
        return this.stringPropertyFlow;
    }

    @NotNull
    public final g0 getTriggerPropertyFlow() {
        return this.triggerPropertyFlow;
    }

    /* JADX INFO: renamed from: getViewModelInstanceNames-mgMojzc, reason: not valid java name */
    public final Object m155getViewModelInstanceNamesmgMojzc(long j2, @NotNull String str, @NotNull d<? super List<String>> dVar) throws IllegalStateException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getViewModelInstanceNamesmgMojzc$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    /* JADX INFO: renamed from: getViewModelNames-evklBmw, reason: not valid java name */
    public final Object m156getViewModelNamesevklBmw(long j2, @NotNull d<? super List<String>> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getViewModelNamesevklBmw$$inlined$suspendNativeRequest$1(this, null, this, j2), dVar);
    }

    /* JADX INFO: renamed from: getViewModelProperties-mgMojzc, reason: not valid java name */
    public final Object m157getViewModelPropertiesmgMojzc(long j2, @NotNull String str, @NotNull d<? super List<ViewModel.Property>> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$getViewModelPropertiesmgMojzc$$inlined$suspendNativeRequest$1(this, null, this, j2, str), dVar);
    }

    /* JADX INFO: renamed from: insertToListAtIndex-4ua1WBo, reason: not valid java name */
    public final void m158insertToListAtIndex4ua1WBo(long viewModelInstanceHandle, @NotNull String propertyPath, int index, long itemHandle) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppInsertToListAtIndex(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, index, itemHandle);
    }

    @Override // app.rive.core.RefCounted
    public boolean isDisposed() {
        return this.cppPointer.isDisposed();
    }

    /* JADX INFO: renamed from: loadFile-xVnc2tA, reason: not valid java name */
    public final Object m159loadFilexVnc2tA(@NotNull byte[] bArr, @NotNull d<? super FileHandle> dVar) throws RuntimeException {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.internal.m.f88127a.f87714d, new CommandQueue$loadFilexVnc2tA$$inlined$suspendNativeRequest$1(this, null, this, bArr), dVar);
    }

    @Keep
    public final void onArtboardError(final long requestID, @NotNull final String error) {
        error.getClass();
        RiveLog.INSTANCE.getLogger().e(CommandQueueKt.COMMAND_QUEUE_TAG, null, new Function0<String>() { // from class: app.rive.core.CommandQueue.onArtboardError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Artboard error for request " + requestID + ComposeSessionReplayConstants.Formats.COLON_SPACE + error;
            }
        });
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("Artboard error: ".concat(error))));
        }
    }

    @Keep
    public final void onArtboardsListed(long requestID, @NotNull List<String> names) {
        names.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(names);
        }
    }

    @Keep
    public final void onAudioDecoded(long requestID, long audioHandle) {
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            AudioHandle audioHandleM113boximpl = AudioHandle.m113boximpl(audioHandle);
            kotlin.k kVar = Result.b;
            lVar.resumeWith(audioHandleM113boximpl);
        }
    }

    @Keep
    public final void onAudioError(long requestID, @NotNull String error) {
        error.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("Failed to decode audio: ".concat(error))));
        }
    }

    @Keep
    public final void onBooleanPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName, boolean value) {
        propertyName.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, Boolean.valueOf(value), this._booleanPropertyFlow);
    }

    @Keep
    public final void onColorPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName, int value) {
        propertyName.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, Integer.valueOf(value), this._colorPropertyFlow);
    }

    @Keep
    public final void onEnumPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName, @NotNull String value) {
        propertyName.getClass();
        value.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, value, this._enumPropertyFlow);
    }

    @Keep
    public final void onEnumsListed(long requestID, @NotNull List<File.Enum> enums) {
        enums.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(enums);
        }
    }

    @Keep
    public final void onFileError(final long requestID, @NotNull final String error) {
        error.getClass();
        RiveLog.INSTANCE.getLogger().e(CommandQueueKt.COMMAND_QUEUE_TAG, null, new Function0<String>() { // from class: app.rive.core.CommandQueue.onFileError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "File error for request " + requestID + ComposeSessionReplayConstants.Formats.COLON_SPACE + error;
            }
        });
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RiveFileException("File error: ".concat(error), null, 2, null)));
        }
    }

    @Keep
    public final void onFileLoaded(long requestID, long fileHandle) {
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            FileHandle fileHandleM193boximpl = FileHandle.m193boximpl(fileHandle);
            kotlin.k kVar = Result.b;
            lVar.resumeWith(fileHandleM193boximpl);
        }
    }

    @Keep
    public final void onFontDecoded(long requestID, long fontHandle) {
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            FontHandle fontHandleM200boximpl = FontHandle.m200boximpl(fontHandle);
            kotlin.k kVar = Result.b;
            lVar.resumeWith(fontHandleM200boximpl);
        }
    }

    @Keep
    public final void onFontError(long requestID, @NotNull String error) {
        error.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("Failed to decode font: ".concat(error))));
        }
    }

    @Keep
    public final void onImageDecoded(long requestID, long imageHandle) {
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            ImageHandle imageHandleM207boximpl = ImageHandle.m207boximpl(imageHandle);
            kotlin.k kVar = Result.b;
            lVar.resumeWith(imageHandleM207boximpl);
        }
    }

    @Keep
    public final void onImageError(long requestID, @NotNull String error) {
        error.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("Failed to decode image: ".concat(error))));
        }
    }

    @Keep
    public final void onNumberPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName, float value) {
        propertyName.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, Float.valueOf(value), this._numberPropertyFlow);
    }

    @Keep
    public final void onStateMachineError(final long requestID, @NotNull final String error) {
        error.getClass();
        RiveLog.INSTANCE.getLogger().e(CommandQueueKt.COMMAND_QUEUE_TAG, null, new Function0<String>() { // from class: app.rive.core.CommandQueue.onStateMachineError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "State machine error for request " + requestID + ComposeSessionReplayConstants.Formats.COLON_SPACE + error;
            }
        });
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("State machine error: ".concat(error))));
        }
    }

    @Keep
    public final void onStateMachineSettled(long stateMachineHandle) {
        this._settledFlow.a(StateMachineHandle.m217boximpl(stateMachineHandle));
    }

    @Keep
    public final void onStateMachinesListed(long requestID, @NotNull List<String> names) {
        names.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(names);
        }
    }

    @Keep
    public final void onStringPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName, @NotNull String value) {
        propertyName.getClass();
        value.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, value, this._stringPropertyFlow);
    }

    @Keep
    public final void onTriggerPropertyUpdated(long requestID, long viewModelInstanceHandle, @NotNull String propertyName) {
        propertyName.getClass();
        m123onPropertyUpdatedUrmHyfM(requestID, viewModelInstanceHandle, propertyName, Unit.f87273a, this._triggerPropertyFlow);
    }

    @Keep
    public final void onViewModelInstanceError(final long requestID, @NotNull final String error) {
        error.getClass();
        RiveLog.INSTANCE.getLogger().e(CommandQueueKt.COMMAND_QUEUE_TAG, null, new Function0<String>() { // from class: app.rive.core.CommandQueue.onViewModelInstanceError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "View model instance error for request " + requestID + ComposeSessionReplayConstants.Formats.COLON_SPACE + error;
            }
        });
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(new Result.Failure(new RuntimeException("View model instance error: ".concat(error))));
        }
    }

    @Keep
    public final void onViewModelInstancesListed(long requestID, @NotNull List<String> names) {
        names.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(names);
        }
    }

    @Keep
    public final void onViewModelListSizeReceived(long requestID, int size) {
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            Integer numValueOf = Integer.valueOf(size);
            kotlin.k kVar = Result.b;
            lVar.resumeWith(numValueOf);
        }
    }

    @Keep
    public final void onViewModelPropertiesListed(long requestID, @NotNull List<ViewModel.Property> properties) {
        properties.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(properties);
        }
    }

    @Keep
    public final void onViewModelsListed(long requestID, @NotNull List<String> names) {
        names.getClass();
        l lVarRemove = this.pendingContinuations.remove(Long.valueOf(requestID));
        l lVar = lVarRemove instanceof d ? lVarRemove : null;
        if (lVar != null) {
            kotlin.k kVar = Result.b;
            lVar.resumeWith(names);
        }
    }

    /* JADX INFO: renamed from: pointerDown-iHGrxBs, reason: not valid java name */
    public final void m160pointerDowniHGrxBs(long stateMachineHandle, @NotNull Fit fit, float surfaceWidth, float surfaceHeight, int pointerID, float pointerX, float pointerY) throws IllegalStateException {
        fit.getClass();
        this.bridge.cppPointerDown(this.cppPointer.getPointer(), stateMachineHandle, fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), surfaceWidth, surfaceHeight, pointerID, pointerX, pointerY);
    }

    /* JADX INFO: renamed from: pointerExit-iHGrxBs, reason: not valid java name */
    public final void m161pointerExitiHGrxBs(long stateMachineHandle, @NotNull Fit fit, float surfaceWidth, float surfaceHeight, int pointerID, float pointerX, float pointerY) throws IllegalStateException {
        fit.getClass();
        this.bridge.cppPointerExit(this.cppPointer.getPointer(), stateMachineHandle, fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), surfaceWidth, surfaceHeight, pointerID, pointerX, pointerY);
    }

    /* JADX INFO: renamed from: pointerMove-iHGrxBs, reason: not valid java name */
    public final void m162pointerMoveiHGrxBs(long stateMachineHandle, @NotNull Fit fit, float surfaceWidth, float surfaceHeight, int pointerID, float pointerX, float pointerY) throws IllegalStateException {
        fit.getClass();
        this.bridge.cppPointerMove(this.cppPointer.getPointer(), stateMachineHandle, fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), surfaceWidth, surfaceHeight, pointerID, pointerX, pointerY);
    }

    /* JADX INFO: renamed from: pointerUp-iHGrxBs, reason: not valid java name */
    public final void m163pointerUpiHGrxBs(long stateMachineHandle, @NotNull Fit fit, float surfaceWidth, float surfaceHeight, int pointerID, float pointerX, float pointerY) throws IllegalStateException {
        fit.getClass();
        this.bridge.cppPointerUp(this.cppPointer.getPointer(), stateMachineHandle, fit.getNativeMapping(), fit.getAlignment().getNativeMapping(), fit.getScaleFactor(), surfaceWidth, surfaceHeight, pointerID, pointerX, pointerY);
    }

    public final void pollMessages() throws IllegalStateException {
        this.bridge.cppPollMessages(this.cppPointer.getPointer());
    }

    /* JADX INFO: renamed from: registerAudio-4kKS7jM, reason: not valid java name */
    public final void m164registerAudio4kKS7jM(@NotNull String name, long audioHandle) throws IllegalStateException {
        name.getClass();
        this.bridge.cppRegisterAudio(this.cppPointer.getPointer(), name, audioHandle);
    }

    /* JADX INFO: renamed from: registerFont-8-RWjZU, reason: not valid java name */
    public final void m165registerFont8RWjZU(@NotNull String name, long fontHandle) throws IllegalStateException {
        name.getClass();
        this.bridge.cppRegisterFont(this.cppPointer.getPointer(), name, fontHandle);
    }

    /* JADX INFO: renamed from: registerImage-QieQ09U, reason: not valid java name */
    public final void m166registerImageQieQ09U(@NotNull String name, long imageHandle) throws IllegalStateException {
        name.getClass();
        this.bridge.cppRegisterImage(this.cppPointer.getPointer(), name, imageHandle);
    }

    @Override // app.rive.core.RefCounted
    public void release(@NotNull String source, @NotNull String reason) {
        source.getClass();
        reason.getClass();
        this.cppPointer.release(source, reason);
    }

    /* JADX INFO: renamed from: removeFromList-Y8k3COA, reason: not valid java name */
    public final void m167removeFromListY8k3COA(long viewModelInstanceHandle, @NotNull String propertyPath, long itemHandle) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppRemoveFromList(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, itemHandle);
    }

    /* JADX INFO: renamed from: removeFromListAtIndex-iFQtAB8, reason: not valid java name */
    public final void m168removeFromListAtIndexiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, int index) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppRemoveFromListAtIndex(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, index);
    }

    /* JADX INFO: renamed from: resetArtboardSize-uiJWFY8, reason: not valid java name */
    public final void m169resetArtboardSizeuiJWFY8(long artboardHandle) throws IllegalStateException {
        this.bridge.cppResetArtboardSize(this.cppPointer.getPointer(), artboardHandle);
    }

    /* JADX INFO: renamed from: resizeArtboard-VFK_cXo, reason: not valid java name */
    public final void m170resizeArtboardVFK_cXo(long artboardHandle, @NotNull RiveSurface surface, float scaleFactor) throws IllegalStateException {
        surface.getClass();
        this.bridge.cppResizeArtboard(this.cppPointer.getPointer(), artboardHandle, surface.getWidth(), surface.getHeight(), scaleFactor);
    }

    /* JADX INFO: renamed from: setArtboardProperty-d7r-qXY, reason: not valid java name */
    public final void m171setArtboardPropertyd7rqXY(long viewModelInstanceHandle, @NotNull String propertyPath, long artboardHandle) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSetArtboardProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, artboardHandle);
    }

    /* JADX INFO: renamed from: setBooleanProperty-iFQtAB8, reason: not valid java name */
    public final void m172setBooleanPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, boolean value) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSetBooleanProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, value);
    }

    /* JADX INFO: renamed from: setColorProperty-iFQtAB8, reason: not valid java name */
    public final void m173setColorPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, int value) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSetColorProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, value);
    }

    /* JADX INFO: renamed from: setEnumProperty-iFQtAB8, reason: not valid java name */
    public final void m174setEnumPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, @NotNull String value) throws IllegalStateException {
        propertyPath.getClass();
        value.getClass();
        this.bridge.cppSetEnumProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, value);
    }

    /* JADX INFO: renamed from: setImageProperty-ugE2Goo, reason: not valid java name */
    public final void m175setImagePropertyugE2Goo(long viewModelInstanceHandle, @NotNull String propertyPath, long imageHandle) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSetImageProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, imageHandle);
    }

    /* JADX INFO: renamed from: setNumberProperty-iFQtAB8, reason: not valid java name */
    public final void m176setNumberPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, float value) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSetNumberProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, value);
    }

    /* JADX INFO: renamed from: setStringProperty-iFQtAB8, reason: not valid java name */
    public final void m177setStringPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, @NotNull String value) throws IllegalStateException {
        propertyPath.getClass();
        value.getClass();
        this.bridge.cppSetStringProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, value);
    }

    /* JADX INFO: renamed from: subscribeToProperty-iFQtAB8, reason: not valid java name */
    public final void m178subscribeToPropertyiFQtAB8(long viewModelInstanceHandle, @NotNull String propertyPath, @NotNull ViewModel.PropertyDataType propertyType) throws IllegalStateException {
        propertyPath.getClass();
        propertyType.getClass();
        this.bridge.cppSubscribeToProperty(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, propertyType.getValue());
    }

    /* JADX INFO: renamed from: swapListItems-C5vwGj0, reason: not valid java name */
    public final void m179swapListItemsC5vwGj0(long viewModelInstanceHandle, @NotNull String propertyPath, int indexA, int indexB) throws IllegalStateException {
        propertyPath.getClass();
        this.bridge.cppSwapListItems(this.cppPointer.getPointer(), viewModelInstanceHandle, propertyPath, indexA, indexB);
    }

    public final void unregisterAudio(@NotNull String name) throws IllegalStateException {
        name.getClass();
        this.bridge.cppUnregisterAudio(this.cppPointer.getPointer(), name);
    }

    public final void unregisterFont(@NotNull String name) throws IllegalStateException {
        name.getClass();
        this.bridge.cppUnregisterFont(this.cppPointer.getPointer(), name);
    }

    public final void unregisterImage(@NotNull String name) throws IllegalStateException {
        name.getClass();
        this.bridge.cppUnregisterImage(this.cppPointer.getPointer(), name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.lifecycle.LifecycleObserver, app.rive.core.CommandQueue$withLifecycle$observer$1] */
    @NotNull
    public final AutoCloseable withLifecycle(@NotNull final LifecycleOwner owner, @NotNull final String source) {
        owner.getClass();
        source.getClass();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final ?? r3 = new DefaultLifecycleObserver() { // from class: app.rive.core.CommandQueue$withLifecycle$observer$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner2) {
                owner2.getClass();
                Object obj = ref$ObjectRef.f87429a;
                if (obj != null) {
                    ((CloseOnce) obj).close();
                } else {
                    Intrinsics.l("onClose");
                    throw null;
                }
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(@NotNull LifecycleOwner owner2) {
                owner2.getClass();
                if (ref$BooleanRef.f87424a) {
                    AudioEngine.INSTANCE.release();
                    ref$BooleanRef.f87424a = false;
                }
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(@NotNull LifecycleOwner owner2) {
                owner2.getClass();
                if (ref$BooleanRef.f87424a) {
                    return;
                }
                AudioEngine.INSTANCE.acquire();
                ref$BooleanRef.f87424a = true;
            }
        };
        ref$ObjectRef.f87429a = new CloseOnce("CommandQueue (withLifecycle)", new Function0<Unit>() { // from class: app.rive.core.CommandQueue.withLifecycle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m185invoke() {
                owner.getLifecycle().removeObserver(r3);
                if (ref$BooleanRef.f87424a) {
                    AudioEngine.INSTANCE.release();
                    ref$BooleanRef.f87424a = false;
                }
                this.cppPointer.release(source, "Closed by withLifecycle");
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m185invoke();
                return Unit.f87273a;
            }
        });
        owner.getLifecycle().addObserver(r3);
        if (owner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            AudioEngine.INSTANCE.acquire();
            ref$BooleanRef.f87424a = true;
        }
        Object obj = ref$ObjectRef.f87429a;
        if (obj != null) {
            return (CloseOnce) obj;
        }
        Intrinsics.l("onClose");
        throw null;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u0004HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\nJ\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0014\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Lapp/rive/core/CommandQueue$PropertyUpdate;", "T", "", "handle", "Lapp/rive/core/ViewModelInstanceHandle;", "propertyPath", "", "value", "(JLjava/lang/String;Ljava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getHandle-VPLto4w", "()J", "J", "getPropertyPath", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component1-VPLto4w", "component2", "component3", "copy", "copy-iFQtAB8", "(JLjava/lang/String;Ljava/lang/Object;)Lapp/rive/core/CommandQueue$PropertyUpdate;", "equals", "", "other", "hashCode", "", "toString", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PropertyUpdate<T> {
        public static final int $stable = 0;
        private final long handle;

        @NotNull
        private final String propertyPath;
        private final T value;

        private PropertyUpdate(long j2, String str, T t) {
            str.getClass();
            this.handle = j2;
            this.propertyPath = str;
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-iFQtAB8$default, reason: not valid java name */
        public static /* synthetic */ PropertyUpdate m180copyiFQtAB8$default(PropertyUpdate propertyUpdate, long j2, String str, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                j2 = propertyUpdate.handle;
            }
            if ((i2 & 2) != 0) {
                str = propertyUpdate.propertyPath;
            }
            if ((i2 & 4) != 0) {
                obj = propertyUpdate.value;
            }
            return propertyUpdate.m182copyiFQtAB8(j2, str, obj);
        }

        /* JADX INFO: renamed from: component1-VPLto4w, reason: not valid java name and from getter */
        public final long getHandle() {
            return this.handle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPropertyPath() {
            return this.propertyPath;
        }

        public final T component3() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-iFQtAB8, reason: not valid java name */
        public final PropertyUpdate<T> m182copyiFQtAB8(long handle, @NotNull String propertyPath, T value) {
            propertyPath.getClass();
            return new PropertyUpdate<>(handle, propertyPath, value, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyUpdate)) {
                return false;
            }
            PropertyUpdate propertyUpdate = (PropertyUpdate) other;
            return ViewModelInstanceHandle.m228equalsimpl0(this.handle, propertyUpdate.handle) && Intrinsics.e(this.propertyPath, propertyUpdate.propertyPath) && Intrinsics.e(this.value, propertyUpdate.value);
        }

        /* JADX INFO: renamed from: getHandle-VPLto4w, reason: not valid java name */
        public final long m183getHandleVPLto4w() {
            return this.handle;
        }

        @NotNull
        public final String getPropertyPath() {
            return this.propertyPath;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            int iB = w.b(ViewModelInstanceHandle.m229hashCodeimpl(this.handle) * 31, 31, this.propertyPath);
            T t = this.value;
            return iB + (t == null ? 0 : t.hashCode());
        }

        @NotNull
        public String toString() {
            String strM230toStringimpl = ViewModelInstanceHandle.m230toStringimpl(this.handle);
            String str = this.propertyPath;
            return androidx.activity.a.o(w.w("PropertyUpdate(handle=", strM230toStringimpl, ", propertyPath=", str, ", value="), this.value, ")");
        }

        public /* synthetic */ PropertyUpdate(long j2, String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, str, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommandQueue() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ CommandQueue(RenderContext renderContext, CommandQueueBridge commandQueueBridge, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            renderContext = new RenderContextGL(null, null, null, 7, null);
        }
        this(renderContext, (i2 & 2) != 0 ? new CommandQueueJNIBridge() : commandQueueBridge);
    }
}

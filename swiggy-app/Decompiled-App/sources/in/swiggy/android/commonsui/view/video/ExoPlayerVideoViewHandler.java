package in.swiggy.android.commonsui.view.video;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.b0;
import androidx.compose.foundation.lazy.layout.p1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.appsflyer.internal.k;
import com.bumptech.glide.o;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.trackselection.w;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.ui.x0;
import com.google.android.exoplayer2.ui.y0;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.upstream.p;
import com.google.android.exoplayer2.upstream.q;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.upstream.z;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.common.WanType;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dls.textview.DlsTextView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u0002:\n¥\u0001¦\u0001§\u0001¨\u0001©\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u000fJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u000fJ\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u000fJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010\u0018J\u000f\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u001f\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u0010\u000fJ\u000f\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010\u000fJ\u000f\u00109\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010\u000fJ\u000f\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010\u000fJ\u000f\u0010<\u001a\u00020\u000bH\u0002¢\u0006\u0004\b<\u0010\u000fJ\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010\u000fJ\u000f\u0010>\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010\u000fJ\u000f\u0010?\u001a\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010\u000fJ\u000f\u0010@\u001a\u00020\u000bH\u0002¢\u0006\u0004\b@\u0010\u000fJ\u000f\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010\u000fJ\u000f\u0010B\u001a\u00020\u000bH\u0002¢\u0006\u0004\bB\u0010\u000fJ\u000f\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010\u000fJ\u000f\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010\u000fJ\u000f\u0010E\u001a\u00020\u000bH\u0002¢\u0006\u0004\bE\u0010\u000fJ\u000f\u0010F\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010\u000fJ\u000f\u0010G\u001a\u00020\u000bH\u0002¢\u0006\u0004\bG\u0010\u000fJ\u000f\u0010H\u001a\u00020\u000bH\u0002¢\u0006\u0004\bH\u0010\u000fJ\u000f\u0010I\u001a\u00020\u000bH\u0002¢\u0006\u0004\bI\u0010\u000fJ\u000f\u0010J\u001a\u00020\u000bH\u0002¢\u0006\u0004\bJ\u0010\u000fJ\u000f\u0010K\u001a\u00020\u000bH\u0002¢\u0006\u0004\bK\u0010\u000fJ\u0017\u0010M\u001a\u00020.2\u0006\u0010L\u001a\u00020!H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bO\u0010\u000fJ\u0019\u0010S\u001a\u0004\u0018\u00010R2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u001dH\u0002¢\u0006\u0004\bU\u0010\u001fJ\u000f\u0010V\u001a\u00020\u000bH\u0002¢\u0006\u0004\bV\u0010\u000fJ\u0019\u0010X\u001a\u00020\u000b2\b\u0010Q\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u00020\u000b2\b\u0010Q\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bZ\u0010YJ\u000f\u0010[\u001a\u00020\u000bH\u0002¢\u0006\u0004\b[\u0010\u000fJ\u0017\u0010\\\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\\\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010]R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010^R\u0014\u0010_\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010d\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010eR\u0014\u0010g\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010eR\u0014\u0010h\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010eR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010kR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010eR\u0014\u0010q\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010eR\u0014\u0010r\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010eR\u0014\u0010s\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010eR\u0014\u0010t\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010eR\u0014\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u00060|R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u007f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0080\u0001R\u0019\u0010\u0082\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001d\u0010\u0092\u0001\u001a\b0\u0090\u0001j\u0003`\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0086\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0086\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0080\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0086\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0080\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001d\u0010¡\u0001\u001a\u00030 \u00018\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001¨\u0006ª\u0001"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler;", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoView;", "Lin/swiggy/android/commonsui/exoplayerpool/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Lin/swiggy/android/commonsui/ui/databinding/g;", "viewDataBinding", "<init>", "(Landroid/content/Context;Lin/swiggy/android/commonsui/ui/databinding/g;)V", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "exoPlayerCustomVideoModel", "", "setExoPlayerCustomVideoModel", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;)V", "onAppeared", "()V", "onAppearing", "onDetachedFromWindow", "onDisappearing", "onDisappeared", "onHidden", "Lcom/google/android/exoplayer2/r;", "player", "onPlayerAvailable", "(Lcom/google/android/exoplayer2/r;)V", "ensureReusablePlayerOwnership", "releasePlayer", "setRootResumed", "setRootPaused", "", "isRootPausedWhenPlaying", "()Z", "sendCompleteVideoGTMEvent", "", "duration", "sendVideoPlayTimeGTMEvent", "(Ljava/lang/Long;)V", "isMuted", "setVideoMuted", "(Z)V", "play", "setVideoPlaying", "handleControlsUI", "initializePlayer", "attachPlayer", "prepareMediaIfNeeded", "", "videoUrl", "videoId", "Lcom/google/android/exoplayer2/source/j0;", "createRemoteVideoMediaSource", "(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/j0;", "Lcom/google/android/exoplayer2/upstream/i;", "buildDataSourceFactory", "()Lcom/google/android/exoplayer2/upstream/i;", "playVideo", "pauseVideo", "releaseOwnedPlayer", "sendPauseEvent", "saveVideoState", "onManualPause", "onManualPlay", "setReplayControlView", "setPauseControllerView", "setPlayingControlView", "setMuteUnmuteControlView", "setOnVideoClickListener", "initFullScreenClickAction", "onFullScreenClicked", "showAndHidePlayControlOverlayLayout", "hidePlayControlOverlayLayout", "onMuteClick", "onUnMuteClick", "startTimer", "stopTimer", "setTimerText", "position", "getTimerText", "(J)Ljava/lang/String;", "setThumbnail", "Lcom/google/android/exoplayer2/ui/StyledPlayerView;", "view", "Landroid/graphics/Bitmap;", "getBitmap", "(Lcom/google/android/exoplayer2/ui/StyledPlayerView;)Landroid/graphics/Bitmap;", "shouldAutoPlay", "loadPlaceholderImageFromURL", "Landroid/view/View;", "animateFadeIn", "(Landroid/view/View;)V", "animateFadeOut", "sendPlayEvent", "sendMuteEvent", "Landroid/content/Context;", "Lin/swiggy/android/commonsui/ui/databinding/g;", "playerView", "Lcom/google/android/exoplayer2/ui/StyledPlayerView;", "Landroid/widget/ImageView;", "thumbnailImageView", "Landroid/widget/ImageView;", "playVideoView", "Landroid/view/View;", "pauseVideoView", "muteView", "unMuteView", "Landroid/widget/TextView;", "positionTextView", "Landroid/widget/TextView;", "durationTextView", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;", "timeBar", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;", "fullScreenView", "bottomControlView", "playEmptyOverlayLayout", "playControlOverlayLayout", "playControlsUILayout", "Lcom/google/android/exoplayer2/upstream/q;", "BANDWIDTH_METER", "Lcom/google/android/exoplayer2/upstream/q;", "Lcom/google/android/exoplayer2/r;", "Lin/swiggy/android/commonsui/exoplayer/f;", "vp9FallbackController", "Lin/swiggy/android/commonsui/exoplayer/f;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$ComponentListener;", "componentListener", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$ComponentListener;", "isOnAppearingCalled", "Z", "isOnDisappearingCalled", "isFromOnAppeared", "isManuallyPaused", "Lio/reactivex/disposables/b;", "subscription", "Lio/reactivex/disposables/b;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayControlViewConstants;", "currentPlayControlView", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayControlViewConstants;", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "currentLifeCycleState", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "Lcom/bumptech/glide/o;", "glide", "Lcom/bumptech/glide/o;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "formatBuilder", "Ljava/lang/StringBuilder;", "Ljava/util/Formatter;", "formatter", "Ljava/util/Formatter;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "timerDisposable", "hidePlayControlOverlayLayoutDisposable", "isVideoPlayTimeEventSent", "overlayDispose", "playerRequestPending", "Lin/swiggy/android/commonsui/exoplayerpool/c;", "leasedPlayerProvider", "Lin/swiggy/android/commonsui/exoplayerpool/c;", "Landroidx/databinding/ObservableBoolean;", "overlayIsShown", "Landroidx/databinding/ObservableBoolean;", "getOverlayIsShown", "()Landroidx/databinding/ObservableBoolean;", "Companion", "PlayControlViewConstants", "ComponentListener", "CacheDataSourceFactory", "PlayerEvents", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ExoPlayerVideoViewHandler implements LifeCycleVideoView, in.swiggy.android.commonsui.exoplayerpool.b {
    private static final long INTERVAL_SECOND = 1000;
    private static final long MAX_FILE_SIZE = 1048576;

    @NotNull
    private static final String PLAY = "Play";

    @NotNull
    private static final String REPLAY = "Replay";

    @NotNull
    private final q BANDWIDTH_METER;

    @NotNull
    private final View bottomControlView;

    @NotNull
    private final ComponentListener componentListener;

    @NotNull
    private final Context context;

    @NotNull
    private LifeCycleVideoViewConstants currentLifeCycleState;

    @NotNull
    private PlayControlViewConstants currentPlayControlView;

    @NotNull
    private final TextView durationTextView;
    private ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;

    @NotNull
    private final StringBuilder formatBuilder;

    @NotNull
    private final Formatter formatter;

    @NotNull
    private final View fullScreenView;

    @NotNull
    private o glide;
    private io.reactivex.disposables.b hidePlayControlOverlayLayoutDisposable;
    private boolean isFromOnAppeared;
    private boolean isManuallyPaused;
    private boolean isOnAppearingCalled;
    private boolean isOnDisappearingCalled;
    private boolean isVideoPlayTimeEventSent;
    private in.swiggy.android.commonsui.exoplayerpool.c leasedPlayerProvider;

    @NotNull
    private final View muteView;
    private io.reactivex.disposables.b overlayDispose;

    @NotNull
    private final ObservableBoolean overlayIsShown;

    @NotNull
    private final View pauseVideoView;

    @NotNull
    private final View playControlOverlayLayout;

    @NotNull
    private final View playControlsUILayout;

    @NotNull
    private final View playEmptyOverlayLayout;

    @NotNull
    private final View playVideoView;
    private r player;
    private boolean playerRequestPending;

    @NotNull
    private final StyledPlayerView playerView;

    @NotNull
    private final TextView positionTextView;
    private io.reactivex.disposables.b subscription;

    @NotNull
    private final ImageView thumbnailImageView;

    @NotNull
    private final DefaultTimeBar timeBar;
    private io.reactivex.disposables.b timerDisposable;

    @NotNull
    private final View unMuteView;

    @NotNull
    private final in.swiggy.android.commonsui.ui.databinding.g viewDataBinding;
    private in.swiggy.android.commonsui.exoplayer.f vp9FallbackController;
    private static final String TAG = "ExoPlayerVideoViewHandler";

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$CacheDataSourceFactory;", "Lcom/google/android/exoplayer2/upstream/i;", "Landroid/content/Context;", LogCategory.CONTEXT, "", "maxFileSize", "<init>", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler;Landroid/content/Context;J)V", "Lcom/google/android/exoplayer2/upstream/j;", "createDataSource", "()Lcom/google/android/exoplayer2/upstream/j;", "Landroid/content/Context;", "J", "Lcom/google/android/exoplayer2/upstream/r;", "defaultDataSourceFactory", "Lcom/google/android/exoplayer2/upstream/r;", "Lcom/google/android/exoplayer2/upstream/cache/p;", "simpleCache$delegate", "Lkotlin/Lazy;", "getSimpleCache", "()Lcom/google/android/exoplayer2/upstream/cache/p;", "simpleCache", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class CacheDataSourceFactory implements i {

        @NotNull
        private final Context context;

        @NotNull
        private final com.google.android.exoplayer2.upstream.r defaultDataSourceFactory;
        private final long maxFileSize;

        /* JADX INFO: renamed from: simpleCache$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy simpleCache;
        final /* synthetic */ ExoPlayerVideoViewHandler this$0;

        public CacheDataSourceFactory(@NotNull ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, Context context, long j2) {
            String str;
            context.getClass();
            this.this$0 = exoPlayerVideoViewHandler;
            this.context = context;
            this.maxFileSize = j2;
            this.simpleCache = LazyKt.lazy(new h(this, 0));
            String string = context.getString(n.app_name);
            int i2 = x.f19759a;
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
                str = "?";
            }
            String str2 = Build.VERSION.RELEASE;
            StringBuilder sb = new StringBuilder(k.b(k.b(k.b(38, string), str), str2));
            sb.append(string);
            sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            sb.append(str);
            sb.append(" (Linux;Android ");
            String strV = l.v(sb, str2, ") ExoPlayerLib/2.17.0");
            q qVarA = new p(this.context).a();
            Context context2 = this.context;
            com.google.android.exoplayer2.ext.okhttp.a aVarA = in.swiggy.android.commonsui.exoplayer.datasource.b.a();
            aVarA.f17204c = strV;
            aVarA.f17205d = qVarA;
            com.google.android.exoplayer2.upstream.r rVar = new com.google.android.exoplayer2.upstream.r(context2, aVarA);
            rVar.f19668c = qVarA;
            this.defaultDataSourceFactory = rVar;
        }

        private final com.google.android.exoplayer2.upstream.cache.p getSimpleCache() {
            return (com.google.android.exoplayer2.upstream.cache.p) this.simpleCache.getF87262a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.google.android.exoplayer2.upstream.cache.p simpleCache_delegate$lambda$0(CacheDataSourceFactory cacheDataSourceFactory) {
            return VideoCache.INSTANCE.getInstance(cacheDataSourceFactory.context);
        }

        @Override // com.google.android.exoplayer2.upstream.i
        @NotNull
        public j createDataSource() {
            com.google.android.exoplayer2.upstream.cache.p simpleCache = getSimpleCache();
            com.google.android.exoplayer2.upstream.r rVar = this.defaultDataSourceFactory;
            s sVar = new s(rVar.f19667a, rVar.b.createDataSource());
            q qVar = rVar.f19668c;
            if (qVar != null) {
                sVar.C(qVar);
            }
            return new com.google.android.exoplayer2.upstream.cache.b(simpleCache, sVar, new z(false), new com.google.android.exoplayer2.upstream.cache.a(getSimpleCache(), this.maxFileSize), null, 3, new in.swiggy.android.commonapp.navigator.e(1));
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J'\u0010\"\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J7\u0010&\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$ComponentListener;", "Lcom/google/android/exoplayer2/m1;", "Lcom/google/android/exoplayer2/ui/x0;", "Lcom/google/android/exoplayer2/analytics/c;", "<init>", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler;)V", "", "playbackState", "", "onPlaybackStateChanged", "(I)V", "onRenderedFirstFrame", "()V", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "onPlayerError", "(Lcom/google/android/exoplayer2/PlaybackException;)V", "Lcom/google/android/exoplayer2/ui/y0;", "timeBar", "", "position", "onScrubStart", "(Lcom/google/android/exoplayer2/ui/y0;J)V", "", "canceled", "onScrubStop", "(Lcom/google/android/exoplayer2/ui/y0;JZ)V", "onScrubMove", "Lcom/google/android/exoplayer2/analytics/a;", "eventTime", "Lcom/google/android/exoplayer2/source/u;", "loadEventInfo", "Lcom/google/android/exoplayer2/source/c0;", "mediaLoadData", "onLoadCompleted", "(Lcom/google/android/exoplayer2/analytics/a;Lcom/google/android/exoplayer2/source/u;Lcom/google/android/exoplayer2/source/c0;)V", "Ljava/io/IOException;", "wasCanceled", "onLoadError", "(Lcom/google/android/exoplayer2/analytics/a;Lcom/google/android/exoplayer2/source/u;Lcom/google/android/exoplayer2/source/c0;Ljava/io/IOException;Z)V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class ComponentListener implements m1, x0, com.google.android.exoplayer2.analytics.c {
        public ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.audio.g gVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioCodecError(com.google.android.exoplayer2.analytics.a aVar, Exception exc) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(com.google.android.exoplayer2.analytics.a aVar, String str, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioDecoderReleased(com.google.android.exoplayer2.analytics.a aVar, String str) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioDisabled(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioEnabled(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(com.google.android.exoplayer2.analytics.a aVar, o0 o0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(com.google.android.exoplayer2.analytics.a aVar, long j2) {
        }

        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioSinkError(com.google.android.exoplayer2.analytics.a aVar, Exception exc) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioUnderrun(com.google.android.exoplayer2.analytics.a aVar, int i2, long j2, long j3) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(k1 k1Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onBandwidthEstimate(com.google.android.exoplayer2.analytics.a aVar, int i2, long j2, long j3) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onCues(com.google.android.exoplayer2.analytics.a aVar, List list) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onDecoderDisabled(com.google.android.exoplayer2.analytics.a aVar, int i2, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onDecoderEnabled(com.google.android.exoplayer2.analytics.a aVar, int i2, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onDecoderInitialized(com.google.android.exoplayer2.analytics.a aVar, int i2, String str, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onDecoderInputFormatChanged(com.google.android.exoplayer2.analytics.a aVar, int i2, o0 o0Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.l lVar) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.a aVar, c0 c0Var) {
        }

        public /* bridge */ /* synthetic */ void onDrmKeysLoaded(com.google.android.exoplayer2.analytics.a aVar) {
        }

        public /* bridge */ /* synthetic */ void onDrmKeysRemoved(com.google.android.exoplayer2.analytics.a aVar) {
        }

        public /* bridge */ /* synthetic */ void onDrmKeysRestored(com.google.android.exoplayer2.analytics.a aVar) {
        }

        @Deprecated
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(com.google.android.exoplayer2.analytics.a aVar) {
        }

        public /* bridge */ /* synthetic */ void onDrmSessionManagerError(com.google.android.exoplayer2.analytics.a aVar, Exception exc) {
        }

        public /* bridge */ /* synthetic */ void onDrmSessionReleased(com.google.android.exoplayer2.analytics.a aVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onDroppedVideoFrames(com.google.android.exoplayer2.analytics.a aVar, int i2, long j2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onEvents(o1 o1Var, l1 l1Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public void onLoadCompleted(@NotNull com.google.android.exoplayer2.analytics.a eventTime, @NotNull u loadEventInfo, @NotNull c0 mediaLoadData) {
            PlayerEvents playerEvents;
            eventTime.getClass();
            loadEventInfo.getClass();
            mediaLoadData.getClass();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel == null || (playerEvents = exoPlayerCustomVideoModel.getPlayerEvents()) == null) {
                return;
            }
            Map map = loadEventInfo.b;
            map.getClass();
            Uri uri = loadEventInfo.f18919a;
            uri.getClass();
            PlayerEvents.logMediaPlatformNREvent$default(playerEvents, map, uri, loadEventInfo.f18920c, null, 8, null);
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public void onLoadError(@NotNull com.google.android.exoplayer2.analytics.a eventTime, @NotNull u loadEventInfo, @NotNull c0 mediaLoadData, @NotNull IOException error, boolean wasCanceled) {
            PlayerEvents playerEvents;
            eventTime.getClass();
            loadEventInfo.getClass();
            mediaLoadData.getClass();
            error.getClass();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel == null || (playerEvents = exoPlayerCustomVideoModel.getPlayerEvents()) == null) {
                return;
            }
            Map<String, ? extends List<String>> map = loadEventInfo.b;
            map.getClass();
            Uri uri = loadEventInfo.f18919a;
            uri.getClass();
            long j2 = loadEventInfo.f18920c;
            HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException = error instanceof HttpDataSource$InvalidResponseCodeException ? (HttpDataSource$InvalidResponseCodeException) error : null;
            playerEvents.logMediaPlatformNREvent(map, uri, j2, httpDataSource$InvalidResponseCodeException != null ? Integer.valueOf(httpDataSource$InvalidResponseCodeException.b) : null);
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onLoadStarted(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z) {
        }

        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onMediaItemTransition(com.google.android.exoplayer2.x0 x0Var, int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(z0 z0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onMetadata(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.metadata.Metadata metadata) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z, int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(j1 j1Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        public void onPlaybackStateChanged(int playbackState) {
            ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
            VideoState videoState;
            r rVar = ExoPlayerVideoViewHandler.this.player;
            boolean zH = rVar != null ? rVar.H() : false;
            if (playbackState == 3 && zH) {
                ExoPlayerVideoViewHandler.this.startTimer();
            } else {
                ExoPlayerVideoViewHandler.this.stopTimer();
            }
            if (playbackState == 1) {
                ExoPlayerVideoViewHandler.this.setPauseControllerView();
                return;
            }
            if (playbackState == 2) {
                if (zH) {
                    return;
                }
                ExoPlayerVideoViewHandler.this.setPauseControllerView();
                return;
            }
            if (playbackState != 3) {
                if (playbackState != 4) {
                    return;
                }
                ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
                if (exoPlayerCustomVideoModel != null && (videoState = exoPlayerCustomVideoModel.getVideoState()) != null) {
                    videoState.setCurrentPosition(0L);
                }
                ExoPlayerVideoViewHandler.this.setReplayControlView();
                ExoPlayerVideoViewHandler.this.sendCompleteVideoGTMEvent();
                return;
            }
            ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = ExoPlayerVideoViewHandler.this;
            if (zH) {
                exoPlayerVideoViewHandler.setPlayingControlView();
                ExoPlayerVideoViewHandler.this.sendPlayEvent();
                return;
            }
            exoPlayerVideoViewHandler.setPauseControllerView();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 == null || (sealedPlayerEvents = exoPlayerCustomVideoModel2.getSealedPlayerEvents()) == null) {
                return;
            }
            sealedPlayerEvents.f(SealedExoPlayerEvents.PauseEvent.INSTANCE);
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public void onPlayerError(@NotNull PlaybackException error) {
            PlayerEvents playerEvents;
            com.google.android.exoplayer2.x0 x0VarI;
            v0 v0Var;
            Uri uri;
            error.getClass();
            in.swiggy.android.commonsui.exoplayer.f fVar = ExoPlayerVideoViewHandler.this.vp9FallbackController;
            if (fVar == null || !fVar.d(error)) {
                r rVar = ExoPlayerVideoViewHandler.this.player;
                String string = (rVar == null || (x0VarI = rVar.i()) == null || (v0Var = x0VarI.b) == null || (uri = v0Var.f19772a) == null) ? null : uri.toString();
                if (string == null) {
                    string = "";
                }
                ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
                if (exoPlayerCustomVideoModel == null || (playerEvents = exoPlayerCustomVideoModel.getPlayerEvents()) == null) {
                    return;
                }
                playerEvents.logMediaError(error, string);
            }
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlayerReleased(com.google.android.exoplayer2.analytics.a aVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z, int i2) {
        }

        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(z0 z0Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public void onRenderedFirstFrame() {
            in.swiggy.android.commonsui.exoplayer.f fVar = ExoPlayerVideoViewHandler.this.vp9FallbackController;
            if (fVar != null) {
                fVar.c();
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
            if ((exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) != null) {
                ExoPlayerVideoViewHandler.this.thumbnailImageView.setVisibility(4);
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = ExoPlayerVideoViewHandler.this;
                exoPlayerVideoViewHandler.animateFadeOut(exoPlayerVideoViewHandler.playControlOverlayLayout);
            }
            ExoPlayerVideoViewHandler.this.bottomControlView.setVisibility(0);
            ExoPlayerVideoViewHandler.this.setTimerText();
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i2) {
        }

        @Override // com.google.android.exoplayer2.ui.x0
        public void onScrubMove(@NotNull y0 timeBar, long position) {
            timeBar.getClass();
            timeBar.setPosition(position);
        }

        @Override // com.google.android.exoplayer2.ui.x0
        public void onScrubStart(@NotNull y0 timeBar, long position) {
            timeBar.getClass();
        }

        @Override // com.google.android.exoplayer2.ui.x0
        public void onScrubStop(@NotNull y0 timeBar, long position, boolean canceled) {
            VideoState videoState;
            timeBar.getClass();
            if (canceled) {
                return;
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = ExoPlayerVideoViewHandler.this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel != null && (videoState = exoPlayerCustomVideoModel.getVideoState()) != null) {
                videoState.setCurrentPosition(position);
            }
            ExoPlayerVideoViewHandler.this.playVideo();
        }

        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j2) {
        }

        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j2) {
        }

        @Override // com.google.android.exoplayer2.m1
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekProcessed() {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekStarted(com.google.android.exoplayer2.analytics.a aVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onShuffleModeChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(com.google.android.exoplayer2.analytics.a aVar, boolean z) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i2, int i3) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onTimelineChanged(c2 c2Var, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(com.google.android.exoplayer2.analytics.a aVar, w wVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onTracksChanged(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.s sVar) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onTracksInfoChanged(e2 e2Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onUpstreamDiscarded(com.google.android.exoplayer2.analytics.a aVar, c0 c0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoCodecError(com.google.android.exoplayer2.analytics.a aVar, Exception exc) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(com.google.android.exoplayer2.analytics.a aVar, String str, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoDecoderReleased(com.google.android.exoplayer2.analytics.a aVar, String str) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoDisabled(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoEnabled(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.decoder.d dVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(com.google.android.exoplayer2.analytics.a aVar, long j2, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(com.google.android.exoplayer2.analytics.a aVar, o0 o0Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(com.google.android.exoplayer2.analytics.a aVar, int i2, int i3, int i4, float f2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(com.google.android.exoplayer2.audio.g gVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(com.google.android.exoplayer2.analytics.a aVar, String str, long j2, long j3) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(com.google.android.exoplayer2.analytics.a aVar, o0 o0Var, com.google.android.exoplayer2.decoder.g gVar) {
        }

        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(com.google.android.exoplayer2.analytics.a aVar, k1 k1Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.l lVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(com.google.android.exoplayer2.analytics.a aVar, int i2, boolean z) {
        }

        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onEvents(o1 o1Var, com.google.android.exoplayer2.analytics.b bVar) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.m1
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        }

        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(com.google.android.exoplayer2.analytics.a aVar, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.x0 x0Var, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(com.google.android.exoplayer2.analytics.a aVar, z0 z0Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(com.google.android.exoplayer2.analytics.a aVar, j1 j1Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(com.google.android.exoplayer2.analytics.a aVar, PlaybackException playbackException) {
        }

        @Override // com.google.android.exoplayer2.m1
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i2) {
        }

        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(com.google.android.exoplayer2.analytics.a aVar, z0 z0Var) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(n1 n1Var, n1 n1Var2, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(com.google.android.exoplayer2.analytics.a aVar, long j2) {
        }

        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(com.google.android.exoplayer2.analytics.a aVar, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekProcessed(com.google.android.exoplayer2.analytics.a aVar) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(com.google.android.exoplayer2.analytics.a aVar, int i2, int i3) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onTimelineChanged(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(w wVar) {
        }

        @Override // com.google.android.exoplayer2.m1
        @Deprecated
        public /* bridge */ /* synthetic */ void onTracksChanged(com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.s sVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onTracksInfoChanged(com.google.android.exoplayer2.analytics.a aVar, e2 e2Var) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(com.google.android.exoplayer2.analytics.a aVar, String str, long j2, long j3) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(com.google.android.exoplayer2.analytics.a aVar, o0 o0Var, com.google.android.exoplayer2.decoder.g gVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(com.google.android.exoplayer2.analytics.a aVar, com.google.android.exoplayer2.video.u uVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(com.google.android.exoplayer2.analytics.a aVar, float f2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }

        @Override // com.google.android.exoplayer2.m1
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.a aVar, n1 n1Var, n1 n1Var2, int i2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame(com.google.android.exoplayer2.analytics.a aVar, Object obj, long j2) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlayerError(com.google.android.exoplayer2.analytics.a aVar, PlaybackException playbackException) {
        }

        @Override // com.google.android.exoplayer2.analytics.c
        public /* bridge */ /* synthetic */ void onPlaybackStateChanged(com.google.android.exoplayer2.analytics.a aVar, int i2) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayControlViewConstants;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BUFFERING", "PLAYING", "PAUSE", "REPLAY", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum PlayControlViewConstants {
        NONE,
        BUFFERING,
        PLAYING,
        PAUSE,
        REPLAY;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    public ExoPlayerVideoViewHandler(@NotNull Context context, @NotNull in.swiggy.android.commonsui.ui.databinding.g gVar) {
        context.getClass();
        gVar.getClass();
        this.context = context;
        this.viewDataBinding = gVar;
        StyledPlayerView styledPlayerView = gVar.G;
        styledPlayerView.getClass();
        this.playerView = styledPlayerView;
        ImageView imageView = gVar.B;
        imageView.getClass();
        this.thumbnailImageView = imageView;
        ImageView imageView2 = gVar.F;
        imageView2.getClass();
        this.playVideoView = imageView2;
        ImageView imageView3 = gVar.E;
        imageView3.getClass();
        this.pauseVideoView = imageView3;
        FrameLayout frameLayout = gVar.C;
        frameLayout.getClass();
        this.muteView = frameLayout;
        FrameLayout frameLayout2 = gVar.J;
        frameLayout2.getClass();
        this.unMuteView = frameLayout2;
        DlsTextView dlsTextView = gVar.H;
        dlsTextView.getClass();
        this.positionTextView = dlsTextView;
        DlsTextView dlsTextView2 = gVar.y;
        dlsTextView2.getClass();
        this.durationTextView = dlsTextView2;
        DefaultTimeBar defaultTimeBar = gVar.I;
        defaultTimeBar.getClass();
        this.timeBar = defaultTimeBar;
        FrameLayout frameLayout3 = gVar.A;
        frameLayout3.getClass();
        this.fullScreenView = frameLayout3;
        LinearLayout linearLayout = gVar.w;
        linearLayout.getClass();
        this.bottomControlView = linearLayout;
        FrameLayout frameLayout4 = gVar.z;
        frameLayout4.getClass();
        this.playEmptyOverlayLayout = frameLayout4;
        FrameLayout frameLayout5 = gVar.D;
        frameLayout5.getClass();
        this.playControlOverlayLayout = frameLayout5;
        FrameLayout frameLayout6 = gVar.x;
        frameLayout6.getClass();
        this.playControlsUILayout = frameLayout6;
        this.BANDWIDTH_METER = new p(context).a();
        ComponentListener componentListener = new ComponentListener();
        this.componentListener = componentListener;
        this.currentPlayControlView = PlayControlViewConstants.NONE;
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_IDLE;
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(context).f(context);
        eVar.getClass();
        this.glide = eVar;
        StringBuilder sb = new StringBuilder();
        this.formatBuilder = sb;
        this.formatter = new Formatter(sb, Locale.getDefault());
        defaultTimeBar.x.add(componentListener);
        styledPlayerView.setResizeMode(3);
        dlsTextView.setText("00:00");
        dlsTextView2.setText("00:00");
        setOnVideoClickListener();
        this.overlayIsShown = new ObservableBoolean(true);
    }

    private final void animateFadeIn(View view) {
        if (view == null || view.getAlpha() == 1.0f) {
            return;
        }
        view.animate().cancel();
        view.animate().alpha(1.0f).setStartDelay(0L).setDuration(200L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateFadeOut(View view) {
        if (view == null || view.getAlpha() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        view.animate().cancel();
        view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setStartDelay(500L).start();
    }

    private final void attachPlayer(r player) {
        VideoState videoState;
        player.W(this.componentListener);
        player.k0(this.componentListener);
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        player.v(exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getPlayWhenReady() : false);
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        player.seekTo((exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) ? 0L : videoState.getCurrentPosition());
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = this.exoPlayerCustomVideoModel;
        player.T(exoPlayerCustomVideoModel3 != null ? exoPlayerCustomVideoModel3.getVolume() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        setMuteUnmuteControlView();
        player.j();
        this.playerView.setPlayer(player);
    }

    private final i buildDataSourceFactory() {
        p1 p1Var = new p1();
        p1Var.f4047f = "swiggy";
        p1Var.f4046e = this.BANDWIDTH_METER;
        return p1Var;
    }

    private final j0 createRemoteVideoMediaSource(String videoUrl, String videoId) {
        CacheDataSourceFactory cacheDataSourceFactory = new CacheDataSourceFactory(this, this.context, 1048576L);
        b0 b0Var = new b0(new com.google.android.exoplayer2.extractor.h(), 25);
        com.google.android.exoplayer2.upstream.w wVar = new com.google.android.exoplayer2.upstream.w();
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        videoId.getClass();
        Uri uri = Uri.parse(videoUrl);
        v0 v0Var = uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null;
        com.google.android.exoplayer2.x0 x0Var = new com.google.android.exoplayer2.x0(videoId, new s0(q0Var), v0Var, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
        v0Var.getClass();
        v0 v0Var2 = x0Var.b;
        v0Var2.getClass();
        v0Var2.getClass();
        com.google.android.exoplayer2.source.z0 z0Var = new com.google.android.exoplayer2.source.z0(x0Var, cacheDataSourceFactory, b0Var, com.google.android.exoplayer2.drm.g.f17176a, wVar, 1048576);
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        return Intrinsics.e(exoPlayerCustomVideoModel != null ? Boolean.valueOf(exoPlayerCustomVideoModel.getShouldLoop()) : null, Boolean.TRUE) ? new com.google.android.exoplayer2.source.x(z0Var) : z0Var;
    }

    private final Bitmap getBitmap(StyledPlayerView view) {
        if (this.player != null) {
            View videoSurfaceView = view.getVideoSurfaceView();
            TextureView textureView = videoSurfaceView instanceof TextureView ? (TextureView) videoSurfaceView : null;
            Bitmap bitmap = textureView != null ? textureView.getBitmap() : null;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.WEBP, 60, byteArrayOutputStream);
                return BitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            }
        }
        return null;
    }

    private final String getTimerText(long position) {
        if (position == -9223372036854775807L) {
            position = 0;
        }
        long j2 = (position + 500) / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        this.formatBuilder.setLength(0);
        Formatter formatter = this.formatter;
        if (j5 > 0) {
            String string = formatter.format("%d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString();
            string.getClass();
            return string;
        }
        String string2 = formatter.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j3)).toString();
        string2.getClass();
        return string2;
    }

    private final void handleControlsUI() {
        View view = this.playControlsUILayout;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        view.setVisibility(Intrinsics.e(exoPlayerCustomVideoModel != null ? Boolean.valueOf(exoPlayerCustomVideoModel.getHideControls()) : null, Boolean.TRUE) ? 8 : 0);
    }

    private final void hidePlayControlOverlayLayout() {
        io.reactivex.disposables.b bVar = this.hidePlayControlOverlayLayoutDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.hidePlayControlOverlayLayoutDisposable = com.bumptech.glide.f.n(10L, new c(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hidePlayControlOverlayLayout$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler) {
        exoPlayerVideoViewHandler.overlayIsShown.f(false);
        exoPlayerVideoViewHandler.playControlOverlayLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(0L).setDuration(200L).start();
        return Unit.f87273a;
    }

    private final void initFullScreenClickAction() {
        Function0<Unit> fullScreenClickAction;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        int i2 = 8;
        if (exoPlayerCustomVideoModel == null || (fullScreenClickAction = exoPlayerCustomVideoModel.getFullScreenClickAction()) == null) {
            this.fullScreenView.setVisibility(8);
            return;
        }
        View view = this.fullScreenView;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        int i3 = 1;
        if (exoPlayerCustomVideoModel2 != null && exoPlayerCustomVideoModel2.getShowFullScreenIcon()) {
            i2 = 0;
        }
        view.setVisibility(i2);
        this.fullScreenView.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(i3, (Object) this, (Function0) fullScreenClickAction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFullScreenClickAction$lambda$0$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, Function0 function0, View view) {
        exoPlayerVideoViewHandler.onFullScreenClicked();
        function0.invoke();
    }

    private final void initializePlayer() {
        in.swiggy.android.commonsui.exoplayerpool.c reusablePlayerProvider;
        if (this.player == null) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel != null && (reusablePlayerProvider = exoPlayerCustomVideoModel.getReusablePlayerProvider()) != null) {
                if (this.playerRequestPending) {
                    return;
                }
                this.playerRequestPending = true;
                this.leasedPlayerProvider = reusablePlayerProvider;
                reusablePlayerProvider.f(this, ExoPlayerProvider$Priority.Immediate);
                return;
            }
            r rVarBuild = ExoPlayerCustomVideoPlayerFactory.INSTANCE.build(this.context);
            this.player = rVarBuild;
            if (rVarBuild != null) {
                attachPlayer(rVarBuild);
            }
        }
        prepareMediaIfNeeded();
    }

    private final void loadPlaceholderImageFromURL() {
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        String thumbnailId = exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getThumbnailId() : null;
        boolean zV0 = com.google.android.play.core.appupdate.b.v0(thumbnailId);
        ImageView imageView = this.thumbnailImageView;
        if (!zV0) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        View view = this.viewDataBinding.f10142e;
        view.getClass();
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if ((exoPlayerCustomVideoModel2 != null ? exoPlayerCustomVideoModel2.getReusablePlayerProvider() : null) == null || !CollectionsKt.N(kotlin.collections.x.U(new String[]{"http", "https"}), Uri.parse(thumbnailId).getScheme())) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel3 == null || !exoPlayerCustomVideoModel3.getIsFromDoGallery()) {
                thumbnailId = m.s(view.getHeight(), view.getWidth(), this.context, thumbnailId);
            } else {
                this.thumbnailImageView.getLayoutParams().width = -2;
                this.thumbnailImageView.getLayoutParams().height = -2;
                this.thumbnailImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                thumbnailId = m.s(-1, view.getWidth(), this.context, thumbnailId);
            }
        }
        this.glide.t(thumbnailId).a(new in.swiggy.android.commonsui.glide.b().c()).P(this.thumbnailImageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean onAppearing$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler) {
        VideoState videoState;
        VideoState videoState2;
        VideoState videoState3;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants = exoPlayerVideoViewHandler.currentLifeCycleState;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants2 = LifeCycleVideoViewConstants.ON_APPEARING;
        if (lifeCycleVideoViewConstants == lifeCycleVideoViewConstants2 || lifeCycleVideoViewConstants == LifeCycleVideoViewConstants.ON_APPEARED) {
            return Boolean.TRUE;
        }
        exoPlayerVideoViewHandler.currentLifeCycleState = lifeCycleVideoViewConstants2;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = exoPlayerVideoViewHandler.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null || videoState2.getState() != 4) {
            exoPlayerVideoViewHandler.setPauseControllerView();
            exoPlayerVideoViewHandler.setMuteUnmuteControlView();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = exoPlayerVideoViewHandler.exoPlayerCustomVideoModel;
            if (com.facebook.appevents.j.C((exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) ? null : Boolean.valueOf(videoState.getIsManuallyPaused())) && exoPlayerVideoViewHandler.shouldAutoPlay()) {
                exoPlayerVideoViewHandler.initializePlayer();
            }
        } else {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = exoPlayerVideoViewHandler.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel3 != null && (videoState3 = exoPlayerCustomVideoModel3.getVideoState()) != null) {
                videoState3.setCurrentPosition(0L);
            }
            exoPlayerVideoViewHandler.setReplayControlView();
        }
        exoPlayerVideoViewHandler.isOnAppearingCalled = true;
        if (exoPlayerVideoViewHandler.isFromOnAppeared) {
            exoPlayerVideoViewHandler.onAppeared();
        }
        return Boolean.TRUE;
    }

    private final void onFullScreenClicked() {
        saveVideoState();
        pauseVideo();
        setPauseControllerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onManualPause() {
        this.isManuallyPaused = true;
        saveVideoState();
        pauseVideo();
        setPauseControllerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onManualPlay() {
        VideoState videoState;
        this.isManuallyPaused = false;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (videoState = exoPlayerCustomVideoModel.getVideoState()) != null) {
            videoState.setManuallyPaused(false);
        }
        playVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMuteClick() {
        VideoState videoState;
        VideoState videoState2;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (com.facebook.appevents.j.C((exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null) ? null : Boolean.valueOf(videoState2.isVideoMuted))) {
            this.muteView.setVisibility(8);
            this.unMuteView.setVisibility(0);
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 != null && (videoState = exoPlayerCustomVideoModel2.getVideoState()) != null) {
                videoState.isVideoMuted = true;
            }
            r rVar = this.player;
            if (rVar != null) {
                rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            showAndHidePlayControlOverlayLayout();
            sendMuteEvent(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUnMuteClick() {
        VideoState videoState;
        VideoState videoState2;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (Intrinsics.e((exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null) ? null : Boolean.valueOf(videoState2.isVideoMuted), Boolean.TRUE)) {
            this.muteView.setVisibility(0);
            this.unMuteView.setVisibility(8);
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 != null && (videoState = exoPlayerCustomVideoModel2.getVideoState()) != null) {
                videoState.isVideoMuted = false;
            }
            r rVar = this.player;
            if (rVar != null) {
                rVar.T(1.0f);
            }
            showAndHidePlayControlOverlayLayout();
            sendMuteEvent(false);
        }
    }

    private final void pauseVideo() {
        if (this.player != null) {
            stopTimer();
            r rVar = this.player;
            if (rVar != null) {
                rVar.v(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playVideo() {
        VideoState videoState;
        VideoState videoState2;
        r rVar = this.player;
        if (rVar == null) {
            initializePlayer();
        } else {
            if (rVar != null) {
                ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
                rVar.seekTo((exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null) ? 0L : videoState2.getCurrentPosition());
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            boolean zE = Intrinsics.e((exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) ? null : Boolean.valueOf(videoState.isVideoMuted), Boolean.TRUE);
            r rVar2 = this.player;
            if (zE) {
                if (rVar2 != null) {
                    rVar2.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            } else if (rVar2 != null) {
                rVar2.T(1.0f);
            }
            setMuteUnmuteControlView();
        }
        r rVar3 = this.player;
        if (rVar3 != null) {
            rVar3.v(true);
        }
    }

    private final void prepareMediaIfNeeded() {
        BusinessLine businessLine;
        String strS;
        BusinessLine businessLine2;
        r rVar = this.player;
        if (rVar == null) {
            return;
        }
        int i2 = 2;
        if (rVar.Z() == 2 || rVar.Z() == 3) {
            return;
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        String videoId = exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getVideoId() : null;
        if (videoId == null || !com.google.android.play.core.appupdate.b.v0(videoId)) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (com.google.android.play.core.appupdate.b.v0(exoPlayerCustomVideoModel2 != null ? exoPlayerCustomVideoModel2.getLocalFileNameInAssets() : null)) {
                e eVar = new e(this, i2);
                ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = this.exoPlayerCustomVideoModel;
                Uri uri = Uri.parse("assets:///" + (exoPlayerCustomVideoModel3 != null ? exoPlayerCustomVideoModel3.getLocalFileNameInAssets() : null));
                b0 b0Var = new b0(new com.google.android.exoplayer2.extractor.h(), 25);
                com.google.android.exoplayer2.upstream.w wVar = new com.google.android.exoplayer2.upstream.w();
                com.google.android.exoplayer2.x0 x0VarA = com.google.android.exoplayer2.x0.a(uri);
                x0VarA.b.getClass();
                x0VarA.b.getClass();
                x0VarA.b.getClass();
                rVar.o0(new com.google.android.exoplayer2.source.z0(x0VarA, eVar, b0Var, com.google.android.exoplayer2.drm.g.f17176a, wVar, 1048576), true);
                rVar.b();
                return;
            }
            return;
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel4 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel4 == null || !exoPlayerCustomVideoModel4.getAddDimensionsToVideoUrl()) {
            Context context = this.context;
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel5 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel5 == null || (businessLine = exoPlayerCustomVideoModel5.getBusinessLine()) == null) {
                businessLine = BusinessLine.Food;
            }
            strS = in.swiggy.android.commons.utils.imageutil.g.s(videoId, context, 0, 0, false, businessLine, false, 92);
        } else {
            View view = this.viewDataBinding.f10142e;
            view.getClass();
            Context context2 = this.context;
            int height = view.getHeight();
            int width = view.getWidth();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel6 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel6 == null || (businessLine2 = exoPlayerCustomVideoModel6.getBusinessLine()) == null) {
                businessLine2 = BusinessLine.Food;
            }
            strS = in.swiggy.android.commons.utils.imageutil.g.s(videoId, context2, height, width, false, businessLine2, false, 80);
        }
        this.vp9FallbackController = new in.swiggy.android.commonsui.exoplayer.f(rVar, new Function2() { // from class: in.swiggy.android.commonsui.view.video.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExoPlayerVideoViewHandler.prepareMediaIfNeeded$lambda$0(this.f32996a, (String) obj, (String) obj2);
            }
        });
        rVar.o0(createRemoteVideoMediaSource(strS, videoId), false);
        rVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 prepareMediaIfNeeded$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, String str, String str2) {
        str.getClass();
        str2.getClass();
        return exoPlayerVideoViewHandler.createRemoteVideoMediaSource(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j prepareMediaIfNeeded$lambda$1(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler) {
        return new com.google.android.exoplayer2.upstream.b(exoPlayerVideoViewHandler.context);
    }

    private final void releaseOwnedPlayer() {
        VideoState videoState;
        io.reactivex.disposables.b bVar = this.subscription;
        if (bVar != null) {
            bVar.dispose();
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && exoPlayerCustomVideoModel.getIsPauseEventPending()) {
            sendPauseEvent();
        }
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.leasedPlayerProvider;
        if (this.playerRequestPending) {
            this.playerRequestPending = false;
            if (cVar != null) {
                cVar.e(this);
            }
            this.leasedPlayerProvider = null;
        }
        if (this.player != null) {
            in.swiggy.android.commonsui.exoplayer.f fVar = this.vp9FallbackController;
            if (fVar != null) {
                fVar.a();
            }
            this.vp9FallbackController = null;
            setThumbnail();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 != null && (videoState = exoPlayerCustomVideoModel2.getVideoState()) != null) {
                r rVar = this.player;
                videoState.setCurrentPosition(rVar != null ? rVar.q0() : 0L);
            }
            if (cVar != null) {
                stopTimer();
                this.playerView.setPlayer(null);
                r rVar2 = this.player;
                if (rVar2 != null) {
                    rVar2.l(this.componentListener);
                }
                r rVar3 = this.player;
                if (rVar3 != null) {
                    rVar3.Q(this.componentListener);
                }
                this.player = null;
                cVar.e(this);
                this.leasedPlayerProvider = null;
                return;
            }
            r rVar4 = this.player;
            if (rVar4 != null) {
                rVar4.stop();
            }
            r rVar5 = this.player;
            if (rVar5 != null) {
                rVar5.release();
            }
            r rVar6 = this.player;
            if (rVar6 != null) {
                rVar6.l(this.componentListener);
            }
            r rVar7 = this.player;
            if (rVar7 != null) {
                rVar7.Q(this.componentListener);
            }
            this.player = null;
        }
    }

    private final void saveVideoState() {
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        VideoState videoState;
        VideoState videoState2;
        VideoState videoState3;
        VideoState videoState4;
        r rVar = this.player;
        if (rVar != null) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 != null) {
                exoPlayerCustomVideoModel2.setVolume(rVar != null ? rVar.O() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel3 != null && (videoState4 = exoPlayerCustomVideoModel3.getVideoState()) != null) {
                r rVar2 = this.player;
                videoState4.setState(rVar2 != null ? rVar2.Z() : 0);
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel4 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel4 != null && (videoState3 = exoPlayerCustomVideoModel4.getVideoState()) != null) {
                r rVar3 = this.player;
                videoState3.setCurrentPosition(rVar3 != null ? rVar3.q0() : 0L);
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel5 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel5 != null && (videoState2 = exoPlayerCustomVideoModel5.getVideoState()) != null) {
                videoState2.setManuallyPaused(this.isManuallyPaused);
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel6 = this.exoPlayerCustomVideoModel;
            if (Intrinsics.e(exoPlayerCustomVideoModel6 != null ? Boolean.valueOf(exoPlayerCustomVideoModel6.getSaveBitmap()) : null, Boolean.TRUE) && (exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel) != null && (videoState = exoPlayerCustomVideoModel.getVideoState()) != null) {
                videoState.setBitmap(getBitmap(this.playerView));
            }
            setThumbnail();
        }
    }

    private final void sendMuteEvent(boolean isMuted) {
        PlayerEvents playerEvents;
        ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (sealedPlayerEvents = exoPlayerCustomVideoModel.getSealedPlayerEvents()) != null) {
            sealedPlayerEvents.f(new SealedExoPlayerEvents.MuteEvent(isMuted));
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 == null || (playerEvents = exoPlayerCustomVideoModel2.getPlayerEvents()) == null) {
            return;
        }
        playerEvents.onMuteEvent();
    }

    private final void sendPauseEvent() {
        PlayerEvents playerEvents;
        r rVar = this.player;
        if (rVar != null) {
            long jMin = Math.min(rVar.q0(), rVar.getDuration());
            if (jMin < 0) {
                jMin = 0;
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel != null && (playerEvents = exoPlayerCustomVideoModel.getPlayerEvents()) != null) {
                playerEvents.onPauseEvent(jMin);
            }
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 != null) {
            exoPlayerCustomVideoModel2.setPauseEventPending(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPlayEvent() {
        PlayerEvents playerEvents;
        ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (sealedPlayerEvents = exoPlayerCustomVideoModel.getSealedPlayerEvents()) != null) {
            sealedPlayerEvents.f(SealedExoPlayerEvents.PlayEvent.INSTANCE);
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 == null || (playerEvents = exoPlayerCustomVideoModel2.getPlayerEvents()) == null) {
            return;
        }
        playerEvents.onPlayEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setExoPlayerCustomVideoModel$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, ObservableBoolean observableBoolean) {
        ObservableBoolean overlayIsShown;
        observableBoolean.getClass();
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = exoPlayerVideoViewHandler.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (overlayIsShown = exoPlayerCustomVideoModel.getOverlayIsShown()) != null) {
            overlayIsShown.f(observableBoolean.b);
        }
        return Unit.f87273a;
    }

    private final void setMuteUnmuteControlView() {
        VideoState videoState;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        boolean zE = Intrinsics.e((exoPlayerCustomVideoModel == null || (videoState = exoPlayerCustomVideoModel.getVideoState()) == null) ? null : Boolean.valueOf(videoState.isVideoMuted), Boolean.TRUE);
        View view = this.muteView;
        if (zE) {
            view.setVisibility(8);
            this.unMuteView.setVisibility(0);
        } else {
            view.setVisibility(0);
            this.unMuteView.setVisibility(8);
        }
    }

    private final void setOnVideoClickListener() {
        final int i2 = 0;
        this.playVideoView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.view.video.f
            public final /* synthetic */ ExoPlayerVideoViewHandler b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
                switch (i3) {
                    case 0:
                        exoPlayerVideoViewHandler.onManualPlay();
                        break;
                    case 1:
                        exoPlayerVideoViewHandler.onManualPause();
                        break;
                    case 2:
                        ExoPlayerVideoViewHandler.setOnVideoClickListener$lambda$2(exoPlayerVideoViewHandler, view);
                        break;
                    case 3:
                        exoPlayerVideoViewHandler.onMuteClick();
                        break;
                    default:
                        exoPlayerVideoViewHandler.onUnMuteClick();
                        break;
                }
            }
        });
        final int i3 = 1;
        this.pauseVideoView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.view.video.f
            public final /* synthetic */ ExoPlayerVideoViewHandler b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
                switch (i4) {
                    case 0:
                        exoPlayerVideoViewHandler.onManualPlay();
                        break;
                    case 1:
                        exoPlayerVideoViewHandler.onManualPause();
                        break;
                    case 2:
                        ExoPlayerVideoViewHandler.setOnVideoClickListener$lambda$2(exoPlayerVideoViewHandler, view);
                        break;
                    case 3:
                        exoPlayerVideoViewHandler.onMuteClick();
                        break;
                    default:
                        exoPlayerVideoViewHandler.onUnMuteClick();
                        break;
                }
            }
        });
        final int i4 = 2;
        this.playEmptyOverlayLayout.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.view.video.f
            public final /* synthetic */ ExoPlayerVideoViewHandler b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
                switch (i5) {
                    case 0:
                        exoPlayerVideoViewHandler.onManualPlay();
                        break;
                    case 1:
                        exoPlayerVideoViewHandler.onManualPause();
                        break;
                    case 2:
                        ExoPlayerVideoViewHandler.setOnVideoClickListener$lambda$2(exoPlayerVideoViewHandler, view);
                        break;
                    case 3:
                        exoPlayerVideoViewHandler.onMuteClick();
                        break;
                    default:
                        exoPlayerVideoViewHandler.onUnMuteClick();
                        break;
                }
            }
        });
        final int i5 = 3;
        this.muteView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.view.video.f
            public final /* synthetic */ ExoPlayerVideoViewHandler b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
                switch (i6) {
                    case 0:
                        exoPlayerVideoViewHandler.onManualPlay();
                        break;
                    case 1:
                        exoPlayerVideoViewHandler.onManualPause();
                        break;
                    case 2:
                        ExoPlayerVideoViewHandler.setOnVideoClickListener$lambda$2(exoPlayerVideoViewHandler, view);
                        break;
                    case 3:
                        exoPlayerVideoViewHandler.onMuteClick();
                        break;
                    default:
                        exoPlayerVideoViewHandler.onUnMuteClick();
                        break;
                }
            }
        });
        final int i6 = 4;
        this.unMuteView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.commonsui.view.video.f
            public final /* synthetic */ ExoPlayerVideoViewHandler b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
                switch (i7) {
                    case 0:
                        exoPlayerVideoViewHandler.onManualPlay();
                        break;
                    case 1:
                        exoPlayerVideoViewHandler.onManualPause();
                        break;
                    case 2:
                        ExoPlayerVideoViewHandler.setOnVideoClickListener$lambda$2(exoPlayerVideoViewHandler, view);
                        break;
                    case 3:
                        exoPlayerVideoViewHandler.onMuteClick();
                        break;
                    default:
                        exoPlayerVideoViewHandler.onUnMuteClick();
                        break;
                }
            }
        });
        initFullScreenClickAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnVideoClickListener$lambda$2(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, View view) {
        if (exoPlayerVideoViewHandler.currentPlayControlView == PlayControlViewConstants.PLAYING) {
            ObservableBoolean observableBoolean = exoPlayerVideoViewHandler.overlayIsShown;
            if (observableBoolean.b) {
                observableBoolean.f(false);
                exoPlayerVideoViewHandler.hidePlayControlOverlayLayout();
            } else {
                observableBoolean.f(true);
                exoPlayerVideoViewHandler.showAndHidePlayControlOverlayLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPauseControllerView() {
        PlayControlViewConstants playControlViewConstants = this.currentPlayControlView;
        PlayControlViewConstants playControlViewConstants2 = PlayControlViewConstants.PAUSE;
        if (playControlViewConstants != playControlViewConstants2) {
            io.reactivex.disposables.b bVar = this.hidePlayControlOverlayLayoutDisposable;
            if (bVar != null) {
                bVar.dispose();
            }
            this.playControlOverlayLayout.setTag(PLAY);
            animateFadeIn(this.playControlOverlayLayout);
            this.overlayIsShown.f(true);
            this.currentPlayControlView = playControlViewConstants2;
            this.playVideoView.setVisibility(0);
            this.pauseVideoView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPlayingControlView() {
        PlayControlViewConstants playControlViewConstants = this.currentPlayControlView;
        PlayControlViewConstants playControlViewConstants2 = PlayControlViewConstants.PLAYING;
        if (playControlViewConstants != playControlViewConstants2) {
            this.currentPlayControlView = playControlViewConstants2;
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
            if ((exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) == null) {
                this.thumbnailImageView.setVisibility(4);
                animateFadeOut(this.playControlOverlayLayout);
            }
            this.overlayIsShown.f(false);
            this.playVideoView.setVisibility(8);
            this.pauseVideoView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setReplayControlView() {
        PlayControlViewConstants playControlViewConstants = this.currentPlayControlView;
        PlayControlViewConstants playControlViewConstants2 = PlayControlViewConstants.REPLAY;
        if (playControlViewConstants != playControlViewConstants2) {
            setPauseControllerView();
            setTimerText();
            this.playControlOverlayLayout.setTag(REPLAY);
            this.currentPlayControlView = playControlViewConstants2;
        }
    }

    private final void setThumbnail() {
        VideoState videoState;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        Bitmap bitmap = null;
        if ((exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) != null) {
            io.reactivex.disposables.b bVar = this.hidePlayControlOverlayLayoutDisposable;
            if (bVar != null) {
                bVar.dispose();
            }
            this.hidePlayControlOverlayLayoutDisposable = null;
            this.playControlOverlayLayout.animate().cancel();
            this.playControlOverlayLayout.setAlpha(1.0f);
            if (this.thumbnailImageView.getDrawable() != null) {
                this.thumbnailImageView.setVisibility(0);
                return;
            }
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 != null && exoPlayerCustomVideoModel2.getForceShowThumbnail()) {
            loadPlaceholderImageFromURL();
            return;
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel3 != null && (videoState = exoPlayerCustomVideoModel3.getVideoState()) != null) {
            bitmap = videoState.getBitmap();
        }
        if (this.thumbnailImageView.getDrawable() == null || this.thumbnailImageView.getVisibility() != 0) {
            if (bitmap == null) {
                loadPlaceholderImageFromURL();
            } else {
                this.thumbnailImageView.setVisibility(0);
                this.glide.k().S(bitmap).a(new in.swiggy.android.commonsui.glide.b().c()).P(this.thumbnailImageView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTimerText() {
        r rVar = this.player;
        if (rVar != null) {
            this.positionTextView.setText(getTimerText(rVar.q0()));
            this.durationTextView.setText(getTimerText(rVar.getDuration()));
            this.timeBar.setPosition(rVar.q0());
            this.timeBar.setBufferedPosition(rVar.X());
            this.timeBar.setDuration(rVar.getDuration());
        }
    }

    private final boolean shouldAutoPlay() {
        return UPIConstants.WIFI.equalsIgnoreCase(m.z(this.context)) || WanType.LTE.equalsIgnoreCase(m.z(this.context));
    }

    private final void showAndHidePlayControlOverlayLayout() {
        this.playControlOverlayLayout.animate().alpha(1.0f).setStartDelay(0L).setDuration(200L).start();
        this.overlayIsShown.f(true);
        io.reactivex.disposables.b bVar = this.hidePlayControlOverlayLayoutDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.hidePlayControlOverlayLayoutDisposable = com.bumptech.glide.f.n(800L, new c(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showAndHidePlayControlOverlayLayout$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler) {
        exoPlayerVideoViewHandler.overlayIsShown.f(false);
        exoPlayerVideoViewHandler.playControlOverlayLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(0L).setDuration(200L).start();
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startTimer() {
        stopTimer();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        int i2 = 0;
        this.timerDisposable = io.reactivex.d.g(0L, 1000L, TimeUnit.MILLISECONDS, sVar).p(sVar).i(io.reactivex.android.schedulers.b.a()).l(new e(new d(this, i2), i2), new e(new in.swiggy.android.commonsui.ui.arch.b(3), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startTimer$lambda$0(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, Long l2) {
        exoPlayerVideoViewHandler.setTimerText();
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startTimer$lambda$2(Throwable th) {
        in.swiggy.android.commons.utils.w.l(TAG, th);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopTimer() {
        io.reactivex.disposables.b bVar = this.timerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void ensureReusablePlayerOwnership() {
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if ((exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) == null || this.player != null || this.playerRequestPending) {
            return;
        }
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_APPEARED;
        setThumbnail();
        initializePlayer();
    }

    @NotNull
    public final ObservableBoolean getOverlayIsShown() {
        return this.overlayIsShown;
    }

    public final boolean isRootPausedWhenPlaying() {
        VideoState videoState;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel == null || (videoState = exoPlayerCustomVideoModel.getVideoState()) == null) {
            return false;
        }
        return videoState.isRootPausedWhenPlaying();
    }

    @Override // in.swiggy.android.commonsui.view.video.LifeCycleVideoView
    public void onAppeared() {
        VideoState videoState;
        VideoState videoState2;
        if (!this.isOnAppearingCalled) {
            this.isFromOnAppeared = true;
            onAppearing();
            return;
        }
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_APPEARED;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null || videoState2.getState() != 4) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (com.facebook.appevents.j.C((exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) ? null : Boolean.valueOf(videoState.getIsManuallyPaused())) && shouldAutoPlay()) {
                playVideo();
            }
        }
        this.isFromOnAppeared = false;
        this.isOnAppearingCalled = false;
    }

    @Override // in.swiggy.android.commonsui.view.video.LifeCycleVideoView
    public void onAppearing() {
        io.reactivex.disposables.b bVar = this.subscription;
        if (bVar != null) {
            bVar.dispose();
        }
        Callable callable = new Callable() { // from class: in.swiggy.android.commonsui.view.video.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ExoPlayerVideoViewHandler.onAppearing$lambda$0(this.f32991a);
            }
        };
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        this.subscription = com.facebook.internal.x.L(callable, exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getDelayInitialization() : 300L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
    }

    public final void onDetachedFromWindow() {
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_DISAPPEARING;
        saveVideoState();
        pauseVideo();
        r rVar = this.player;
        sendVideoPlayTimeGTMEvent(rVar != null ? Long.valueOf(rVar.q0()) : null);
        io.reactivex.disposables.b bVar = this.subscription;
        if (bVar != null) {
            bVar.dispose();
        }
        this.isOnDisappearingCalled = true;
        releaseOwnedPlayer();
        io.reactivex.disposables.b bVar2 = this.overlayDispose;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.overlayDispose = null;
    }

    @Override // in.swiggy.android.commonsui.view.video.LifeCycleVideoView
    public void onDisappeared() {
        VideoState videoState;
        if (!this.isOnDisappearingCalled) {
            onDisappearing();
        }
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_DISAPPEARED;
        if (this.player != null) {
            setThumbnail();
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel != null && (videoState = exoPlayerCustomVideoModel.getVideoState()) != null) {
                r rVar = this.player;
                videoState.setCurrentPosition(rVar != null ? rVar.q0() : 0L);
            }
            r rVar2 = this.player;
            if (rVar2 != null) {
                rVar2.stop();
            }
        }
        this.isOnDisappearingCalled = false;
    }

    @Override // in.swiggy.android.commonsui.view.video.LifeCycleVideoView
    public void onDisappearing() {
        this.currentLifeCycleState = LifeCycleVideoViewConstants.ON_DISAPPEARING;
        saveVideoState();
        pauseVideo();
        setThumbnail();
        r rVar = this.player;
        if (rVar == null || rVar.Z() != 4) {
            setPauseControllerView();
        }
        io.reactivex.disposables.b bVar = this.subscription;
        if (bVar != null) {
            bVar.dispose();
        }
        this.isOnDisappearingCalled = true;
        releaseOwnedPlayer();
    }

    @Override // in.swiggy.android.commonsui.view.video.LifeCycleVideoView
    public void onHidden() {
        sendPauseEvent();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public void onPlayerAvailable(@NotNull r player) {
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        player.getClass();
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.leasedPlayerProvider;
        if (this.playerRequestPending && cVar != null) {
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
            if ((exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) == cVar && (lifeCycleVideoViewConstants = this.currentLifeCycleState) != LifeCycleVideoViewConstants.ON_DISAPPEARING && lifeCycleVideoViewConstants != LifeCycleVideoViewConstants.ON_DISAPPEARED) {
                this.playerRequestPending = false;
                this.player = player;
                attachPlayer(player);
                prepareMediaIfNeeded();
                return;
            }
        }
        this.playerRequestPending = false;
        if (cVar != null) {
            cVar.e(this);
        }
        this.leasedPlayerProvider = null;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public void releasePlayer() {
        saveVideoState();
        pauseVideo();
        releaseOwnedPlayer();
    }

    public final void sendCompleteVideoGTMEvent() {
        PlayerEvents playerEvents;
        ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (sealedPlayerEvents = exoPlayerCustomVideoModel.getSealedPlayerEvents()) != null) {
            sealedPlayerEvents.f(SealedExoPlayerEvents.CompletedEvent.INSTANCE);
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 != null && (playerEvents = exoPlayerCustomVideoModel2.getPlayerEvents()) != null) {
            playerEvents.onCompletedEvent();
        }
        r rVar = this.player;
        sendVideoPlayTimeGTMEvent(rVar != null ? Long.valueOf(rVar.getDuration()) : null);
    }

    public final void sendVideoPlayTimeGTMEvent(Long duration) {
        PlayerEvents playerEvents;
        ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
        if (duration == null || duration.longValue() <= 0 || this.isVideoPlayTimeEventSent) {
            return;
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel != null && (sealedPlayerEvents = exoPlayerCustomVideoModel.getSealedPlayerEvents()) != null) {
            sealedPlayerEvents.f(new SealedExoPlayerEvents.TimePlayedEvent(duration));
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 != null && (playerEvents = exoPlayerCustomVideoModel2.getPlayerEvents()) != null) {
            playerEvents.sendTimePlayedEvent(duration);
        }
        this.isVideoPlayTimeEventSent = true;
    }

    public final void setExoPlayerCustomVideoModel(@NotNull ExoPlayerCustomVideoModel exoPlayerCustomVideoModel) {
        exoPlayerCustomVideoModel.getClass();
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        int i2 = 1;
        boolean z = ((exoPlayerCustomVideoModel2 != null ? exoPlayerCustomVideoModel2.getReusablePlayerProvider() : null) == null && exoPlayerCustomVideoModel.getReusablePlayerProvider() == null) ? false : true;
        if (exoPlayerCustomVideoModel2 != exoPlayerCustomVideoModel && z) {
            pauseVideo();
            releaseOwnedPlayer();
            io.reactivex.disposables.b bVar = this.overlayDispose;
            if (bVar != null) {
                bVar.dispose();
            }
            this.overlayDispose = null;
            this.currentPlayControlView = PlayControlViewConstants.NONE;
        }
        this.exoPlayerCustomVideoModel = exoPlayerCustomVideoModel;
        boolean zIsFromDoGallery = exoPlayerCustomVideoModel.getIsFromDoGallery();
        StyledPlayerView styledPlayerView = this.playerView;
        if (zIsFromDoGallery) {
            styledPlayerView.setResizeMode(1);
            this.viewDataBinding.f10142e.setBackgroundColor(this.context.getColor(in.swiggy.android.commonsui.ui.f.black100));
        } else {
            styledPlayerView.setResizeMode(exoPlayerCustomVideoModel.getResizeMode() != 4 ? 3 : 4);
        }
        exoPlayerCustomVideoModel.getVideoState().isVideoMuted = exoPlayerCustomVideoModel.getVolume() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.overlayDispose = in.swiggy.android.commons.utils.p.a(this.overlayIsShown, new d(this, i2));
        setThumbnail();
        handleControlsUI();
        initFullScreenClickAction();
    }

    public final void setRootPaused() {
        VideoState videoState;
        VideoState videoState2;
        r rVar = this.player;
        if (rVar != null) {
            if (rVar.H() && rVar.Z() == 3) {
                ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
                if (exoPlayerCustomVideoModel == null || (videoState2 = exoPlayerCustomVideoModel.getVideoState()) == null) {
                    return;
                }
                videoState2.setRootPausedWhenPlaying(true);
                return;
            }
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
            if (exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) {
                return;
            }
            videoState.setRootPausedWhenPlaying(!rVar.H() && rVar.Z() == 3 && this.isManuallyPaused);
        }
    }

    public final void setRootResumed() {
        VideoState videoState;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel == null || (videoState = exoPlayerCustomVideoModel.getVideoState()) == null) {
            return;
        }
        videoState.resetRootPauseValue();
    }

    public final void setVideoMuted(boolean isMuted) {
        if (isMuted) {
            onMuteClick();
        } else {
            onUnMuteClick();
        }
    }

    public final void setVideoPlaying(boolean play) {
        VideoState videoState;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.exoPlayerCustomVideoModel;
        boolean z = (exoPlayerCustomVideoModel != null ? exoPlayerCustomVideoModel.getReusablePlayerProvider() : null) != null && ((lifeCycleVideoViewConstants = this.currentLifeCycleState) == LifeCycleVideoViewConstants.ON_DISAPPEARING || lifeCycleVideoViewConstants == LifeCycleVideoViewConstants.ON_DISAPPEARED);
        if (!play || !z) {
            if (play) {
                onManualPlay();
                return;
            } else {
                onManualPause();
                return;
            }
        }
        this.isManuallyPaused = false;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.exoPlayerCustomVideoModel;
        if (exoPlayerCustomVideoModel2 == null || (videoState = exoPlayerCustomVideoModel2.getVideoState()) == null) {
            return;
        }
        videoState.setManuallyPaused(false);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0017\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\nJC\u0010\u000b\u001a\u00020\u00032\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0016¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayerEvents;", "", "onPlayEvent", "", "onCompletedEvent", "onPauseEvent", "duration", "", "onMuteEvent", "sendTimePlayedEvent", "(Ljava/lang/Long;)V", "logMediaPlatformNREvent", "responseHeaders", "", "", "", "uri", "Landroid/net/Uri;", AnalyticsAttribute.RESPONSE_TIME_ATTRIBUTE, "responseCode", "", "(Ljava/util/Map;Landroid/net/Uri;JLjava/lang/Integer;)V", "logMediaError", "playbackException", "Lcom/google/android/exoplayer2/PlaybackException;", "videoUrl", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface PlayerEvents {
        static /* synthetic */ void logMediaPlatformNREvent$default(PlayerEvents playerEvents, Map map, Uri uri, long j2, Integer num, int i2, Object obj) {
            if (obj != null) {
                kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: logMediaPlatformNREvent");
                return;
            }
            if ((i2 & 8) != 0) {
                num = null;
            }
            playerEvents.logMediaPlatformNREvent(map, uri, j2, num);
        }

        default void logMediaError(@NotNull PlaybackException playbackException, @NotNull String videoUrl) {
            playbackException.getClass();
            videoUrl.getClass();
            logMediaError(playbackException);
        }

        default void logMediaPlatformNREvent(@NotNull Map<String, ? extends List<String>> responseHeaders, @NotNull Uri uri, long responseTime, Integer responseCode) {
            responseHeaders.getClass();
            uri.getClass();
        }

        void onCompletedEvent();

        void onMuteEvent();

        void onPauseEvent(long duration);

        void onPlayEvent();

        void sendTimePlayedEvent(Long duration);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class DefaultImpls {
            @Deprecated
            public static void logMediaError(@NotNull PlayerEvents playerEvents, @NotNull PlaybackException playbackException, @NotNull String str) {
                playbackException.getClass();
                str.getClass();
                PlayerEvents.super.logMediaError(playbackException, str);
            }

            @Deprecated
            public static void logMediaPlatformNREvent(@NotNull PlayerEvents playerEvents, @NotNull Map<String, ? extends List<String>> map, @NotNull Uri uri, long j2, Integer num) {
                map.getClass();
                uri.getClass();
                PlayerEvents.super.logMediaPlatformNREvent(map, uri, j2, num);
            }

            @Deprecated
            public static void logMediaError(@NotNull PlayerEvents playerEvents, @NotNull PlaybackException playbackException) {
                playbackException.getClass();
                PlayerEvents.super.logMediaError(playbackException);
            }
        }

        default void logMediaError(@NotNull PlaybackException playbackException) {
            playbackException.getClass();
        }
    }
}

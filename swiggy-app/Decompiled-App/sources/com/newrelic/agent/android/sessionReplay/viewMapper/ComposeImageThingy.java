package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.LruCache;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.geometry.e;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.graphics.painter.c;
import androidx.compose.ui.graphics.vector.k0;
import androidx.compose.ui.layout.d1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.t;
import com.moengage.pushbase.activities.d;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposePrivacyUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.internal.ComposePainterReflectionUtils;
import com.newrelic.agent.android.sessionReplay.internal.ImageCompressionUtils;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.util.NamedThreadFactory;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 j2\u00020\u0001:\u0001jB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\n2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020#H\u0016¢\u0006\u0004\b*\u0010)J\u0019\u0010+\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b0\u00101J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u0004\u0018\u0001042\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u0004\u0018\u0001042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u0004\u0018\u0001042\u0006\u0010B\u001a\u000202H\u0002¢\u0006\u0004\bC\u00106J\u0019\u0010D\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bD\u00106J\u0017\u0010E\u001a\u00020\u00172\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000204H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010P\u001a\u00020\u000e2\n\u0010O\u001a\u00060Mj\u0002`NH\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010VR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010W\u001a\u0004\bX\u0010\u0016\"\u0004\bY\u0010ZR\u0014\u0010[\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010]\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010UR\u0017\u0010^\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b^\u0010W\u001a\u0004\b^\u0010\u0016R\u001a\u0010`\u001a\u00020_8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010g\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010\u0019R\u0016\u0010i\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0019¨\u0006k"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeImageThingy;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Landroidx/compose/ui/semantics/t;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/t;Lcom/newrelic/agent/android/AgentConfiguration;)V", "", "getSubviews", "()Ljava/util/List;", "subviews", "", "setSubviews", "(Ljava/util/List;)V", "", "getViewDetails", "()Ljava/lang/Object;", "", "shouldRecordSubviews", "()Z", "", "getCssSelector", "()Ljava/lang/String;", "generateCssDescription", "generateInlineCss", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "getViewId", "()I", "getParentViewId", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Z", "Landroidx/compose/ui/layout/p;", "extractContentScale", "()Landroidx/compose/ui/layout/p;", "dispatchImageExtraction", "()V", "Landroidx/compose/ui/graphics/painter/c;", "painter", "Landroid/graphics/Bitmap;", "extractBitmapForPainter", "(Landroidx/compose/ui/graphics/painter/c;)Landroid/graphics/Bitmap;", "modifier", "extractPainterFromModifier", "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/painter/c;", "Landroidx/compose/ui/graphics/painter/a;", "bitmapPainter", "extractBitmapFromBitmapPainter", "(Landroidx/compose/ui/graphics/painter/a;)Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/vector/k0;", "vectorPainter", "createBitmapFromVectorPainter", "(Landroidx/compose/ui/graphics/vector/k0;)Landroid/graphics/Bitmap;", "asyncImagePainter", "extractBitmapFromAsyncImagePainter", "createBitmapFromPainter", "generateCacheKey", "(Landroidx/compose/ui/graphics/painter/c;)Ljava/lang/String;", "bitmap", "bitmapToBase64", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "node", "shouldUnMaskImage", "(Landroidx/compose/ui/semantics/t;)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cssBuilder", "generateImageCss", "(Ljava/lang/StringBuilder;)V", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "Landroidx/compose/ui/semantics/t;", "imageData", "Ljava/lang/String;", "Ljava/util/List;", "Z", "getShouldRecordSubviews", "setShouldRecordSubviews", "(Z)V", "contentScale", "Landroidx/compose/ui/layout/p;", "backgroundColor", "isMasked", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "backgroundSize$delegate", "Lkotlin/Lazy;", "getBackgroundSize", "backgroundSize", "getImageDataUrl", "imageDataUrl", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ComposeImageThingy implements SessionReplayViewThingyInterface {
    private static final int MAX_CACHE_SIZE_BYTES = 4194304;

    @NotNull
    public static Executor compressionExecutor;

    @NotNull
    private static final ComposeImageThingy$Companion$imageCache$1 imageCache;

    @NotNull
    private final String backgroundColor;

    /* JADX INFO: renamed from: backgroundSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy backgroundSize;

    @NotNull
    private final p contentScale;
    private volatile String imageData;
    private final boolean isMasked;

    @NotNull
    private final t semanticsNode;

    @NotNull
    private final SessionReplayConfiguration sessionReplayConfiguration;
    private boolean shouldRecordSubviews;

    @NotNull
    private List<? extends SessionReplayViewThingyInterface> subviews;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final AgentLog log = AgentLogManager.getAgentLog();

    @Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeImageThingy$Companion;", "", "()V", "MAX_CACHE_SIZE_BYTES", "", "compressionExecutor", "Ljava/util/concurrent/Executor;", "imageCache", "com/newrelic/agent/android/sessionReplay/viewMapper/ComposeImageThingy$Companion$imageCache$1", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeImageThingy$Companion$imageCache$1;", "log", "Lcom/newrelic/agent/android/logging/AgentLog;", "kotlin.jvm.PlatformType", "clearImageCache", "", "getCacheStats", "", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clearImageCache() {
            ComposeImageThingy.imageCache.evictAll();
            ComposeImageThingy.log.debug("Image cache cleared");
        }

        @NotNull
        public final String getCacheStats() {
            return "Cache stats - Size: " + ComposeImageThingy.imageCache.size() + ", Hits: " + ComposeImageThingy.imageCache.hitCount() + ", Misses: " + ComposeImageThingy.imageCache.missCount();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy$Companion$imageCache$1] */
    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new NamedThreadFactory("nr-sr-compose-image-compress"));
        executorServiceNewSingleThreadExecutor.getClass();
        compressionExecutor = executorServiceNewSingleThreadExecutor;
        imageCache = new LruCache<String, String>() { // from class: com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy$Companion$imageCache$1
            @Override // android.util.LruCache
            public int sizeOf(@NotNull String key, @NotNull String value) {
                key.getClass();
                value.getClass();
                return value.length() * 2;
            }
        };
    }

    public ComposeImageThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull t tVar, @NotNull AgentConfiguration agentConfiguration) {
        composeViewDetails.getClass();
        tVar.getClass();
        agentConfiguration.getClass();
        this.viewDetails = composeViewDetails;
        this.semanticsNode = tVar;
        this.subviews = EmptyList.f87280a;
        String str = composeViewDetails.backgroundColor;
        this.backgroundColor = str == null ? "transparent" : str;
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        sessionReplayConfiguration.getClass();
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        this.contentScale = extractContentScale();
        boolean zShouldUnMaskImage = shouldUnMaskImage(tVar);
        this.isMasked = !zShouldUnMaskImage;
        if (zShouldUnMaskImage) {
            try {
                dispatchImageExtraction();
            } catch (Exception e2) {
                log.error("Error scheduling image extraction", e2);
            }
        }
        this.backgroundSize = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy$backgroundSize$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                p pVar = this.this$0.contentScale;
                if (Intrinsics.e(pVar, o.f7684g)) {
                    return ComposeSessionReplayConstants.CSS.FULL_SIZE;
                }
                if (Intrinsics.e(pVar, o.f7679a)) {
                    return ComposeSessionReplayConstants.CSS.COVER;
                }
                if (Intrinsics.e(pVar, o.b) ? true : Intrinsics.e(pVar, o.f7682e)) {
                    return ComposeSessionReplayConstants.CSS.CONTAIN;
                }
                if (Intrinsics.e(pVar, o.f7681d)) {
                    return ComposeSessionReplayConstants.CSS.FULL_WIDTH_AUTO_HEIGHT;
                }
                return Intrinsics.e(pVar, o.f7680c) ? ComposeSessionReplayConstants.CSS.AUTO_WIDTH_FULL_HEIGHT : ComposeSessionReplayConstants.CSS.CONTAIN;
            }
        });
    }

    private final String bitmapToBase64(Bitmap bitmap) {
        return ImageCompressionUtils.bitmapToBase64(bitmap);
    }

    public static final void clearImageCache() {
        INSTANCE.clearImageCache();
    }

    private final Bitmap createBitmapFromPainter(c painter) {
        try {
            long jI = painter.i();
            float fD = e.d(jI);
            int iWidth = (Float.isInfinite(fD) || Float.isNaN(fD)) ? this.viewDetails.frame.width() : (int) e.d(jI);
            float fB = e.b(jI);
            int iHeight = (Float.isInfinite(fB) || Float.isNaN(fB)) ? this.viewDetails.frame.height() : (int) e.b(jI);
            if (iWidth > 0 && iHeight > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                new Canvas(bitmapCreateBitmap).drawColor(0, PorterDuff.Mode.MULTIPLY);
                log.debug("Cannot directly draw Compose Painter to Android Canvas");
                return bitmapCreateBitmap;
            }
            return null;
        } catch (Exception e2) {
            log.error("Error creating bitmap from painter", e2);
            return null;
        }
    }

    private final Bitmap createBitmapFromVectorPainter(k0 vectorPainter) {
        int iIntValue;
        try {
            long jI = vectorPainter.i();
            float fD = e.d(jI);
            int iIntValue2 = 24;
            if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                int iWidth = this.viewDetails.frame.width();
                Integer numValueOf = Integer.valueOf(iWidth);
                if (iWidth <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : 24;
            } else {
                iIntValue = (int) e.d(jI);
            }
            float fB = e.b(jI);
            if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                int iHeight = this.viewDetails.frame.height();
                Integer numValueOf2 = Integer.valueOf(iHeight);
                if (iHeight <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
            } else {
                iIntValue2 = (int) e.b(jI);
            }
            if (iIntValue > 0 && iIntValue2 > 0) {
                Bitmap bitmapExtractCachedBitmapFromVectorPainter = ComposePainterReflectionUtils.INSTANCE.extractCachedBitmapFromVectorPainter(vectorPainter);
                if (bitmapExtractCachedBitmapFromVectorPainter != null) {
                    log.debug("Successfully extracted cached bitmap from VectorPainter");
                    return bitmapExtractCachedBitmapFromVectorPainter;
                }
                log.warn("Could not extract vector data from VectorPainter using reflection");
                return null;
            }
            log.warn("Invalid dimensions for VectorPainter: " + iIntValue + 'x' + iIntValue2);
            return null;
        } catch (Exception e2) {
            log.error("Error creating bitmap from VectorPainter", e2);
            return null;
        }
    }

    private final void dispatchImageExtraction() {
        Iterator it = this.semanticsNode.f8247c.t().iterator();
        while (it.hasNext()) {
            q qVar = ((d1) it.next()).f7623a;
            if (StringsKt.K(qVar.getClass().getSimpleName(), ComposeSessionReplayConstants.PainterClassNames.PAINTER, false) || StringsKt.K(qVar.getClass().getName(), ComposeSessionReplayConstants.PainterClassNames.FOUNDATION_IMAGE, false) || StringsKt.K(qVar.getClass().getName(), ComposeSessionReplayConstants.PainterClassNames.PAINTER_MODIFIER, false)) {
                c cVarExtractPainterFromModifier = extractPainterFromModifier(qVar);
                if (cVarExtractPainterFromModifier != null) {
                    String strGenerateCacheKey = generateCacheKey(cVarExtractPainterFromModifier);
                    String str = imageCache.get(strGenerateCacheKey);
                    if (str != null) {
                        log.debug("Cache hit for image: " + strGenerateCacheKey);
                        this.imageData = str;
                        return;
                    }
                    Bitmap bitmapExtractBitmapForPainter = extractBitmapForPainter(cVarExtractPainterFromModifier);
                    if (bitmapExtractBitmapForPainter != null) {
                        compressionExecutor.execute(new d(9, this, bitmapExtractBitmapForPainter, strGenerateCacheKey));
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dispatchImageExtraction$lambda-0, reason: not valid java name */
    public static final void m250dispatchImageExtraction$lambda0(ComposeImageThingy composeImageThingy, Bitmap bitmap, String str) {
        composeImageThingy.getClass();
        bitmap.getClass();
        str.getClass();
        try {
            String strBitmapToBase64 = composeImageThingy.bitmapToBase64(bitmap);
            if (strBitmapToBase64 != null) {
                imageCache.put(str, strBitmapToBase64);
                log.debug("Cached image data for key: " + str);
            }
        } catch (Exception e2) {
            log.error("Async Compose image compression failed", e2);
        }
    }

    private final Bitmap extractBitmapForPainter(c painter) {
        if (painter instanceof a) {
            return extractBitmapFromBitmapPainter((a) painter);
        }
        if (painter instanceof k0) {
            return createBitmapFromVectorPainter((k0) painter);
        }
        return StringsKt.K(painter.getClass().getSimpleName(), ComposeSessionReplayConstants.PainterClassNames.ASYNC_IMAGE_PAINTER, false) ? extractBitmapFromAsyncImagePainter(painter) : createBitmapFromPainter(painter);
    }

    private final Bitmap extractBitmapFromAsyncImagePainter(c asyncImagePainter) {
        try {
            AgentLog agentLog = log;
            agentLog.debug("Attempting to extract bitmap from AsyncImagePainter");
            ComposePainterReflectionUtils composePainterReflectionUtils = ComposePainterReflectionUtils.INSTANCE;
            Bitmap bitmapExtractBitmapFromAsyncImagePath = composePainterReflectionUtils.extractBitmapFromAsyncImagePath(asyncImagePainter);
            if (bitmapExtractBitmapFromAsyncImagePath != null) {
                agentLog.debug("Successfully extracted bitmap from AsyncImagePainter path");
                return bitmapExtractBitmapFromAsyncImagePath;
            }
            c delegatePainter = composePainterReflectionUtils.getDelegatePainter(asyncImagePainter);
            if (delegatePainter == null) {
                agentLog.warn("Could not extract bitmap from AsyncImagePainter, creating placeholder");
                return null;
            }
            agentLog.debug("Found delegate painter: ".concat(delegatePainter.getClass().getSimpleName()));
            if (delegatePainter instanceof a) {
                return extractBitmapFromBitmapPainter((a) delegatePainter);
            }
            if (delegatePainter instanceof k0) {
                return createBitmapFromVectorPainter((k0) delegatePainter);
            }
            return null;
        } catch (Exception e2) {
            log.error("Error extracting bitmap from AsyncImagePainter", e2);
            return null;
        }
    }

    private final Bitmap extractBitmapFromBitmapPainter(a bitmapPainter) {
        return ComposePainterReflectionUtils.INSTANCE.extractBitmapFromBitmapPainter(bitmapPainter);
    }

    private final p extractContentScale() {
        return o.b;
    }

    private final c extractPainterFromModifier(Object modifier) {
        return ComposePainterReflectionUtils.INSTANCE.extractPainterFromModifier(modifier);
    }

    private final String generateCacheKey(c painter) {
        long jI = painter.i();
        StringBuilder sb = new StringBuilder();
        sb.append(painter.getClass().getSimpleName());
        sb.append('_');
        sb.append(painter.hashCode());
        if (jI != 9205357640488583168L) {
            float fD = e.d(jI);
            if (!Float.isInfinite(fD) && !Float.isNaN(fD)) {
                float fB = e.b(jI);
                if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                    sb.append('_');
                    sb.append((int) e.d(jI));
                    sb.append('x');
                    sb.append((int) e.b(jI));
                }
            }
        }
        sb.append('_');
        sb.append(this.contentScale.getClass().getSimpleName());
        return sb.toString();
    }

    private final void generateImageCss(StringBuilder cssBuilder) {
        if (this.imageData == null) {
            cssBuilder.append("background-color: #CCCCCC; ");
            return;
        }
        if (this.backgroundColor.length() > 0 && !Intrinsics.e(this.backgroundColor, "transparent")) {
            cssBuilder.append("background-color: ");
            cssBuilder.append(this.backgroundColor);
            cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        }
        cssBuilder.append("background-image: url(");
        a1.B(cssBuilder, getImageDataUrl(), "); ", "background-size: ");
        androidx.compose.ui.unit.a.z(cssBuilder, getBackgroundSize(), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "background-repeat: no-repeat; ", "background-position: center; ");
        cssBuilder.append("overflow: hidden; ");
    }

    private final String getBackgroundSize() {
        return (String) this.backgroundSize.getF87262a();
    }

    @NotNull
    public static final String getCacheStats() {
        return INSTANCE.getCacheStats();
    }

    private final String getImageDataUrl() {
        String str = this.imageData;
        if (str != null) {
            return ImageCompressionUtils.toImageDataUrl(str);
        }
        return null;
    }

    private final boolean shouldUnMaskImage(t node) {
        String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
        if (ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode())) {
            return (ComposeSessionReplayConstants.PrivacyTags.MASK.equals(effectivePrivacyTag) || this.sessionReplayConfiguration.isMaskAllImages()) ? false : true;
        }
        return !this.sessionReplayConfiguration.isMaskAllImages();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        Map<String, String> map = rRWebElementNodeGenerateRRWebNode.attributes.metadata;
        map.getClass();
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(parentId, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateImageCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        String imageDataUrl;
        other.getClass();
        if (!(other instanceof ComposeImageThingy)) {
            return EmptyList.f87280a;
        }
        HashMap map = new HashMap(8);
        ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
        ComposeViewDetails composeViewDetails = composeImageThingy.viewDetails;
        if (!Intrinsics.e(this.viewDetails.frame, composeViewDetails.frame)) {
            map.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Intrinsics.e(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor)) {
            String str = composeViewDetails.backgroundColor;
            if (str == null) {
                str = "transparent";
            }
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
        }
        if (!x.q(this.imageData, composeImageThingy.imageData, false) && (imageDataUrl = composeImageThingy.getImageDataUrl()) != null) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_IMAGE, "url(" + imageDataUrl + ')');
        }
        if (this.viewDetails.isHidden() != composeViewDetails.isHidden()) {
            map.put("visibility", composeViewDetails.isHidden() ? "hidden" : "visible");
        }
        if (map.isEmpty() && composeImageThingy.isMasked == this.isMasked) {
            return EmptyList.f87280a;
        }
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.metadata = map;
        if (composeImageThingy.isMasked) {
            attributes.dataNrMasked = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        } else if (this.isMasked) {
            attributes.dataNrMasked = "";
        }
        return z.c(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateImageCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        if (this.isMasked) {
            attributes.dataNrMasked = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        }
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        cssSelector.getClass();
        return cssSelector;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @NotNull
    public final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeImageThingy)) {
            ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
            if (Intrinsics.e(this.viewDetails, composeImageThingy.viewDetails) && Intrinsics.e(this.imageData, composeImageThingy.imageData) && Intrinsics.e(this.backgroundColor, composeImageThingy.backgroundColor)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: isMasked, reason: from getter */
    public final boolean getIsMasked() {
        return this.isMasked;
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(@NotNull List<? extends SessionReplayViewThingyInterface> subviews) {
        subviews.getClass();
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }
}

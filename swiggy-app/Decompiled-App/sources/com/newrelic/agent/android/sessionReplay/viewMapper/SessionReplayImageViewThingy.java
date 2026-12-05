package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.compose.ui.unit.a;
import com.moengage.pushbase.activities.d;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayLocalConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.internal.ImageCompressionUtils;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.util.NamedThreadFactory;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayImageViewThingy implements SessionReplayViewThingyInterface {
    private final String backgroundColor;
    private volatile String imageData;
    private final boolean isMasked;
    private final ImageView.ScaleType scaleType;
    protected SessionReplayConfiguration sessionReplayConfiguration;
    protected SessionReplayLocalConfiguration sessionReplayLocalConfiguration;
    private final ViewDetails viewDetails;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static final int MAX_CACHE_SIZE_BYTES = 4194304;
    private static final LruCache<String, String> imageCache = new LruCache<String, String>(MAX_CACHE_SIZE_BYTES) { // from class: com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayImageViewThingy.1
        @Override // android.util.LruCache
        public int sizeOf(String str, String str2) {
            return str2.length() * 2;
        }
    };
    static volatile Executor compressionExecutor = Executors.newSingleThreadExecutor(new NamedThreadFactory("nr-sr-image-compress"));
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    public boolean shouldRecordSubviews = false;

    /* JADX INFO: renamed from: com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayImageViewThingy$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public SessionReplayImageViewThingy(ViewDetails viewDetails, ImageView imageView, AgentConfiguration agentConfiguration) {
        this.viewDetails = viewDetails;
        this.sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        this.sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        this.scaleType = imageView.getScaleType();
        this.backgroundColor = getBackgroundColor(imageView);
        boolean zShouldMaskImage = shouldMaskImage(imageView);
        this.isMasked = zShouldMaskImage;
        if (zShouldMaskImage) {
            return;
        }
        this.imageData = getImageFromImageView(imageView);
    }

    private String bitmapToBase64(Bitmap bitmap) {
        return ImageCompressionUtils.bitmapToBase64(bitmap);
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, ImageView imageView) {
        if (set == null) {
            return false;
        }
        for (Class<?> superclass = imageView.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    public static void clearImageCache() {
        imageCache.evictAll();
        log.debug("Image cache cleared");
    }

    private Bitmap createBitmapFromDrawable(Drawable drawable, ImageView imageView) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = imageView.getWidth();
            intrinsicHeight = imageView.getHeight();
        }
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageView.getContext().getResources().getDisplayMetrics(), intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private Bitmap drawableToBitmap(Drawable drawable, ImageView imageView) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof LayerDrawable) {
            Drawable firstBitmapDrawable = getFirstBitmapDrawable((LayerDrawable) drawable);
            if (firstBitmapDrawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) firstBitmapDrawable).getBitmap();
            }
        }
        if (drawable instanceof InsetDrawable) {
            Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
            if (drawable2 instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable2).getBitmap();
            }
        }
        return createBitmapFromDrawable(drawable, imageView);
    }

    private String generateCacheKey(Drawable drawable, ImageView imageView) {
        Bitmap bitmap;
        StringBuilder sb = new StringBuilder();
        sb.append(drawable.getClass().getSimpleName());
        sb.append('_');
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            sb.append("cs");
            sb.append(System.identityHashCode(constantState));
        } else {
            sb.append(PayUAnalyticsConstant.PA_CT_DATA_PARAM);
            sb.append(System.identityHashCode(drawable));
        }
        if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled()) {
            sb.append("_g");
            sb.append(bitmap.getGenerationId());
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = imageView.getWidth();
            intrinsicHeight = imageView.getHeight();
        }
        sb.append('_');
        sb.append(intrinsicWidth);
        sb.append('x');
        sb.append(intrinsicHeight);
        sb.append('_');
        sb.append(this.scaleType.name());
        return sb.toString();
    }

    private void generateImageCss(StringBuilder sb) {
        sb.append("background-color: ");
        sb.append(this.backgroundColor);
        sb.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        if (this.imageData != null) {
            sb.append("background-image: url(");
            sb.append(getImageDataUrl());
            sb.append("); ");
        }
        sb.append("background-size: ");
        a.z(sb, getBackgroundSizeFromScaleType(), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "background-repeat: no-repeat; ", "background-position: center; ");
        sb.append("overflow: hidden; ");
    }

    private String getBackgroundColor(ImageView imageView) {
        Drawable background = imageView.getBackground();
        return background instanceof ColorDrawable ? String.format("#%06X", Integer.valueOf(((ColorDrawable) background).getColor() & 16777215)) : "#CCCCCC";
    }

    private String getBackgroundSizeFromScaleType() {
        int i2 = AnonymousClass2.$SwitchMap$android$widget$ImageView$ScaleType[this.scaleType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? ComposeSessionReplayConstants.CSS.CONTAIN : ComposeSessionReplayConstants.CSS.COVER;
        }
        return ComposeSessionReplayConstants.CSS.FULL_SIZE;
    }

    public static String getCacheStats() {
        LruCache<String, String> lruCache = imageCache;
        return String.format("Cache stats - Size: %d, Hits: %d, Misses: %d", Integer.valueOf(lruCache.size()), Integer.valueOf(lruCache.hitCount()), Integer.valueOf(lruCache.missCount()));
    }

    private static Drawable getFirstBitmapDrawable(LayerDrawable layerDrawable) {
        for (int i2 = 0; i2 < layerDrawable.getNumberOfLayers(); i2++) {
            Drawable drawable = layerDrawable.getDrawable(i2);
            if (drawable instanceof BitmapDrawable) {
                return drawable;
            }
        }
        return null;
    }

    private String getImageFromImageView(ImageView imageView) {
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                String strGenerateCacheKey = generateCacheKey(drawable, imageView);
                String str = imageCache.get(strGenerateCacheKey);
                if (str != null) {
                    log.debug("Cache hit for image: " + strGenerateCacheKey);
                    return str;
                }
                Bitmap bitmapDrawableToBitmap = drawableToBitmap(drawable, imageView);
                if (bitmapDrawableToBitmap != null && !bitmapDrawableToBitmap.isRecycled()) {
                    compressionExecutor.execute(new d(10, this, bitmapDrawableToBitmap, strGenerateCacheKey));
                }
            }
            return null;
        } catch (Exception e2) {
            log.error("Error processing image", e2);
            return null;
        }
    }

    private boolean hasMaskingTag(ImageView imageView) {
        Object tag = imageView.getTag();
        Object tag2 = imageView.getTag(R.id.newrelic_privacy);
        if (ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2)) {
            return true;
        }
        if (imageView.getTag() != null) {
            return this.sessionReplayConfiguration.shouldMaskViewTag(imageView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldMaskViewTag(imageView.getTag().toString());
        }
        return false;
    }

    private boolean hasUnmaskingTag(ImageView imageView) {
        Object tag = imageView.getTag();
        Object tag2 = imageView.getTag(R.id.newrelic_privacy);
        if (ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2)) {
            return true;
        }
        if (imageView.getTag() != null) {
            return this.sessionReplayConfiguration.shouldUnmaskViewTag(imageView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldUnmaskViewTag(imageView.getTag().toString());
        }
        return false;
    }

    private boolean isMaskedByClass(ImageView imageView) {
        return checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), imageView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getMaskedViewClasses(), imageView);
    }

    private boolean isUnmaskedByClass(ImageView imageView) {
        return checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), imageView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getUnmaskedViewClasses(), imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getImageFromImageView$0(Bitmap bitmap, String str) {
        try {
            String strBitmapToBase64 = bitmapToBase64(bitmap);
            if (strBitmapToBase64 != null) {
                imageCache.put(str, strBitmapToBase64);
                log.debug("Cached image data for key: " + str);
            }
        } catch (Exception e2) {
            log.error("Async image compression failed", e2);
        }
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        rRWebElementNodeGenerateRRWebNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i2, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateImageCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayImageViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        ViewDetails viewDetails = (ViewDetails) sessionReplayViewThingyInterface.getViewDetails();
        if (!this.viewDetails.frame.equals(viewDetails.frame)) {
            map.put("left", viewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, viewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, viewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        String str = this.viewDetails.backgroundColor;
        if (str != null && !str.equals(viewDetails.backgroundColor)) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, viewDetails.backgroundColor);
        }
        SessionReplayImageViewThingy sessionReplayImageViewThingy = (SessionReplayImageViewThingy) sessionReplayViewThingyInterface;
        String imageData = sessionReplayImageViewThingy.getImageData();
        if (!Objects.equals(getImageData(), imageData) && imageData != null) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_IMAGE, " url(" + sessionReplayImageViewThingy.getImageDataUrl() + ")");
        }
        boolean z = this.isMasked != sessionReplayImageViewThingy.isMasked;
        if (map.isEmpty() && !z) {
            return Collections.EMPTY_LIST;
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        if (sessionReplayImageViewThingy.isMasked) {
            attributes.dataNrMasked = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        } else if (this.isMasked) {
            attributes.dataNrMasked = "";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.getViewId(), attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateImageCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        if (this.isMasked) {
            attributes.dataNrMasked = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        }
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.getViewId(), new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    public String getImageData() {
        return this.imageData;
    }

    public String getImageDataUrl() {
        return ImageCompressionUtils.toImageDataUrl(this.imageData);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayImageViewThingy)) {
            return true;
        }
        SessionReplayImageViewThingy sessionReplayImageViewThingy = (SessionReplayImageViewThingy) sessionReplayViewThingyInterface;
        return (Objects.equals(this.viewDetails, sessionReplayImageViewThingy.viewDetails) && Objects.equals(this.imageData, sessionReplayImageViewThingy.imageData) && Objects.equals(this.backgroundColor, sessionReplayImageViewThingy.backgroundColor) && this.isMasked == sessionReplayImageViewThingy.isMasked && this.scaleType == sessionReplayImageViewThingy.scaleType) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    public boolean shouldMaskImage(ImageView imageView) {
        return (this.sessionReplayConfiguration.isMaskAllImages() && !(Objects.equals(this.sessionReplayConfiguration.getMode(), ComposeSessionReplayConstants.Modes.CUSTOM) && (hasUnmaskingTag(imageView) || isUnmaskedByClass(imageView)))) || (!this.sessionReplayConfiguration.isMaskAllImages() && (hasMaskingTag(imageView) || isMaskedByClass(imageView)));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }
}

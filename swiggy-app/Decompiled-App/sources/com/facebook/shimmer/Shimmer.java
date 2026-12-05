package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class Shimmer {
    private static final int COMPONENT_COUNT = 4;
    long repeatDelay;
    final float[] positions = new float[4];
    final int[] colors = new int[4];
    final RectF bounds = new RectF();
    int direction = 0;
    int highlightColor = -1;
    int baseColor = 1291845631;
    int shape = 0;
    int fixedWidth = 0;
    int fixedHeight = 0;
    float widthRatio = 1.0f;
    float heightRatio = 1.0f;
    float intensity = b.DEFAULT_ASPECT_RATIO;
    float dropoff = 0.5f;
    float tilt = 20.0f;
    boolean clipToChildren = true;
    boolean autoStart = true;
    boolean alphaShimmer = true;
    int repeatCount = -1;
    int repeatMode = 1;
    long animationDuration = 1000;

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
        public static final int BOTTOM_TO_TOP = 3;
        public static final int LEFT_TO_RIGHT = 0;
        public static final int RIGHT_TO_LEFT = 2;
        public static final int TOP_TO_BOTTOM = 1;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Shape {
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
    }

    public int height(int i2) {
        int i3 = this.fixedHeight;
        return i3 > 0 ? i3 : Math.round(this.heightRatio * i2);
    }

    public void updateBounds(int i2, int i3) {
        double dMax = Math.max(i2, i3);
        int iRound = Math.round(((float) ((dMax / Math.sin(1.5707963267948966d - Math.toRadians(this.tilt % 90.0f))) - dMax)) / 2.0f) * 3;
        float f2 = -iRound;
        this.bounds.set(f2, f2, width(i2) + iRound, height(i3) + iRound);
    }

    public void updateColors() {
        int i2 = this.shape;
        int[] iArr = this.colors;
        if (i2 != 1) {
            int i3 = this.baseColor;
            iArr[0] = i3;
            int i4 = this.highlightColor;
            iArr[1] = i4;
            iArr[2] = i4;
            iArr[3] = i3;
            return;
        }
        int i5 = this.highlightColor;
        iArr[0] = i5;
        iArr[1] = i5;
        int i6 = this.baseColor;
        iArr[2] = i6;
        iArr[3] = i6;
    }

    public void updatePositions() {
        int i2 = this.shape;
        float[] fArr = this.positions;
        if (i2 != 1) {
            fArr[0] = Math.max(((1.0f - this.intensity) - this.dropoff) / 2.0f, b.DEFAULT_ASPECT_RATIO);
            this.positions[1] = Math.max(((1.0f - this.intensity) - 0.001f) / 2.0f, b.DEFAULT_ASPECT_RATIO);
            this.positions[2] = Math.min(((this.intensity + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.positions[3] = Math.min(((this.intensity + 1.0f) + this.dropoff) / 2.0f, 1.0f);
            return;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.intensity, 1.0f);
        this.positions[2] = Math.min(this.intensity + this.dropoff, 1.0f);
        this.positions[3] = 1.0f;
    }

    public int width(int i2) {
        int i3 = this.fixedWidth;
        return i3 > 0 ? i3 : Math.round(this.widthRatio * i2);
    }

    public static class AlphaHighlightBuilder extends Builder<AlphaHighlightBuilder> {
        public AlphaHighlightBuilder() {
            this.mShimmer.alphaShimmer = true;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        public AlphaHighlightBuilder getThis() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ColorHighlightBuilder extends Builder<ColorHighlightBuilder> {
        public ColorHighlightBuilder() {
            this.mShimmer.alphaShimmer = false;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        public ColorHighlightBuilder consumeAttributes(TypedArray typedArray) {
            super.consumeAttributes(typedArray);
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_base_color)) {
                setBaseColor(typedArray.getColor(R.styleable.ShimmerFrameLayout_shimmer_base_color, this.mShimmer.baseColor));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_highlight_color)) {
                setHighlightColor(typedArray.getColor(R.styleable.ShimmerFrameLayout_shimmer_highlight_color, this.mShimmer.highlightColor));
            }
            return getThis();
        }

        public ColorHighlightBuilder setBaseColor(int i2) {
            Shimmer shimmer = this.mShimmer;
            shimmer.baseColor = (i2 & 16777215) | (shimmer.baseColor & (-16777216));
            return getThis();
        }

        public ColorHighlightBuilder setHighlightColor(int i2) {
            this.mShimmer.highlightColor = i2;
            return getThis();
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        public ColorHighlightBuilder getThis() {
            return this;
        }
    }

    public static abstract class Builder<T extends Builder<T>> {
        final Shimmer mShimmer = new Shimmer();

        private static float clamp(float f2, float f3, float f4) {
            return Math.min(f3, Math.max(f2, f4));
        }

        public Shimmer build() {
            this.mShimmer.updateColors();
            this.mShimmer.updatePositions();
            return this.mShimmer;
        }

        public T consumeAttributes(TypedArray typedArray) {
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_clip_to_children)) {
                setClipToChildren(typedArray.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_clip_to_children, this.mShimmer.clipToChildren));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_auto_start)) {
                setAutoStart(typedArray.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_auto_start, this.mShimmer.autoStart));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_base_alpha)) {
                setBaseAlpha(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_base_alpha, 0.3f));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha)) {
                setHighlightAlpha(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha, 1.0f));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_duration)) {
                setDuration(typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_duration, (int) this.mShimmer.animationDuration));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_count)) {
                setRepeatCount(typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_count, this.mShimmer.repeatCount));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_delay)) {
                setRepeatDelay(typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_delay, (int) this.mShimmer.repeatDelay));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_mode)) {
                setRepeatMode(typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_mode, this.mShimmer.repeatMode));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_direction)) {
                int i2 = typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_direction, this.mShimmer.direction);
                if (i2 == 1) {
                    setDirection(1);
                } else if (i2 == 2) {
                    setDirection(2);
                } else if (i2 != 3) {
                    setDirection(0);
                } else {
                    setDirection(3);
                }
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_shape)) {
                if (typedArray.getInt(R.styleable.ShimmerFrameLayout_shimmer_shape, this.mShimmer.shape) != 1) {
                    setShape(0);
                } else {
                    setShape(1);
                }
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_dropoff)) {
                setDropoff(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_dropoff, this.mShimmer.dropoff));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_fixed_width)) {
                setFixedWidth(typedArray.getDimensionPixelSize(R.styleable.ShimmerFrameLayout_shimmer_fixed_width, this.mShimmer.fixedWidth));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_fixed_height)) {
                setFixedHeight(typedArray.getDimensionPixelSize(R.styleable.ShimmerFrameLayout_shimmer_fixed_height, this.mShimmer.fixedHeight));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_intensity)) {
                setIntensity(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_intensity, this.mShimmer.intensity));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_width_ratio)) {
                setWidthRatio(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_width_ratio, this.mShimmer.widthRatio));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_height_ratio)) {
                setHeightRatio(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_height_ratio, this.mShimmer.heightRatio));
            }
            if (typedArray.hasValue(R.styleable.ShimmerFrameLayout_shimmer_tilt)) {
                setTilt(typedArray.getFloat(R.styleable.ShimmerFrameLayout_shimmer_tilt, this.mShimmer.tilt));
            }
            return (T) getThis();
        }

        public T copyFrom(Shimmer shimmer) {
            setDirection(shimmer.direction);
            setShape(shimmer.shape);
            setFixedWidth(shimmer.fixedWidth);
            setFixedHeight(shimmer.fixedHeight);
            setWidthRatio(shimmer.widthRatio);
            setHeightRatio(shimmer.heightRatio);
            setIntensity(shimmer.intensity);
            setDropoff(shimmer.dropoff);
            setTilt(shimmer.tilt);
            setClipToChildren(shimmer.clipToChildren);
            setAutoStart(shimmer.autoStart);
            setRepeatCount(shimmer.repeatCount);
            setRepeatMode(shimmer.repeatMode);
            setRepeatDelay(shimmer.repeatDelay);
            setDuration(shimmer.animationDuration);
            Shimmer shimmer2 = this.mShimmer;
            shimmer2.baseColor = shimmer.baseColor;
            shimmer2.highlightColor = shimmer.highlightColor;
            return (T) getThis();
        }

        public abstract T getThis();

        public T setAutoStart(boolean z) {
            this.mShimmer.autoStart = z;
            return (T) getThis();
        }

        public T setBaseAlpha(float f2) {
            int iClamp = (int) (clamp(b.DEFAULT_ASPECT_RATIO, 1.0f, f2) * 255.0f);
            Shimmer shimmer = this.mShimmer;
            shimmer.baseColor = (iClamp << 24) | (shimmer.baseColor & 16777215);
            return (T) getThis();
        }

        public T setClipToChildren(boolean z) {
            this.mShimmer.clipToChildren = z;
            return (T) getThis();
        }

        public T setDirection(int i2) {
            this.mShimmer.direction = i2;
            return (T) getThis();
        }

        public T setDropoff(float f2) {
            if (f2 >= b.DEFAULT_ASPECT_RATIO) {
                this.mShimmer.dropoff = f2;
                return (T) getThis();
            }
            c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid dropoff value: "));
            return null;
        }

        public T setDuration(long j2) {
            if (j2 >= 0) {
                this.mShimmer.animationDuration = j2;
                return (T) getThis();
            }
            c.t(l.k(j2, "Given a negative duration: "));
            return null;
        }

        public T setFixedHeight(int i2) {
            if (i2 >= 0) {
                this.mShimmer.fixedHeight = i2;
                return (T) getThis();
            }
            c.t(l.i(i2, "Given invalid height: "));
            return null;
        }

        public T setFixedWidth(int i2) {
            if (i2 >= 0) {
                this.mShimmer.fixedWidth = i2;
                return (T) getThis();
            }
            c.t(l.i(i2, "Given invalid width: "));
            return null;
        }

        public T setHeightRatio(float f2) {
            if (f2 >= b.DEFAULT_ASPECT_RATIO) {
                this.mShimmer.heightRatio = f2;
                return (T) getThis();
            }
            c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid height ratio: "));
            return null;
        }

        public T setHighlightAlpha(float f2) {
            int iClamp = (int) (clamp(b.DEFAULT_ASPECT_RATIO, 1.0f, f2) * 255.0f);
            Shimmer shimmer = this.mShimmer;
            shimmer.highlightColor = (iClamp << 24) | (shimmer.highlightColor & 16777215);
            return (T) getThis();
        }

        public T setIntensity(float f2) {
            if (f2 >= b.DEFAULT_ASPECT_RATIO) {
                this.mShimmer.intensity = f2;
                return (T) getThis();
            }
            c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid intensity value: "));
            return null;
        }

        public T setRepeatCount(int i2) {
            this.mShimmer.repeatCount = i2;
            return (T) getThis();
        }

        public T setRepeatDelay(long j2) {
            if (j2 >= 0) {
                this.mShimmer.repeatDelay = j2;
                return (T) getThis();
            }
            c.t(l.k(j2, "Given a negative repeat delay: "));
            return null;
        }

        public T setRepeatMode(int i2) {
            this.mShimmer.repeatMode = i2;
            return (T) getThis();
        }

        public T setShape(int i2) {
            this.mShimmer.shape = i2;
            return (T) getThis();
        }

        public T setTilt(float f2) {
            this.mShimmer.tilt = f2;
            return (T) getThis();
        }

        public T setWidthRatio(float f2) {
            if (f2 >= b.DEFAULT_ASPECT_RATIO) {
                this.mShimmer.widthRatio = f2;
                return (T) getThis();
            }
            c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid width ratio: "));
            return null;
        }

        public T consumeAttributes(Context context, AttributeSet attributeSet) {
            return (T) consumeAttributes(context.obtainStyledAttributes(attributeSet, R.styleable.ShimmerFrameLayout, 0, 0));
        }
    }
}

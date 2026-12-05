package in.swiggy.android.commonsui.view.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.ui.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001f\u0010\u0014J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0017¢\u0006\u0004\b,\u0010*R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", LogCategory.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "init", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "exoPlayerCustomVideoModel", "bindViewModel", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;)V", "bindViewModelV2", "resetView", "()V", "setRootResumed", "setRootPaused", "", "isRootPausedWhenPlaying", "()Z", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "lifeCycleVideoViewConstants", "onVideoViewStateChanged", "(Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;)V", "ensureReusablePlayerOwnership", "onDetachedFromWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "ratio", "setAspectRatio", "(Ljava/lang/Float;)V", "isMuted", "setVideoMuted", "(Z)V", "play", "setVideoPlaying", "Lin/swiggy/android/commonsui/ui/databinding/g;", "viewDataBinding", "Lin/swiggy/android/commonsui/ui/databinding/g;", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler;", "videoViewHandler", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler;", "aspectRatio", "F", "calculateWidth", "Z", "Companion", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExoPlayerCustomVideoView extends RelativeLayout {
    private static final String TAG = "ExoPlayerCustomVideoView";
    private float aspectRatio;
    private boolean calculateWidth;
    private ExoPlayerVideoViewHandler videoViewHandler;
    private in.swiggy.android.commonsui.ui.databinding.g viewDataBinding;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LifeCycleVideoViewConstants.values().length];
            try {
                iArr[LifeCycleVideoViewConstants.ON_PARENT_APPEARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_APPEARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_APPEARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_DISAPPEARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_DISAPPEARED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_PARENT_DISAPPEARED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_IDLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LifeCycleVideoViewConstants.ON_HIDDEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExoPlayerCustomVideoView(@NotNull Context context) {
        super(context);
        context.getClass();
        this.aspectRatio = -1.0f;
        init(context, null);
    }

    private final void init(Context context, AttributeSet attrs) {
        z zVarD = androidx.databinding.h.d(LayoutInflater.from(context), l.exoplayer_custom_video_layout, this, true, null);
        zVarD.getClass();
        this.viewDataBinding = (in.swiggy.android.commonsui.ui.databinding.g) zVarD;
        if (!isInEditMode()) {
            in.swiggy.android.commonsui.ui.databinding.g gVar = this.viewDataBinding;
            if (gVar == null) {
                Intrinsics.l("viewDataBinding");
                throw null;
            }
            this.videoViewHandler = new ExoPlayerVideoViewHandler(context, gVar);
        }
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, p.ExoPlayerCustomVideoView);
            typedArrayObtainStyledAttributes.getClass();
            this.aspectRatio = typedArrayObtainStyledAttributes.getFloat(p.ExoPlayerCustomVideoView_exo_aspect_ratio, -1.0f);
            this.calculateWidth = typedArrayObtainStyledAttributes.getBoolean(p.ExoPlayerCustomVideoView_exo_calculate_width, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void bindViewModel(ExoPlayerCustomVideoModel exoPlayerCustomVideoModel) {
        if (exoPlayerCustomVideoModel == null) {
            return;
        }
        resetView();
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setExoPlayerCustomVideoModel(exoPlayerCustomVideoModel);
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final void bindViewModelV2(ExoPlayerCustomVideoModel exoPlayerCustomVideoModel) {
        if (exoPlayerCustomVideoModel == null || com.google.android.play.core.appupdate.b.t0(exoPlayerCustomVideoModel.getVideoId())) {
            return;
        }
        resetView();
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setExoPlayerCustomVideoModel(exoPlayerCustomVideoModel);
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final void ensureReusablePlayerOwnership() {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.ensureReusablePlayerOwnership();
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final boolean isRootPausedWhenPlaying() {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            return exoPlayerVideoViewHandler.isRootPausedWhenPlaying();
        }
        Intrinsics.l("videoViewHandler");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.onDetachedFromWindow();
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.aspectRatio < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int size = View.MeasureSpec.getMode(widthMeasureSpec) != 0 ? View.MeasureSpec.getSize(widthMeasureSpec) : 0;
        int size2 = View.MeasureSpec.getMode(heightMeasureSpec) != 0 ? View.MeasureSpec.getSize(heightMeasureSpec) : 0;
        boolean z = this.calculateWidth;
        float f2 = this.aspectRatio;
        if (z) {
            size = (int) (size2 / f2);
        } else {
            size2 = (int) (size / f2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final void onVideoViewStateChanged(@NotNull LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        lifeCycleVideoViewConstants.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[lifeCycleVideoViewConstants.ordinal()]) {
            case 1:
                boolean zIsRootPausedWhenPlaying = isRootPausedWhenPlaying();
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
                if (zIsRootPausedWhenPlaying) {
                    if (exoPlayerVideoViewHandler == null) {
                        Intrinsics.l("videoViewHandler");
                        throw null;
                    }
                    exoPlayerVideoViewHandler.onAppearing();
                    ExoPlayerVideoViewHandler exoPlayerVideoViewHandler2 = this.videoViewHandler;
                    if (exoPlayerVideoViewHandler2 == null) {
                        Intrinsics.l("videoViewHandler");
                        throw null;
                    }
                    exoPlayerVideoViewHandler2.onAppeared();
                } else {
                    if (exoPlayerVideoViewHandler == null) {
                        Intrinsics.l("videoViewHandler");
                        throw null;
                    }
                    exoPlayerVideoViewHandler.onAppearing();
                }
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler3 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler3 != null) {
                    exoPlayerVideoViewHandler3.setRootResumed();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 2:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler4 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler4 != null) {
                    exoPlayerVideoViewHandler4.onAppearing();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 3:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler5 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler5 != null) {
                    exoPlayerVideoViewHandler5.onAppeared();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 4:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler6 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler6 != null) {
                    exoPlayerVideoViewHandler6.onDisappearing();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 5:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler7 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler7 != null) {
                    exoPlayerVideoViewHandler7.onDisappeared();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 6:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler8 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler8 == null) {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
                exoPlayerVideoViewHandler8.setRootPaused();
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler9 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler9 != null) {
                    exoPlayerVideoViewHandler9.onDisappeared();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            case 7:
                return;
            case 8:
                ExoPlayerVideoViewHandler exoPlayerVideoViewHandler10 = this.videoViewHandler;
                if (exoPlayerVideoViewHandler10 != null) {
                    exoPlayerVideoViewHandler10.onHidden();
                    return;
                } else {
                    Intrinsics.l("videoViewHandler");
                    throw null;
                }
            default:
                androidx.work.impl.model.p.j();
                return;
        }
    }

    public final void resetView() {
        in.swiggy.android.commonsui.ui.databinding.g gVar = this.viewDataBinding;
        if (gVar != null) {
            gVar.B.setImageDrawable(null);
        } else {
            Intrinsics.l("viewDataBinding");
            throw null;
        }
    }

    public final void setAspectRatio(Float ratio) {
        this.aspectRatio = ratio != null ? ratio.floatValue() : -1.0f;
    }

    public final void setRootPaused() {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setRootPaused();
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final void setRootResumed() {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setRootResumed();
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final void setVideoMuted(boolean isMuted) {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setVideoMuted(isMuted);
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    public final void setVideoPlaying(boolean play) {
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.videoViewHandler;
        if (exoPlayerVideoViewHandler != null) {
            exoPlayerVideoViewHandler.setVideoPlaying(play);
        } else {
            Intrinsics.l("videoViewHandler");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExoPlayerCustomVideoView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.aspectRatio = -1.0f;
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExoPlayerCustomVideoView(@NotNull Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.aspectRatio = -1.0f;
        init(context, attributeSet);
    }
}

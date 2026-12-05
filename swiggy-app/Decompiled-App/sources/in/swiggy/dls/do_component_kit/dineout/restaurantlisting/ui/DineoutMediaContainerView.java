package in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dinersone.dineoutHalfCard.f;
import in.swiggy.android.track.v4.ui.orderinfo.widgets.i;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import in.swiggy.dls.do_component_kit.databinding.t;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R(\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b/\u00100\"\u0004\b1\u0010\r¨\u00062"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/DineoutMediaContainerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setMediaCarousel", "(Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/c;)V", "setAdImage", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "state", "setVideoViewState", "(Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/c;", "setDataModel", "", "favorite", "setFavorite", "(Z)V", "", "insetPx", "setFavoriteIconInset", "(I)V", "Lin/swiggy/dls/do_component_kit/databinding/t;", "a", "Lkotlin/Lazy;", "getBinding", "()Lin/swiggy/dls/do_component_kit/databinding/t;", CLConstants.CRED_TYPE_BINDING, "Lin/swiggy/dls/componentkit/util/b;", "b", "getFavIconHelper", "()Lin/swiggy/dls/componentkit/util/b;", "favIconHelper", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/b;", "c", "getMediaController", "()Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/b;", "mediaController", "value", "e", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/ui/c;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutMediaContainerView extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f82801f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy favIconHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy mediaController;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public c model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMediaContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.binding = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.dls.componentkit.searchbar.hint.c(5, context, this));
        final int i2 = 0;
        this.favIconHelper = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.a
            public final /* synthetic */ DineoutMediaContainerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                DineoutMediaContainerView dineoutMediaContainerView = this.b;
                switch (i3) {
                    case 0:
                        return DineoutMediaContainerView.m(dineoutMediaContainerView);
                    default:
                        return DineoutMediaContainerView.l(dineoutMediaContainerView);
                }
            }
        });
        final int i3 = 1;
        this.mediaController = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.a
            public final /* synthetic */ DineoutMediaContainerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                DineoutMediaContainerView dineoutMediaContainerView = this.b;
                switch (i4) {
                    case 0:
                        return DineoutMediaContainerView.m(dineoutMediaContainerView);
                    default:
                        return DineoutMediaContainerView.l(dineoutMediaContainerView);
                }
            }
        });
    }

    private final t getBinding() {
        return (t) this.binding.getF87262a();
    }

    private final in.swiggy.dls.componentkit.util.b getFavIconHelper() {
        return (in.swiggy.dls.componentkit.util.b) this.favIconHelper.getF87262a();
    }

    private final b getMediaController() {
        return (b) this.mediaController.getF87262a();
    }

    public static b l(DineoutMediaContainerView dineoutMediaContainerView) {
        return new b(dineoutMediaContainerView.getBinding().f82671f, dineoutMediaContainerView.getBinding().f82669d, dineoutMediaContainerView.getBinding().f82670e);
    }

    public static in.swiggy.dls.componentkit.util.b m(DineoutMediaContainerView dineoutMediaContainerView) {
        return new in.swiggy.dls.componentkit.util.b(dineoutMediaContainerView.getBinding().f82673h);
    }

    private final void setAdImage(c model) {
        getBinding().b.setVisibility(model.f82820h ? 0 : 8);
    }

    private final void setMediaCarousel(c model) {
        AppCompatImageView appCompatImageView;
        String videoId;
        androidx.work.impl.utils.a.f(getBinding().f82672g, false);
        b mediaController = getMediaController();
        List list = model.f82814a;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = model.b;
        ObservableField observableField = model.f82815c;
        Float f2 = model.f82816d;
        Integer num = model.f82817e;
        Integer num2 = model.f82818f;
        long j2 = model.f82825m;
        ObservableBoolean observableBoolean = model.n;
        Function0 function0 = model.f82823k;
        ExoPlayerCustomVideoView exoPlayerCustomVideoView = mediaController.b;
        AutoScrollRecyclerView autoScrollRecyclerView = mediaController.f82807a;
        AppCompatImageView appCompatImageView2 = mediaController.f82808c;
        list.getClass();
        boolean z = (exoPlayerCustomVideoModel == null || (videoId = exoPlayerCustomVideoModel.getVideoId()) == null || videoId.length() <= 0) ? false : true;
        if (list.isEmpty()) {
            mediaController.f82813h = false;
            mediaController.b();
            autoScrollRecyclerView.E0();
            androidx.work.impl.utils.a.f(autoScrollRecyclerView, false);
            if (z) {
                androidx.work.impl.utils.a.f(appCompatImageView2, false);
            } else {
                androidx.work.impl.utils.a.q(appCompatImageView2, false);
            }
            appCompatImageView = appCompatImageView2;
        } else {
            androidx.work.impl.utils.a.f(appCompatImageView2, false);
            autoScrollRecyclerView.D0();
            appCompatImageView = appCompatImageView2;
            autoScrollRecyclerView.setAdapter(new in.swiggy.dls.componentkit.overflow.adapters.b(list, f2, num, num2, new i(14, function0)));
            if (z) {
                mediaController.f82813h = false;
                mediaController.b();
                autoScrollRecyclerView.E0();
                autoScrollRecyclerView.setVisibility(4);
            } else {
                androidx.work.impl.utils.a.q(autoScrollRecyclerView, false);
                if (list.size() > 1) {
                    mediaController.f82813h = true;
                    int i2 = AutoScrollRecyclerView.v2;
                    autoScrollRecyclerView.s2 = j2;
                    autoScrollRecyclerView.t2 = true;
                    mediaController.b();
                    if (observableBoolean == null) {
                        autoScrollRecyclerView.F0();
                    } else {
                        m mVar = new m(20, mediaController, observableBoolean);
                        mediaController.f82809d = mVar;
                        mediaController.f82810e = observableBoolean;
                        observableBoolean.z(mVar);
                        boolean z2 = observableBoolean.b;
                        autoScrollRecyclerView.E0();
                        if (z2) {
                            autoScrollRecyclerView.p2 = false;
                            autoScrollRecyclerView.F0();
                        }
                    }
                } else {
                    mediaController.f82813h = false;
                    mediaController.b();
                    autoScrollRecyclerView.E0();
                }
            }
        }
        if (!z || exoPlayerCustomVideoModel == null) {
            mediaController.a();
            androidx.work.impl.utils.a.f(exoPlayerCustomVideoView, false);
            return;
        }
        androidx.work.impl.utils.a.f(appCompatImageView, false);
        androidx.work.impl.utils.a.q(exoPlayerCustomVideoView, false);
        exoPlayerCustomVideoView.bindViewModelV2(exoPlayerCustomVideoModel);
        exoPlayerCustomVideoView.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(20, function0));
        mediaController.a();
        if (observableField == null) {
            return;
        }
        m mVar2 = new m(observableField, mediaController, 21);
        mediaController.f82811f = mVar2;
        mediaController.f82812g = observableField;
        observableField.z(mVar2);
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField.e();
        if (lifeCycleVideoViewConstants != null) {
            exoPlayerCustomVideoView.onVideoViewStateChanged(lifeCycleVideoViewConstants);
        }
    }

    private final void setModel(c cVar) {
        this.model = cVar;
        this.f82804d = false;
        if (cVar != null) {
            setMediaCarousel(cVar);
            setAdImage(cVar);
            in.swiggy.android.dls.c cVar2 = cVar.f82819g;
            if (cVar2 == null) {
                getFavIconHelper().f82233a.f();
                androidx.work.impl.utils.a.f(getBinding().f82673h, false);
            } else {
                getBinding().f82673h.setVisibility(0);
                getFavIconHelper().f(getElevation(), cVar2);
                getFavIconHelper().e(cVar2, cVar2.f44036a);
            }
            getBinding().f82668c.setVisibility(cVar.f82822j ? 0 : 8);
            Float f2 = cVar.f82824l;
            if (f2 == null || f2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                setClipToOutline(false);
            } else {
                setOutlineProvider(new f(16, f2.floatValue() * getResources().getDisplayMetrics().density, false));
                setClipToOutline(true);
            }
        }
    }

    private final void setVideoViewState(LifeCycleVideoViewConstants state) {
        ObservableField observableField;
        ObservableField observableField2;
        c cVar = this.model;
        if (cVar != null && (observableField2 = cVar.f82815c) != null) {
            observableField2.f(state);
        }
        c cVar2 = this.model;
        if (cVar2 == null || (observableField = cVar2.f82815c) == null) {
            return;
        }
        observableField.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            b mediaController = getMediaController();
            if (mediaController.f82813h) {
                AutoScrollRecyclerView autoScrollRecyclerView = mediaController.f82807a;
                autoScrollRecyclerView.p2 = false;
                autoScrollRecyclerView.F0();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getFavIconHelper().f82233a.f();
        b mediaController = getMediaController();
        mediaController.f82807a.E0();
        mediaController.b.onVideoViewStateChanged(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        mediaController.b();
        mediaController.a();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        ObservableBoolean observableBoolean;
        super.onWindowVisibilityChanged(i2);
        if (i2 == 0) {
            b mediaController = getMediaController();
            if (mediaController.f82813h) {
                AutoScrollRecyclerView autoScrollRecyclerView = mediaController.f82807a;
                autoScrollRecyclerView.p2 = false;
                autoScrollRecyclerView.F0();
            }
            if (this.f82804d) {
                setVideoViewState(LifeCycleVideoViewConstants.ON_PARENT_APPEARED);
                this.f82804d = false;
                return;
            }
            return;
        }
        getMediaController().f82807a.E0();
        c cVar = this.model;
        if (cVar == null || !cVar.o || (observableBoolean = cVar.n) == null || !observableBoolean.b) {
            return;
        }
        this.f82804d = true;
        setVideoViewState(LifeCycleVideoViewConstants.ON_PARENT_DISAPPEARED);
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        Context context = getContext();
        context.getClass();
        Activity activityD = in.swiggy.android.nux.fragments.b.D(context);
        if (activityD == null || !activityD.isFinishing()) {
            if (activityD == null || !activityD.isDestroyed()) {
                setModel(model);
            }
        }
    }

    public final void setFavorite(boolean favorite) {
        in.swiggy.android.dls.c cVar;
        c cVar2 = this.model;
        if (cVar2 == null || (cVar = cVar2.f82819g) == null) {
            return;
        }
        getFavIconHelper().e(cVar, favorite);
    }

    public final void setFavoriteIconInset(int insetPx) {
        getBinding().f82673h.setPadding(insetPx, insetPx, insetPx, insetPx);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m441getDataModel() {
        return this.model;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineoutMediaContainerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineoutMediaContainerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}

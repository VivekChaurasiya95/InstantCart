package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.h;
import androidx.recyclerview.widget.i1;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.mrocart.n;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.mxn.l;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fR*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R.\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010#\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b+\u0010,\"\u0004\b-\u0010\u000fR\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lin/swiggy/android/mxn/feature/dineout/entityTile/ui/EdpEntityMastHeadWidgetItem;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;)V", "rdpMastHeadModel", "setupAutoScroll", "Lkotlin/Function0;", "b", "Lkotlin/jvm/functions/Function0;", "getDialerClickListener", "()Lkotlin/jvm/functions/Function0;", "setDialerClickListener", "(Lkotlin/jvm/functions/Function0;)V", "dialerClickListener", "c", "getDirectionClickListener", "setDirectionClickListener", "directionClickListener", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getVideoFullScreenClickListener", "setVideoFullScreenClickListener", "videoFullScreenClickListener", "Lin/swiggy/android/mxn/feature/home/video/f;", "value", "e", "Lin/swiggy/android/mxn/feature/home/video/f;", "getVideoViewModel", "()Lin/swiggy/android/mxn/feature/home/video/f;", "setVideoViewModel", "(Lin/swiggy/android/mxn/feature/home/video/f;)V", "videoViewModel", "g", "Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "setModel", "Landroidx/recyclerview/widget/i1;", "i", "Landroidx/recyclerview/widget/i1;", "getScrollListener", "()Landroidx/recyclerview/widget/i1;", "scrollListener", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdpEntityMastHeadWidgetItem extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f58499j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f58500a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function0 dialerClickListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Function0 directionClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Function0 videoFullScreenClickListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.android.mxn.feature.home.video.f videoViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.databinding.f f58504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b model;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f58506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.github.rubensousa.gravitysnaphelper.a f58507i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdpEntityMastHeadWidgetItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f58500a = true;
        this.f58504f = (in.swiggy.android.mxn.databinding.f) h.d(LayoutInflater.from(context), l.dls_ck_edp_masthead_widget, this, true, null);
        this.f58506h = new in.swiggy.android.commonapp.navigator.e(29);
        this.f58507i = new com.github.rubensousa.gravitysnaphelper.a(3);
    }

    public static void a(EdpEntityMastHeadWidgetItem edpEntityMastHeadWidgetItem, in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar;
        in.swiggy.android.mxn.databinding.f fVar = edpEntityMastHeadWidgetItem.f58504f;
        int width = fVar.w.getWidth();
        int i2 = (int) (width / 0.75f);
        CardContainer cardContainer = fVar.w;
        cardContainer.getLayoutParams().height = i2;
        cardContainer.requestLayout();
        com.github.rubensousa.gravitysnaphelper.a aVar = edpEntityMastHeadWidgetItem.f58507i;
        AutoScrollRecyclerView autoScrollRecyclerView = fVar.x;
        autoScrollRecyclerView.D0();
        List list = bVar.f81613a;
        if (list != null) {
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2 = edpEntityMastHeadWidgetItem.model;
            autoScrollRecyclerView.setAdapter(new in.swiggy.dls.componentkit.rdpmasthead.ui.c(list, width, i2, 0, true, bVar2 != null && bVar2.I, new b(bVar, 0)));
            androidx.work.impl.utils.a.q(autoScrollRecyclerView, false);
            int size = list.size();
            autoScrollRecyclerView.setOnScrollListener(new in.swiggy.dls.componentkit.view.recycler.a(autoScrollRecyclerView, size, new n(list, 3), new q(17)));
            ObservableBoolean observableBoolean = bVar.E;
            if (observableBoolean != null) {
                observableBoolean.z(new j(edpEntityMastHeadWidgetItem, 3));
            }
            Context context = edpEntityMastHeadWidgetItem.getContext();
            context.getClass();
            if (!in.swiggy.android.foodcartcommons.services.c.H(context)) {
                edpEntityMastHeadWidgetItem.setupAutoScroll(bVar);
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar3 = edpEntityMastHeadWidgetItem.model;
            if (bVar3 == null || !bVar3.y || size <= 1) {
                autoScrollRecyclerView.p0(aVar);
            } else {
                autoScrollRecyclerView.p0(aVar);
                autoScrollRecyclerView.l(aVar);
            }
            if (list == null || (cVar = (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) CollectionsKt.firstOrNull(list)) == null) {
                return;
            }
            in.swiggy.android.dls.imageloading.e eVar = cVar.f81625a;
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            String strB = hVar != null ? hVar.b(i2, edpEntityMastHeadWidgetItem.getResources().getDisplayMetrics().widthPixels, eVar.f45173a) : null;
            ImageView imageView = fVar.z;
            imageView.getClass();
            d(imageView, strB);
        }
    }

    public static void d(ImageView imageView, String str) {
        if (str != null) {
            try {
                if (com.google.android.play.core.appupdate.b.v0(str) && imageView.isAttachedToWindow()) {
                    Context context = imageView.getContext();
                    ((com.bumptech.glide.l) com.bumptech.glide.c.d(context).t(str).G(new in.swiggy.android.commonsui.glide.transformations.blur.a(context, 25, 3))).P(imageView);
                }
            } catch (Exception e2) {
                w.h("EdpEntityMastHeadWidgetItem", e2.getMessage());
            }
        }
    }

    private final void setModel(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        String str;
        Integer num;
        this.model = bVar;
        if (bVar != null) {
            in.swiggy.android.mxn.databinding.f fVar = this.f58504f;
            fVar.c0(bVar);
            AppCompatImageView appCompatImageView = fVar.G;
            CardContainer cardContainer = fVar.w;
            AppCompatImageView appCompatImageView2 = fVar.I;
            fVar.Z(this);
            ConstraintLayout constraintLayout = fVar.M;
            Resources resources = getResources();
            int i2 = in.swiggy.dls.componentkit.l.dls_ck_edp_masthead_content_description;
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2 = this.model;
            constraintLayout.setContentDescription(resources.getString(i2, bVar2 != null ? bVar2.f81614c : null, bVar2 != null ? bVar2.f81617f : null));
            cardContainer.post(new in.swiggy.android.imPdp.views.g(17, this, bVar));
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SECONDARY, 4.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar3 = this.model;
            boolean z = true;
            if (bVar3 != null && (num = bVar3.H) != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    int iIntValue = num.intValue() + ((int) TypedValue.applyDimension(1, 56.0f, getContext().getResources().getDisplayMetrics()));
                    ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
                    androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                    if (eVar != null) {
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = iIntValue;
                        cardContainer.setLayoutParams(eVar);
                    }
                }
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar = bVar.F;
            in.swiggy.android.dls.imageloading.e eVar2 = dVar.f81631c;
            if (eVar2 != null) {
                c(eVar2, appCompatImageView2);
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setVisibility(0);
                }
            } else if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(8);
            }
            in.swiggy.android.dls.imageloading.e eVar3 = bVar.G.f81631c;
            if (eVar3 != null) {
                c(eVar3, fVar.D);
            }
            DlsTextView dlsTextView = fVar.C;
            if (dlsTextView != null) {
                dlsTextView.setOnClickListener(new c(bVar, 0));
            }
            DlsTextView dlsTextView2 = fVar.H;
            if (dlsTextView2 != null) {
                dlsTextView2.setOnClickListener(new c(bVar, 1));
            }
            String str2 = dVar.f81630a.f79601a;
            if ((str2 == null || str2.length() == 0) && ((str = dVar.b.f79601a) == null || str.length() == 0)) {
                CtaBlock ctaBlock = dVar.f81632d.f81588g;
                String str3 = ctaBlock != null ? ctaBlock.f81597a : null;
                if (str3 == null || str3.length() == 0) {
                    z = false;
                }
            }
            ConstraintLayout constraintLayout2 = fVar.J;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(z ? 0 : 8);
            }
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(com.google.android.play.core.appupdate.b.v0(bVar.f81618g) ? 0 : 8);
            }
            in.swiggy.android.dls.imageloading.e eVar4 = bVar.J;
            if (eVar4 != null) {
                c(eVar4, fVar.B);
            }
            in.swiggy.android.dls.imageloading.e eVar5 = bVar.K;
            if (eVar5 != null) {
                c(eVar5, appCompatImageView);
            }
            fVar.R.setOnClickListener(new a(bVar.B, 0));
            fVar.Q.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(13, (Object) this, (Object) bVar.C));
        }
    }

    private final void setupAutoScroll(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b rdpMastHeadModel) {
        int i2;
        List list = rdpMastHeadModel.f81613a;
        int size = list != null ? list.size() : 0;
        in.swiggy.android.mxn.databinding.f fVar = this.f58504f;
        if (size <= 1 || !this.f58500a || (i2 = rdpMastHeadModel.b) <= 0) {
            fVar.x.E0();
            return;
        }
        AutoScrollRecyclerView autoScrollRecyclerView = fVar.x;
        autoScrollRecyclerView.s2 = ((long) i2) * 1000;
        autoScrollRecyclerView.t2 = true;
        autoScrollRecyclerView.F0();
    }

    public final void b() {
        VideoCard videoCard;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        boolean z = this.f58500a;
        in.swiggy.android.mxn.feature.home.video.f fVar2 = this.videoViewModel;
        if (!z) {
            if (fVar2 != null) {
                fVar2.h();
                return;
            }
            return;
        }
        if (fVar2 != null) {
            fVar2.i();
        }
        in.swiggy.android.mxn.feature.home.video.f fVar3 = this.videoViewModel;
        if (fVar3 == null || (videoCard = fVar3.f59074a) == null || videoCard.getMute() || (fVar = this.videoViewModel) == null) {
            return;
        }
        fVar.g(false);
    }

    public final void c(in.swiggy.android.dls.imageloading.e eVar, ImageView imageView) {
        if (imageView != null) {
            eVar.f45174c.a(eVar.b.b(-1, -1, eVar.f45173a), imageView, this.f58506h);
        }
    }

    public final Function0<Unit> getDialerClickListener() {
        return this.dialerClickListener;
    }

    public final Function0<Unit> getDirectionClickListener() {
        return this.directionClickListener;
    }

    @NotNull
    public final i1 getScrollListener() {
        return this.f58507i;
    }

    public final Function0<Unit> getVideoFullScreenClickListener() {
        return this.videoFullScreenClickListener;
    }

    public final in.swiggy.android.mxn.feature.home.video.f getVideoViewModel() {
        return this.videoViewModel;
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.rdpmasthead.datamodels.b model) {
        model.getClass();
        setModel(model);
    }

    public final void setDialerClickListener(Function0<Unit> function0) {
        this.dialerClickListener = function0;
    }

    public final void setDirectionClickListener(Function0<Unit> function0) {
        this.directionClickListener = function0;
    }

    public final void setVideoFullScreenClickListener(Function0<Unit> function0) {
        this.videoFullScreenClickListener = function0;
    }

    public final void setVideoViewModel(in.swiggy.android.mxn.feature.home.video.f fVar) {
        ObservableField observableField;
        this.videoViewModel = fVar;
        if (fVar != null) {
            in.swiggy.android.mxn.databinding.f fVar2 = this.f58504f;
            fVar2.a0(fVar);
            fVar2.x.setVisibility(8);
            fVar2.R.setVisibility(0);
            fVar2.Q.setVisibility(0);
            in.swiggy.android.mxn.feature.home.video.f fVar3 = this.videoViewModel;
            String str = (fVar3 == null || (observableField = fVar3.C1) == null) ? null : (String) observableField.b;
            ImageView imageView = fVar2.z;
            imageView.getClass();
            d(imageView, str);
            b();
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b m306getDataModel() {
        return this.model;
    }
}

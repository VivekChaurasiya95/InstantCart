package in.swiggy.dls.do_component_kit.aireviewsummary.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.dinersone.dineoutHalfCard.j;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.oldapi.models.order.t;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.aireviewsummary.model.a;
import in.swiggy.dls.do_component_kit.aireviewsummary.model.b;
import in.swiggy.dls.do_component_kit.aireviewsummary.model.d;
import in.swiggy.dls.do_component_kit.aireviewsummary.model.e;
import in.swiggy.dls.do_component_kit.aireviewsummary.model.f;
import in.swiggy.dls.do_component_kit.databinding.i1;
import in.swiggy.dls.do_component_kit.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0011J\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010\r¨\u0006#"}, d2 = {"Lin/swiggy/dls/do_component_kit/aireviewsummary/ui/AIReviewSummaryWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/aireviewsummary/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setupTitle", "(Lin/swiggy/dls/do_component_kit/aireviewsummary/model/a;)V", "Lin/swiggy/dls/do_component_kit/aireviewsummary/model/d;", "gradient", "setupBackgroundGradient", "(Lin/swiggy/dls/do_component_kit/aireviewsummary/model/d;)V", "", t.TYPE_SUMMARY, "setupSummary", "(Ljava/lang/String;)V", "setupStackedImages", "Lin/swiggy/dls/do_component_kit/aireviewsummary/model/e;", CardContainer.Types.TYPE_MEDIA, "setupMediaCard", "(Lin/swiggy/dls/do_component_kit/aireviewsummary/model/e;)V", "Lin/swiggy/dls/do_component_kit/aireviewsummary/model/b;", "cta", "setupCtaButton", "(Lin/swiggy/dls/do_component_kit/aireviewsummary/model/b;)V", "setupCtaGradient", "getDataModel", "()Lin/swiggy/dls/do_component_kit/aireviewsummary/model/a;", "setDataModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AIReviewSummaryWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82350c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f82351a;
    public final i1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIReviewSummaryWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = i1.F;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        i1 i1Var = (i1) z.s(layoutInflaterFrom, g.dls_ck_rdp_ai_review_summary, this, true, null);
        i1Var.getClass();
        this.b = i1Var;
    }

    private final void setupBackgroundGradient(d gradient) {
        if (gradient == null || gradient.f82343a.isEmpty()) {
            return;
        }
        try {
            setBackground(l(gradient));
        } catch (Exception unused) {
        }
    }

    private final void setupCtaButton(b cta) {
        i1 i1Var = this.b;
        i1Var.w.setOnClickListener(null);
        if (cta != null) {
            ShapeableImageView shapeableImageView = i1Var.w;
            i1Var.x.setText(cta.f82339a);
            shapeableImageView.setOnClickListener(new q(cta, 9));
        }
    }

    private final void setupCtaGradient(d gradient) {
        Integer numValueOf;
        LayerDrawable layerDrawable = null;
        if (gradient != null) {
            List list = gradient.f82343a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor((String) it.next()));
                } catch (Exception unused) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            int[] iArrD0 = CollectionsKt.D0(arrayList);
            float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(dimensionPixelSize);
            gradientDrawable.setGradientType(1);
            gradientDrawable.setGradientRadius(60.0f);
            gradientDrawable.setColors(new int[]{iArrD0.length == 0 ? Color.parseColor("#EF84A7") : iArrD0[0], 0});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(dimensionPixelSize);
            gradientDrawable2.setOrientation(gradient.b);
            if (iArrD0.length == 0) {
                iArrD0 = new int[]{Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR), Color.parseColor("#EF84A7")};
            } else if (iArrD0.length == 1) {
                iArrD0 = new int[]{iArrD0[0], iArrD0[0]};
            }
            gradientDrawable2.setColors(iArrD0);
            gradientDrawable2.setStroke(getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_1dp), Color.parseColor("#AAFFFFFF"));
            layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
        }
        this.b.w.setBackground(layerDrawable);
    }

    private final void setupMediaCard(e mediaCard) {
        i1 i1Var = this.b;
        if (mediaCard == null) {
            RecyclerView recyclerView = i1Var.A;
            recyclerView.getClass();
            in.swiggy.android.nux.fragments.b.P(recyclerView, false);
            return;
        }
        ArrayList arrayList = mediaCard.f82346d;
        if (arrayList.isEmpty()) {
            View view = i1Var.E;
            view.getClass();
            in.swiggy.android.nux.fragments.b.P(view, false);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.dls.imageloading.e eVar = ((f) it.next()).f82348c;
            if (eVar != null) {
                arrayList2.add(eVar);
            }
        }
        j jVar = new j(1, arrayList2);
        RecyclerView recyclerView2 = i1Var.A;
        recyclerView2.setAdapter(jVar);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        in.swiggy.android.nux.fragments.b.n0(recyclerView2, false);
    }

    private final void setupStackedImages(a model) {
        List list = model.f82336i.f82349a;
        if (list.isEmpty()) {
            return;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_28dp);
        in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar = new in.swiggy.dls.common_component_kit.view.stackedimageview.a(CollectionsKt.w0(list, 3), in.swiggy.android.commonsui.utils.dls.j.a(model.f82337j, BusinessLine.Dineout, Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize), false, false, 994), i.c(model.f82338k, in.swiggy.dls.do_component_kit.e.dls_ck_ai_review_summary_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24), ImageView.ScaleType.CENTER_CROP, false, in.swiggy.dls.do_component_kit.d.dls_ck_dimen_28dp, in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp, 0, null, 128);
        i1 i1Var = this.b;
        i1Var.B.setDataModel(aVar);
        StackedImagesView stackedImagesView = i1Var.B;
        stackedImagesView.getClass();
        in.swiggy.android.nux.fragments.b.n0(stackedImagesView, false);
    }

    private final void setupSummary(String summary) {
        i1 i1Var = this.b;
        if (summary != null) {
            if (StringsKt.T(summary)) {
                summary = null;
            }
            if (summary != null) {
                i1Var.C.setText(summary);
                DlsTextView dlsTextView = i1Var.C;
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
                return;
            }
        }
        DlsTextView dlsTextView2 = i1Var.C;
        dlsTextView2.getClass();
        in.swiggy.android.nux.fragments.b.P(dlsTextView2, false);
    }

    private final void setupTitle(a model) {
        String str = model.f82329a;
        i1 i1Var = this.b;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                DlsTextView dlsTextView = i1Var.D;
                DlsTextView dlsTextView2 = i1Var.D;
                dlsTextView.setText(str);
                dlsTextView2.getClass();
                in.swiggy.android.nux.fragments.b.n0(dlsTextView2, false);
                dlsTextView2.post(new in.swiggy.android.widget.multisizemxn.item.e(this, 18));
                return;
            }
        }
        DlsTextView dlsTextView3 = i1Var.D;
        dlsTextView3.getClass();
        in.swiggy.android.nux.fragments.b.P(dlsTextView3, false);
    }

    public final GradientDrawable l(d dVar) {
        List list = dVar.f82343a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList);
        if (iArrD0.length == 1) {
            iArrD0 = new int[]{iArrD0[0], iArrD0[0]};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(dVar.b, iArrD0);
        gradientDrawable.setCornerRadius(getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp));
        return gradientDrawable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i1 i1Var = this.b;
        i1Var.D.removeCallbacks(null);
        i1Var.x.setOnClickListener(null);
        this.f82351a = null;
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.f82351a = model;
        if (model == null) {
            return;
        }
        setupBackgroundGradient(model.f82334g);
        setupTitle(model);
        setupSummary(model.f82330c);
        setupMediaCard(model.f82331d);
        setupStackedImages(model);
        setupCtaButton(model.f82333f);
        setupCtaGradient(model.f82335h);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m422getDataModel() {
        return this.f82351a;
    }
}

package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.lazy.b0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.recyclerview.widget.i1;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.a0;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.mxn.databinding.f2;
import in.swiggy.android.mxn.databinding.i;
import in.swiggy.android.mxn.k;
import in.swiggy.android.mxn.l;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.roundedhexagonwidget.ui.RoundedHexagonFrameLayout;
import in.swiggy.dls.common_component_kit.view.CircleImageView;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponentV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.MastHeadEntityType;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u000fR*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR*\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR.\u0010,\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010%\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b-\u0010.\"\u0004\b/\u0010\u000fR\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lin/swiggy/android/mxn/feature/dineout/entityTile/ui/EntityMastHeadWidgetItem;", "Lcom/google/android/material/card/MaterialCardView;", "", "Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;)V", "rdpMastHeadModel", "setMastHeadCorners", "setCorners", "setupAutoScroll", "Lkotlin/Function0;", "r", "Lkotlin/jvm/functions/Function0;", "getDialerClickListener", "()Lkotlin/jvm/functions/Function0;", "setDialerClickListener", "(Lkotlin/jvm/functions/Function0;)V", "dialerClickListener", "s", "getDirectionClickListener", "setDirectionClickListener", "directionClickListener", "t", "getVideoFullScreenClickListener", "setVideoFullScreenClickListener", "videoFullScreenClickListener", "Lin/swiggy/android/mxn/feature/home/video/f;", "value", "u", "Lin/swiggy/android/mxn/feature/home/video/f;", "getVideoViewModel", "()Lin/swiggy/android/mxn/feature/home/video/f;", "setVideoViewModel", "(Lin/swiggy/android/mxn/feature/home/video/f;)V", "videoViewModel", "w", "Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/b;", "setModel", "Landroidx/recyclerview/widget/i1;", "B", "Landroidx/recyclerview/widget/i1;", "getScrollListener", "()Landroidx/recyclerview/widget/i1;", "scrollListener", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityMastHeadWidgetItem extends MaterialCardView {
    public static final /* synthetic */ int C = 0;
    public final f A;
    public final com.github.rubensousa.gravitysnaphelper.a B;
    public final ColorStateList o;
    public boolean p;
    public w1 q;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Function0 dialerClickListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Function0 directionClickListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function0 videoFullScreenClickListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public in.swiggy.android.mxn.feature.home.video.f videoViewModel;
    public final in.swiggy.android.mxn.databinding.g v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b model;
    public f2 x;
    public i y;
    public AnimatorSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityMastHeadWidgetItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        ColorStateList cardBackgroundColor = getCardBackgroundColor();
        cardBackgroundColor.getClass();
        this.o = cardBackgroundColor;
        this.p = true;
        this.q = n.d();
        this.v = (in.swiggy.android.mxn.databinding.g) h.d(LayoutInflater.from(context), l.dls_ck_rdp_masthead_widget, this, true, null);
        this.A = new f(0);
        this.B = new com.github.rubensousa.gravitysnaphelper.a(4);
    }

    private final void setCorners(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b rdpMastHeadModel) {
        CornerRadius cornerRadius = rdpMastHeadModel.s.f81633a;
        m mVar = new m();
        Float f2 = cornerRadius.f79599c;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        mVar.d(in.swiggy.android.menupage.fragment.g.H(f2 != null ? f2.floatValue() : 0.0f, getResources()));
        Float f3 = cornerRadius.f79600d;
        mVar.f(in.swiggy.android.menupage.fragment.g.H(f3 != null ? f3.floatValue() : 0.0f, getResources()));
        Float f4 = cornerRadius.f79598a;
        mVar.h(in.swiggy.android.menupage.fragment.g.H(f4 != null ? f4.floatValue() : 0.0f, getResources()));
        Float f5 = cornerRadius.b;
        if (f5 != null) {
            fFloatValue = f5.floatValue();
        }
        mVar.j(in.swiggy.android.menupage.fragment.g.H(fFloatValue, getResources()), 0);
        o oVarA = mVar.a();
        in.swiggy.android.mxn.databinding.g gVar = this.v;
        MaterialCardView materialCardView = gVar.F;
        MaterialCardView materialCardView2 = gVar.F;
        materialCardView.setShapeAppearanceModel(oVarA);
        String str = rdpMastHeadModel.s.b;
        Context context = getContext();
        context.getClass();
        int iL = in.swiggy.android.widget.instamart.grid.di.a.l(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
        try {
            iL = Color.parseColor(str);
        } catch (Exception unused) {
        }
        materialCardView2.setCardBackgroundColor(iL);
        materialCardView2.setOnClickListener(new a0(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCorners$lambda$0(View view) {
    }

    private final void setMastHeadCorners(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b rdpMastHeadModel) {
        CornerRadius cornerRadius = rdpMastHeadModel.t.f81633a;
        Float f2 = cornerRadius.f79599c;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fH = in.swiggy.android.menupage.fragment.g.H(f2 != null ? f2.floatValue() : 0.0f, getResources());
        Float f3 = cornerRadius.f79600d;
        float fH2 = in.swiggy.android.menupage.fragment.g.H(f3 != null ? f3.floatValue() : 0.0f, getResources());
        m mVar = new m();
        mVar.d(fH);
        mVar.f(fH2);
        Float f4 = cornerRadius.f79598a;
        mVar.h(in.swiggy.android.menupage.fragment.g.H(f4 != null ? f4.floatValue() : 0.0f, getResources()));
        Float f5 = cornerRadius.b;
        if (f5 != null) {
            fFloatValue = f5.floatValue();
        }
        mVar.j(in.swiggy.android.menupage.fragment.g.H(fFloatValue, getResources()), 0);
        setShapeAppearanceModel(mVar.a());
        setClipToOutline(true);
        setClipChildren(true);
        this.v.E.setClipToOutline(true);
    }

    /* JADX WARN: Code duplicated, block: B:306:0x047a  */
    /* JADX WARN: Code duplicated, block: B:444:0x0749  */
    private final void setModel(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        String string;
        Number numberValueOf;
        View view;
        int i2;
        DlsTextView dlsTextView;
        Integer numValueOf;
        Boolean bool;
        f2 f2Var;
        f2 f2Var2;
        f2 f2Var3;
        Guideline guideline;
        DlsTextView dlsTextView2;
        MaterialCardView materialCardView;
        int iD;
        float f2;
        DlsTextView dlsTextView3;
        DlsTextView dlsTextView4;
        boolean zEquals;
        AnimatorSet animatorSet;
        MaterialCardView materialCardView2;
        MaterialCardView materialCardView3;
        Guideline guideline2;
        DlsTextView dlsTextView5;
        MaterialCardView materialCardView4;
        int i3;
        ImageView imageView;
        String str;
        boolean z;
        AppCompatImageView appCompatImageView;
        ConstraintLayout constraintLayout;
        DlsTextView dlsTextView6;
        DlsTextView dlsTextView7;
        ImageView imageView2;
        DlsTextView dlsTextView8;
        LinearLayoutCompat linearLayoutCompat;
        DlsTextView dlsTextView9;
        RatingAssetBracket ratingAssetBracket;
        int i4;
        RestaurantRatingComponent restaurantRatingComponent;
        RestaurantRatingComponentV2 restaurantRatingComponentV2;
        ImageView imageView3;
        DlsTextView dlsTextView10;
        RestaurantRatingComponent restaurantRatingComponent2;
        int i5;
        int i6;
        RestaurantRatingComponentV2 restaurantRatingComponentV3;
        RestaurantRatingComponentV2 restaurantRatingComponentV4;
        LinearLayoutCompat linearLayoutCompat2;
        LinearLayoutCompat linearLayoutCompat3;
        ImageView imageView4;
        DlsTextView dlsTextView11;
        RestaurantRatingComponent restaurantRatingComponent3;
        RestaurantRatingComponentV2 restaurantRatingComponentV5;
        in.swiggy.android.dls.imageloading.e eVar;
        ImageView imageView5;
        ImageView imageView6;
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView7;
        DlsTextView dlsTextView12;
        RestaurantRatingComponentV2 restaurantRatingComponentV6;
        RestaurantRatingComponent restaurantRatingComponent4;
        this.model = bVar;
        if (bVar != null) {
            in.swiggy.android.mxn.databinding.g gVar = this.v;
            gVar.c0(bVar);
            CircleImageView circleImageView = gVar.A;
            AppCompatImageView appCompatImageView2 = gVar.z;
            View view2 = gVar.f10142e;
            RoundedHexagonFrameLayout roundedHexagonFrameLayout = gVar.x;
            MaterialCardView materialCardView5 = gVar.F;
            gVar.Z(this);
            if (f()) {
                setCardBackgroundColor(this.o);
            } else {
                Context context = getContext();
                context.getClass();
                setCardBackgroundColor(in.swiggy.android.widget.instamart.grid.di.a.l(context, in.swiggy.android.dls.f.canvasSecondary));
            }
            ConstraintLayout constraintLayout2 = gVar.E;
            if (f()) {
                Resources resources = getResources();
                int i7 = in.swiggy.dls.componentkit.l.dls_ck_edp_masthead_content_description;
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2 = this.model;
                string = resources.getString(i7, bVar2 != null ? bVar2.f81614c : null, bVar2 != null ? bVar2.f81617f : null);
            } else {
                Resources resources2 = getResources();
                int i8 = in.swiggy.dls.componentkit.l.dls_ck_rdp_masthead_content_description;
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar3 = this.model;
                string = resources2.getString(i8, bVar3 != null ? bVar3.f81614c : null, bVar3 != null ? bVar3.f81617f : null, bVar3 != null ? bVar3.f81616e : null, bVar3 != null ? bVar3.n : null, bVar3 != null ? bVar3.f81621j : null, bVar3 != null ? bVar3.f81622k : null);
            }
            constraintLayout2.setContentDescription(string);
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar4 = this.model;
            MastHeadEntityType mastHeadEntityType = bVar4 != null ? bVar4.v : null;
            if ((mastHeadEntityType == null ? -1 : e.f58514a[mastHeadEntityType.ordinal()]) == 1) {
                int i9 = k.events_masthead_root;
                int i10 = k.event_masthead_stub;
                if (materialCardView5.findViewById(i9) == null) {
                    ViewStub viewStub = (ViewStub) materialCardView5.findViewById(i10);
                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                    if (viewInflate != null) {
                        i iVar = (i) h.a(viewInflate);
                        this.y = iVar;
                        if (iVar != null) {
                            iVar.a0(bVar);
                        }
                        i iVar2 = this.y;
                        if (iVar2 != null) {
                            iVar2.Z(this);
                        }
                    }
                }
            } else if (this.x == null) {
                int i11 = k.events_masthead_root;
                int i12 = k.rdp_masthead_stub;
                if (materialCardView5.findViewById(i11) == null) {
                    ViewStub viewStub2 = (ViewStub) materialCardView5.findViewById(i12);
                    View viewInflate2 = viewStub2 != null ? viewStub2.inflate() : null;
                    if (viewInflate2 != null) {
                        f2 f2Var4 = (f2) h.a(viewInflate2);
                        this.x = f2Var4;
                        if (f2Var4 != null) {
                            f2Var4.a0(bVar);
                        }
                        f2 f2Var5 = this.x;
                        if (f2Var5 != null) {
                            f2Var5.Z(this);
                        }
                    }
                }
            }
            setCorners(bVar);
            Integer num = bVar.t.f81635d;
            int iIntValue = num != null ? num.intValue() : getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_280dp);
            if (f()) {
                numberValueOf = Float.valueOf(iIntValue * 0.27f);
            } else {
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar5 = this.model;
                numberValueOf = (bVar5 != null ? bVar5.v : null) == MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER ? 0 : Float.valueOf(iIntValue * 0.45f);
            }
            int i13 = view2.getResources().getDisplayMetrics().widthPixels;
            int iIntValue2 = numberValueOf.intValue();
            AutoScrollRecyclerView autoScrollRecyclerView = gVar.w;
            LinearLayout linearLayout = gVar.C;
            autoScrollRecyclerView.D0();
            List list = bVar.f81613a;
            if (list != null) {
                view = view2;
                autoScrollRecyclerView.setAdapter(new in.swiggy.dls.componentkit.rdpmasthead.ui.c(list, i13, iIntValue, iIntValue2, f(), bVar.I, new b(bVar, 1)));
                androidx.work.impl.utils.a.q(autoScrollRecyclerView, false);
                if (f()) {
                    linearLayout.setVisibility(8);
                }
                int size = list.size();
                autoScrollRecyclerView.setOnScrollListener(new in.swiggy.dls.componentkit.view.recycler.a(autoScrollRecyclerView, size, new in.swiggy.android.compose.mrocart.n(list, 4), new b0(this, size, 13)));
                gVar.B.setText(getResources().getString(in.swiggy.dls.componentkit.l.dls_ck_image_counter, "1", String.valueOf(list.size())));
                if (list.size() <= 1) {
                    linearLayout.setVisibility(8);
                }
                ObservableBoolean observableBoolean = bVar.E;
                if (observableBoolean != null) {
                    observableBoolean.z(new j(this, 4));
                }
                Context context2 = getContext();
                context2.getClass();
                if (!in.swiggy.android.foodcartcommons.services.c.H(context2)) {
                    setupAutoScroll(bVar);
                }
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar6 = this.model;
                com.github.rubensousa.gravitysnaphelper.a aVar = this.B;
                if (bVar6 == null || !bVar6.y) {
                    autoScrollRecyclerView.p0(aVar);
                } else {
                    autoScrollRecyclerView.p0(aVar);
                    autoScrollRecyclerView.l(aVar);
                }
            } else {
                view = view2;
            }
            f2 f2Var6 = this.x;
            if (f2Var6 == null || (restaurantRatingComponent4 = f2Var6.H) == null) {
                i2 = 8;
            } else {
                i2 = 8;
                restaurantRatingComponent4.setVisibility(8);
            }
            f2 f2Var7 = this.x;
            if (f2Var7 != null && (restaurantRatingComponentV6 = f2Var7.I) != null) {
                restaurantRatingComponentV6.setVisibility(i2);
            }
            f2 f2Var8 = this.x;
            if (f2Var8 != null && (dlsTextView12 = f2Var8.O) != null) {
                dlsTextView12.setVisibility(i2);
            }
            f2 f2Var9 = this.x;
            if (f2Var9 != null && (imageView7 = f2Var9.F) != null) {
                imageView7.setVisibility(i2);
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar7 = this.model;
            if (bVar7 != null && (eVar = bVar7.r) != null) {
                int dimensionPixelSize = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_34dp);
                int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                f2 f2Var10 = this.x;
                if (f2Var10 != null && (imageView6 = f2Var10.F) != null && (layoutParams = imageView6.getLayoutParams()) != null) {
                    layoutParams.height = dimensionPixelSize2;
                }
                String strB = eVar.b.b(dimensionPixelSize2, dimensionPixelSize, eVar.f45173a);
                f2 f2Var11 = this.x;
                if (f2Var11 != null && (imageView5 = f2Var11.F) != null) {
                    eVar.f45174c.a(strB, imageView5, this.A);
                }
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar8 = this.model;
            String str2 = bVar8 != null ? bVar8.p : null;
            if (bVar8 != null && (ratingAssetBracket = bVar8.q) != null) {
                in.swiggy.dls.componentkit.rating.b bVar9 = new in.swiggy.dls.componentkit.rating.b(ratingAssetBracket, ratingAssetBracket, ConfigurableRatingType.FILLED_MATCH_PARENT, bVar8.n, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp, bVar8.o, bVar8.r);
                boolean zE = Intrinsics.e(str2, "RATING_STYLE_V2");
                f2 f2Var12 = this.x;
                if (zE) {
                    if (f2Var12 != null && (restaurantRatingComponentV5 = f2Var12.I) != null) {
                        restaurantRatingComponentV5.setVisibility(0);
                    }
                    f2 f2Var13 = this.x;
                    if (f2Var13 == null || (restaurantRatingComponent3 = f2Var13.H) == null) {
                        i5 = 8;
                    } else {
                        i5 = 8;
                        restaurantRatingComponent3.setVisibility(8);
                    }
                    f2 f2Var14 = this.x;
                    if (f2Var14 != null && (dlsTextView11 = f2Var14.O) != null) {
                        dlsTextView11.setVisibility(i5);
                    }
                    f2 f2Var15 = this.x;
                    if (f2Var15 != null && (imageView4 = f2Var15.F) != null) {
                        imageView4.setVisibility(i5);
                    }
                    f2 f2Var16 = this.x;
                    ViewGroup.LayoutParams layoutParams2 = (f2Var16 == null || (linearLayoutCompat3 = f2Var16.J) == null) ? null : linearLayoutCompat3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(16.0f, getContext()));
                    }
                    f2 f2Var17 = this.x;
                    if (f2Var17 != null && (linearLayoutCompat2 = f2Var17.J) != null) {
                        linearLayoutCompat2.setLayoutParams(marginLayoutParams);
                    }
                    f2 f2Var18 = this.x;
                    if (f2Var18 != null && (restaurantRatingComponentV4 = f2Var18.I) != null) {
                        restaurantRatingComponentV4.setDataModel(bVar9);
                    }
                    switch (e.b[ratingAssetBracket.ordinal()]) {
                        case 1:
                            i6 = in.swiggy.android.dls.f.ratingNone;
                            break;
                        case 2:
                            i6 = in.swiggy.android.dls.f.ratingLow;
                            break;
                        case 3:
                            i6 = in.swiggy.android.dls.f.ratingMedium;
                            break;
                        case 4:
                        case 5:
                        case 6:
                            i6 = in.swiggy.android.dls.f.ratingVeryGood;
                            break;
                        default:
                            p.j();
                            return;
                    }
                    f2 f2Var19 = this.x;
                    if (f2Var19 != null && (restaurantRatingComponentV3 = f2Var19.I) != null) {
                        Context context3 = getContext();
                        context3.getClass();
                        int iL = in.swiggy.android.widget.instamart.grid.di.a.l(context3, i6);
                        TextColor textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                        textColor.getClass();
                        restaurantRatingComponentV3.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80463i.setBackgroundTintList(ColorStateList.valueOf(iL));
                        restaurantRatingComponentV3.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80463i.setTextColor(textColor);
                    }
                } else {
                    if (f2Var12 == null || (restaurantRatingComponent2 = f2Var12.H) == null) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        restaurantRatingComponent2.setVisibility(0);
                    }
                    f2 f2Var20 = this.x;
                    if (f2Var20 != null && (dlsTextView10 = f2Var20.O) != null) {
                        dlsTextView10.setVisibility(i4);
                    }
                    f2 f2Var21 = this.x;
                    if (f2Var21 != null && (imageView3 = f2Var21.F) != null) {
                        imageView3.setVisibility(i4);
                    }
                    f2 f2Var22 = this.x;
                    if (f2Var22 != null && (restaurantRatingComponentV2 = f2Var22.I) != null) {
                        restaurantRatingComponentV2.setVisibility(8);
                    }
                    f2 f2Var23 = this.x;
                    if (f2Var23 != null && (restaurantRatingComponent = f2Var23.H) != null) {
                        restaurantRatingComponent.setDataModel(bVar9);
                    }
                }
            }
            setCorners(bVar);
            setMastHeadCorners(bVar);
            boolean zF = f();
            f2 f2Var24 = this.x;
            int i14 = 3;
            int i15 = 2;
            if (zF) {
                if (f2Var24 != null && (dlsTextView9 = f2Var24.G) != null) {
                    dlsTextView9.setText(bVar.f81617f);
                }
                f2 f2Var25 = this.x;
                if (f2Var25 == null || (linearLayoutCompat = f2Var25.J) == null) {
                    i3 = 8;
                } else {
                    i3 = 8;
                    linearLayoutCompat.setVisibility(8);
                }
                f2 f2Var26 = this.x;
                if (f2Var26 != null && (dlsTextView8 = f2Var26.M) != null) {
                    dlsTextView8.setVisibility(i3);
                }
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar = bVar.F;
                in.swiggy.android.dls.imageloading.e eVar2 = dVar.f81631c;
                i iVar3 = this.y;
                if (eVar2 != null) {
                    g(eVar2, iVar3 != null ? iVar3.D : null);
                    i iVar4 = this.y;
                    if (iVar4 != null && (imageView2 = iVar4.D) != null) {
                        imageView2.setVisibility(0);
                    }
                } else if (iVar3 != null && (imageView = iVar3.D) != null) {
                    imageView.setVisibility(8);
                }
                in.swiggy.android.dls.imageloading.e eVar3 = bVar.G.f81631c;
                if (eVar3 != null) {
                    i iVar5 = this.y;
                    g(eVar3, iVar5 != null ? iVar5.y : null);
                }
                i iVar6 = this.y;
                if (iVar6 != null && (dlsTextView7 = iVar6.x) != null) {
                    dlsTextView7.setOnClickListener(new c(bVar, i15));
                }
                i iVar7 = this.y;
                if (iVar7 != null && (dlsTextView6 = iVar7.C) != null) {
                    dlsTextView6.setOnClickListener(new c(bVar, i14));
                }
                String str3 = dVar.f81630a.f79601a;
                if ((str3 == null || str3.length() == 0) && ((str = dVar.b.f79601a) == null || str.length() == 0)) {
                    CtaBlock ctaBlock = dVar.f81632d.f81588g;
                    String str4 = ctaBlock != null ? ctaBlock.f81597a : null;
                    if (str4 == null || str4.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                i iVar8 = this.y;
                if (iVar8 != null && (constraintLayout = iVar8.E) != null) {
                    constraintLayout.setVisibility(z ? 0 : 8);
                }
                i iVar9 = this.y;
                if (iVar9 != null && (appCompatImageView = iVar9.B) != null) {
                    appCompatImageView.setVisibility(com.google.android.play.core.appupdate.b.v0(bVar.f81618g) ? 0 : 8);
                }
            } else if (f2Var24 != null && (dlsTextView = f2Var24.G) != null) {
                String strM = bVar.f81621j;
                String str5 = bVar.f81622k;
                if (strM != null && !StringsKt.T(strM) && str5 != null && !StringsKt.T(str5)) {
                    strM = w.m(strM, " | ", str5);
                } else if (strM == null || StringsKt.T(strM)) {
                    strM = (str5 == null || StringsKt.T(str5)) ? "" : str5;
                }
                dlsTextView.setText(strM);
            }
            gVar.M.setOnClickListener(new a(bVar.B, 1));
            gVar.L.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(14, (Object) this, (Object) bVar.C));
            Function0 function0 = this.videoFullScreenClickListener;
            if (function0 != null) {
                gVar.K.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(10, function0));
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.a aVar2 = bVar.N;
            String str6 = aVar2.b;
            in.swiggy.android.dls.imageloading.e eVar4 = aVar2.f81609e;
            in.swiggy.dls.common_component_kit.model.p pVar = aVar2.f81608d;
            Boolean bool2 = bVar.O;
            String str7 = pVar.b;
            if (str7 != null) {
                Context context4 = getContext();
                context4.getClass();
                int iL2 = in.swiggy.android.widget.instamart.grid.di.a.l(context4, in.swiggy.android.dls.f.colorBackgroundPrimary);
                try {
                    iL2 = Color.parseColor(str7);
                } catch (Exception unused) {
                }
                numValueOf = Integer.valueOf(iL2);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                roundedHexagonFrameLayout.setBackgroundColor(numValueOf.intValue());
            }
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.e(bool2, bool3)) {
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar10 = this.model;
                if ((bVar10 != null ? bVar10.v : null) == MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER) {
                    materialCardView5 = materialCardView5;
                    bool = bool3;
                    roundedHexagonFrameLayout.setVisibility(8);
                    appCompatImageView2.setVisibility(8);
                    f2Var = this.x;
                    if (f2Var != null) {
                        materialCardView.setVisibility(8);
                    }
                    f2Var2 = this.x;
                    if (f2Var2 != null) {
                        dlsTextView2.setVisibility(8);
                    }
                    f2Var3 = this.x;
                    if (f2Var3 != null) {
                        guideline.setGuidelineBegin(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
                    }
                } else {
                    if (eVar4 != null) {
                        g(eVar4, appCompatImageView2);
                    }
                    roundedHexagonFrameLayout.setDataModel(pVar);
                    roundedHexagonFrameLayout.setVisibility(0);
                    appCompatImageView2.setVisibility(0);
                    f2 f2Var27 = this.x;
                    if (f2Var27 != null && (materialCardView4 = f2Var27.y) != null) {
                        materialCardView4.setVisibility(0);
                    }
                    f2 f2Var28 = this.x;
                    if (f2Var28 != null && (dlsTextView5 = f2Var28.z) != null) {
                        dlsTextView5.setVisibility(0);
                    }
                    f2 f2Var29 = this.x;
                    if (f2Var29 != null && (guideline2 = f2Var29.A) != null) {
                        guideline2.setGuidelineBegin(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp));
                    }
                    Context context5 = getContext();
                    context5.getClass();
                    int iL3 = in.swiggy.android.widget.instamart.grid.di.a.l(context5, in.swiggy.android.dls.f.colorBackgroundPrimary);
                    in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar11 = this.model;
                    if (bVar11 == null || !bVar11.x) {
                        Context context6 = getContext();
                        context6.getClass();
                        iD = in.swiggy.android.dlsutils.a.d(context6, str6, iL3, null);
                    } else {
                        iD = com.facebook.appevents.internal.e.Q(str6, iL3);
                    }
                    f2 f2Var30 = this.x;
                    if (f2Var30 != null && (materialCardView3 = f2Var30.y) != null) {
                        materialCardView3.setBackgroundColor(iD);
                    }
                    f2 f2Var31 = this.x;
                    if (f2Var31 != null && (materialCardView2 = f2Var31.y) != null) {
                        float fH = in.swiggy.android.menupage.fragment.g.H(16.0f, getResources());
                        m mVar = new m();
                        mVar.j(fH, 0);
                        mVar.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        mVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        mVar.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        materialCardView2.setShapeAppearanceModel(mVar.a());
                        materialCardView2.setClipToOutline(true);
                    }
                    if (aVar2.f81612h.equals(Boolean.FALSE)) {
                        ArrayList arrayList = new ArrayList();
                        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar12 = this.model;
                        Property property = View.ALPHA;
                        if (bVar12 == null || !bVar12.N.f81607c) {
                            materialCardView5 = materialCardView5;
                            f2 f2Var32 = this.x;
                            if (f2Var32 != null && (dlsTextView4 = f2Var32.z) != null) {
                                dlsTextView4.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                dlsTextView4.setAlpha(1.0f);
                            }
                        } else {
                            f2 f2Var33 = this.x;
                            DlsTextView dlsTextView13 = f2Var33 != null ? f2Var33.z : null;
                            if (dlsTextView13 == null) {
                                animatorSet = new AnimatorSet();
                            } else {
                                PathInterpolator pathInterpolator = new PathInterpolator(0.47f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.23f, 1.38f);
                                dlsTextView13.setTranslationX(-400.0f);
                                dlsTextView13.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView13, (Property<DlsTextView, Float>) View.TRANSLATION_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                objectAnimatorOfFloat.setDuration(800L);
                                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView13, (Property<DlsTextView, Float>) property, 1.0f);
                                objectAnimatorOfFloat2.setDuration(800L);
                                objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                                animatorSet = new AnimatorSet();
                                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            }
                            animatorSet.setStartDelay(400L);
                            arrayList.add(animatorSet);
                        }
                        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar13 = this.model;
                        if (bVar13 != null) {
                            bool = bool3;
                            zEquals = bVar13.N.f81611g.equals(bool);
                        } else {
                            bool = bool3;
                            zEquals = false;
                        }
                        if (zEquals) {
                            PathInterpolator pathInterpolator2 = new PathInterpolator(0.47f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.23f, 1.38f);
                            appCompatImageView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            appCompatImageView2.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            appCompatImageView2.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property, 1.0f);
                            objectAnimatorOfFloat3.setDuration(800L);
                            objectAnimatorOfFloat3.setInterpolator(pathInterpolator2);
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) View.SCALE_X, 1.0f);
                            objectAnimatorOfFloat4.setDuration(800L);
                            objectAnimatorOfFloat4.setInterpolator(pathInterpolator2);
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) View.SCALE_Y, 1.0f);
                            objectAnimatorOfFloat5.setDuration(800L);
                            objectAnimatorOfFloat5.setInterpolator(pathInterpolator2);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                            animatorSet2.setStartDelay(300L);
                            arrayList.add(animatorSet2);
                        } else {
                            appCompatImageView2.setAlpha(1.0f);
                            appCompatImageView2.setScaleX(1.0f);
                            appCompatImageView2.setScaleY(1.0f);
                        }
                        if (!arrayList.isEmpty()) {
                            AnimatorSet animatorSet3 = this.z;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                            }
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            animatorSet4.playTogether(arrayList);
                            animatorSet4.start();
                            this.z = animatorSet4;
                            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar14 = this.model;
                            if (bVar14 != null) {
                                bVar14.P.invoke();
                            }
                        }
                    } else {
                        materialCardView5 = materialCardView5;
                        bool = bool3;
                        f2 f2Var34 = this.x;
                        if (f2Var34 == null || (dlsTextView3 = f2Var34.z) == null) {
                            f2 = 1.0f;
                        } else {
                            dlsTextView3.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            f2 = 1.0f;
                            dlsTextView3.setAlpha(1.0f);
                        }
                        appCompatImageView2.setAlpha(f2);
                        appCompatImageView2.setScaleX(f2);
                        appCompatImageView2.setScaleY(f2);
                    }
                }
            } else {
                materialCardView5 = materialCardView5;
                bool = bool3;
                roundedHexagonFrameLayout.setVisibility(8);
                appCompatImageView2.setVisibility(8);
                f2Var = this.x;
                if (f2Var != null && (materialCardView = f2Var.y) != null) {
                    materialCardView.setVisibility(8);
                }
                f2Var2 = this.x;
                if (f2Var2 != null && (dlsTextView2 = f2Var2.z) != null) {
                    dlsTextView2.setVisibility(8);
                }
                f2Var3 = this.x;
                if (f2Var3 != null && (guideline = f2Var3.A) != null) {
                    guideline.setGuidelineBegin(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
                }
            }
            if (Intrinsics.e(bool2, bool)) {
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar15 = this.model;
                if ((bVar15 != null ? bVar15.v : null) == MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER) {
                    if (eVar4 != null) {
                        g(eVar4, circleImageView);
                    }
                    circleImageView.getClass();
                    androidx.work.impl.utils.a.q(circleImageView, false);
                    View viewFindViewById = materialCardView5.findViewById(k.text_content_container);
                    LinearLayoutCompat linearLayoutCompat4 = viewFindViewById instanceof LinearLayoutCompat ? (LinearLayoutCompat) viewFindViewById : null;
                    if (linearLayoutCompat4 != null) {
                        ViewGroup.LayoutParams layoutParams3 = linearLayoutCompat4.getLayoutParams();
                        if (layoutParams3 == null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams2.topMargin = (int) in.swiggy.android.menupage.fragment.g.j(30.0f, getContext());
                        linearLayoutCompat4.setLayoutParams(marginLayoutParams2);
                        return;
                    }
                    return;
                }
            }
            circleImageView.getClass();
            androidx.work.impl.utils.a.f(circleImageView, false);
            View viewFindViewById2 = materialCardView5.findViewById(k.text_content_container);
            LinearLayoutCompat linearLayoutCompat5 = viewFindViewById2 instanceof LinearLayoutCompat ? (LinearLayoutCompat) viewFindViewById2 : null;
            if (linearLayoutCompat5 != null) {
                ViewGroup.LayoutParams layoutParams4 = linearLayoutCompat5.getLayoutParams();
                if (layoutParams4 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams3.topMargin = (int) in.swiggy.android.menupage.fragment.g.j(16.0f, getContext());
                linearLayoutCompat5.setLayoutParams(marginLayoutParams3);
            }
        }
    }

    private final void setupAutoScroll(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b rdpMastHeadModel) {
        int i2;
        List list = rdpMastHeadModel.f81613a;
        int size = list != null ? list.size() : 0;
        in.swiggy.android.mxn.databinding.g gVar = this.v;
        if (size <= 1 || !this.p || (i2 = rdpMastHeadModel.b) <= 0) {
            gVar.w.E0();
            return;
        }
        AutoScrollRecyclerView autoScrollRecyclerView = gVar.w;
        autoScrollRecyclerView.s2 = ((long) i2) * 1000;
        autoScrollRecyclerView.t2 = true;
        autoScrollRecyclerView.F0();
    }

    public final boolean f() {
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.model;
        if ((bVar != null ? bVar.v : null) != MastHeadEntityType.ENTITY_TYPE_EVENT) {
            return (bVar != null ? bVar.v : null) == MastHeadEntityType.ENTITY_TYPE_EVENT_V2;
        }
        return true;
    }

    public final void g(in.swiggy.android.dls.imageloading.e eVar, ImageView imageView) {
        if (imageView != null) {
            eVar.f45174c.a(eVar.b.b(-1, -1, eVar.f45173a), imageView, this.A);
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
        return this.B;
    }

    public final Function0<Unit> getVideoFullScreenClickListener() {
        return this.videoFullScreenClickListener;
    }

    public final in.swiggy.android.mxn.feature.home.video.f getVideoViewModel() {
        return this.videoViewModel;
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.q.isCancelled()) {
            this.q = n.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q.e(null);
        AnimatorSet animatorSet = this.z;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.z = null;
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
        VideoCard videoCard;
        in.swiggy.android.mxn.feature.home.video.f fVar2;
        Integer num;
        this.videoViewModel = fVar;
        if (fVar != null) {
            in.swiggy.android.mxn.databinding.g gVar = this.v;
            gVar.a0(fVar);
            View view = gVar.H;
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.model;
            float fIntValue = (bVar == null || (num = bVar.t.f81635d) == null) ? 0 : num.intValue();
            View view2 = gVar.G;
            view.getLayoutParams().height = (int) (0.256f * fIntValue);
            view2.getLayoutParams().height = (int) (fIntValue * 0.1f);
            gVar.w.setVisibility(8);
            gVar.C.setVisibility(8);
            gVar.M.setVisibility(0);
            gVar.J.setVisibility(0);
            view2.setVisibility(0);
            view.setVisibility(0);
            boolean z = this.p;
            in.swiggy.android.mxn.feature.home.video.f fVar3 = this.videoViewModel;
            if (!z) {
                if (fVar3 != null) {
                    fVar3.h();
                    return;
                }
                return;
            }
            if (fVar3 != null) {
                fVar3.i();
            }
            in.swiggy.android.mxn.feature.home.video.f fVar4 = this.videoViewModel;
            if (fVar4 == null || (videoCard = fVar4.f59074a) == null || videoCard.getMute() || (fVar2 = this.videoViewModel) == null) {
                return;
            }
            fVar2.e();
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b m307getDataModel() {
        return this.model;
    }
}

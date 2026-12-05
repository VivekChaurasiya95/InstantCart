package in.swiggy.dls.giftstore_component_kit.product_item.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart.databinding.c;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import in.swiggy.dls.giftstore_component_kit.product_item.model.SpacingElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.d;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.j1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ProductCardView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f83404a;
    public final CardContainer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f83405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f83406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewStub f83407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PlayerView f83408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j1 f83409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e0 f83410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageCard f83411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f83412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MenuItemRating f83413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f83414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f83415m;
    public final DlsTextView n;
    public final DlsCkDashedLineView o;
    public final DlsStrikethroughTextView p;
    public final DlsTextView q;
    public final AddItemButtonV2 r;
    public final ConstraintLayout s;
    public LifecycleOwner t;
    public boolean u;
    public final a v;
    public in.swiggy.android.track.views.c w;
    public d x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.giftstore_component_kit.d.layout_product_item_card, this);
        int i2 = in.swiggy.dls.giftstore_component_kit.c.add_button;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            i2 = in.swiggy.dls.giftstore_component_kit.c.brand_name_textview;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.dls.giftstore_component_kit.c.brand_rating_container;
                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                if (linearLayout != null) {
                    i2 = in.swiggy.dls.giftstore_component_kit.c.brand_rating_text;
                    MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(this, i2);
                    if (materialTextView != null) {
                        i2 = in.swiggy.dls.giftstore_component_kit.c.dash_line_view;
                        DlsCkDashedLineView dlsCkDashedLineView = (DlsCkDashedLineView) com.facebook.appevents.c.u(this, i2);
                        if (dlsCkDashedLineView != null) {
                            i2 = in.swiggy.dls.giftstore_component_kit.c.express_delivery_icon_imageview;
                            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i2);
                            if (imageCard != null) {
                                i2 = in.swiggy.dls.giftstore_component_kit.c.final_price_textview;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.dls.giftstore_component_kit.c.image_container;
                                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                    if (cardContainer != null) {
                                        i2 = in.swiggy.dls.giftstore_component_kit.c.initial_price_textview;
                                        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                                        if (dlsStrikethroughTextView != null) {
                                            i2 = in.swiggy.dls.giftstore_component_kit.c.item_tag_image;
                                            ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i2);
                                            if (imageView != null) {
                                                i2 = in.swiggy.dls.giftstore_component_kit.c.media_container;
                                                if (((FrameLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                                    i2 = in.swiggy.dls.giftstore_component_kit.c.offer_textview;
                                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                    if (dlsTextView3 != null) {
                                                        i2 = in.swiggy.dls.giftstore_component_kit.c.overlayText;
                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                        if (dlsTextView4 != null) {
                                                            i2 = in.swiggy.dls.giftstore_component_kit.c.player_view_stub;
                                                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                            if (viewStub != null) {
                                                                i2 = in.swiggy.dls.giftstore_component_kit.c.product_imageview;
                                                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                                if (appCompatImageView != null) {
                                                                    i2 = in.swiggy.dls.giftstore_component_kit.c.product_info_container;
                                                                    if (((LinearLayoutCompat) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                        i2 = in.swiggy.dls.giftstore_component_kit.c.product_name_textview;
                                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                        if (dlsTextView5 != null) {
                                                                            i2 = in.swiggy.dls.giftstore_component_kit.c.rating;
                                                                            MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(this, i2);
                                                                            if (menuItemRating != null) {
                                                                                i2 = in.swiggy.dls.giftstore_component_kit.c.rating_container;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                                if (constraintLayout != null) {
                                                                                    i2 = in.swiggy.dls.giftstore_component_kit.c.root_card_container;
                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                                    if (constraintLayout2 != null) {
                                                                                        i2 = in.swiggy.dls.giftstore_component_kit.c.slaContainer;
                                                                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) com.facebook.appevents.c.u(this, i2);
                                                                                        if (linearLayoutCompat != null) {
                                                                                            i2 = in.swiggy.dls.giftstore_component_kit.c.sla_textview;
                                                                                            DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                            if (dlsTextView6 != null) {
                                                                                                this.f83404a = new c(this, addItemButtonV2, dlsTextView, linearLayout, materialTextView, dlsCkDashedLineView, imageCard, dlsTextView2, cardContainer, dlsStrikethroughTextView, imageView, dlsTextView3, dlsTextView4, viewStub, appCompatImageView, dlsTextView5, menuItemRating, constraintLayout, constraintLayout2, linearLayoutCompat, dlsTextView6);
                                                                                                this.b = cardContainer;
                                                                                                this.f83405c = imageView;
                                                                                                this.f83406d = appCompatImageView;
                                                                                                this.f83407e = viewStub;
                                                                                                this.f83411i = imageCard;
                                                                                                this.f83412j = dlsTextView6;
                                                                                                this.f83413k = menuItemRating;
                                                                                                this.f83414l = dlsTextView5;
                                                                                                this.f83415m = dlsTextView;
                                                                                                this.n = dlsTextView3;
                                                                                                this.o = dlsCkDashedLineView;
                                                                                                this.p = dlsStrikethroughTextView;
                                                                                                this.q = dlsTextView2;
                                                                                                this.r = addItemButtonV2;
                                                                                                this.s = constraintLayout2;
                                                                                                this.v = new a(this);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final void setupVideo(e0 e0Var) {
        if (this.f83408f == null) {
            View viewInflate = this.f83407e.inflate();
            viewInflate.getClass();
            this.f83408f = (PlayerView) viewInflate;
        }
        PlayerView playerView = this.f83408f;
        if (playerView == null) {
            return;
        }
        playerView.setVisibility(0);
        j1 j1Var = new j1(playerView, this.f83406d, e0Var);
        this.f83409g = j1Var;
        this.f83410h = e0Var;
        d dVar = this.x;
        if (dVar == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        Function1 function1 = dVar.r;
        if (function1 != null) {
            function1.invoke(j1Var);
        }
    }

    @NotNull
    public final View getEntryView() {
        return (ProductCardView) this.f83404a.f53524c;
    }

    public final void l(q qVar, SpacingElement spacingElement, Integer[] numArr) {
        in.swiggy.android.track.views.c cVar = this.w;
        if (cVar == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        int iC = cVar.c(spacingElement);
        for (Integer num : numArr) {
            qVar.w(num.intValue(), 3, iC);
        }
    }

    public final void m(boolean z) {
        j1 j1Var = this.f83409g;
        if (j1Var != null) {
            j1Var.f();
        }
        if (this.f83409g != null) {
            d dVar = this.x;
            if (dVar == null) {
                Intrinsics.l("productDataModel");
                throw null;
            }
            Function1 function1 = dVar.r;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        this.f83409g = null;
        if (z) {
            this.f83410h = null;
        }
        PlayerView playerView = this.f83408f;
        if (playerView != null) {
            playerView.setVisibility(8);
        }
        this.f83406d.setVisibility(0);
        this.u = false;
    }

    public final void n(int i2, int i3, Integer num, String str) {
        boolean zT = StringsKt.T(str);
        AppCompatImageView appCompatImageView = this.f83406d;
        if (zT) {
            appCompatImageView.setImageDrawable(null);
            appCompatImageView.setBackground(null);
            return;
        }
        d dVar = this.x;
        if (dVar == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        String strB = dVar.f83371g.b.b(i3, i2, str);
        appCompatImageView.setVisibility(0);
        if (num != null) {
            appCompatImageView.setBackgroundResource(num.intValue());
        } else {
            appCompatImageView.setBackground(null);
        }
        d dVar2 = this.x;
        if (dVar2 != null) {
            dVar2.f83371g.f45174c.a(strB, appCompatImageView, new in.swiggy.dls.componentkit.snackbar.helpers.c(6));
        } else {
            Intrinsics.l("productDataModel");
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null && !lifecycleOwner.equals(this.t)) {
            LifecycleOwner lifecycleOwner2 = this.t;
            a aVar = this.v;
            if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle.removeObserver(aVar);
            }
            this.t = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(aVar);
        }
        e0 e0Var = this.f83410h;
        if (e0Var != null) {
            setupVideo(e0Var);
        }
        d dVar = this.x;
        if (dVar == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        Function0 function0 = dVar.s;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        m(false);
        LifecycleOwner lifecycleOwner = this.t;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.v);
        }
        this.t = null;
    }

    /* JADX WARN: Failed to calculate best type for var: r13v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v25 ??, new type: android.content.Context
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v27 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v28 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v35 ??, new type: in.swiggy.dls.componentkit.menuitem.rating.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v36 ??, new type: in.swiggy.dls.componentkit.menuitem.rating.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v46 ??, new type: in.swiggy.dls.componentkit.menuitem.rating.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v50 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v50 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v17 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v2 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v3 ??, new type: java.lang.CharSequence
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r31v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r31v0 'this'  ??, new type: in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v28 ??, new type: com.google.android.material.textview.MaterialTextView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v69 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v69 ??, new type: android.graphics.drawable.Drawable
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v70 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v70 ??, new type: android.graphics.drawable.Drawable
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v71 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v71 ??, new type: android.graphics.drawable.Drawable
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r31v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r31v0 'this'  ??, new type: in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v25 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void setDataModel(@org.jetbrains.annotations.NotNull in.swiggy.dls.giftstore_component_kit.product_item.model.d r32) {
        /*
            Method dump skipped, instruction units count: 1803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView.setDataModel(in.swiggy.dls.giftstore_component_kit.product_item.model.d):void");
    }

    public final void setQuantity(int i2) {
        AddItemButtonV2 addItemButtonV2 = this.r;
        addItemButtonV2.B(0);
        addItemButtonV2.B(i2);
    }
}

package in.swiggy.dls.componentkit.srp;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.m0;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.databinding.j;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.menuitem.z;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\f2\u0016\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Lin/swiggy/dls/componentkit/srp/CompactMenuItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/srp/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/text/Spanned;", "price", "", "setPrice", "(Landroid/text/Spanned;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/srp/b;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/srp/b;)V", "Lkotlin/Pair;", "", "details", "setUpdatePricing", "(Lkotlin/Pair;)V", "", "quantity", "setQuantity", "(I)V", "b", "Lin/swiggy/dls/componentkit/srp/b;", "getModel", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompactMenuItem extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f82074f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.databinding.e f82075a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Haptic f82077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f82078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompactMenuItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, CompactMenuItem$binding$1.b);
        aVarO.getClass();
        in.swiggy.dls.componentkit.databinding.e eVar = (in.swiggy.dls.componentkit.databinding.e) aVarO;
        this.f82075a = eVar;
        Haptic haptic = Haptic.Weak;
        this.f82077d = haptic;
        this.f82077d = m.v(context, attributeSet, haptic);
        eVar.f80432a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        n();
    }

    private final void setPrice(Spanned price) {
        in.swiggy.dls.componentkit.databinding.e eVar = this.f82075a;
        eVar.f80441k.setText(price);
        eVar.f80441k.setVisibility(0);
    }

    public final b getModel() {
        return this.model;
    }

    public final void l(b bVar) {
        z zVar = bVar.f82090f;
        in.swiggy.dls.componentkit.databinding.e eVar = this.f82075a;
        if (zVar != null) {
            eVar.p.setDataModel(zVar);
        }
        eVar.p.setVisibility(bVar.f82090f != null && bVar.f82091g == null ? 0 : 8);
        eVar.q.setVisibility(8);
        eVar.r.setVisibility(8);
    }

    public final void m(Spanned spanned, String str) {
        View view;
        View view2;
        String string;
        e eVar;
        setPrice(spanned);
        boolean z = str == null || StringsKt.T(str);
        in.swiggy.dls.componentkit.databinding.e eVar2 = this.f82075a;
        DlsStrikethroughTextView dlsStrikethroughTextView = eVar2.f80442l;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = eVar2.f80437g;
        DlsTextView dlsTextView = eVar2.b;
        ViewStub viewStub = eVar2.f80435e;
        dlsStrikethroughTextView.setVisibility(!z ? 0 : 8);
        if (z) {
            dlsStrikethroughTextView2.setVisibility(8);
            dlsTextView.setVisibility(8);
            j jVar = this.f82078e;
            if (jVar != null) {
                jVar.Z(null);
            }
            j jVar2 = this.f82078e;
            if (jVar2 != null && (view = jVar2.f10142e) != null) {
                androidx.work.impl.utils.a.f(view, false);
            }
            androidx.work.impl.utils.a.f(viewStub, false);
            return;
        }
        dlsStrikethroughTextView.setText(str);
        eVar2.f80441k.setVisibility(4);
        dlsStrikethroughTextView.setVisibility(4);
        dlsTextView.setVisibility(0);
        dlsStrikethroughTextView2.setVisibility(0);
        dlsStrikethroughTextView2.setText(str);
        b bVar = this.model;
        if (((bVar == null || (eVar = bVar.w) == null) ? null : eVar.f82106a) == MenuItemOfferCategory.DEALRUSH) {
            androidx.work.impl.utils.a.f(dlsTextView, false);
            if (spanned == null || (string = spanned.toString()) == null) {
                string = "";
            }
            DealRushOfferDataModel dealRushOfferDataModel = new DealRushOfferDataModel("", string, "", false, "");
            j jVar3 = this.f82078e;
            if (jVar3 == null) {
                viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(19, this, dealRushOfferDataModel));
            } else {
                jVar3.Z(dealRushOfferDataModel);
            }
            androidx.work.impl.utils.a.q(viewStub, false);
        } else {
            j jVar4 = this.f82078e;
            if (jVar4 != null) {
                jVar4.Z(null);
            }
            j jVar5 = this.f82078e;
            if (jVar5 != null && (view2 = jVar5.f10142e) != null) {
                androidx.work.impl.utils.a.f(view2, false);
            }
            androidx.work.impl.utils.a.f(viewStub, false);
            b0.r(dlsTextView, spanned);
        }
        ViewGroup.LayoutParams layoutParams = eVar2.r.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n() {
        int iIntValue;
        Integer numValueOf;
        int iIntValue2;
        String str;
        String str2;
        MenuItemRating menuItemRating;
        b bVar = this.model;
        if (bVar == null) {
            return;
        }
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = bVar.f82091g;
        int i2 = bVar.b;
        String str3 = bVar.f82097m;
        String str4 = bVar.p;
        String str5 = bVar.f82096l;
        String strM = bVar.f82086a;
        in.swiggy.dls.componentkit.databinding.e eVar2 = this.f82075a;
        View view = eVar2.f80432a;
        View view2 = eVar2.f80434d;
        AddItemButtonV2 addItemButtonV2 = eVar2.f80433c;
        MenuItemRating menuItemRating2 = eVar2.q;
        MenuItemRating menuItemRating3 = eVar2.r;
        DlsTextView dlsTextView = eVar2.n;
        DlsTextView dlsTextView2 = eVar2.u;
        ImageCard imageCard = eVar2.f80438h;
        if (!Intrinsics.e(str3, view.getTag())) {
            this.f82076c = 0;
            eVar2.f80432a.setTag(str3);
        }
        b bVar2 = this.model;
        if (bVar2 == null || !bVar2.t) {
            iIntValue = in.swiggy.dls.componentkit.e.dls_ck_dimen_94dp;
        } else {
            Integer num = bVar2.u;
            iIntValue = num != null ? num.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_120dp;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(iIntValue);
        View view3 = eVar2.f80439i;
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar3).width = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) eVar3).height = dimensionPixelSize;
        view3.setLayoutParams(eVar3);
        ViewGroup.LayoutParams layoutParams2 = imageCard.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar4 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar4).width = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) eVar4).height = dimensionPixelSize;
        imageCard.setLayoutParams(eVar4);
        imageCard.setContentDescription(strM);
        in.swiggy.android.dls.imageloading.e eVar5 = bVar.f82089e;
        String str6 = eVar5.f45173a;
        h hVar = eVar5.b;
        g gVar = eVar5.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str6).height, imageCard.getLayoutParams().width, str6), imageCard.getImageView$lib_release());
        imageCard.setShouldGrayscale(Intrinsics.e(bVar.f82095k, Boolean.TRUE));
        Function0 function0 = bVar.f82094j;
        int i3 = 8;
        if (function0 != null) {
            imageCard.setOnClickListener(new m0(i3, imageCard, this, function0));
            imageCard.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 13));
        } else {
            androidx.work.impl.utils.a.i(imageCard);
            imageCard.setOnTouchListener(null);
        }
        eVar2.t.setVisibility(bVar.n ? 0 : 8);
        eVar2.f80436f.setVisibility(str4.length() > 0 ? 0 : 8);
        DlsTextView dlsTextView3 = eVar2.s;
        dlsTextView3.setText(str4);
        dlsTextView3.setVisibility(str4.length() > 0 ? 0 : 8);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        Drawable drawable = getContext().getDrawable(i2);
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize2);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            Context context = getContext();
            context.getClass();
            String strT = in.swiggy.android.orderdetails.utils.b.t(context, i2);
            if (strT.length() == 0) {
                strT = " ";
            }
            in.swiggy.android.dls.textview.a aVar = new in.swiggy.android.dls.textview.a(drawable, 0.1f, true);
            spannableStringBuilder.append((CharSequence) strT);
            spannableStringBuilder.setSpan(aVar, spannableStringBuilder.length() - strT.length(), spannableStringBuilder.length(), 33);
        }
        ThemeType themeType = bVar.s;
        ThemeType themeType2 = ThemeType.POP;
        if (themeType != themeType2 && strM.length() > 10 && !StringsKt.K(strM.substring(0, 10), " ", false)) {
            strM = w.m(strM.substring(0, 10), " ", strM.substring(10));
        }
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) strM);
        eVar2.f80440j.setText(spannableStringBuilder);
        m(bVar.f82087c, bVar.f82088d);
        dlsTextView.setText(str5);
        dlsTextView.setVisibility(str5.length() > 0 ? 0 : 8);
        eVar2.o.setVisibility(str5.length() > 0 ? 0 : 8);
        eVar2.f80443m.setVisibility(str5.length() > 0 ? 0 : 8);
        int i4 = a.f82085a[bVar.q.ordinal()];
        if (i4 == 1) {
            l(bVar);
        } else {
            if (i4 != 2) {
                p.j();
                return;
            }
            if (eVar == null) {
                l(bVar);
            } else {
                RatingPosition ratingPosition = bVar.r;
                int i5 = a.b[ratingPosition.ordinal()];
                if (i5 == 1) {
                    menuItemRating = menuItemRating2;
                    menuItemRating.setDataModel(eVar);
                } else if (i5 != 2) {
                    p.j();
                    return;
                } else {
                    menuItemRating3.setDataModel(eVar);
                    menuItemRating = menuItemRating2;
                }
                menuItemRating.setVisibility(ratingPosition == RatingPosition.RATING_BELOW_NAME ? 0 : 8);
                eVar2.p.setVisibility(8);
                menuItemRating3.setVisibility(ratingPosition == RatingPosition.RATING_BELOW_PRICE ? 0 : 8);
            }
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2 = bVar.f82092h;
        if (!(hVar2 instanceof in.swiggy.dls.componentkit.menuitem.a)) {
            if (!(hVar2 instanceof in.swiggy.dls.componentkit.menuitem.b)) {
                p.j();
                return;
            }
            String str7 = ((in.swiggy.dls.componentkit.menuitem.b) hVar2).f81014a;
            dlsTextView2.setText(str7);
            dlsTextView2.setVisibility(0);
            addItemButtonV2.setVisibility(8);
            view2.setVisibility((str7 == null || str7.length() == 0) ? 8 : 0);
            return;
        }
        in.swiggy.dls.componentkit.menuitem.a aVar2 = (in.swiggy.dls.componentkit.menuitem.a) hVar2;
        Integer num2 = bVar.f82093i;
        int iIntValue3 = num2 != null ? num2.intValue() : 0;
        Integer num3 = bVar.x;
        addItemButtonV2.setVisibility(0);
        dlsTextView2.setVisibility(8);
        view2.setVisibility(8);
        if (num3 != null) {
            Resources resources = getResources();
            resources.getClass();
            numValueOf = Integer.valueOf(resources.getDimensionPixelSize(num3.intValue()));
        } else {
            numValueOf = null;
        }
        ViewGroup.LayoutParams layoutParams3 = addItemButtonV2.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        if (aVar2.f81010e == themeType2) {
            iIntValue2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
        } else {
            iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
        }
        marginLayoutParams.bottomMargin = iIntValue2;
        marginLayoutParams.setMarginEnd(numValueOf != null ? numValueOf.intValue() : 0);
        addItemButtonV2.setLayoutParams(marginLayoutParams);
        addItemButtonV2.setDataModel(new in.swiggy.android.dls.addbutton.g(new v(u.f43985c), aVar2.f81007a, aVar2.b, aVar2.f81008c, aVar2.f81009d, iIntValue3, null, null, null, aVar2.f81012g, aVar2.f81010e, null, null, null, aVar2.f81011f, null, null, 226240));
        b bVar3 = this.model;
        if (bVar3 == null || (str = bVar3.f82086a) == null) {
            return;
        }
        Context context2 = getContext();
        int i6 = l.dls_ck_add_item_description;
        b bVar4 = this.model;
        if (bVar4 == null || (str2 = bVar4.p) == null) {
            str2 = "";
        }
        addItemButtonV2.setContentDescription(context2.getString(i6, str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        b bVar = this.model;
        if ((bVar != null ? bVar.s : null) != ThemeType.POP) {
            int measuredHeight = getMeasuredHeight();
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            int height = viewGroup != null ? viewGroup.getHeight() : 0;
            int i4 = this.f82076c;
            if (measuredHeight > i4 || ((measuredHeight > height && i4 == 0) || i4 == 0)) {
                this.f82076c = measuredHeight;
            } else {
                b bVar2 = this.model;
                if (!Intrinsics.e(bVar2 != null ? bVar2.f82097m : null, this.f82075a.f80432a.getTag())) {
                    this.f82076c = measuredHeight;
                }
            }
            setMeasuredDimension(getMeasuredWidth(), this.f82076c);
        }
    }

    public void setDataModel(@NotNull b model) {
        model.getClass();
        this.model = model;
        n();
    }

    public final void setModel(b bVar) {
        this.model = bVar;
    }

    public final void setQuantity(int quantity) {
        in.swiggy.dls.componentkit.databinding.e eVar = this.f82075a;
        if (eVar.f80433c.getQuantity() != quantity) {
            eVar.f80433c.B(quantity);
        }
    }

    public final void setUpdatePricing(Pair<? extends Spanned, String> details) {
        if (details == null) {
            return;
        }
        Spanned spanned = (Spanned) details.f87263a;
        String str = (String) details.b;
        b bVar = this.model;
        if (bVar != null && bVar.o) {
            m(spanned, str);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m411getDataModel() {
        return this.model;
    }
}

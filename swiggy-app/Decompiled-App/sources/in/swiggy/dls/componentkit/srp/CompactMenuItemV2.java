package in.swiggy.dls.componentkit.srp;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.m0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.databinding.f;
import in.swiggy.dls.componentkit.databinding.j;
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import in.swiggy.dls.componentkit.menuitem.k;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.menuitem.z;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lin/swiggy/dls/componentkit/srp/CompactMenuItemV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/srp/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/srp/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/srp/b;)V", "", "isUnLocked", "setOfferUnLockedState", "(Z)V", "", "quantity", "setQuantity", "(I)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "", "setStruckthroughPrice", "(Ljava/lang/String;)V", "b", "Lin/swiggy/dls/componentkit/srp/b;", "getModel", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompactMenuItemV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f82079g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f82080a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t2 f82081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f82082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Haptic f82084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompactMenuItemV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, CompactMenuItemV2$binding$1.b);
        aVarO.getClass();
        this.f82080a = (f) aVarO;
        Haptic haptic = Haptic.Weak;
        this.f82084f = haptic;
        this.f82084f = m.v(context, attributeSet, haptic);
        p();
    }

    private final void setPrice(Spanned price) {
        f fVar = this.f82080a;
        fVar.f80472i.setText(price);
        fVar.f80472i.setVisibility(0);
    }

    private final void setStruckthroughPrice(String price) {
        j jVar = this.f82082d;
        if (jVar != null) {
            jVar.Z(null);
        }
        f fVar = this.f82080a;
        DlsStrikethroughTextView dlsStrikethroughTextView = fVar.f80468e;
        DlsTextView dlsTextView = fVar.f80472i;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = fVar.f80473j;
        androidx.work.impl.utils.a.f(dlsStrikethroughTextView, false);
        boolean z = price == null || StringsKt.T(price);
        dlsStrikethroughTextView2.setVisibility(!z ? 0 : 8);
        if (z) {
            return;
        }
        dlsStrikethroughTextView2.setText(price);
        dlsTextView.setVisibility(0);
        dlsStrikethroughTextView2.setVisibility(0);
        b bVar = this.model;
        dlsTextView.setText(bVar != null ? bVar.f82087c : null);
        b bVar2 = this.model;
        dlsStrikethroughTextView2.setText(bVar2 != null ? bVar2.f82088d : null);
    }

    public final b getModel() {
        return this.model;
    }

    public final void l(d dVar, boolean z) {
        t2 t2Var = this.f82081c;
        if (t2Var != null) {
            DlsTextView dlsTextView = t2Var.f80723d;
            AppCompatImageView appCompatImageView = t2Var.f80722c;
            DlsTextView dlsTextView2 = t2Var.f80724e;
            appCompatImageView.setVisibility(!z ? 0 : 8);
            dlsTextView2.setTextColor(dVar.f82099a);
            dlsTextView2.setText(dVar.f82102e);
            int i2 = z ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp;
            ViewGroup.LayoutParams layoutParams = dlsTextView2.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(getResources().getDimensionPixelSize(i2), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            Context context = getContext();
            context.getClass();
            appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, dVar.b)));
            dlsTextView.setTextColor(dVar.f82099a);
            dlsTextView.setText(z ? dVar.f82104g : dVar.f82103f);
            int color = getContext().getColor(dVar.f82100c);
            int color2 = getContext().getColor(dVar.f82101d);
            ConstraintLayout constraintLayout = t2Var.f80721a;
            constraintLayout.getClass();
            b0.W(constraintLayout, color, color2, h.corner_radius_fifty_percent);
            f fVar = this.f82080a;
            fVar.f80472i.setPaintFlags(z ? fVar.f80472i.getPaintFlags() | 16 : fVar.f80472i.getPaintFlags() & (-17));
        }
    }

    public final void m(b bVar) {
        z zVar = bVar.f82090f;
        f fVar = this.f82080a;
        if (zVar != null) {
            fVar.n.setDataModel(zVar);
        }
        fVar.n.setVisibility(bVar.f82090f != null && bVar.f82091g == null ? 0 : 8);
        fVar.o.setVisibility(8);
    }

    public final void n(String str, boolean z) {
        String str2;
        String str3;
        b bVar = this.model;
        if (bVar == null) {
            return;
        }
        f fVar = this.f82080a;
        DlsTextView dlsTextView = fVar.f80472i;
        ViewStub viewStub = fVar.f80467d;
        DlsStrikethroughTextView dlsStrikethroughTextView = fVar.f80468e;
        androidx.work.impl.utils.a.f(dlsTextView, false);
        androidx.work.impl.utils.a.f(fVar.f80473j, false);
        androidx.work.impl.utils.a.q(dlsStrikethroughTextView, false);
        dlsStrikethroughTextView.setText(bVar.f82088d);
        e eVar = bVar.w;
        DealRushOfferDataModel dealRushOfferDataModel = new DealRushOfferDataModel("", str, (eVar == null || (str3 = eVar.b) == null) ? "" : str3, z, (eVar == null || (str2 = eVar.f82107c) == null) ? "" : str2);
        j jVar = this.f82082d;
        if (jVar == null) {
            viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(20, this, dealRushOfferDataModel));
        } else {
            jVar.Z(dealRushOfferDataModel);
        }
        androidx.work.impl.utils.a.q(viewStub, false);
    }

    public final boolean o() {
        String str;
        b bVar = this.model;
        if (bVar == null) {
            return false;
        }
        e eVar = bVar.w;
        return ((eVar != null ? eVar.f82106a : null) != MenuItemOfferCategory.DEALRUSH || (str = bVar.f82088d) == null || StringsKt.T(str)) ? false : true;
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
            int i4 = this.f82083e;
            if (measuredHeight > i4 || ((measuredHeight > height && i4 == 0) || i4 == 0)) {
                this.f82083e = measuredHeight;
            } else {
                b bVar2 = this.model;
                if (!Intrinsics.e(bVar2 != null ? bVar2.f82097m : null, this.f82080a.f80465a.getTag())) {
                    this.f82083e = measuredHeight;
                }
            }
            setMeasuredDimension(getMeasuredWidth(), this.f82083e);
        }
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
    public final void p() {
        int iIntValue;
        String string;
        String str;
        String str2;
        b bVar = this.model;
        if (bVar == null) {
            return;
        }
        String str3 = bVar.f82096l;
        int i2 = bVar.b;
        String str4 = bVar.f82097m;
        f fVar = this.f82080a;
        View view = fVar.f80465a;
        View view2 = fVar.f80466c;
        AddItemButtonV2 addItemButtonV2 = fVar.b;
        MenuItemRating menuItemRating = fVar.o;
        DlsTextView dlsTextView = fVar.f80475l;
        ImageCard imageCard = fVar.f80469f;
        View view3 = fVar.f80465a;
        DlsTextView dlsTextView2 = fVar.q;
        if (!Intrinsics.e(str4, view.getTag())) {
            this.f82083e = 0;
            view3.setTag(str4);
        }
        b bVar2 = this.model;
        if (bVar2 == null || !bVar2.t) {
            iIntValue = in.swiggy.dls.componentkit.e.dls_ck_dimen_94dp;
        } else {
            Integer num = bVar2.u;
            iIntValue = num != null ? num.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_120dp;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(iIntValue);
        View view4 = fVar.f80470g;
        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) eVar).height = dimensionPixelSize;
        view4.setLayoutParams(eVar);
        ViewGroup.LayoutParams layoutParams2 = imageCard.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).width = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) eVar2).height = dimensionPixelSize;
        imageCard.setLayoutParams(eVar2);
        in.swiggy.android.dls.imageloading.e eVar3 = bVar.f82089e;
        String str5 = eVar3.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar3.b;
        g gVar = eVar3.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str5).height, imageCard.getLayoutParams().width, str5), imageCard.getImageView$lib_release());
        Boolean bool = bVar.f82095k;
        Boolean bool2 = Boolean.TRUE;
        imageCard.setShouldGrayscale(Intrinsics.e(bool, bool2));
        if (bVar.f82094j != null) {
            imageCard.setOnClickListener(new m0(9, imageCard, this, bVar));
        } else {
            androidx.work.impl.utils.a.i(imageCard);
        }
        fVar.p.setVisibility(bVar.n ? 0 : 8);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Drawable drawable = getContext().getDrawable(i2);
        if (drawable != null) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) bVar.f82086a);
        fVar.f80471h.setText(spannableStringBuilder);
        boolean zO = o();
        Spanned spanned = bVar.f82087c;
        String str6 = "";
        if (zO) {
            Object obj = (spanned == null || StringsKt.T(spanned)) ? null : spanned;
            if (obj == null) {
                obj = "";
            }
            String string2 = obj.toString();
            d dVar = bVar.v;
            n(string2, dVar != null ? dVar.f82105h : false);
        } else {
            setPrice(spanned);
            setStruckthroughPrice(bVar.f82088d);
        }
        dlsTextView.setText(str3);
        dlsTextView.setVisibility(str3.length() > 0 ? 0 : 8);
        fVar.f80476m.setVisibility(str3.length() > 0 ? 0 : 8);
        fVar.f80474k.setVisibility(str3.length() > 0 ? 0 : 8);
        RatingLayout ratingLayout = bVar.q;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar4 = bVar.f82091g;
        int i3 = c.f82098a[ratingLayout.ordinal()];
        if (i3 == 1) {
            m(bVar);
        } else if (i3 != 2) {
            p.j();
            return;
        } else if (eVar4 == null) {
            m(bVar);
        } else {
            menuItemRating.setDataModel(eVar4);
            menuItemRating.setVisibility(0);
            fVar.n.setVisibility(8);
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2 = bVar.f82092h;
        if (hVar2 instanceof in.swiggy.dls.componentkit.menuitem.a) {
            in.swiggy.dls.componentkit.menuitem.a aVar2 = (in.swiggy.dls.componentkit.menuitem.a) hVar2;
            Integer num2 = bVar.f82093i;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            addItemButtonV2.setVisibility(0);
            dlsTextView2.setVisibility(8);
            view2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams3 = addItemButtonV2.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.bottomMargin = aVar2.f81010e == ThemeType.POP ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp) : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_5dp);
            addItemButtonV2.setLayoutParams(marginLayoutParams);
            addItemButtonV2.setDataModel(new in.swiggy.android.dls.addbutton.g(new v(u.f43985c), aVar2.f81007a, aVar2.b, aVar2.f81008c, aVar2.f81009d, iIntValue2, null, null, null, aVar2.f81012g, aVar2.f81010e, null, null, null, aVar2.f81011f, null, null, 226240));
            b bVar3 = this.model;
            if (bVar3 != null && (str = bVar3.f82086a) != null) {
                Context context2 = getContext();
                int i4 = l.dls_ck_add_item_description;
                b bVar4 = this.model;
                if (bVar4 != null && (str2 = bVar4.p) != null) {
                    str6 = str2;
                }
                addItemButtonV2.setContentDescription(context2.getString(i4, str, str6));
            }
        } else {
            if (!(hVar2 instanceof in.swiggy.dls.componentkit.menuitem.b)) {
                p.j();
                return;
            }
            String str7 = ((in.swiggy.dls.componentkit.menuitem.b) hVar2).f81014a;
            dlsTextView2.setText(str7);
            dlsTextView2.setVisibility(0);
            addItemButtonV2.setVisibility(8);
            view2.setVisibility((str7 == null || str7.length() == 0) ? 8 : 0);
        }
        d dVar2 = bVar.v;
        if (dVar2 != null) {
            q(dVar2.f82105h);
        }
        b bVar5 = this.model;
        if (bVar5 != null) {
            ArrayList arrayList = new ArrayList();
            Context context3 = getContext();
            context3.getClass();
            int i5 = bVar5.b;
            String str8 = bVar5.f82088d;
            String str9 = bVar5.p;
            String strT2 = in.swiggy.android.orderdetails.utils.b.t(context3, i5);
            if (strT2.length() > 0) {
                arrayList.add(strT2);
            }
            arrayList.add(bVar5.f82086a);
            if (str9.length() > 0) {
                String string3 = getContext().getString(l.dls_ck_from_restaurant, str9);
                string3.getClass();
                arrayList.add(string3);
            }
            Spanned spanned2 = bVar5.f82087c;
            if (spanned2 != null && (string = spanned2.toString()) != null && string.length() > 0) {
                if (str8 == null || StringsKt.T(str8)) {
                    arrayList.add(string);
                } else {
                    String string4 = getContext().getString(l.dls_ck_price_comparison, str8, string);
                    string4.getClass();
                    arrayList.add(string4);
                }
            }
            if (Intrinsics.e(bVar5.f82095k, bool2)) {
                String string5 = getContext().getString(l.dls_ck_currently_unavailable);
                string5.getClass();
                arrayList.add(string5);
            }
            view3.setContentDescription(CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
        }
    }

    public final void q(boolean z) {
        d dVar;
        if (o()) {
            b bVar = this.model;
            n(String.valueOf(bVar != null ? bVar.f82087c : null), z);
        }
        b bVar2 = this.model;
        f fVar = this.f82080a;
        if (bVar2 == null || (dVar = bVar2.v) == null) {
            fVar.r.setVisibility(8);
            return;
        }
        fVar.r.setOnInflateListener(new k(this, dVar, z, 1));
        l(dVar, z);
        fVar.r.setVisibility(0);
    }

    public void setDataModel(@NotNull b model) {
        model.getClass();
        this.model = model;
        p();
    }

    public final void setModel(b bVar) {
        this.model = bVar;
    }

    public final void setOfferUnLockedState(boolean isUnLocked) {
        q(isUnLocked);
    }

    public final void setQuantity(int quantity) {
        f fVar = this.f82080a;
        if (fVar.b.getQuantity() != quantity) {
            fVar.b.B(quantity);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m412getDataModel() {
        return this.model;
    }
}
